# MICROVERSE 0.2

**The Microbial Exploration System**  
**Explore. Stimulate. Discover.**  
*A universe within the unseen.*

MICROVERSE is a native Android scientific exploration application with a botanical, adaptive visual system. Build 0.2 expands the organism catalogue and adds a comparison workspace while the research and simulation modules continue through staged implementation.

## Android application
- Android project: `android-app/`
- Application ID: `com.microverse.app`
- Version: `0.2.0`
- Build: Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Compose Material 3, Java 17.
- CI: GitHub Actions builds a debug APK and uploads it as the `MICROVERSE-debug-APK` artifact.

## Build locally
Install Android SDK platform 35 and Gradle 8.9, then run:
```bash
cd android-app
gradle --no-daemon assembleDebug
```
APK output: `android-app/app/build/outputs/apk/debug/app-debug.apk`.

## Build 0.2 scope
- Six catalogue groups: Bacteria, Archaea, Fungi, Microalgae, Protozoa and Viruses.
- 24 starter organism records and individual catalogue profiles.
- Organism comparison workspace.
- Growth & Viability data workspace with curated public experimental sources; native in-app dataset parsing/caching and measured chart rendering remain a required release milestone.
- Growth and Space Lab scenario controls.
- Space research mission areas: microgravity biology, radiation biology, space agriculture and planetary protection.
- Research repository links, organism-specific PubMed and NCBI taxonomy searches, and a locally saved research notebook.
- Microbial Planet brand mark, branded launch treatment and adaptive botanical theme.

## Scientific integrity
Catalogue summaries are educational starting points, not substitutes for curated strain-level datasets. The current scenario controls are exploratory configuration tools, not validated biological forecasts. Do not interpret their settings as measured growth, biomass, survival, radiation dose or mission-performance data. Quantitative model outputs require documented equations, parameter provenance, organism/strain applicability and validation against experimental datasets.

See `docs/MICROVERSE_0.2_FINAL_SPEC.md` for the frozen design and release requirements, `docs/SCIENTIFIC_INTEGRITY.md` for scientific limitations, and `docs/BUILD_LOG.md` for implementation progress.
