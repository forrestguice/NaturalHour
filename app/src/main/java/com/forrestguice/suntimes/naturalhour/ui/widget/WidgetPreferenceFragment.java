// SPDX-License-Identifier: GPL-3.0-or-later
/*
    Copyright (C) 2020-2024 Forrest Guice
    This file is part of Natural Hour.

    Natural Hour is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    Natural Hour is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with Natural Hour.  If not, see <http://www.gnu.org/licenses/>.
*/

package com.forrestguice.suntimes.naturalhour.ui.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;
import androidx.annotation.NonNull;
import android.util.Log;
import android.view.MenuItem;

import com.forrestguice.suntimes.addon.SuntimesInfo;
import com.forrestguice.suntimes.naturalhour.AppSettings;
import com.forrestguice.suntimes.naturalhour.R;
import com.forrestguice.suntimes.naturalhour.SettingsActivity;
import com.forrestguice.suntimes.naturalhour.ui.IntListPreference;
import com.forrestguice.suntimes.naturalhour.ui.TimeOffsetPickerPreference;
import com.forrestguice.suntimes.naturalhour.ui.TimeOffsetPickerPreferenceDialog;
import com.forrestguice.suntimes.naturalhour.ui.clockview.ClockColorValuesCollection;
import com.forrestguice.suntimes.naturalhour.ui.clockview.NaturalHourClockBitmap;
import com.forrestguice.suntimes.naturalhour.ui.colors.ColorValues;
import com.forrestguice.suntimes.naturalhour.ui.colors.ColorValuesCollection;
import com.forrestguice.suntimes.naturalhour.ui.colors.ColorValuesCollectionPreference;
import com.forrestguice.suntimes.naturalhour.ui.colors.ColorValuesSheetActivity;

import static android.app.Activity.RESULT_OK;

public class WidgetPreferenceFragment extends PreferenceFragmentCompat
{
    public static final int REQUEST_PICKCOLORS = 100;

    /**
     * @return appWidgetId (apply as widget settings), or 0 if unset (apply as global settings)
     */
    public int getAppWidgetId() {
        return getArguments().getInt("appWidgetId");
    }
    public void setAppWidgetId(int appWidgetId, boolean reconfigure)
    {
        getArguments().putInt("appWidgetId", appWidgetId);
        getArguments().putBoolean("reconfigure", reconfigure);

        if (reconfigure)
        {
            if (isAdded()) {
                getPreferenceScreen().removeAll();
                onPrepareReconfigure(appWidgetId);
                addPreferencesFromResource(getPreferenceResources());
                initColors();
            }
        } else {
            initWidgetDefaults();
        }
    }
    public boolean isReconfiguring() {
        return getArguments().getBoolean("reconfigure");
    }

    public int getPreferenceResources() {
        return R.xml.pref_widget;
    }

    public WidgetPreferenceFragment()
    {
        super();
        setArguments(new Bundle());
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        setPreferencesFromResource(getPreferenceResources(), rootKey);
        initWidgetDefaults();
        setHasOptionsMenu(false);
    }

    protected void initWidgetDefaults()
    {
        initColors();

        Context context = getActivity();
        int appWidgetId = getAppWidgetId();
        if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID && context != null)
        {
            String widgetPrefix0 = WidgetSettings.widgetKeyPrefix(0);
            String widgetPrefix = WidgetSettings.widgetKeyPrefix(appWidgetId);
            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
            SharedPreferences.Editor editor = prefs.edit();

            NaturalHourClockBitmap helper = getBitmapHelper(context);

            for (String key : NaturalHourClockBitmap.FLAGS) {                     // copy flags from widget_0 to widget_i
                String prefKey = widgetPrefix0 + key;
                String widgetKey = widgetPrefix + key;
                editor.putBoolean(widgetKey, prefs.getBoolean(prefKey, helper.getDefaultFlag(context, key)));
            }
            for (String key : NaturalHourClockBitmap.VALUES) {                    // copy values from widget_0 to widget_i
                String prefKey = widgetPrefix0 + key;
                String widgetKey = widgetPrefix + key;
                editor.putInt(widgetKey, prefs.getInt(prefKey, helper.getDefaultValue(context, key)));
            }
            for (int i = 0; i<AppSettings.VALUES.length; i++) {
                String prefKey = widgetPrefix0 + AppSettings.VALUES[i];
                String widgetKey = widgetPrefix + AppSettings.VALUES[i];
                editor.putInt(widgetKey, prefs.getInt(prefKey, AppSettings.VALUES_DEF[i]));
            }
            for (int i = 0; i<WidgetSettings.VALUES.length; i++) {
                String prefKey = widgetPrefix0 + WidgetSettings.VALUES[i];
                String widgetKey = widgetPrefix + WidgetSettings.VALUES[i];
                editor.putInt(widgetKey, prefs.getInt(prefKey, WidgetSettings.VALUES_DEF[i]));
            }

            editor.apply();
        }
    }

    protected void initColors()
    {
        Context context = getActivity();
        int appWidgetId = getAppWidgetId();
        if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID && context != null)
        {
            final ColorValuesCollectionPreference colorsPref = (ColorValuesCollectionPreference) findPreference("widget_0_colors");
            if (colorsPref != null) {
                colorsPref.setAppWidgetID(appWidgetId);
                colorsPref.setCollection(context, new ClockColorValuesCollection<ColorValues>(context));
                colorsPref.initPreferenceOnClickListener(this, REQUEST_PICKCOLORS);
                colorsPref.setPreviewKeys(SettingsActivity.NaturalHourPreferenceFragment.COLOR_PREVIEW_KEYS);
            }
        }
    }

    protected void onPrepareReconfigure(int appWidgetId)
    {
        Context context = getActivity();
        if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID && context != null)
        {
            String widgetPrefix0 = WidgetSettings.widgetKeyPrefix(0);
            String widgetPrefix = WidgetSettings.widgetKeyPrefix(appWidgetId);
            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(getActivity());
            SharedPreferences.Editor editor = prefs.edit();

            NaturalHourClockBitmap helper = getBitmapHelper(context);
            for (String key : NaturalHourClockBitmap.FLAGS) {                     // copy flags from widget_i to widget_0
                String prefKey = widgetPrefix + key;
                String widgetKey = widgetPrefix0 + key;
                editor.putBoolean(widgetKey, prefs.getBoolean(prefKey, helper.getDefaultFlag(context, key)));
            }
            for (String key : NaturalHourClockBitmap.VALUES) {                    // copy values from widget_i to widget_0
                String prefKey = widgetPrefix + key;
                String widgetKey = widgetPrefix0 + key;
                editor.putInt(widgetKey, prefs.getInt(prefKey, helper.getDefaultValue(context, key)));
            }
            for (int i = 0; i<AppSettings.VALUES.length; i++) {
                String prefKey = widgetPrefix + AppSettings.VALUES[i];
                String widgetKey = widgetPrefix0 + AppSettings.VALUES[i];
                editor.putInt(widgetKey, prefs.getInt(prefKey, AppSettings.VALUES_DEF[i]));
            }
            editor.apply();
        }
    }

    protected void updateDynamicPrefs(Context context, @NonNull SuntimesInfo info)
    {
        SettingsActivity.NaturalHourPreferenceFragment.updateTimeZonePref(context, (IntListPreference) findPreference("widget_0_timezonemode"), info);
        SettingsActivity.NaturalHourPreferenceFragment.updateTimeModePref(context, (IntListPreference) findPreference("widget_0_timeformatmode"), info);
    }

    @Override
    public void onResume()
    {
        super.onResume();
        PreferenceManager.getDefaultSharedPreferences(requireActivity()).registerOnSharedPreferenceChangeListener(onWidgetPrefChanged);
    }

    @Override
    public void onPause()
    {
        PreferenceManager.getDefaultSharedPreferences(requireActivity()).unregisterOnSharedPreferenceChangeListener(onWidgetPrefChanged);
        super.onPause();
    }

    protected NaturalHourClockBitmap getBitmapHelper(Context context)
    {
        if (bitmapHelper == null) {
            bitmapHelper = createBitmapHelper(context);
        }
        return bitmapHelper;
    }
    protected NaturalHourClockBitmap createBitmapHelper(Context context) {
        return new NaturalHourClockBitmap(context, 0);
    }
    protected NaturalHourClockBitmap bitmapHelper = null;

    private final SharedPreferences.OnSharedPreferenceChangeListener onWidgetPrefChanged = new SharedPreferences.OnSharedPreferenceChangeListener()
    {
        @Override
        public void onSharedPreferenceChanged(SharedPreferences prefs, String prefKey)
        {
            int appWidgetId = getAppWidgetId();
            if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID)
            {
                String widgetPrefix0 = WidgetSettings.widgetKeyPrefix(0);
                if (prefKey.startsWith(widgetPrefix0))
                {
                    String key = prefKey.replace(widgetPrefix0, "");
                    String widgetKey = WidgetSettings.widgetKeyPrefix(appWidgetId) + key;

                    Context context = getActivity();
                    SharedPreferences.Editor editor = prefs.edit();

                    NaturalHourClockBitmap helper = getBitmapHelper(context);
                    for (String boolPref : NaturalHourClockBitmap.FLAGS)
                    {
                        if (boolPref.equals(key)) {
                            editor.putBoolean(widgetKey, prefs.getBoolean(prefKey, helper.getDefaultFlag(context, key)));
                            editor.apply();
                            return;
                        }
                    }
                    for (String intPref : NaturalHourClockBitmap.VALUES)
                    {
                        if (intPref.equals(key)) {
                            editor.putInt(widgetKey, prefs.getInt(prefKey, helper.getDefaultValue(context, key)));
                            editor.apply();
                            return;
                        }
                    }
                    for (int i = 0; i<AppSettings.VALUES.length; i++)
                    {
                        if (AppSettings.VALUES[i].equals(key)) {
                            editor.putInt(widgetKey, prefs.getInt(prefKey, AppSettings.VALUES_DEF[i]));
                            editor.apply();
                            return;
                        }
                    }
                    for (int i = 0; i<WidgetSettings.VALUES.length; i++)
                    {
                        if (WidgetSettings.VALUES[i].equals(key)) {
                            editor.putInt(widgetKey, prefs.getInt(prefKey, WidgetSettings.VALUES_DEF[i]));
                            editor.apply();
                            return;
                        }
                    }
                }

            } else Log.e("onWidgetPrefChanged", "AppWidgetID is unset! ignoring change to " + prefKey);
        }
    };

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        Log.d("DEBUG", "onActivityResult: " + requestCode);
        switch (requestCode)
        {
            case REQUEST_PICKCOLORS:
                onPickColors(requestCode, resultCode, data);
                break;
        }
    }

    private String prefKeyForRequestCode(int requestCode)
    {
        switch(requestCode) {
            //case REQUEST_PICKCOLORS_X: return "app_pickcolors_x";
            default: return null;
        }
    }

    private void onPickColors(int requestCode, int resultCode, Intent data)
    {
        if (resultCode == RESULT_OK)
        {
            String selection = data.getStringExtra(ColorValuesSheetActivity.EXTRA_SELECTED_COLORS_ID);
            int appWidgetID = data.getIntExtra(ColorValuesSheetActivity.EXTRA_APPWIDGET_ID, 0);
            String colorTag = data.getStringExtra(ColorValuesSheetActivity.EXTRA_COLORTAG);
            ColorValuesCollection<ColorValues> collection = data.getParcelableExtra(ColorValuesSheetActivity.EXTRA_COLLECTION);
            //Log.d("DEBUG", "onPickColors: " + selection);

            if (collection != null) {
                collection.setSelectedColorsID(getActivity(), selection, appWidgetID, colorTag);
                Log.d("DEBUG", "onPickColors: colorTag: " + colorTag);
            }

            String key = prefKeyForRequestCode(requestCode);
            if (key != null)
            {
                SharedPreferences.Editor pref = PreferenceManager.getDefaultSharedPreferences(getActivity()).edit();
                pref.putString(key, selection);
                pref.apply();

            } else {
                final ColorValuesCollectionPreference colorsPref = (ColorValuesCollectionPreference) findPreference("widget_0_colors");
                if (colorsPref != null) {
                    colorsPref.setCollection(getActivity(), collection);
                }
            }
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        return false;
    }

    protected SuntimesInfo info;
    public void setSuntimesInfo(SuntimesInfo info) {
        this.info = info;
        if (this.info != null) {
            updateDynamicPrefs(getActivity(), this.info);
        }
    }

    @Override
    public void onDisplayPreferenceDialog(@NonNull Preference preference)
    {
        if (preference instanceof TimeOffsetPickerPreference) {
            TimeOffsetPickerPreferenceDialog fragment = TimeOffsetPickerPreferenceDialog.newInstance(preference.getKey());
            fragment.setTargetFragment(this, 0);
            fragment.show(getParentFragmentManager(), "TimeOffsetPickerPreference");

        } else {
            super.onDisplayPreferenceDialog(preference);
        }
    }
}
