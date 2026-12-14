# Creativity Institute Android App — Version 2.0

A dark, modern native Android shell for the existing website:
https://srisutharsan-tech.github.io/creativity-institute/

## Included
- Native Android dashboard
- Dark navy / teal visual theme
- Vector app icon
- Website WebView with JavaScript and DOM storage
- Direct Chess Academy shortcut to the existing `S.html` page
- About Jobs shortcut can be added/linked to `a.html` when desired
- Android back navigation

## Important implementation notes
- The seven feature cards are dashboard entry points. Only Chess Academy has a confirmed direct page URL in this project; other cards currently open the homepage rather than guessing hidden page URLs.
- The dashboard does not yet implement user accounts, private messages, public chat, advertising, or payments. Those require backend services, moderation, age-appropriate safety controls, privacy disclosures, and payment integration.
- The app requires internet access because the site is hosted on GitHub Pages.
- This is a development project, not a finished Play Store release.

## Build
1. Upload the contents of this folder to a GitHub repository.
2. Open GitHub Actions and run the `Build Android App` workflow.
3. Download the generated APK artifact for device testing.

For a Play Store release, generate a signed Android App Bundle (AAB), complete policy declarations, provide a privacy policy, and test the app. Check the current Play Console requirements before submission.

## Build locally
Requires JDK 17, Android SDK Platform 36, and Gradle 8.13:
`gradle :app:assembleDebug`
