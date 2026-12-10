"""Exploratory demonstration calculation. Not a validated biological model."""
from dataclasses import dataclass

@dataclass
class Scenario:
    temperature: float
    ph: float
    light: float
    salinity: float

def exploratory_index(s: Scenario) -> int:
    """Return a bounded interface index for testing the workflow only."""
    temp_fit = max(0.0, 1.0 - abs(s.temperature - 25.0) / 50.0)
    ph_fit = max(0.0, 1.0 - abs(s.ph - 7.0) / 6.0)
    light_fit = max(0.0, min(1.0, s.light / 100.0))
    salt_fit = max(0.0, 1.0 - max(0.0, s.salinity) / 15.0)
    return round(100 * (temp_fit + ph_fit + light_fit + salt_fit) / 4)

def run_scenario(s: Scenario) -> dict:
    return {
        "organism": "Cyanobacteria",
        "exploratory_index": exploratory_index(s),
        "units": {"temperature": "°C", "ph": "pH", "light": "%", "salinity": "PSU"},
        "scientific_status": "illustrative_not_validated",
        "disclaimer": "Not a prediction of growth, biomass, survival, or mission performance."
    }