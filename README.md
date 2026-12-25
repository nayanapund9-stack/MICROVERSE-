# MICROVERSE

**Explore. Stimulate. Discover.**

MICROVERSE is an Android-first educational research workspace for exploring microorganisms, environmental extremes, space-biology scenarios and scientific literature.

## Android prototype 0.7.0

The current Android build includes:
- Six organism groups and a selectable 25-entry starter catalogue.
- Growth-condition controls for temperature, pH, light and salinity.
- Space Lab scenarios for the ISS, Moon and Mars, with environment-specific scene treatments.
- Earth Extremes collection with 12 selectable field-site profiles.
- Comparative Study workspace for selecting two microorganisms and viewing their catalogue profiles side by side.
- On-device persistence for the selected organism, dark-mode preference and research notes.
- Research links to PubMed, Europe PMC, NCBI Datasets, NCBI GEO, NASA OSDR, NASA Technical Reports, MGnify and the Protein Data Bank.
- A research-data card that identifies a published Zenodo dataset and clearly marks its integration status instead of plotting unverified hardcoded values.

## Scientific integrity and current limitations

The app is an educational research prototype, not a validated growth or survival predictor.

The Zenodo record [10.5281/zenodo.14285702](https://zenodo.org/records/14285702) reports measured growth-rate observations for 12 bacterial taxa across temperature, pH and salinity gradients. The original data files and taxon/strain metadata still need to be imported, checked and mapped to the app catalogue. Until that work is complete, MICROVERSE does not display numerical results from this source as organism-specific measurements.

NASA OSD-728 contains *E. coli* REL606 simulated-microgravity transcriptomic and genome evidence, not a growth curve or viability percentage. NASA OSD-734 describes the ISS microbial and chemical environment; it is not a species growth dataset. NASA OS-526 reports spaceflight microbial gene-expression work. These evidence types must not be relabelled as growth or survival measurements.

The API now exposes the 25-organism catalogue, source-attributed evidence records, model availability and an evidence-gated scenario endpoint. It returns no numeric forecast when a validated organism/strain-matched model is unavailable. No validated AI predictive model is included.

The environment presets are illustrative starting scenarios, not verified live measurements for a particular sampling point. Conditions at real locations vary by depth, season, microhabitat and sampling site. Chornobyl radiation exposure is spatially heterogeneous; a location label is not a radiation measurement. Never interpret a scenario slider, decorative scene or illustrative value as measured biological data.

Research-grade predictions still require original data import, verified strain mapping, documented units and conditions, calibration, uncertainty analysis and independent validation. Viability output requires actual viability or survival endpoints.

## Build the Android app

The GitHub Actions workflow builds a debug APK when Android source changes are pushed to `main` and validates pull requests targeting `main`.

Workflow: [Build MICROVERSE Android APK](https://github.com/nayanapund9-stack/MICROVERSE-/actions/workflows/android-apk.yml)

Backend tests run separately: [Backend scientific API tests](https://github.com/nayanapund9-stack/MICROVERSE-/actions/workflows/backend-tests.yml)

To build locally:

```bash
cd android-app
gradle --no-daemon assembleDebug
```

To run backend tests locally:

```bash
cd backend
python -m pip install -r requirements.txt
PYTHONPATH=. pytest -q
```
