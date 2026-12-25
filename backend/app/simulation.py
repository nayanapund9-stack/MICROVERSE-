"""Evidence-gated simulation contracts for MICROVERSE.

No numeric biological forecast is emitted unless a validated, organism/strain-
matched model is registered. Scenario capture is useful; pretending it is a
prediction is not.
"""
from dataclasses import dataclass, asdict
from typing import Optional

@dataclass(frozen=True)
class Scenario:
    organism: str
    environment: str
    temperature_c: float
    ph: Optional[float] = None
    light_percent: Optional[float] = None
    salinity_psu: Optional[float] = None
    radiation_mgy: Optional[float] = None
    gravity_g: Optional[float] = None
    pressure_kpa: Optional[float] = None
    water_percent: Optional[float] = None

# These are evidence records, not model parameters or proof of growth.
DATASETS = [
    {
        "id": "zenodo-14285702",
        "title": "Reconciling variability in multiple stressor effects using environmental performance curves",
        "organisms": [],
        "organism_mapping": "The dataset covers 12 bacterial taxa, but the app has not yet completed a verified taxon/strain mapping for its catalogue.",
        "evidence_type": "measured_growth_rate",
        "conditions": ["temperature", "pH", "salinity"],
        "has_time_series": False,
        "has_viability": False,
        "license": "Check the Zenodo record before reuse",
        "doi": "10.5281/zenodo.14285702",
        "url": "https://zenodo.org/records/14285702",
        "status": "source_identified_mapping_required",
    },
    {
        "id": "nasa-osd-728",
        "title": "Simulated microgravity triggers a membrane adaptation to stress in E. coli REL606",
        "organisms": ["Escherichia coli"],
        "strain": "REL606",
        "evidence_type": "transcriptomics_and_genome",
        "conditions": ["simulated_microgravity", "growth_medium", "time"],
        "has_time_series": False,
        "has_viability": False,
        "doi": "10.26030/xv03-9v04",
        "url": "https://osdr.nasa.gov/bio/repo/data/studies/OSD-728",
        "status": "metadata_catalogued_raw_data_not_integrated",
    },
    {
        "id": "nasa-osd-734",
        "title": "The International Space Station Has a Unique and Extreme Microbial and Chemical Environment Driven by Use Patterns",
        "organisms": ["Microbiota"],
        "evidence_type": "iss_environmental_microbiome",
        "conditions": ["iss_module", "sample_location", "spaceflight"],
        "has_time_series": False,
        "has_viability": False,
        "doi": "10.26030/76mj-db19",
        "url": "https://osdr.nasa.gov/bio/repo/data/studies/OSD-734",
        "status": "metadata_catalogued_not_growth_data",
    },
    {
        "id": "nasa-os-526",
        "title": "Effect of Spaceflight on Microbial Gene Expression and Virulence",
        "organisms": ["Salmonella typhimurium", "Pseudomonas aeruginosa", "Candida albicans"],
        "evidence_type": "spaceflight_gene_expression",
        "conditions": ["spaceflight", "nutritional_status"],
        "has_time_series": False,
        "has_viability": False,
        "url": "https://osdr.nasa.gov/bio/repo/data/experiments/OS-526",
        "status": "metadata_catalogued_not_growth_curve_data",
    },
]

def list_datasets():
    return DATASETS

def list_models():
    return [{
        "id": "validated-growth-models",
        "validated": False,
        "status": "not_available",
        "organism_strain_coverage": [],
        "reason": "No catalogue-linked dataset has completed strain matching, model calibration and independent validation.",
    }]

def run_scenario(s: Scenario) -> dict:
    matching = [
        d for d in DATASETS
        if s.organism in d.get("organisms", [])
    ]
    return {
        "status": "model_unavailable",
        "scenario": asdict(s),
        "prediction": None,
        "prediction_units": None,
        "survival_probability": None,
        "uncertainty": None,
        "matching_evidence": matching,
        "scientific_status": "no_validated_organism_strain_model",
        "message": (
            "Scenario saved for exploration. No growth or survival forecast is "
            "shown because a validated model matched to this organism and strain "
            "is not available. Evidence records are not interchangeable with "
            "growth curves or viability measurements."
        ),
    }
