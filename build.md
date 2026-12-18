LINE-Andrew: 26.20.0  
Photos-Loki: 8.4.0.1038368332  

Install [MicroG-RE](https://github.com/MorpheApp/MicroG-RE/releases) for non-root Google APKs  
Use [zygisk-detach](https://github.com/j-hc/zygisk-detach) to detach patched apps from Play Store  

Repository: [Patched Apps](https://github.com/andrewliang25/patched-apps)  

Every APK/module is published with [GitHub build provenance attestations](https://docs.github.com/actions/security-guides/using-artifact-attestations-to-establish-provenance-for-builds) — verify a downloaded file with the [GitHub CLI](https://cli.github.com):  
```  
gh attestation verify <file> --repo andrewliang25/patched-apps  
```  
Patches: andrewliang25/morphe-patches/patches-5.0.0.mpp  
[Changelog](https://github.com/andrewliang25/morphe-patches/releases/tag/v5.0.0)

Patches: lokesh-sparrow/loki-patches/patches-3.10.1.mpp  
[Changelog](https://github.com/lokesh-sparrow/loki-patches/releases/tag/v3.10.1)

CLI: MorpheApp/morphe-cli/morphe-desktop-2.7.0-all.jar    
