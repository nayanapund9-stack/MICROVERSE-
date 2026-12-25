from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from typing import Optional
from .simulation import Scenario, run_scenario, list_datasets, list_models

app = FastAPI(title="MICROVERSE Evidence API", version="0.2.0")
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Restrict to the deployed app origin before production.
    allow_credentials=False,
    allow_methods=["GET", "POST"],
    allow_headers=["Content-Type"],
)

ORGANISMS = [
    {"name": "Anabaena sp.", "group": "Bacteria"},
    {"name": "Escherichia coli", "group": "Bacteria"},
    {"name": "Bacillus subtilis", "group": "Bacteria"},
    {"name": "Deinococcus radiodurans", "group": "Bacteria"},
    {"name": "Pseudomonas putida", "group": "Bacteria"},
    {"name": "Halobacterium salinarum", "group": "Archaea"},
    {"name": "Methanocaldococcus jannaschii", "group": "Archaea"},
    {"name": "Saccharomyces cerevisiae", "group": "Fungi"},
    {"name": "Aspergillus niger", "group": "Fungi"},
    {"name": "Chlorella vulgaris", "group": "Microalgae"},
    {"name": "Dunaliella salina", "group": "Microalgae"},
    {"name": "Paramecium caudatum", "group": "Protozoa"},
    {"name": "Amoeba proteus", "group": "Protozoa"},
    {"name": "Bacteriophage T4", "group": "Viruses"},
    {"name": "Influenza A virus", "group": "Viruses"},
    {"name": "Lactiplantibacillus plantarum", "group": "Bacteria"},
    {"name": "Streptococcus thermophilus", "group": "Bacteria"},
    {"name": "Pseudomonas aeruginosa", "group": "Bacteria"},
    {"name": "Rhodococcus erythropolis", "group": "Bacteria"},
    {"name": "Thermus aquaticus", "group": "Bacteria"},
    {"name": "Sulfolobus acidocaldarius", "group": "Archaea"},
    {"name": "Nostoc sp.", "group": "Bacteria"},
    {"name": "Synechococcus elongatus", "group": "Bacteria"},
    {"name": "Euglena gracilis", "group": "Protozoa"},
    {"name": "Tetrahymena thermophila", "group": "Protozoa"},
]

class ScenarioInput(BaseModel):
    organism: str = Field(min_length=1, max_length=120)
    environment: str = Field(default="Earth laboratory", max_length=120)
    temperature_c: float = Field(ge=-200, le=150)
    ph: Optional[float] = Field(default=None, ge=0, le=14)
    light_percent: Optional[float] = Field(default=None, ge=0, le=100)
    salinity_psu: Optional[float] = Field(default=None, ge=0, le=400)
    radiation_mgy: Optional[float] = Field(default=None, ge=0)
    gravity_g: Optional[float] = Field(default=None, ge=0, le=10)
    pressure_kpa: Optional[float] = Field(default=None, ge=0, le=2000)
    water_percent: Optional[float] = Field(default=None, ge=0, le=100)

@app.get("/")
def root():
    return {"name": "MICROVERSE", "version": "0.2.0", "status": "evidence_catalogue_prototype"}

@app.get("/health")
def health():
    return {"status": "healthy"}

@app.get("/organisms")
def organisms():
    return ORGANISMS

@app.get("/datasets")
def datasets():
    return list_datasets()

@app.get("/models")
def models():
    return list_models()

@app.post("/simulations/run")
def simulations_run(data: ScenarioInput):
    scenario = Scenario(**data.model_dump())
    return run_scenario(scenario)
