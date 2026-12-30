Facebook-Hush: 591.1.0.61.56  
Photos-Loki: 8.4.0.1038368332  

Install [MicroG-RE](https://github.com/MorpheApp/MicroG-RE/releases) for non-root Google APKs  
Use [zygisk-detach](https://github.com/j-hc/zygisk-detach) to detach patched apps from Play Store  

Repository: [Patched Apps](https://github.com/andrewliang25/patched-apps)  

Every APK/module is published with [GitHub build provenance attestations](https://docs.github.com/actions/security-guides/using-artifact-attestations-to-establish-provenance-for-builds) — verify a downloaded file with the [GitHub CLI](https://cli.github.com):  
```  
gh attestation verify <file> --repo andrewliang25/patched-apps  
```  
Patches: SysAdminDoc/HushFacebook/patches-0.30.0.mpp  
[Changelog](https://github.com/SysAdminDoc/HushFacebook/releases/tag/v0.30.0)

Patches: lokesh-sparrow/loki-patches/patches-3.13.0.mpp  
[Changelog](https://github.com/lokesh-sparrow/loki-patches/releases/tag/v3.13.0)

CLI: MorpheApp/morphe-cli/morphe-desktop-2.9.0-all.jar    
