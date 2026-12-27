<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="assets/readme/hero-dark.png">
    <img src="assets/readme/hero.png" alt="AscentRoam — high-altitude training for Android" width="100%">
  </picture>
</p>

<br>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=com.ascentroam.app"><img src="assets/readme/btn-play.svg" height="46" alt="Get AscentRoam on Google Play"></a>&nbsp;
  <a href="https://github.com/Solar-CV/AscentApp/releases"><img src="assets/readme/btn-download.svg" height="46" alt="Download the APK"></a>&nbsp;
  <a href="https://ascentroam.com/support"><img src="assets/readme/btn-support.svg" height="46" alt="Support AscentRoam"></a>&nbsp;
  <a href="https://ascentroam.com"><img src="assets/readme/btn-site.svg" height="46" alt="ascentroam.com"></a>
</p>

<br>

<p align="center"><sub>
<a href="README.md">English</a> · <a href="README.zh-CN.md">简体中文</a> · <a href="README.zh-TW.md">繁體中文</a> · <a href="README.ja.md">日本語</a> · <a href="README.de.md">Deutsch</a> · <a href="README.es.md">Español</a> · <a href="README.fr.md">Français</a> · <a href="README.it.md">Italiano</a> · <a href="README.ru.md">Русский</a> · <a href="README.sv.md">Svenska</a>
</sub></p>

An Android app for people starting out in high-altitude mountaineering and ice climbing. The curriculum is organised by altitude: every lesson you pass moves you a little higher.

<p align="center"><sub><b>Current release v0.29.5</b> (versionCode 173) · Android 8.0+ · arm64-v8a · about 40.3 MB</sub></p>

<p align="center">
  <img src="assets/readme/screen-path.png" width="186" alt="Path screen: the peak card, unit banner and lesson nodes">&nbsp;
  <img src="assets/readme/screen-quiz.png" width="186" alt="A single-choice question with four options">&nbsp;
  <img src="assets/readme/screen-handbook.png" width="186" alt="Handbook: category filters and article cards">&nbsp;
  <img src="assets/readme/screen-training.png" width="186" alt="Training: today's recommendation and drills">
</p>

<p align="center"><sub>Path · Quiz · Handbook · Training — English interface, light theme</sub></p>

<br>

<img src="assets/readme/divider.svg" width="100%" alt="">

## The climb

Two course tracks switch freely. **Alpine climbing** runs six units and 69 lessons, from a 5,000 m introduction to 8,000 m — 3,200 m to 8,848 m end to end. **Trekking** runs four units and 22 lessons, from day hikes to long trails — 200 m to 5,630 m. Each track keeps its own progress, badges and review queue.

The home screen is a route from base camp upwards, split into altitude units, two to a page. Lessons unlock linearly: pass one and the next opens. Nodes carry stars, the current lesson carries a "start" hint, and the last lesson of a unit is marked in gold.

Every lesson runs the same loop: read it, answer the questions, fix what you missed, come back to it later.

<img src="assets/readme/loop.svg" width="100%" alt="Five stages on a rising altitude curve: lesson, questions, corrections, spaced review, altitude">

Progress is not a stored number. It is recomputed from the lessons you have completed, so if the altitude curve is adjusted later, old saves recalculate instead of getting stuck.

## Real mountains

<img src="assets/readme/peaks.png" width="100%" alt="Four terrain maps: K2 and Matterhorn as shaded relief, Denali and Kilimanjaro as contour lines">

Climb, and real snow peaks unlock along the way: 88 of them, from Helan Shan at 3,600 m to Everest at 8,848.86 m. Each one carries its own terrain map drawn from real elevation data, a shaded relief where the model holds up and contour lines where it would not. The card shows the real elevation, the range and the rank among the 8,000ers.

The card at the top of the Path screen always shows the peak that matches your current altitude, and tells you how many metres are left to it. Profile → Current altitude holds the full atlas; unlocked peaks open their card, and every one has an *About this mountain* written for what actually matters on the ground.

## 40 badges to explore in 3D

Alpenglow gives 39 badges new low-poly reliefs. **Climbing Grand Slam** keeps the original Everest terrain model. The campfire for three days in a row becomes a lantern at seven, a torch at fourteen and a firebird at thirty.

<img src="assets/readme/badges.png" width="100%" alt="All 40 badges, from the first summit and climbing gear to the 30-day firebird and the Everest model">

Tap your avatar in **Profile**, then **All** beside **Badges unlocked**. Drag an earned badge to turn it over. **Fourteen Peaks** lists the names and elevations of all fourteen eight-thousanders on the back. Pinch to zoom, pan with two fingers or double-tap to reset the zoom.

<details>
<summary>See the badge wall and both sides of Fourteen Peaks</summary>

<p align="center">
  <img src="assets/readme/screen-badge-wall.png" width="30%" alt="Badge wall with sample progress">
  <img src="assets/readme/screen-badge-front.png" width="30%" alt="Fourteen Peaks, front">
  <img src="assets/readme/screen-badge-back.png" width="30%" alt="Fourteen Peaks, names and elevations on the reverse">
</p>
<p align="center"><sub>English interface with sample progress</sub></p>
</details>

## What's inside

**Question bank.** 1,563 formal questions plus 158 auto-inserted review copies — 1,721 display items. Volume rises with altitude: about 15 questions per lesson in the 5,000 m introduction, 30 in the 7,000 m technical units, 8 across trekking. Eight question types: single choice, multiple choice, ordering, matching, fill-in, calculation, hotspot (tap a point on an image) and scenario (one stem answered in several steps).

Finishing a lesson drops you straight into redoing the ones you got wrong. Questions you then answer correctly gain credit; the rest go to the review centre, which uses spaced repetition at 0, 1, 3, 7, 16 and 35 days. Safety-critical questions are weighted and require confirming you understand before you can move on.

**Handbook.** 35 long-form articles, 4 to 8 sections each, sorted into gear, technique, medicine, health, weather, meteorology, decisions, judgement, safety, risk and avalanche rescue. Filtered by track: snow-and-ice pieces appear only under climbing, while altitude medicine, hypothermia, navigation, camping and leadership are shared.

**Training.** Recommends the next lesson and runs four drills: a five-minute 4-4 breathing pacer, four 30-second crampon step-cadence sets, a gear-list recall quiz and a cloud-reading quiz. Both quizzes draw single-choice questions from existing lessons, shuffle the choices every round and show the explanation straight after each answer.

**Settings.** Appearance follows the system or is pinned to light or dark; language follows the system or is set manually, interface and content switching without a restart. About holds the privacy policy and the terms of service (both readable offline), rate the app, copy share link, and a Support entry that opens the support page in your browser. Developer mode hides behind the version number — tap it seven times.

**Feedback.** Profile → Feedback and suggestions: pick a type, write the message, optionally leave an address and attach diagnostics. Sending posts straight to the maintainer; if the network is down the screen offers to send the same text by email, and copies it to the clipboard if no mail app exists. Diagnostics are off by default and carry no lesson text, no answer history, no account.

## Ten languages

简体中文 (source), 繁體中文, English, 日本語, Deutsch, Français, Español, Italiano, Русский, Svenska

All ten are complete. Every language has its own entry layer, lesson briefs, handbook body and question bank, and each key set matches the English one entry for entry — **10,727 / 10,727**, nothing missing, nothing duplicated, no orphan keys.

| Layer | Items | All 9 translated languages |
|---|---|---|
| Entry (lesson, unit, handbook titles, peaks) | 296 | 100% |
| Lesson key points | 451 | 100% |
| Handbook body | 378 | 100% |
| Question bank (stem / options / explanation) | 9,602 | 100% |

Terminology follows each language's own mountaineering usage rather than literal translation: Swedish stegjärn / isyxa / standplats, German Steigeisen / Pickel, Russian кошки / ледоруб, Italian corda fissa / bloccante / sosta. Medical doses, avalanche levels, slope angles and temperatures are carried over unchanged — only the number format is adapted, and three conventions are kept apart on purpose:

- English, Chinese and Japanese: `6.5 °C`, `5,000 m`
- German, Spanish and Italian: `6,5 °C`, `1.000 m`
- French and Swedish: `6,5 °C`, `5 000 m`

The learner-facing voice differs too: German uses the impersonal *man*-form, Spanish addresses the reader as *tú*, French as *vous*, Swedish and Italian as *du* / *tu*. If an item is ever missing, the fallback order is selected language → English → Chinese source; that path is now only a safety net.

## Curriculum

**Alpine climbing**

| Unit | Altitude | Lessons | Questions | Per lesson |
|---|---|---|---|---|
| 5000M · Introduction | 5,000 m | 16 | 249 | 16 |
| 5000M · Progression | 5,300 m | 12 | 221 | 18 |
| 6000M | 6,000 m | 15 | 336 | 22 |
| 7000M · C3 technical camp | 7,000 m | 6 | 185 | 31 |
| 7000M · C4 high camp | 7,500 m | 10 | 279 | 28 |
| 8000M | 8,000 m | 10 | 248 | 24 |

**Trekking**

| Unit | Altitude | Lessons | Questions | Per lesson |
|---|---|---|---|---|
| Day hikes | 1,200 m | 5 | 40 | 8 |
| Multi-day and camping | 2,500 m | 9 | 93 | 10 |
| High-altitude trekking | 3,800 m | 5 | 44 | 8 |
| Long trails and emergency | 4,500 m | 3 | 26 | 8 |

38 target peaks and routes in total: 30 for climbing, from Aotaina at 5,211 m up to the fourteen 8,000 m peaks; 8 for trekking, from the Huihang Trail to the Three Passes route at Everest.

## Install

It is on Google Play now — [install from the store](https://play.google.com/store/apps/details?id=com.ascentroam.app) and it keeps itself updated. If you would rather not use the store, take the prebuilt APK from [Releases](https://github.com/Solar-CV/AscentApp/releases); pushing a `v*` tag makes GitHub Actions build and attach a fresh one.

- Package: `com.ascentroam.app` (the source package stays `com.ascent.climb`)
- Minimum: Android 8.0 (API 26), **arm64-v8a only** — 32-bit-only phones cannot install this build
- The signed APK is about 40.3 MB. The badge models take up 23.7 MB before compression and 8.1 MB inside the APK.
- Install over an earlier GitHub release signed with the same key to keep your local progress. The current debug app uses a separate package and stores progress independently.
- Permissions: network and network state — used to check for question-bank updates and to send feedback. Everything works offline; the bundled bank is always there

Transfer the APK to your phone, allow installs from unknown sources, tap install. No login on first launch.

## Architecture

<img src="assets/readme/arch.svg" width="100%" alt="Four layers: interface, learning model, content in ten languages, platform services">

Each layer only talks to the one below it. The interface never reads content directly; the learning model recomputes from content; the platform layer decides whether a newer question bank exists, and otherwise stays out of the way.

- **Offline first.** The bundled bank ships inside the APK; an online copy only replaces the cache when it is newer
- **Content is data.** Lessons, questions, handbook bodies and translations live in `data/`, not in the UI: adding a unit means adding data entries and one line in `Curriculum.kt`
- **Two optional services.** Bank updates and account sync can both be absent; nothing else depends on them

<details>
<summary><b>Project layout</b></summary>

```
AscentApp/
├── import/                      Question authoring (Markdown, from print books)
├── knowledge/                   Print-source knowledge base
├── tools/
│   ├── contentcheck/            Content checks + bank export (plain JVM)
│   ├── i18ncheck.py             Per-language coverage across all four layers
│   ├── qbank/build.mjs          Markdown → question bank compiler
│   ├── readme/                  README artwork (banner, diagrams, screenshot framing)
│   └── poc3d/                   Model sync, icon cut-out, emissive baking
└── app/src/main/
    ├── res/values*/             Interface strings for 10 languages
    ├── assets/
    │   ├── badges/*.glb         40 badge models
    │   └── env/studio_ibl.ktx   Procedurally generated IBL environment
    └── java/com/ascent/climb/
        ├── data/
        │   ├── Unit1~5.kt       Main lesson content
        │   ├── NewLessons.kt    Newer curriculum lessons
        │   ├── i18n/Pack*.kt    Content translations (entry / brief / handbook / quiz)
        │   ├── Diagnostics.kt   Crash log + environment snapshot for the feedback form
        │   ├── FeedbackSender.kt  Formspree POST (HttpURLConnection, no extra deps)
        │   ├── BundledBank.kt   Lesson pool assembly and review insertion
        │   └── bank/            Bank config, JSON decoding, network, repository
        └── ui/                  Screens and components (Badge3DPoc.kt = Filament scene, framing, lights)
```

</details>

## Building it yourself

The whole toolchain can live in your home directory — no Homebrew, no Android Studio. What this machine uses:

- `~/android-toolchain/jdk`: Temurin OpenJDK 17
- `~/android-toolchain/sdk`: Android SDK with platforms;android-36, build-tools;36.1.0, platform-tools
- `~/android-toolchain/gradle-8.11.1`: Gradle 8.11.1

```bash
export JAVA_HOME="$HOME/android-toolchain/jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
export ANDROID_HOME="$HOME/android-toolchain/sdk"

cd AscentApp
"$HOME/android-toolchain/gradle-8.11.1/bin/gradle" assembleDebug
```

The repo also ships the Gradle 8.11.1 wrapper, so a machine without Gradle works too:

```bash
cd AscentApp
./gradlew assembleDebug
```

Output lands in `app/build/outputs/apk/debug/app-debug.apk`. For Google Play, build the App Bundle instead: `./gradlew bundleRelease` → `app/build/outputs/bundle/release/app-release.aab`. An AAB cannot be installed on a phone; side-loading still uses the APK.

### Changing content

To add questions to an existing lesson, edit `data/Expansion*.kt`. For a new lesson, write `Lesson(...)` in `data/NewLessons.kt` and add its id to the right unit in `Curriculum.kt`. Ordering and unit membership live only in `Curriculum.kt`.

```bash
bash tools/contentcheck/run.sh
python3 tools/i18ncheck.py
```

The first script syncs the app's content into a plain JVM project, runs the real assembly logic, and checks question counts, difficulty progression, out-of-range answers, empty questions, unlock logic and achievement definitions, then exports `bank/bank.json` and `bank/manifest.json`. The second reports coverage per language across the four layers and diffs the keys. Neither needs an emulator. After touching the bank, bump `BUNDLED_VERSION` in `data/bank/BankConfig.kt`.

## Online bank updates

The bank has three layers: local cache, bundled, and an online delta. Lookup runs cache → bundled, and the online copy only overwrites the cache when it is newer. So a plane, a valley with no signal, a dead server, malformed JSON, a sha256 mismatch or an older version all leave things as they are. Checks happen silently after launch, at most every six hours, and only once a URL is configured.

To publish a new bank: change content → bump `BUNDLED_VERSION` → run `contentcheck` → upload `bank/bank.json` and `bank/manifest.json` to a server or CDN → the app picks it up next launch, no release needed.

Older app versions are not broken by a newer bank. `minAppVersion` in `manifest.json` blocks clients that are too old, unknown fields are ignored, and a malformed question is skipped rather than fatal.

## Where the content comes from

Public sources include the Wilderness Medical Society's 2024 update of the clinical practice guidelines for acute altitude illness, the CDC Yellow Book, technical material from the American Alpine Institute and the American Alpine Club, REI Expert Advice, UIAA and CE equipment standards, and avalanche data from avalanche.org. The three SEVEN SUMMIT TREKS guide documents — altitude illness, equipment, general expedition practice — are the second stream. Later, proofed transcripts of seven Chinese mountaineering books were edited into the handbook: knowledge and cases rewritten in our own words, with page references; the scanned source text is not kept in the repository.

| Source | Used for |
|---|---|
| WMS / CDC / StatPearls | Altitude medicine questions and handbook |
| AAI / AAC / REI / BMC | Snow, ice and movement technique |
| UIAA / CE standards | Equipment questions |
| avalanche.org | Avalanche judgement |
| SEVEN SUMMIT TREKS documents | Handbook h17–h22 and related questions |
| 7 Chinese mountaineering books | Handbook h23–h31 |

## Safety boundary

The app covers theory and cognitive preparation only. Practical skills — snow and ice, rope work, ice climbing, rescue — must be taught and assessed on site by a certified instructor. Nothing here is medical advice: decisions about medication and first aid belong with a doctor. No summit is promised and no acclimatisation outcome is guaranteed. Lessons marked as needing an instructor say so explicitly once the theory is done.

## Recent changes

<details>
<summary><b>Release notes, v0.29.5 back to v0.13</b></summary>

**v0.29.5 · Alpenglow badge collection**

- 39 new models and matching icons. The original Everest model, unlock conditions, rarity and existing awards are unchanged.
- The badge wall lines up earned and locked items. Rarity labels adapt to the theme, thumbnails stay on screen until the first 3D frame appears, and closing the viewer frees its scene resources.

**v0.29.0: renderer upgrade, four hero blocks flattened**

- Compose and Material 3 move up (1.7.3 → 1.11.3, 1.3.0 → 1.4.0): long lists scroll and animations settle more smoothly. The build chain, Kotlin and the SDK stay put
- Four hero blocks — Today's pick in Training, the due queue in Review, the altitude row on Path and the altitude card in Profile — drop the clay treatment for flat colour, the same form as the unit banners. No shadow, stroke or top highlight
- Everything else stays clay; only these top blocks changed
- Size barely moved: 41.3 → 41.5 MB

**v0.28.8: settings catch-up, terrain maps for trails, and two fixes**

- Settings gained terms of service (readable offline), rate the app, copy share link, and a Support AscentRoam entry that opens the support page in your browser — no payment platform appears inside the app
- The keyboard no longer lifts the bottom tab bar, and the weather sun at top right is centred on the streak count instead of overlapping the rope icon
- Hiking routes now carry terrain maps: 39 of the 44 show ridges, valleys and coastlines plus the line the route takes, replacing the elevation profile. Long routes sit on a soft hillshade; those spanning hundreds of kilometres, like the Camino or the JMT, are drawn as a schematic with the trace and key towns only
- All 88 peaks have an *About this mountain* and all 44 routes an *About this route*, in nine languages; the atlas ranks your region first based on your interface language

**v0.27.1 – v0.27.2: the interface follows the weather**

- The background now reflects the sky: clear, overcast, rain, thunderstorm or snow. Clear and overcast are still; rain / thunder / snow animate. At night the sun turns into a moon and the palette goes dark
- Settings → Appearance has a "Weather background" switch: on, it follows the weather where you are (one coarse location request); off, the sky stays clear. Off by default, and nothing else in the app changes
- Weather data comes from Open-Meteo and stays cached on the device for three hours; the privacy policy now covers it in two places
- Every rounded corner was redrawn as a squircle: chips, cards, the bottom bar. Sizes and colours unchanged — the corner simply stops "clicking" where the arc meets the straight edge

**v0.27.0: sign in with Google**

- The sign-in screen now has a "Continue with Google" button: Credential Manager returns an ID token, the server verifies it, and the first sign-in creates the account
- Your Google name and profile picture come along on that first sign-in — the picture is downloaded, cropped square and uploaded through the same path as a manual avatar
- Google is a shortcut, not a requirement: email sign-up, sign-in and password reset are unchanged, and the app still works fully offline with no account
- No Google Play services, or a cancelled account picker, gets a plain sentence instead of a generic failure

**v0.26.9: the German bottom bar stops clipping**

- The review tab borrowed the page title ("Wiederholung", 12 characters), which is wider than a tab slot — in German the last letter was pushed out of the rounded background. The tab now has its own short label and reads "Üben"

**v0.26.7 – v0.26.8: the policy catches up, and data learns who owns it**

- The privacy policy now spells out what the in-app feedback form sends: your message, an email if you choose to give one, and — **only when you tick the box** — diagnostics (app version, Android version, device model, interface language, last crash log). Terms version 2026-11-05; nothing to re-accept
- Avatars belong to the account that set them: signing out clears it from the screen at once, and signing into another account shows that account's own picture (an initial if it has none), never the previous one's
- Fixed a quiet one: after deleting an avatar and uploading a new one, the cloud revision restarted at 1, so other devices never picked up the new image
- Progress knows its owner too: signing out keeps local progress and offline learning still works; signing back into the same account merges as before, while signing into a different account replaces the local copy with that account's cloud data instead of carrying the old progress across

**v0.26.6: privacy policy before sign-up**

- Creating an account now requires agreeing to the privacy policy. The full text (ten sections) ships inside the app and reads offline — no WebView — in simplified Chinese, traditional Chinese and English; the other interface languages fall back to English
- Read it any time under Settings → About → Privacy policy; signing in or resetting a password does not ask again

**v0.26.4 – v0.26.5: signed-in devices, and a splash that matches the icon**

- Settings → Account now has **Signed-in devices**: platform, version and last use for each session, with a revoke button. You can revoke the current device too — the dialog explains that you will be signed out and progress is kept
- The splash mark's summit flag was rendered tall and narrow: the flag path had a scale factor on x but not on y. Fixed so it matches the launcher icon point for point; the legacy `ic_splash_mark` vector was redrawn on the same grid
- Long subtitles no longer stretch rows in Settings — titles and subtitles are clamped to one line, and seven languages got shorter copy (the Italian row used to truncate the version number itself)
- The badges entry was removed from the Profile tab; badges live on the profile home

**v0.25.0 – v0.26.3: accounts in the cloud, and a new name**

- Accounts are real now: email sign-up and sign-in against a hosted backend, progress and avatar sync, "sign in on another device and it comes back". Still optional — the app works fully offline and without an account
- Local profile: pick an avatar through a 1:1 crop page (pinch, drag, rotate) and change your display name; EXIF orientation is honoured, so portrait photos no longer arrive sideways
- Delete account under Settings → Account, with a confirmation dialog that lists what goes (server record, progress, badges, avatar, name) and what stays (theme, language, track)
- "Reset learning progress" moved into Settings and now asks for confirmation; it no longer wipes your name, avatar or interface language along the way
- Renamed from ASCENT to **AscentRoam** (`ascentroam.com`); the package id is now `com.ascentroam.app`, which sits next to the old build but is a separate app on the phone
**v0.24.0: Play-ready builds**

- Each Release now ships two files: the APK for side-loading and `ascent-<tag>-release.aab` for Google Play
- 16 KB memory pages: checked, nothing to change. All four native libraries (Filament, gltfio, filament-utils, androidx.graphics.path) already align every `PT_LOAD` segment to 0x4000, and the APK stores them uncompressed and 16 KB aligned
- `targetSdk` 34 → 36, `compileSdk` likewise; AGP 8.5.2 → 8.9.2, Gradle 8.9 → 8.11.1. API 35 forces edge-to-edge, so the app now calls `enableEdgeToEdge()` and reserves `safeDrawing` insets in the root layout instead of relying on the old status-bar colour attributes
- `tools/check_16k.py` plus a CI gate: a build that fails either check, or targets below 35, no longer reaches a release
- The 3D badge stage only shows fps/backend info in developer mode — ordinary users no longer see frame timings
- Single-badge reset in the achievement test area now asks for confirmation, so a stray tap no longer clears a badge
- The debug build has its own package id (`com.ascent.climb.debug`) and can sit next to the release build on one phone

**v0.23.3: the cloud lesson grows up**

- Climbing 6 → 18 questions, trekking 5 → 12, every question on a different photograph; the image library went from 7 to 31 (NOAA NESDIS plus public NWS cloud galleries)
- Cirrocumulus, altostratus, stratocumulus, towering cumulus, fallstreak holes, fractus, shelf clouds, wall clouds, valley radiation fog and contrails are in; each cloud type now carries two or three photos and asks recognition, then trend, then what to do
- Weather-drill pool 63 → 68. Answering now rests at the top of the explanation card, so a tall photo is no longer pushed off screen

**v0.23.0 – v0.23.2: first-launch setup and the cloud lesson**

- First launch asks two things only: climbing or trekking, and interface language — previewed live, saved when you tap continue
- Portrait locked; the developer "show answer key" switch now covers the training drills too
- Two cloud-reading lessons (one climbing, one trekking); the drill screen renders question images and opens them full screen

**v0.22.0: the training page actually trains**

- Two drills are live: a five-minute 4-4 breathing pacer (an 8-second cycle with cosine easing) and four 30-second crampon step-cadence sets, alternating feet at one step every 1.2 s
- Both record what you actually did — finishing early saves the elapsed time, not the full length, and anything under 15 seconds is not logged at all
- Gear recall and weather reading are marked "coming soon" instead of being rows that swallow taps

**v0.21.2: release-signed builds** — the APK attached to Releases is now release-signed and R8-minified: 30 MB instead of 41 MB. Installing it over an older debug build means uninstalling first, which clears local data.

**v0.21.1: three fixes**

- The handbook was empty in every language except the two Chinese ones. The "All" filter stored its localised label as the filter state, so after switching language the stored value matched neither the new label nor any category, and all 35 articles were filtered out
- The bottom bar's labels were clipped in French and Spanish on narrow screens: the selected pill was almost a circle, and a 13-character word overflowed it. The indicator is now a rounded rectangle, and the label size is fitted to the widest tab so all five stay the same
- The bar's own corner radius no longer clips the first and last selected items — the outer radius now stays within the inner inset plus the indicator's radius

**v0.20.19 – v0.21.0: clay surfaces**

- Cards are clay now: each one carries four layers — outer shadow, edge light, a short top highlight and an inner shade — with the shadow generated by `BlurMaskFilter` offscreen and cached per size and radius. `Modifier.blur()` needs API 31 and this project runs on 26; `Modifier.shadow()` cannot do a coloured two-layer shadow
- Five screens restyled: profile home, review, training and the handbook, with My page following. The highlight was pulled back into a 20 dp lip, the outline moved from 1 physical pixel to dp, and the shadow split into volume plus contact — until then the cards read as semi-transparent, because the highlight was washing out their edges
- Handbook categories each carry a colour (steel blue gear, teal ropes, indigo snow and ice, red medicine, amber judgement, green planning, magenta leadership); the chips are flat fills with no gradient, and the detail page cover takes the category colour
- Several achievements unlocking at once no longer ghost onto each other: the 3D view is rebuilt per achievement id, and the backdrop stays opaque between dialogs

**v0.20.18: a re-exported Everest diorama**

- The Climbing Grand Slam model was rebuilt around its details: prayer flags grew to 0.42 × 0.26 mm (they were invisible on a phone), their cords are lifted onto twin cairn stones and every flag is checked against the snow so none sinks in, and small parts sample the terrain mesh directly instead of ray-casting the whole scene
- The icon comes from the new hero render; pose and framing are unchanged

**v0.20.17: no more accidental spin**

- Lifting one finger after a pinch used to be read as a one-finger drag — with the tracking point a whole hand-width away, so the badge jumped and carried the jump into its momentum. The gesture is now an explicit state machine: once a two-finger gesture starts, the remaining finger is ignored until you let go, and a pinch leaves no momentum
- Nothing auto-sways while you are zoomed in, and returning to the front face is now a smooth sweep instead of a jump

**v0.20.16: zoom into the details**

- Pinch used to top out at 1.25× magnification, which is why peak names and altitudes stayed unreadable on a phone. It now goes to 5.5×
- With two fingers held at a constant distance, dragging pans the view so you can reach the corners; single-finger drag still rotates. Double-tap resets zoom and pan, and a short gesture hint sits under the badge title

**v0.20.15: all forty badges are 3D**

- The last six land: Eight K Grad (a mortarboard), Final Exam (a summit medal with a flag), Five Zones (a running-sole plate), Fourteen Peaks (a 2.5:1 panorama of all fourteen 8,000ers), Two Tracks (a two-rail tray) and Full Route (a Mount Everest terrain block — the only piece in the set that is not a medal)
- Every badge icon is now the model's own render, so the hand-drawn backups are gone from the wall
- Full Route needs its own pose: it stands on its base, so the 90° flip used for flat medals is skipped and the plaque is turned to face the camera; its render sits on grey rather than black, so the icon is knocked out against that grey
- Models 34 → 40; package 39.4 → 40.6 MB

**v0.20.14: badges open anywhere**

- Badges are no longer reachable only from the developer test area: tap any unlocked badge on My profile or on the badge wall and it opens full screen. The view is laid over the app rather than replacing the page, so going back returns you where you were — list position included — and the bottom bar stays out of the way
- Trail Finish was still showing the shared placeholder icon even though its model had shipped; the mapping now points at the rendered icon
- Two Tracks had a photograph of a person as its icon — a leftover placeholder. It now uses a drawn plate (navy enamel, brass rim, two dashed routes meeting at a peak), and the photo is gone from the package

**v0.20.13: six more badge models**

- The library went from 28 to 34: 6,000 m of learning, comeback, seven-day and three-week footprints, twenty runs, and a D-shaped carabiner for safety first; self_arrest re-exported
- The icon knockout now also clears background *enclosed* by the badge shape — the carabiner's centre hole and a punched card's perforations used to come out as solid black discs. Each enclosed region is judged on its own: a uniform colour matching the backdrop counts as a hole, gradients stay. Package 38.5 → 39.4 MB

**v0.20.11: badge stage lighting and backdrop**

- The badge view used two lights, so the metal only ever had one curved highlight and the relief sat flat. It now has five directional lights — key, top, front fill, rim and a weak bounce from below — with the total illumination kept where it was, so the metal gains depth without washing out
- A second, darker backdrop (a synthwave sunset blurred down to colour fields) suits dark mode. The pill at the top right switches between light and dark, defaults to the system setting, and remembers your choice; only this screen is affected

**v0.20.8 – v0.20.10: launch screen**

- The launch screen is now clay: a white puck with tight, crisp-edged shading, the single-peak mark, and one random quotation from a mountaineer — Mallory, Whymper, Muir, Boukreev, Viesturs, Tabei, Messner, Lowe or Bonatti — in place of the old tagline. It fades out after about 1.7 s, and is all but skipped when reduced motion is on. Nothing else in the app changed In v0.20.9 the system splash shows no logo at all any more — the launch theme is just the same background colour, so the clay screen starts on a blank white (or near-black) field. Each line is quoted in its original language

**v0.20.6 – v0.20.7: badge rendering quality**

- Bloom runs at high quality by default — 256 px, four levels, MEDIUM. The old auto-downgrade judged from the very first frame, so a few hundred milliseconds of shader compilation was enough to switch bloom off for the rest of the session. It now waits 2.5 s, tolerates 50 ms frames (20 fps) across three consecutive windows, and steps full → low → off instead of cutting it outright. The debug string shows which stage is active
- 4x MSAA is on where the driver supports it, checked before the swap chain is built; a failed attempt falls back to no MSAA and is remembered, so a badge never fails to draw because of an antialiasing flag

**v0.20.4 – v0.20.5: small fixes**

- Developer mode is now invisible until unlocked — the whole settings section, including "off · tap the version number 7 times", is gone for ordinary users. The 7-tap counter still works, it just no longer counts down out loud
- Scroll position survives inside the achievement test area too: opening a badge's 3D stage and coming back, and stepping from settings into the test area and back
- The unlock popup no longer closes on a stray tap: the first tap on the backdrop only arms it and fades in "tap again to close"; the second tap dismisses. Accept and the back gesture still close it in one step

**v0.20.0 – v0.20.3: 3D badges**

- Thirty-four achievements render as real-time 3D (Filament 1.75, glTF, PBR metal and enamel). Drag to rotate, pinch to zoom, gentle sway when idle; the automatic motion stays on the front face because the back of a medal is a plain plate
- All forty have models as of v0.20.15; the tilted-card fallback stays for any badge added before its model exists
- Unlock and preview dialogs go through the same renderer, with a light pedestal behind the model (a dark model on a dark card disappears) and a 56-ribbon burst from both edges. Reduce-motion disables the ribbons
- Display page sits on a heavily blurred landscape, generated procedurally (27 KB) — sky, four ridges, mist, no photo licensing to worry about
- Drag directions inverted per feedback; the whole scene brightened, then pulled back slightly so emissive parts keep their contrast
- Lights authored inside the models now survive: `KHR_lights_punctual` entities are added to the scene explicitly (glTF asset entities do not include them) and their intensity is scaled to the scene exposure — 54 cd next to a 66,000 lux key light is invisible otherwise. `KHR_materials_emissive_strength` is baked into `emissiveFactor` at build time, and bloom is on, auto-disabled when frame time stays above 28 ms
- The model library grew from 17 to 34 in this stretch: streak, perfect, review, retreat, trail-finish, altitude, comeback, weekly footprints, runs and a carabiner joined, plus several re-exports; package 21 → 39 MB
- **Badge icons now come from the models**: each badge's front render is knocked out of its black backdrop into a transparent 256 px icon, so the wall, the unlock dialog and the 3D view all show the same object. The AI-generated illustrations for those badges were dropped
- Spotlight gain simplified to 5× (the model's own spot light aims into the medal body, so no gain makes it visible from the front — that needs a fix in the Blender source), bloom dialled down to 0.05
- v0.20.3: list scroll position now survives a trip into a secondary screen (settings → language, handbook → article, profile → settings, review → lesson), and returning from a lesson no longer resets the path pager to page one

**v0.19.25 – v0.19.30: app work**

- Achievements realigned with the 89-lesson bank. `full_route` now means all 68 climbing lessons — it used to say 66 and judged against whichever track was open, so finishing trekking alone earned "theoretical grand slam". `five_zones` became six-zone, matching the six climbing units. Five trekking achievements added, 35 → **40**
- Achievement progress is computed across both tracks instead of the selected one, so switching tracks no longer moves the goalposts
- Track icons redrawn as solid silhouettes — a snow-capped peak and a hiking boot — replacing the `▲` / `≡` text glyphs in the sheet; the top pills carry the same two at 14 dp
- Splash logo scaled down 40 %
- Feedback screen under Profile, posting to Formspree with an email and clipboard fallback; crash handler keeps the last five uncaught exceptions in app-private storage
- Profile and home route progress counted the completion total against the current track's lesson count, showing "68 / 21" after switching tracks; fixed

v0.19 is the content expansion; the bank structure and scoring logic are unchanged.

- Lessons 47 → 89: climbing now 68 (6000 / 7000 / 8000 m units, all fourteen 8000ers), plus 21 new trekking lessons
- Questions 711 → 1,533 (9,422 keys), handbook 31 → 35 articles (avalanche burial and resuscitation, the avalanche trio, fixed ropes, river crossing), bank v15 → v19
- **Nine languages now complete across all four content layers**: English, Traditional Chinese, Japanese, Russian, German, Spanish, French, Swedish and Italian. Their key sets match English entry for entry (10,554 / 10,554), so nothing falls back at runtime
- German uses the impersonal man-form, Spanish addresses the reader as tú, French as vous, Swedish and Italian as du / tu; each follows local number conventions — German, Spanish and Italian write 1.000 m, French and Swedish 5 000 m, all of them use a decimal comma
- Leftover orphaned keys from earlier content edits (`q.l2#5.c`, `m15#17.c`, `m16#18.c`, `m16#22.c`, `m16#24.c`) were removed from all nine languages, leaving every key set clean and identical
- Traditional Chinese runs through OpenCC s2twp plus a terminology table, validated by regression against the existing translations (zero differences); Japanese is a real translation, with one register for the question bank and another for the handbook
- `tools/i18n/` provides three commands (`status.py` / `prep.py` / `apply.py`) that work across all nine languages; Traditional Chinese also has `tw.py` and `tw_entry.py`
- The bank is split across files: a single Kotlin file of roughly 2,500 entries crashes the compiler, so each of the nine translated languages is split into three parts (`Pack*Quiz.kt` / `Quiz2` / `Quiz3`)

v0.16 through v0.18 were all multilingual work; the bank structure and scoring logic did not change.

- Interface strings split into 10 `res/values*` sets; language can be set manually or follow the system, taking effect immediately
- New `data/i18n/` content layer with four packs per language: entry, key points, handbook body, question bank. 4,727 items per language
- All four layers complete in the nine translated languages (zh-TW, en, ja, de, fr, es, it, ru, sv); the eight beyond English were verified key by key against the English source, zero missing
- Terminology aligned with each language's existing usage; doses, avalanche levels, slope angles and temperatures kept as-is
- Added `tools/i18ncheck.py` so one command shows coverage across all four layers — no more "translated, but one lesson was missed"
- Fixed a batch of copy issues along the way: a comma-before-dash punctuation error (140 in Swedish, 5 each in German and Spanish), two fill-in answers with a stray quote mark, and three French decimals

Earlier:

- v0.15.1: in-app copy clean-up, removed literal `**` markers, rewrote a batch of explanations, login page no longer promises unimplemented sync
- v0.15.0: nine more handbook articles from Chinese books (h23–h31), new "outdoor leadership" category, 22 → 31 articles
- v0.14.0: six SEVEN SUMMIT TREKS guide articles
- v0.13.x: settings, profile page, badge wall; back gesture on secondary screens

</details>

## Supporting AscentRoam

AscentRoam is an independently built, free and open outdoor learning project. There are no ads and no paid unlocks. If you find it useful and want it to keep being developed and maintained, you can support it voluntarily through [Afdian](https://afdian.com/a/ascent) or [Ko-fi](https://ko-fi.com/ascentroam).

**All support is a donation with no reward**: it does not buy extra features, digital content, exclusive badges or any other entitlement. Every user always gets the same app.

<img src="assets/readme/divider.svg" width="100%" alt="">

## Licence

PolyForm Noncommercial License 1.0.0 — noncommercial use only. Commercial use requires separate written permission; see `LICENSE` and `NOTICE`.
