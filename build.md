Facebook-Hush: 589.0.0.103.55  
LINE-Andrew: 26.19.2  
Telegram-Hush: 13.4.6  
Threads-Hush: 458.0.0.54.164  

Install [MicroG-RE](https://github.com/MorpheApp/MicroG-RE/releases) for non-root Google APKs  
Use [zygisk-detach](https://github.com/j-hc/zygisk-detach) to detach patched apps from Play Store  

Repository: [Patched Apps](https://github.com/andrewliang25/patched-apps)  

Every APK/module is published with [GitHub build provenance attestations](https://docs.github.com/actions/security-guides/using-artifact-attestations-to-establish-provenance-for-builds) — verify a downloaded file with the [GitHub CLI](https://cli.github.com):  
```  
gh attestation verify <file> --repo andrewliang25/patched-apps  
```  
Patches: SysAdminDoc/HushFacebook/patches-0.28.0.mpp  
[Changelog](https://github.com/SysAdminDoc/HushFacebook/releases/tag/v0.28.0)

Patches: andrewliang25/morphe-patches/patches-4.5.0.mpp  
[Changelog](https://github.com/andrewliang25/morphe-patches/releases/tag/v4.5.0)

Patches: SysAdminDoc/HushTelegram/patches-0.0.29.mpp  
[Changelog](https://github.com/SysAdminDoc/HushTelegram/releases/tag/v0.0.29)

Patches: SysAdminDoc/HushThreads/patches-0.0.20.mpp  
[Changelog](https://github.com/SysAdminDoc/HushThreads/releases/tag/v0.0.20)

CLI: MorpheApp/morphe-cli/morphe-desktop-2.7.0-all.jar    
