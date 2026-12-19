import pytest
from app import app, subscribers

@pytest.fixture
def client():
    subscribers.clear()
    app.config['TESTING'] = True
    with app.test_client() as c:
        yield c
def test_add_sub(client):
    x = client.post('/add-subscriber', json={'name': 'Grace', 'URI': 'http://grace.example.com'})
    assert x.status_code == 201
    assert subscribers['Grace'] == 'http://grace.example.com'

def test_delete_sub(client):
    client.post('/add-subscriber', json={'name': 'Ada', 'URI': 'http://ada.example.com'})
    x= client.delete('/delete-subscriber', json={'name': 'Ada'})
    assert x.status_code == 200
    assert 'Ada' not in subscribers

def test_list_sub(client):
    client.post('/add-subscriber', json={'name': 'Alan', 'URI': 'http://example.com'})
    x = client.get('/list-subscribers')
    assert x.status_code == 200
    assert x.get_json() == {'Alan': 'http://example.com'}

def test_publish(client):
    client.post('/add-subscriber', json={'name': 'Alan', 'URI': 'http://ada.example.com'})
    x = client.post('/publish', json={'subject-update': 'buy IBM'})
    assert x.status_code == 200
    assert 'Alan' in x.get_json()['notified']
