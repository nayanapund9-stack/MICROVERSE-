# MICROVERSE scientific engine status

## Evidence-gated behaviour

The API records a user's scenario and returns relevant evidence metadata. It does **not** calculate growth, biomass, viability, survival probability or mission suitability. Those outputs remain unavailable until a traceable organism/strain-matched dataset has been imported, its units and experimental conditions checked, a model calibrated, uncertainty quantified and independent validation completed.

## Evidence catalogue

- Zenodo DOI 10.5281/zenodo.14285702: growth-rate observations for 12 bacterial taxa across temperature, pH and salinity gradients. MICROVERSE has not yet completed taxon/strain mapping to its 25-entry catalogue. It is therefore a research lead, not a species-specific result in the app.
- NASA OSD-728: *E. coli* REL606 simulated-microgravity transcriptomic and genome evidence. This is not a growth curve or viability dataset.
- NASA OSD-734: ISS microbial and chemical environment survey. This is environmental microbiome evidence, not a species growth dataset.
- NASA OS-526: spaceflight microbial gene-expression study involving *Salmonella typhimurium*, *Pseudomonas aeruginosa* and *Candida albicans*. Do not treat gene-expression outcomes as growth-rate measurements.

## API contract

- `GET /organisms`: 25 catalogue entries.
- `GET /datasets`: source-attributed evidence records with evidence type and integration status.
- `GET /models`: current validated-model availability.
- `POST /simulations/run`: captures an Earth or space scenario and returns matched evidence. Prediction fields remain null when no validated model exists.

## Required before scientific forecasts

1. Download and preserve source files and their licences.
2. Parse original metadata, taxon, strain, replicate, units and experimental conditions.
3. Verify strain-to-catalogue identity before exposing quantitative values.
4. Separate measured observations from fitted curves and model predictions.
5. Validate against independent experiments and report uncertainty.
6. Add viability data only where the source actually reports viability or survival endpoints.

Scenario presets for the ISS, Moon, Mars and Earth extreme environments are illustrative conditions, not measurements of a specific site. They must not be interpreted as proof that an organism can survive there.
