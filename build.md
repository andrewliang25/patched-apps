LINE-Andrew: 26.20.0  
ProCCD-Andrew: 5.5.0  
Twitter/X-Piko: 12.19.1-release.0  

Install [MicroG-RE](https://github.com/MorpheApp/MicroG-RE/releases) for non-root Google APKs  
Use [zygisk-detach](https://github.com/j-hc/zygisk-detach) to detach patched apps from Play Store  

Repository: [Patched Apps](https://github.com/andrewliang25/patched-apps)  

Every APK/module is published with [GitHub build provenance attestations](https://docs.github.com/actions/security-guides/using-artifact-attestations-to-establish-provenance-for-builds) — verify a downloaded file with the [GitHub CLI](https://cli.github.com):  
```  
gh attestation verify <file> --repo andrewliang25/patched-apps  
```  
Patches: andrewliang25/morphe-patches/patches-5.1.0.mpp  
[Changelog](https://github.com/andrewliang25/morphe-patches/releases/tag/v5.1.0)

Patches: crimera/piko/patches-3.13.0.mpp  
[Changelog](https://github.com/crimera/piko/releases/tag/v3.13.0)

CLI: MorpheApp/morphe-cli/morphe-desktop-2.8.0-all.jar    
