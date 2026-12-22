## FlowVoice v5.1.7 (Android, Windows, macOS, Linux)

### Fixed & Changed
- **Fixed in-app updates:** Added a permanent release signing key so future versions update seamlessly in-app without signature mismatches. Updated `Updater.kt` (`ACTION_STATUS`, `FlowVoice-$tag.apk` web fallback, asset scoring, cache cleanup on mismatch).
  - *One-time upgrade note:* If you installed an earlier debug-signed build (`v5.1.5` / `v5.1.6`), uninstall it once and install **`FlowVoice-v5.1.7.apk`**. All future versions (`v5.1.8+`) will update directly in-app!
- **Replaced remaining visible app names:** Updated notifications, dialogs, keyboard label (`FlowVoice Keyboard`), mini window, AI chat prompt, and error messages to **FlowVoice**.
- **New app icon:** Matte dark obsidian rounded icon featuring the crimson Itachi Mangekyou Sharingan eye across all Android launcher densities and Windows/macOS/Linux builds.

### Downloads
- **Android APK:** `FlowVoice-v5.1.7.apk`
- **Windows:** `FlowVoice-5.1.7-win-x64.exe` (installer) & `FlowVoice-5.1.7-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

## FlowVoice v5.1.6 (Android, Windows, macOS, Linux)

### Changed
- Replaced the floating orb & voice keyboard orb symbol with a crisp, animated **Itachi Mangekyou Sharingan eye** (crimson iris, 3 curved black pinwheel blades, crimson pupil dot, slow idle spin & fast spin while transcribing).
- Everything else stays identical to v5.1.5 (`FlowVoice` by `IsmeetPandey`, Accessibility auto-type bubble + `PaymentShield` + `WisprImeService` + overlay-only fallback + smart-list cleanup).

### Downloads
- **Android APK:** `FlowVoice-v5.1.6.apk`
- **Windows:** `FlowVoice-5.1.6-win-x64.exe` (installer) & `FlowVoice-5.1.6-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

## FlowVoice v5.1.5 (Android, Windows, macOS, Linux)

### Added & Changed
- Rebranded to **FlowVoice** (`by IsmeetPandey` in the UI top bar) — based on `Wispr by Deepu Gupta` (Apache-2.0).
- Restored the **v5.0.2 Accessibility auto-typing floating bubble** (`BubbleService`, `Inserter`, `Panel`, `PaymentShield`, `accessibility_config.xml`) alongside **v5.1.4**'s upgraded `WisprImeService` (orb + silk-ribbon wave + built-in Mini Window), `OrbService` (overlay-only fallback), and smart-list cleanup prompts.
- Added `sizePreset` bridge parity to `Panel.kt` and automatic duplicate-orb suppression (`OrbService` stops while Accessibility bubble is active).
- Pointed Android and Desktop update checkers to `IsmeetPandey/hinglish-voice-typing`.
- Standalone Android package ID: `com.ismeetpandey.flowvoice`.

### Downloads
- **Android APK:** `FlowVoice-v5.1.5.apk`
- **Windows:** `FlowVoice-5.1.5-win-x64.exe` (installer) & `FlowVoice-5.1.5-portable.exe` (portable)
- **macOS / Linux:** `.dmg`, `.zip`, `.AppImage`, `.deb`

## Wispr v5.1.4 (Android, Windows, macOS, Linux)

### Changed — orb only shows while a keyboard is open (Android)
- The floating orb now appears only when a keyboard is on screen and hides when it closes. Android 11+ (older versions keep it always visible).

## Wispr v5.1.3 (previous) (Android, Windows, macOS, Linux)

### Added — floating orb over your normal keyboard (Android, no Accessibility)
- A glowing orb floats over every app and over Google keyboard. Your default keyboard stays as it is.
- Tap to record, ✓ to finish, ✕ to cancel. Drag to move it. Long-press opens Wispr.
- Needs only **Display over other apps** (Finish setup → "Floating orb"). No Accessibility.
- Without Accessibility Android does not allow typing into other apps, so the text is **copied**: long-press the text box → Paste. (The Wispr Voice Keyboard still types directly.)
- The orb comes back after a restart or an update.

## Wispr v5.1.2 (previous) (Android, Windows, macOS, Linux)

### Fixed — Voice Keyboard orb and Mini Window (Android)
- **Orb tap no longer fails silently**: if the microphone is not allowed, Wispr opens and asks for it right away; if the Groq key is missing, Wispr opens so you can add it. Other problems show a message above the orb and as a toast.
- **Mini Window**: fixed the calls between the panel and the keyboard that made Edit/Models/Size/Chat input throw errors (`refreshModels`, `keyboard`, `sizePreset`). If the WebView is missing you now get a clear message instead of nothing.
- A layout error can no longer leave a blank keyboard; it shows the error text instead.

## Wispr v5.1.1 (previous) (Android, Windows, macOS, Linux)

### Added — Mini Window inside the Wispr Voice Keyboard (Android)
- Hold the orb (or tap "✦ Menu") to open the Mini Window right in the keyboard: modes, Hindi/Hinglish, Edit text, AI models and AI chat, with text inserted straight into the box you are typing in.
- Tap the orb once to dictate as before.

## Wispr v5.1.0 (previous) (Android, Windows, macOS, Linux)

### Changed — Android is keyboard-only
- **Wispr Voice Keyboard** is the one way to dictate on Android: glowing orange particle orb mic, luminous silk-ribbon waveform driven by an adaptive noise-floor, compact recording pill. No Accessibility needed, so payment and banking apps are never affected.
- Removed the floating bubble, its Accessibility service, the mini window and PaymentShield (nothing left to block payments).
- Keyboard permission row and update handling simplified accordingly.

### Improved — Cleanup prompts (Android + Desktop)
- Automatic numbered/bullet lists when you count or enumerate points ("one, two, three", "pehla, doosra", "number ek"), automatic paragraph breaks on topic change, spoken greetings/closings placed correctly, dictated "new line" / punctuation words converted.

## Wispr v5.0.2 (Android, Windows, macOS, Linux)

### Fixed
- **Allow status (Android)**: Keyboard and bubble now show "On" as soon as Android reports them enabled (checked via the system managers, not only Settings strings). The keyboard no longer needs to be the default to count as On, so you can keep Gboard and switch when needed.
- **Floating bubble**: restored window tracking (`flagRetrieveInteractiveWindows`, `typeWindowsChanged`) so the bubble can find the open keyboard and sit above it. Payment apps stay protected by PaymentShield.
- ProGuard keeps `WisprImeService` so the voice keyboard survives release minification.
- Settings model list loads correctly on Android and Desktop.

## Wispr v5.0.1 (previous) (previous) (Android, Windows, macOS, Linux)

### Fixed — Allow buttons (Android)
- **Wispr Voice Keyboard**: "Allow" now opens Keyboard settings to switch it on, then, on the next tap, opens the keyboard picker so you can actually select it. It shows "On" only when the keyboard is enabled and selected.
- **Floating bubble**: "Allow" opens Wispr's own Accessibility page directly (Android 14+), with a hint for "Restricted setting" (App info → ⋮ → Allow restricted settings).
- If a Settings screen can't be opened, App info opens instead of nothing happening.
- Removed the old "Understand screen" text from the Accessibility description.

## Wispr v5.0.0 (previous) (Android, Windows, macOS, Linux)

### Fixed — Payment & Banking App Compatibility (Android)
- **Zero-Accessibility Voice Keyboard (`WisprImeService`)**: Added a native Android InputMethodService voice keyboard (`Wispr Voice Keyboard`). Turn Accessibility completely OFF and use Wispr Voice Keyboard so , PhonePe, Paytm, and banking apps **never** block payments.
- **Hardened Floating Bubble + `PaymentShield`**: Removed `flagRetrieveInteractiveWindows` and minimized Accessibility event types in `accessibility_config.xml`. Added `PaymentShield.kt` so `BubbleService` immediately hides and skips all window/node inspection whenever , PhonePe, Paytm, BHIM, CRED, or Indian banking apps are in the foreground.

### Removed — Complete OCR & Screen Capture Removal
- Completely removed all OCR, screenshot, and screen-reading code across Android and Desktop (`ScreenReader.kt`, `takeScreenshot`, `desktopCapturer`, `understandImage`, `understandText`, `visionModel`, `Screen Recording` permission).

### Added — Core Voice & Pipeline Upgrades (Android + Desktop)
- **Smart Whisper Hallucination Filter (`TranscriptCore.kt` & `transcript_core.js`)**: Requests `verbose_json` from Whisper models and checks segment-level `no_speech_prob >= 0.1` against curated hallucination phrases and 30+ multilingual subtitle credits (Amara, ZDF, QTSS, etc.), eliminating silence hallucinations without dropping genuine short dictations.
- **Upgraded Cleanup Prompts (`Prompts.kt` → `prompts.generated.js`)**: Strict filler/hesitation/duplicate-start removal, `EMPTY` sentinel for filler-only speech, strict multi-language self-corrections (*"no actually"*, *"nahi nahi"*, *"matlab"*), developer syntax (*"underscore"* → `_`, *"dash dash fix"* → `--fix`), email greeting/closing formatting, and full Hinglish-first preservation.
- **Post-Processing Safety Guardrails**:
  - **Distrust-EMPTY Guard**: Never silently discards real dictations (`>= 60` alphanumeric characters) if the LLM erroneously returns `EMPTY`.
  - **Prompt-Echo Guard**: 12-word sliding-window detector rejects leaked system-prompt text.
  - **Instruction-Execution Guard**: Detects and rejects when the LLM tries to answer or execute a dictated instruction instead of cleaning it.
- **Rate-Limit Cooldown Manager (`CooldownManager.kt` & `cooldown.js`)**: Parses `x-ratelimit-remaining-requests`, `x-ratelimit-reset-requests`, `retry-after`, and `x-ratelimit-reset-tokens` headers to cool down rate-limited models and immediately route to healthy fallback models.
- **Edit Mode (`COMMAND_MODE`)**: Transform pasted/selected text with a voice or text command (e.g. *"make this shorter"*, *"fix grammar"*, *"convert to bullets"*) in the mini window on both Android and Desktop.
- **Custom OpenAI-Compatible API URL**: Leave blank for Groq (default), or point Wispr to Ollama, LM Studio, or OpenAI.
