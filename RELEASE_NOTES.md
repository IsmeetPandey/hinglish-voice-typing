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
