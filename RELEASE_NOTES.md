## FlowVoice v5.1.13 — Cleaner Accessibility Permission Description (Android)

Small Android polish release simplifying the Accessibility permission description while keeping all license, copyright, `NOTICE`, and Settings footer attributions intact.

### Highlights
- Removed the redundant `(based on Wispr by Deepu Gupta)` parenthetical from `a11y_desc` in `strings.xml` so Android Accessibility Settings displays only the clear functional permission explanation.
- Retained `copyright`, `LICENSE`, `NOTICE`, and the compact Apache-2.0 Settings footer unchanged.

### Downloads
- **Android:** `FlowVoice-v5.1.13.apk` (updates directly in-app over `v5.1.7`–`v5.1.12`)
- **Windows / Linux:** Latest desktop installers remain on [`v5.1.12`](https://github.com/IsmeetPandey/hinglish-voice-typing/releases/tag/v5.1.12).

---

## FlowVoice v5.1.12 — Block Internal Media / YouTube Audio Bleed

Stops YouTube, Reels, music, and video playback on your phone from leaking into voice dictation while keeping quiet-room speech clarity unchanged.

### Highlights
- **Automatic Media Pause/Silence (`AudioFocus`):** `Recorder.kt` now requests `AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE` when recording starts and abandons it cleanly on `stop()`/`cancel()`, so apps like YouTube, Instagram, and Spotify pause automatically while you speak and resume when you finish.
- **Smart Echo Cancellation (`VOICE_COMMUNICATION`):** If media audio is still active (`AudioManager.isMusicActive`), `Recorder.kt` automatically selects `AudioSource.VOICE_COMMUNICATION` (engaging Android’s built-in hardware Acoustic Echo Cancellation & Noise Suppression against speaker playback), falling back cleanly to `VOICE_RECOGNITION` / `MIC`. In quiet rooms, it keeps `VOICE_RECOGNITION` at 32 kHz / 64 kbps AAC for maximum Whisper accuracy.

### Downloads
- **Android:** `FlowVoice-v5.1.12.apk` (updates directly in-app over `v5.1.7`–`v5.1.11`!)
- **Windows:** `FlowVoice-5.1.12-win-x64.exe` (installer) & `FlowVoice-5.1.12-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.11 — Cleaner Settings UI

Streamlined the Settings screen by removing extra GitHub links/wording and condensing the bottom legal block while keeping in-app updates and required Apache-2.0 attribution intact.

### Highlights
- **Cleaner Updates Section:** Removed the `GitHub page` and `Open releases on GitHub` links and shortened update status copy while keeping silent in-app update checks and signature/checksum verification.
- **Updated Spellings Example:** Replaced the leftover placeholder example with `flow voice = FlowVoice`.
- **Compact Legal Line:** Condensed the About/legal footer to a single clean Apache-2.0 attribution line.

### Downloads
- **Android:** `FlowVoice-v5.1.11.apk` (updates directly in-app over `v5.1.7`–`v5.1.10`!)
- **Windows:** `FlowVoice-5.1.11-win-x64.exe` (installer) & `FlowVoice-5.1.11-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.10 — Auto-Start Toggle in Settings → Text & App-Switch Reset

Moves the **Auto-start recording on tap** switch directly into **Settings → Text** for quick access and improves cross-app transitions (e.g., jumping straight into a WhatsApp chat box).

### Highlights
- **Moved to Settings → Text:** Enable **`Auto-start recording on tap`** right alongside `Hindi script`, `Fix misheard words`, and `Copy automatically`.
- **Cross-App Session Reset:** Switching directly to another app with a message box (like WhatsApp) cleanly resets the auto-start trigger while still preventing loops inside the same chat after tapping `✕` or `✓`.

### Downloads
- **Android:** `FlowVoice-v5.1.10.apk` (updates directly in-app over `v5.1.7`–`v5.1.9`!)
- **Windows:** `FlowVoice-5.1.10-win-x64.exe` (installer) & `FlowVoice-5.1.10-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.9 — Auto-Start Recording Toggle (Separate From Floating Bubble)

Adds a dedicated hands-free toggle so the floating orb can appear when your keyboard opens **and** automatically begin listening after a brief settle delay — completely separate from the show-bubble toggle.

### Highlights
- **Two Independent Controls in Settings:**
  1. **Floating bubble over keyboard** (`ON` by default): Automatically shows the Itachi Sharingan orb whenever a keyboard opens.
  2. **Auto-start recording on keyboard** (`OFF` by default): When enabled, the orb appears first and automatically starts recording 250ms later — once per keyboard-open session.
- **Smart Safety Guards:** Never auto-starts on password, numeric/phone fields, inside FlowVoice itself, while the Mini Window is open, or in `PaymentShield` protected UPI/banking apps. Canceling (`✕`) or finishing (`✓`) does not re-trigger recording until the keyboard closes and reopens.
- **Works in Both Modes:** Supported in both the Accessibility auto-type bubble (`BubbleService.kt`) and the Android 11+ overlay-only fallback (`OrbService.kt`).

### Downloads
- **Android:** `FlowVoice-v5.1.9.apk` (updates directly in-app over `v5.1.7` / `v5.1.8`!)
- **Windows:** `FlowVoice-5.1.9-win-x64.exe` (installer) & `FlowVoice-5.1.9-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.8 — Full Itachi Crimson-Obsidian Visual Theme

Cohesive visual upgrade bringing the Itachi Mangekyou Sharingan crimson-and-obsidian palette across every Android and desktop surface — without removing or changing any functionality.

### Highlights
- **Unified Itachi Crimson-Obsidian Palette:** Refreshed Light & Dark modes in the main app (`index.html`), floating mini window (`panel.html`), Android launch/system bars (`colors.xml`, `MainActivity.kt`), Voice Keyboard (`WisprImeService.kt`), floating recording pill (`BubbleView.kt`), and desktop pill (`bubble.html`).
- **Home Screen Sharingan Orb:** Replaced the main-screen orange particle orb with the exact rotating **Itachi Mangekyou Sharingan** Canvas eye (soft crimson aura, 3 curved pinwheel blades, specular glass highlight, accelerated spin while transcribing).
- **Crimson Silk-Ribbon Waveforms:** Upgraded all audio waveforms (Android home, floating bubble, keyboard, and desktop pill) to a matching scarlet-crimson silk gradient with deep obsidian pill bodies and crimson rims.
- **Zero Feature Loss:** All dictation modes, `PaymentShield`, Accessibility auto-type bubble, `WisprImeService`, overlay-only fallback, permanent signing key, and `Updater.kt` fixes remain unchanged.

### Downloads
- **Android:** `FlowVoice-v5.1.8.apk` (updates directly in-app over `v5.1.7`!)
- **Windows:** `FlowVoice-5.1.8-win-x64.exe` (installer) & `FlowVoice-5.1.8-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.7 — Production Release (Signed Builds, OTA Updater & Custom Visual Identity)

A major stability, distribution, and visual polish release bringing permanent release signing, hardened in-app updates, cohesive iconography, and full cross-platform installers.

### Highlights
- **Permanent Release Signing & In-App OTA Pipeline:** Switched Android builds to a fixed 4096-bit RSA V2 signing certificate stored in GitHub Actions secrets so every future update (`v5.1.8+`) installs cleanly in place directly inside the app.
- **Hardened `Updater.kt` Architecture:**
  - Scoped install broadcast action (`com.ismeetpandey.flowvoice.UPDATE_STATUS`) and updated `User-Agent`.
  - Updated GitHub web-redirect fallback (`FlowVoice-$tag.apk`) so updates remain reliable even when anonymous API rate limits hit on shared mobile IPs.
  - Improved APK asset scoring (`flowvoice` priority) and added automatic cache cleanup on certificate mismatch to prevent stale error loops.
- **Unified Iconography Across All Platforms:** Crafted a high-contrast matte-obsidian & crimson Itachi Mangekyou Sharingan launcher icon (`mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi` standard + round) and matching desktop `icon.png` (1024px) & `tray.png` (32px).
- **Consistent UI & Assistant Experience:** Unified app labeling across notifications, dialogs, `FlowVoice Keyboard`, floating mini window, and `FlowVoice AI` chat prompts (`by IsmeetPandey` top bar), with synced desktop prompt modules and **20/20** automated desktop tests passing.

### Upgrade Note
- First-time upgrade from earlier debug-signed builds (`v5.1.5` / `v5.1.6`): uninstall the old build **once**, then install **`FlowVoice-v5.1.7.apk`**. All subsequent updates install directly in-app.

### Downloads
- **Android:** `FlowVoice-v5.1.7.apk` (+ `SHA256SUMS.txt`)
- **Windows:** `FlowVoice-5.1.7-win-x64.exe` (installer) & `FlowVoice-5.1.7-portable.exe` (portable)
- **macOS:** `arm64` & `x64` `.dmg` / `.zip`
- **Linux:** `.AppImage` & `.deb`

---

## FlowVoice v5.1.6 — Animated Itachi Mangekyou Sharingan Orb

Focused visual upgrade introducing a sharp, zero-bloat vector orb renderer shared across Android dictation surfaces.

### Highlights
- **Custom Canvas Renderer (`SharinganIcon.kt`):** Resolution-independent Itachi Mangekyou Sharingan eye with radial crimson iris, 3 curved pinwheel blades, crimson pupil core, subtle specular highlight, and dark limbal rim.
- **State-Aware Motion:** Subtle ambient rotation while idle, smoothly accelerating with a glowing crimson progress arc while transcribing.
- **Shared Across Modes:** Unified in both `BubbleView.kt` (floating bubble over Gboard/Samsung) and `WisprImeService.kt` (keyboard orb button).

### Downloads
- **Android:** `FlowVoice-v5.1.6.apk`
- **Windows / macOS / Linux:** `.exe`, `.dmg`, `.zip`, `.AppImage`, `.deb`

---

## FlowVoice v5.1.5 — Dual-Mode Floating Bubble & Hinglish Voice Engine

Foundational release combining direct auto-typing over any keyboard with zero-Accessibility fallbacks and smart cleanup prompts.

### Highlights
- **Three Dictation Modes on Android:**
  1. **Auto-Type Floating Bubble (Accessibility + `PaymentShield`):** Appears above Gboard, Samsung Keyboard, and other keyboards; taps to record and types directly at the cursor while auto-hiding on major Indian UPI, wallet, and banking apps.
  2. **Voice Keyboard (`WisprImeService`):** Zero-Accessibility IME with luminous silk-ribbon waveform and built-in Mini Window (Write / Polish / Translate, Hindi ⇄ Hinglish toggle, Edit Mode, AI Chat, Groq model switcher).
  3. **Overlay-Only Orb (`OrbService`):** Zero-Accessibility Android 11+ fallback that appears only while a keyboard is open and copies clean text to the clipboard.
- **Smart Service Coordination:** Automatic duplicate-orb suppression stops `OrbService` whenever `BubbleService` is active and seamlessly restores it if Accessibility is disabled.
- **Bridge & Pipeline Improvements:** Added `sizePreset` (`compact` / `medium` / `tall`) parity to `Panel.kt`, standalone package ID (`com.ismeetpandey.flowvoice`), smart-list/paragraph cleanup prompts, Whisper silence-hallucination filtering, Groq rate-limit cooldown routing, and custom OpenAI-compatible API endpoint support.
- **Documentation & Discoverability:** Structured `README.md`, comparison matrix, FAQ, and `llms.txt`.

### Downloads
- **Android:** `FlowVoice-v5.1.5.apk`

---

*License & Attribution: Licensed under the [Apache License, Version 2.0](LICENSE). Built on top of upstream open-source project `Wispr by Deepu Gupta` (Copyright 2026 Deepu Gupta); see [`NOTICE`](NOTICE) for full attribution and modification log.*
