from app.simulation import Scenario, exploratory_index, run_scenario

def test_index_is_bounded():
    value = exploratory_index(Scenario(25, 7, 50, 1))
    assert 0 <= value <= 100

def test_result_marks_model_unvalidated():
    result = run_scenario(Scenario(25, 7, 50, 1))
    assert result["scientific_status"] == "illustrative_not_validated"

def test_result_has_units():
    result = run_scenario(Scenario(25, 7, 50, 1))
    assert result["units"]["temperature"] == "°C"