# MICROVERSE — Growth and Viability Dataset Registry

This registry records real public sources for the Growth & Viability workspace. It is a source catalogue, not a claim that every file has already been mirrored into the APK. The Android Labs screen links users to the source study pages and their published visualizations.

## Core source: mGrowthDB
- Home: https://mgrowthdb.gbiomed.kuleuven.be/
- Study search: https://mgrowthdb.gbiomed.kuleuven.be/search/
- Public database documentation describes growth trace visualization, comparison and download. Measurement types include optical density, CFU, flow cytometry, 16S sequencing and qPCR.
- Dataset counts are dynamic; do not hard-code them as permanent totals.

## Curated study entries

### SMGDB00000021 — E. coli BW25113 growth curves
- Study: https://mgrowthdb.gbiomed.kuleuven.be/study/SMGDB00000021/
- Visualization: https://mgrowthdb.gbiomed.kuleuven.be/study/SMGDB00000021/visualize/
- Publication: https://doi.org/10.7554/eLife.76846
- Organism/strain: Escherichia coli BW25113.
- Measurement: OD600 growth curves in chemically defined media.
- Use: growth-curve visualization and comparison across medium perturbations.
- Important: OD600 is an optical-density/turbidity measure, not a direct viability count.

### SMGDB00000031 — growth, pH and plate-count measurements
- Study search entry: https://mgrowthdb.gbiomed.kuleuven.be/search/
- Search study identifier: SMGDB00000031.
- Publication: https://doi.org/10.1038/s41467-023-38913-8
- Organisms/strains include Escherichia coli NCM3722 and Pseudomonas putida A.3.12, among other strains.
- Measurement types: OD600, pH, plate counts (CFU/mL) and metabolites.
- Reported study data: 64 biological replicates across 43 experiments.
- Use: growth and viable plate-count comparison where the exact strain and experimental condition match.
- Important: CFU/mL is a viable culturable count under the assay conditions; do not treat it as interchangeable with OD600.

### Six-species growth dataset (Scientific Data, 2026)
- Publication: https://www.nature.com/articles/s41597-026-07990-x
- Data repository: Figshare, linked by the publication.
- Scope: 11,686 growth curves across six bacterial species and hundreds of defined media; includes E. coli and Lactiplantibacillus plantarum.
- Use: cross-medium growth comparison for matching organisms/strains and media.
- Important: verify the strain identity and data-file metadata before comparing against another study.

### E. coli single-gene knockout growth dataset (Scientific Data, 2026)
- Publication: https://www.nature.com/articles/s41597-026-07075-9
- DOI data deposit: https://doi.org/10.6084/m9.figshare.28342043
- Scope: 23,454 OD600 time-series trajectories from 3,909 E. coli knockout strains in LB and M63, biological triplicates.
- Use: genotype/media-dependent growth analysis.
- Important: OD600-derived growth is not equivalent to cell viability; strain genotype and morphology can affect optical density interpretation.

## Space microbiology source entries
- NASA OSDR portal: https://osdr.nasa.gov/bio/repo/search
- NASA OSDR visualization portal: https://visualization.osdr.nasa.gov/
- OSD-628: Penicillium rubens biofilm formation, growth and gene expression under different materials and environmental conditions in microgravity.
- OSD-728: simulated-microgravity stress response in E. coli REL606; omics data, not a direct viable-count time series.
- OSD-729: biofilm formation in a Burkholderia contaminans isolate under low-nutrient and simulated-microgravity conditions; RNA-seq data.
- Important: distinguish growth/biofilm phenotypes from gene-expression datasets. Do not label transcriptomic data as viability measurements.

## Graph and analysis requirements for native MICROVERSE
1. Import the source data files/API results into a normalized local dataset model.
2. Keep raw observations, processed observations and model fits as separate series.
3. Plot growth versus time with the source measurement and units (e.g. OD600, cell count, CFU/mL).
4. Plot viability versus time only for direct viability assays (e.g. CFU/mL, validated live/dead assay or flow-cytometric viability) and preserve assay details.
5. Show strain, medium, temperature, pH, gravity/spaceflight condition, time units, replicate count, source DOI/accession and license.
6. Provide replicate traces, mean and uncertainty only when the source provides enough replicates and the aggregation method is documented.
7. Never infer viability from OD600 alone.
8. Never synthesize points and display them as experimental observations.
9. Compare datasets only when organism/strain, assay, units and relevant experimental conditions are compatible; otherwise warn and keep series separate.
10. Any fitted growth model must be visibly labelled as a fit, with model name, parameter estimates and fit diagnostics. It must not be presented as a measured trace.

## Implementation status
- Android Labs currently includes curated dataset source cards and links to public visualizations/search pages.
- Native in-app parsing, caching and chart rendering of downloaded source files is a separate implementation milestone and is not yet complete.
- No measured graph data is fabricated in the current app.
