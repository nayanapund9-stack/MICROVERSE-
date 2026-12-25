# MICROVERSE

**Explore. Stimulate. Discover.**

MICROVERSE is an Android-first educational research workspace for exploring microorganisms, environmental extremes, space-biology scenarios and scientific literature.

## Android prototype 0.6.0

The current Android build includes:
- Six organism groups and a selectable starter catalogue.
- Growth-condition controls for temperature, pH, light and salinity.
- Space Lab scenarios for the ISS, Moon and Mars, with environment-specific animated scene treatments.
- Earth Extremes collection with 12 selectable field-site profiles: McMurdo Dry Valleys, Dallol, Atacama Desert, Yellowstone hot springs, Rio Tinto, Mono Lake, Lake Natron, Mariana Trench, East Pacific Rise hydrothermal vents, Lut Desert, Chornobyl Exclusion Zone and Bonneville Salt Flats.
- Comparative Study workspace for selecting two microorganisms and viewing their catalogue profiles side by side under a shared scenario.
- On-device persistence for the selected organism, dark-mode preference and research notes.
- Research links to PubMed, Europe PMC, NCBI Datasets, NCBI GEO, NASA OSDR, NASA Technical Reports, MGnify and the Protein Data Bank.

## Scientific integrity and limitations

The environment presets are illustrative starting scenarios, not verified live measurements for a particular sampling point. Conditions at real locations vary by depth, season, microhabitat and sampling site. Chornobyl radiation exposure is spatially heterogeneous; a location label is not a radiation measurement. Dallol contains extremely harsh pools and should not be represented as universally habitable.

The comparative workspace compares catalogue-level organism descriptions. The Growth lab now includes a clearly labelled preview of published growth-rate estimates from isolate I9 in the open Zenodo dataset (DOI: 10.5281/zenodo.14285702), showing three reported replicates for control, heat, salinity and combined heat-plus-salinity conditions. The source uses isolate codes that are not mapped to the app's organism catalogue, so this preview must not be presented as a species-specific result. The source does not provide viability percentages or a time-resolved growth curve; those views remain unavailable rather than being filled with invented values. No validated AI predictive model is included. Never interpret a scenario slider, decorative animation or illustrative value as measured biological data.

Future research-grade prediction requires traceable strain identity, experimental data with units and conditions, documented model assumptions, uncertainty estimates and validation against independent observations. Experimental results and model predictions must remain separate and clearly labelled.

## Build the Android app

The GitHub Actions workflow builds a debug APK when Android source changes are pushed to `main` and validates pull requests targeting `main`.

Workflow: [Build MICROVERSE Android APK](https://github.com/nayanapund9-stack/MICROVERSE-/actions/workflows/android-apk.yml)

To build locally:

```bash
cd android-app
gradle --no-daemon assembleDebug
```
