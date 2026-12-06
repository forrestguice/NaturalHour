~

### v0.3.4 (2026-12-05)
* adds floating action button (replaces "today" menu item).
* adds option to "keep screen on" when in fullscreen mode (#48).
* adds option to "show/hide the date card" when in fullscreen mode.
* adds option "Numerals (Inner Dial)"; the existing option is renamed "Numerals (Outer Dial)".
* adds numerals; Brahmi, Braille, Chuvash, Cuneiform, Cyrillic, Coptic, Eastern Arabic, Egyptian, and Kanji.
* adds default clock colors; "Material You" (api31+); modifies the default "Light" scheme.
* adds default clock colors; "Blue", "Cyan", "Green", "Indigo", "Magenta", and "Orange" material schemes.
* fixes ambiguous color labels (#51); changes colors to differentiate between major and minor labels on the inner dial.
* enhances the color selector so that it shows a preview and is sorted by name.
* fixes bug where "transparency in the label color cause the clock to disappear" (#50).
* fixes bug when "displaying Greek numerals 20+".
* build: updates `targetSdkVersion` and `compileSdk` to `34` (Android 14).
* build: updates gradle version to 8.7; updates agp version to 8.5.2.
* build: updates SuntimesAddon to 0.5.1; adds dependency on `SuntimesAddon/build-logic/localization`.
* refactors deprecated api (ViewModelProviders.of, onPrepareOptionsPanel, startActivityAndCollapse).
* the source code is now mirrored to Codeberg (https://codeberg.org/forrestguice/NaturalHour).
* this release rotates the apk signing key.

### v0.3.3 (2026-06-29)
* adds "Material You" app themes (api31+).
* adds support for `show coordinates` option (requires Suntimes v0.17.0+).
* adds exception handler and crash report notification; adds `android.permission.POST_NOTIFICATION` [permission].
* adds full backup rules for Android 12+.
* fixes widget reconfiguration (api28+) (drag widgets to reconfigure).
* fixes bug where help mirror url is incorrect (locale specific).
* refactors deprecated api (Preference, PreferenceFragment, PreferenceManager, FragmentContainer).
* updates build: updates SuntimesAddon dependency 0.4.2 -> 0.5.0; adds nightly build flavor.
* updates translation to French (#43 by chfo-bidouille)

### v0.3.2 (2025-06-03)
* fixes broken widgets on Android 12+ (#38).
* adds fullscreen behavior; the floating action button is shown for a moment and then hides itself.
* adds fullscreen notch support to the main activity.
* adds "light colors" and "dark colors" to app settings (clock colors follow system dark mode).
* adds background option to app settings; "app theme" (default), "black" (added), "home screen wallpaper", or "clock colors" (added).
* adds background option to daydream: "black" (default), "clock colors" (#37).
* adds daydream options; "fullscreen", "interactive", "screen bright", and "background pulse".
* fixes daydream "wake up" so that animations are gracefully stopped when exiting.
* fixes bug where the alarm activity ignores the "hour mode" setting (#38); adds "hour mode" override.
* fixes bug where color preview is not shown when editing colors.
* adds "online help" button to help dialogs (https://forrestguice.github.io/Suntimes/help/addons).
* updates build: updates SuntimesAddon dependency 0.4.1 -> 0.4.2.
* updates build: updates Gradle 6.7.1 -> 7.3.3; Android Gradle Plugin 4.1.3 -> 7.2.2.

### v0.3.1 (2025-03-31)
* fixes bug where Android 12+ refuses to install the app (#35).

### v0.3.0 (2025-03-30)
* adds quick settings tile that displays the current hour.
* adds daydream (screen saver) that shows a "wandering clock" (#25).
* adds fullscreen mode, ability to display over the lock screen, and home screen wallpaper option.
* adds clock option; show "seconds hand" and inner dial.
* adds clock option; "6hr time format" (Italian six-hour clock).
* adds clock option; equinoctial hours; "Babylonian", "Italic", "Italian Civil", or "Julian" (#29).
* adds clock option; temporal hours begin at "sunrise (24)", "civil dawn (24)", "noon (240", or "civil dusk (24)" (#29).
* adds clock option; night watches of five or more parts (#26).
* adds clock option; show "solar midnight" (#24).
* adds widget option; "on tap", "reconfigure widget" or "launch app".
* enhances color editor (adds support for color roles).
* adds to default colors; "Sun (dark)" (#9).
* updates build; updates SuntimesAddon dependency (v0.4.0 -> v0.4.2); replaces jitpack.io with git submodule.
* updates build; targetSdkVersion 28 -> 33; Gradle 5.6.4 -> 6.7.1; Android Gradle Plugin 3.6.1 -> 4.1.3; migrates from legacy support libraries to AndroidX.

### v0.2.3 (2024-11-20)
* fixes bug where "twilight periods are drawn incorrectly" (#30).
* fixes bug where "alarms times are incorrect when using hours begin at sunset (24)" (#28).
* fixes ANR when the Suntimes content-provider fails to respond.
* fixes poor contrast in themed app icon (api33+).
* updates default color schemes.

### v0.2.2 (2023-08-04)
* adds UTC to time zone settings.
* adds themed app icon (api33+).
* adds support for "text size" and "high contrast" app themes.
* fixes bug "watch face shows broken daylight" (#22).
* updates SuntimesAddon dependency (v0.3.0 -> v0.4.0).

### v0.2.1 (2023-01-09)
* adds support for system dark mode (night mode).
* fixes bug where Toast messages are unreadable on api33+.
* fixes bug "the widget does not update" (#15).
* fixes bug "broken UI - missing first hour - watches" (#14).
* fixes bug where the hour is sometimes announced incorrectly.
* fixes bug "unable to set alarm for all hours when using 'sunset (24)' (#21).
* misc layout tweaks (margins).

### v0.2.0 (2022-02-22)
* adds support for repeating alarms and notifications (#7); requires `Suntimes v0.14.0` or later.
* adds alarm UI (NaturalHourSelectFragment, NaturalHourAlarmFragment, and AlarmActivity); responds to `suntimes.action.PICK_EVENT`; extends content-provider to implement `suntimes.action.ADDON_EVENT`. 
* adds `EXTRA_SHOW_DATE`; the main activity now responds to `suntimes.action.SHOW_DATE`.
* updates SuntimesAddon dependency (v0.2.0 -> v0.3.0).

### v0.1.0 (2020-01-01) [First Release]
* an add-on app that uses the current Suntimes configuration (location, timezone, theme, locale, and UI options). The minimum Suntimes version is `v0.10.3` (but without access to UI options); the recommended version is `v0.12.6`.
* provides an ActionBar that displays configured Location (lat, lon, alt), Suntimes icon (opens Suntimes activity), and overflow menu (Colors, Options, Help, and About).
* provides a BottomBar that displays the configured timezone ("Apparent Solar", "Local Mean", "Suntimes", "System"), and the time format (12-hr / 24-hr). 
* provides a RecyclerView that displays a series of cards (days centered on today); each card displays the date and a clock face (with divisions for roman hours, twilight periods, and noon).
* announces the current roman hour (and given time) when the clock face is clicked.
* provides quick navigation to the dates of the solstices and equinoxes, or the current date.
* provides a BottomSheet that allows selecting and editing clock face color schemes (Add, Edit, Delete, Share).  
* provides an options Activity; natural hour definition (starts at sunrise/sunrise, starts at sunset),  orientation (midnight-at-top, center-on-noon), clock numerals (Arabic, Attic, Armenian, Etruscan, Greek, Hebrew, Roman), night watches, and other options (background, labels, ticks, etc).  
* provides a home screen widget version of the clock face (resizable 3x2, 4x3, and 5x3 widgets); clicking a widget opens the app.