from app.main import ORGANISMS, ScenarioInput
from app.simulation import Scenario, list_datasets, list_models, run_scenario

def test_catalogue_has_25_organisms():
    assert len(ORGANISMS) == 25
    assert len({item["name"] for item in ORGANISMS}) == 25

def test_dataset_records_have_provenance_and_evidence_type():
    for dataset in list_datasets():
        assert dataset["id"] and dataset["title"] and dataset["url"]
        assert dataset["evidence_type"]
        assert "has_viability" in dataset

def test_models_are_explicitly_unavailable_until_validated():
    model = list_models()[0]
    assert model["validated"] is False
    assert model["status"] == "not_available"

def test_no_fake_growth_or_survival_prediction_is_returned():
    result = run_scenario(Scenario("Escherichia coli", "ISS", 22, gravity_g=0.01))
    assert result["status"] == "model_unavailable"
    assert result["prediction"] is None
    assert result["survival_probability"] is None
    assert result["scientific_status"] == "no_validated_organism_strain_model"

def test_e_coli_evidence_is_strain_specific_and_not_mislabeled_growth():
    result = run_scenario(Scenario("Escherichia coli", "ISS", 22))
    assert any(d["id"] == "nasa-osd-728" for d in result["matching_evidence"])
    record = next(d for d in result["matching_evidence"] if d["id"] == "nasa-osd-728")
    assert record["strain"] == "REL606"
    assert record["evidence_type"] == "transcriptomics_and_genome"

def test_scenario_accepts_space_conditions():
    data = ScenarioInput(organism="Anabaena sp.", environment="Mars",
                         temperature_c=-30, gravity_g=0.38,
                         pressure_kpa=0.6, radiation_mgy=65, water_percent=5)
    assert data.environment == "Mars"
    assert data.temperature_c == -30
