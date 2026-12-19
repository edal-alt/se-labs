import pytest
from app import app, get_factor

@pytest.mark.parametrize("n,expected", [
    (1,[1]),
    (2,[2]),
    (3,[3]),
    (4,[1, 2, 2]),
    (12,[1, 2, 2, 3]),
    (13,[13]),
    (360,[1, 2, 2, 2, 3, 3, 5]),
])
def test_get_factor(n, expected):
    assert get_factor(n) == expected

@pytest.fixture
def client():
    app.config["TEST"] = True
    with app.test_client() as c:
        yield c
def test_prime(client):
    r = client.get("/factor?inINT=13")
    assert r.status_code == 200
    assert r.get_json()["factor"] == [13]

def test_composite(client):
    r = client.get("/factor?inINT=12")
    assert r.status_code == 200
    assert r.get_json()["factor"] == [1, 2, 2, 3]

def test_missing(client):
    r = client.get("/factor")
    assert r.status_code == 400

def test_bad(client):
    r = client.get("/factor?inINT=abc")
    assert r.status_code == 400
