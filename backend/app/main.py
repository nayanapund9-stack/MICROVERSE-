from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from .simulation import Scenario, run_scenario

app = FastAPI(title="MICROVERSE API", version="0.1.1")
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Restrict to the deployed frontend origin before production.
    allow_credentials=False,
    allow_methods=["GET", "POST"],
    allow_headers=["Content-Type"],
)

class ScenarioInput(BaseModel):
    temperature: float = Field(ge=0, le=50)
    ph: float = Field(ge=4, le=10)
    light: float = Field(ge=0, le=100)
    salinity: float = Field(ge=0, le=10)

@app.get("/")
def root():
    return {"name": "MICROVERSE", "version": "0.1.1", "status": "prototype"}

@app.get("/health")
def health():
    return {"status": "healthy"}

@app.get("/organisms")
def organisms():
    return [{"name": "Cyanobacteria", "status": "starter_profile"}]

@app.get("/models")
def models():
    return [{"id": "exploratory-index-v1", "validated": False, "purpose": "UI workflow demonstration"}]

@app.post("/simulations/run")
def simulations_run(data: ScenarioInput):
    return run_scenario(Scenario(data.temperature, data.ph, data.light, data.salinity))