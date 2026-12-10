# MICROVERSE

A botanical, adaptive web platform for exploring microbial systems through transparent, educational simulations.

## Prototype 0.1.1

The first prototype introduces Cyanobacteria as the starter organism and provides:
- An interactive environmental scenario panel (temperature, pH, light, and salinity).
- A FastAPI backend with organism, model, health, and simulation endpoints.
- A responsive botanical interface with light/dark theme support.
- A clearly labelled exploratory index for interface testing.

## Scientific integrity

The current simulation output is illustrative and is not a validated biological prediction. It must not be interpreted as measured growth, biomass, survival, or mission-performance data. Research-grade models will require documented equations, peer-reviewed parameter sources, and validation against experimental datasets.

## Run locally

Backend:
```bash
cd backend
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```

Open `frontend/index.html` in a browser for the frontend preview. The frontend can use the local API when the backend is running.

See `docs/SCIENTIFIC_INTEGRITY.md` and `docs/BUILD_LOG.md` for scope and limitations.
