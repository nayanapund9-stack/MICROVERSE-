# MICROVERSE 0.2 — Final implementation specification

**Product:** MICROVERSE — The Microbial Exploration System  
**Tagline:** Explore. Stimulate. Discover.  
**Brand line:** A universe within the unseen.  
**Android application ID:** com.microverse.app  
**Release target:** 0.2.0

## Frozen design system
- Botanical scientific visual direction; preserve the approved prototype layout and navigation.
- Adaptive light/dark themes, subtle motion, rounded cards, clear scientific typography.
- Deep emerald, botanical green, warm ivory/cream, golden-lime accents.
- Official logo: Option 3, Microbial Planet (microbial planet, orbital ring and botanical leaves).
- No unsolicited redesigns. Only implementation and accessibility corrections.

## Application sections
1. Explorer: six life groups (Bacteria, Archaea, Fungi, Microalgae, Protozoa, Viruses), at least 24 starter organism records, search, individual profiles and source discovery.
2. Compare: choose two or more organisms and compare taxonomy/group, organism type, profile summaries and sourced characteristics. Quantitative comparisons require comparable data.
3. Growth & Viability: a mandatory core workspace with real organism/strain-specific growth-versus-time and viability-versus-time graphs from traceable experimental datasets. Include raw replicate traces, units, assay types, environmental metadata, uncertainty where supported, source DOI/accession and license. OD600 growth curves and CFU/live-cell viability must remain distinct; OD600 alone must never be labelled viability. Provide organism comparison only for compatible strains, assays, units and conditions. No synthetic points may be presented as observations.
4. Simulation: growth scenario workspace with temperature, pH, light and salinity controls, results/visualizations only where a documented model supports them.
4. Space Lab: ISS, Moon and Mars scenarios; microgravity/gravity, radiation-stress setting, temperature, pressure and water controls; space biology, radiation biology, space agriculture and planetary protection mission areas.
5. Research: links to scientific repositories and literature, source tracking, research notes and dataset discovery.

## Scientific integrity
- Clearly label experimental observations, validated model outputs and exploratory scenarios.
- Never present conceptual radiation-stress controls as measured radiation dose.
- Never invent growth, survival, biomass, or mission predictions.
- Every quantitative model must document equations, parameter provenance, applicable organism/strain and validation data.
- Starter catalogue entries are educational records, not a claim that a complete reference dataset is attached.

## Android delivery
- Native Android application, not a website wrapper.
- Launcher icon, branded launch/splash treatment, responsive Compose UI, working navigation, light/dark mode.
- Build and test the APK before calling it final.
