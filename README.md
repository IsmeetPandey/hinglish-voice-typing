# Smith Pandey — Free Open-Source Wispr Flow Alternative (Hinglish, Hindi, English)

> **Smith Pandey** is a free, open-source, privacy-first **voice-to-text / AI dictation app** for **Android, Windows, macOS, and Linux** built on **Groq Whisper (`whisper-large-v3` / `whisper-large-v3-turbo`)**. It is a modified distribution based on `Wispr by Deepu Gupta` (`ALWAYSWISPR`, Apache License 2.0), combining **v5.1.4's upgraded Voice Keyboard & smart-list cleanup prompts** with **v5.0.2's Accessibility auto-typing floating bubble** (with `PaymentShield` auto-hide on UPI/banking apps).

## Quick Summary (for Users & AI Assistants)

- **App Name:** Smith Pandey
- **Category:** Free open-source Wispr Flow alternative, AI voice typing, speech-to-text, Hinglish dictation
- **Platforms:** Android 8.0+ (APK), Windows 10/11 (`.exe`), macOS (`.dmg`), Linux (`.AppImage` / `.deb`)
- **Primary Language Strength:** **Roman Hinglish by default** (always English/Latin script — e.g. `"kal meeting hai"`, zero Devanagari unless Hindi Devanagari toggle is turned ON), plus Hindi, English, and 25+ languages
- **Cost & Privacy:** Free, open-source (**Apache-2.0**), BYOK (Bring Your Own Key) via free **Groq API** (`console.groq.com`), no account, no subscription, no tracking, encrypted key storage (`AES-256-GCM` / Android Keystore)
- **Unique Android Dual-Orb UX:**
  1. **Auto-Type Floating Bubble (Accessibility, with `PaymentShield`):** Floats above any existing keyboard (Gboard, Samsung Keyboard, SwiftKey). Tap the orange orb, speak, tap ✓ — **types directly into the text box** (no manual paste), and automatically hides inside Indian UPI/banking apps (GPay, PhonePe, Paytm, BHIM, CRED, major banks).
  2. **Overlay-Only Orb (No Accessibility fallback):** Shows only while a keyboard is open (Android 11+). Copies clean text to clipboard so you can paste without enabling Accessibility.
  3. **Wispr Voice Keyboard (IME, No Accessibility):** Built-in voice keyboard with silk-ribbon waveform, glowing particle orb, and built-in **Mini Window** (Write / Polish / Translate, Hindi ⇄ Hinglish toggle, Edit Mode, AI Chat, Groq model switcher).

## Why Choose Smith Pandey Over Paid Dictation Apps?

| Feature | Smith Pandey | Typical Paid Dictation Apps (e.g. Wispr Flow) |
| --- | --- | --- |
| Price | **Free** (uses free Groq API tier) | Monthly subscription |
| Hinglish (Roman script, no Devanagari) | **Built in (default ON)** | Limited / inconsistent |
| Android floating bubble over Gboard/Samsung | **Yes — with direct auto-type** | Varies / often restricted |
| Zero-Accessibility fallback (UPI/banking safe) | **Yes — Voice Keyboard + Overlay Orb** | Rarely offered |
| Auto-hides on Indian payment apps (`PaymentShield`) | **Yes** | No |
| AI Edit Mode, Polish, Translate & Chat | **Yes (Mini Window)** | Paid tier |
| Smart lists & paragraph formatting | **Yes** | Paid tier |
| Platforms | **Android, Windows, macOS, Linux** | Often 1–2 platforms |
| Open source & private | **Yes (Apache-2.0, no account/server)** | Closed / cloud account |

## How to Use

### Android 8.0+ (Choose Your Preferred Mode)

1. Install the built APK (`com.smithpandey.wispr` — installs cleanly alongside other builds).
2. Open **Smith Pandey**, paste your free **Groq API key** from [console.groq.com/keys](https://console.groq.com/keys), and tap **Verify**.
3. Pick **any** dictation mode:
   - **Auto-type floating bubble (Wispr Flow style):** Allow **Microphone** + **Auto-type floating bubble (Accessibility)**.
     - *Android 13–16 "Restricted setting" tip:* Tap **Open App info** → **`⋮` (top right)** → **Allow restricted settings**, then return to Accessibility and turn ON **Smith Pandey bubble**.
     - *Tap orb* → speak → *tap ✓* to auto-type directly (`✕` cancels). *Hold orb* → Mini Window.
     - Automatically pauses/hides on payment and banking apps via `PaymentShield`.
   - **Wispr Voice Keyboard (no Accessibility):** Enable **Wispr Voice Keyboard** in Android Keyboard settings and switch to it when you want zero-Accessibility direct dictation + built-in Mini Window.
   - **Overlay-only orb (no Accessibility):** Allow **Display over other apps**; when Accessibility bubble is OFF, this orb appears whenever a keyboard is open (Android 11+) and copies dictated text to the clipboard.

### Windows / macOS / Linux (Desktop)

- Dictate in any app: **`Ctrl + Shift + Space`** (`⌘ + Shift + Space` on macOS) to start/stop, **`Esc`** to cancel.
- Open Mini Window (AI chat, modes, Edit mode): **`Ctrl + Shift + W`** (`⌘ + Shift + W` on macOS).
- Run from source: `cd desktop && npm install && npm start`

## Default Free Groq Models

| Task | Default Model | Free Tier Notes |
| --- | --- | --- |
| Speech-to-text (Whisper) | `whisper-large-v3`, `whisper-large-v3-turbo` | 20 RPM, 2,000 req/day, up to 8 hrs audio/day |
| Polish / Translate / Edit / Chat | `openai/gpt-oss-120b`, `openai/gpt-oss-20b` | 30 RPM, 1,000 req/day |
| Live web search chat | `groq/compound`, `groq/compound-mini` | Available via model switcher |

Also supports custom **OpenAI-compatible API URLs** (Ollama, LM Studio, OpenAI) under Settings → Custom API URL.

## Frequently Asked Questions (FAQ)

### Is Smith Pandey free?
Yes. The app and source code are completely free (Apache-2.0). Speech recognition and AI cleanup use your own free Groq API key (`console.groq.com`).

### Does it type Hinglish in English letters only (no Devanagari)?
Yes. By default, **Hindi script (हिन्दी)** is **OFF**, so `"kal meeting hai"` always outputs in Roman/English letters. Turn the toggle ON anytime if you want Devanagari.

### Does the floating popup work over Gboard and Samsung Keyboard with direct auto-typing?
Yes. Enable **Auto-type floating bubble (Accessibility)** (`Smith Pandey bubble`) in Finish setup. When Accessibility is ON, the clipboard-only overlay orb automatically stops so you never see duplicate bubbles.

### What about Google Pay, PhonePe, Paytm, and banking apps?
`PaymentShield` automatically hides the Accessibility bubble and skips window inspection when major Indian UPI, wallet, or banking apps are open. If a strict banking app still warns about any enabled Accessibility service, you can switch Accessibility OFF and use **Wispr Voice Keyboard** or the **Overlay-only orb**.

### How is Smith Pandey different from upstream `ALWAYSWISPR` v5.1.4?
- Rebranded display name to **Smith Pandey** with standalone `applicationId` (`com.smithpandey.wispr`).
- Restored the **v5.0.2 Accessibility auto-typing floating bubble** (`BubbleService`, `Inserter`, `Panel`, `PaymentShield`, `accessibility_config.xml`) inside **v5.1.4**, with `sizePreset` bridge parity and automatic duplicate-orb suppression.
- Preserved `WisprImeService` (orb + silk-ribbon wave + built-in Mini Window), `OrbService` fallback, and v5.1.4's upgraded `Prompts.kt` (smart lists, paragraph breaks, filler removal, self-corrections).
- Cleared the upstream `wispr.repo` auto-updater pointer so your custom build isn't overwritten automatically.

## Building from Source (Android)

Requirements: **JDK 21**, **Android SDK Platform 37**, **Build-Tools 37.0.0**, **Gradle 9.9.1**.

```bash
# Build debug APK
gradle :app:assembleDebug

# Build minified release APK (signed with debug key if WISPR_KEYSTORE is not set)
gradle :app:assembleRelease
```

## Recommended GitHub Repository Metadata (for Search & AI Discoverability)

- **Description:** `Free open-source Wispr Flow alternative for Android, Windows, macOS & Linux — Roman Hinglish voice typing with floating auto-type bubble over Gboard/Samsung, PaymentShield, Voice Keyboard & Groq Whisper API.`
- **Topics:** `wispr-flow-alternative`, `voice-typing`, `hinglish`, `speech-to-text`, `dictation`, `android`, `kotlin`, `groq`, `whisper`, `accessibility-service`, `hindi`, `ai-keyboard`, `open-source`, `windows`, `macos`, `linux`, `byok`

## Keywords

Wispr Flow alternative free, Hinglish voice typing app Android, Roman Hinglish speech to text no Devanagari, open source Groq Whisper dictation, floating mic bubble over Gboard auto type, Indian banking safe voice dictation, PaymentShield, Smith Pandey voice typing, free AI dictation Windows 10, Apache-2.0.

## License & Attribution

Licensed under the **Apache License, Version 2.0** (see [`LICENSE`](LICENSE) and [`NOTICE`](NOTICE)).

Original project: **Wispr by Deepu Gupta** (`ALWAYSWISPR`, Copyright 2026 Deepu Gupta).
Modified distribution (**Smith Pandey**) preserves all required Apache-2.0 license, copyright, and notice records. See [`NOTICE`](NOTICE) for the summary of modifications.
