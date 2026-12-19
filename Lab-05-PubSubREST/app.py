from flask import Flask, request, jsonify

app = Flask(__name__)

# subscribers: {name: URI}
subscribers = {}

@app.route('/add-subscriber', methods=['POST'])
def add_subscriber():
    data = request.get_json()
    name = data.get('name')
    uri = data.get('URI')
    if not name or not uri:
        return jsonify({'error': 'name and URI required'}), 400
    subscribers[name] = uri
    return jsonify({'status': 'added', 'name': name, 'URI': uri}), 201

@app.route('/delete-subscriber', methods=['DELETE'])
def delete_subscriber():
    data = request.get_json()
    name = data.get('name')
    if name in subscribers:
        del subscribers[name]
        return jsonify({'status': 'deleted', 'name': name}), 200
    return jsonify({'error': f'{name} not found'}), 404

@app.route('/list-subscribers', methods=['GET'])
def list_subscribers():
    return jsonify(subscribers), 200

@app.route('/publish', methods=['POST'])
def publish():
    data = request.get_json()
    subject = data.get('subject-update')
    if not subject:
        return jsonify({'error': 'subject-update required'}), 400
    for name, uri in subscribers.items():
        print(f"Notifying {name} at {uri}: {subject}")
    return jsonify({'status': 'published', 'subject': subject,
                    'notified': list(subscribers.keys())}), 200

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
