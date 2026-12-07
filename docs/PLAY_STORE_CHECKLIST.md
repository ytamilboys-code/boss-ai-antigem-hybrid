# Google Play release checklist

## Target API migration

The current build sets `targetSdk = 28`. Plan for the 35+ requirements when migrating the terminal and permission flows. Google Play's requirements effective August 31, 2026 set API 36 as the minimum for ordinary Android phone app submissions and updates, and API 35 as the availability threshold for existing phone apps. Confirm the current requirement in Play Console before submission. [Google Play target API requirements](https://support.google.com/googleplay/android-developer/answer/11926878)

- [ ] Migrate and test the Play build against the required target API. Cover Termux bootstrap and process execution, scoped storage and file pickers, package visibility, foreground service types and microphone start restrictions, overlays, notifications, edge-to-edge, and 16 KB page-size support for the shipped native libraries.
- [ ] Validate the Play-delivered split APKs on representative ARM64 devices, including new installs and upgrades. Exercise voice, storage, widgets, shortcuts, and terminal startup. Test keyboard and system UI behavior at the raised target.
- [ ] Review Play distribution rules for the in-app updater, executable downloads and user-installed packages. Audit bundled and downloaded components separately and document the behavior of the Play build.

## Signing and Play Console

- [ ] Register `ai.bossai1`, configure Play App Signing with a stable upload key, and verify the signed release AAB and increasing `versionCode`. Securely back up the keys and check upgrade compatibility with any existing distribution.
- [ ] Upload to an internal test track, verify installation and the pre-launch report, then complete any required testing gates and content rating.
- [ ] Publish the exact release's source and notices with the distribution. [GPL compliance and notices](GPL_COMPLIANCE_AND_NOTICES.md)

## Permissions and privacy

- [ ] Compare the merged release manifest with Play's current declarations. Review Accessibility API, all-files access, broad package visibility, overlays, package installs, foreground services, microphone, camera, notifications and exact alarms. Narrow each declaration to the feature and policy justification and remove ineligible permissions from the Play build. Provide any required demonstration videos.
- [ ] Explain optional accessibility automation, screen capture, background listening and file access in context. Show prominent disclosure and obtain consent where Play requires it before enabling access. Check that denial and revocation leave the unaffected features usable.
- [ ] Publish a public privacy policy linked from the app and store listing. Describe captured data and its uses, when audio, prompts, files, screen contents or diagnostics go to selected AI or speech providers, how data is retained and deleted, and whom users can contact. Disclose optional telemetry according to the actual release configuration.
- [ ] Complete Data safety and any account deletion requirements using the shipped behavior of the app and its integrations. Check the disclosures on a fresh install and with optional features enabled. [Google Play Developer Program Policies](https://play.google.com/about/developer-content-policy/)
