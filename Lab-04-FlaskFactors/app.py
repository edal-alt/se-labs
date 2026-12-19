from flask import Flask, request, jsonify
app = Flask(__name__)

def home():
    return "Hello from Flask!"

@app.route('/', methods=['GET'])
def root():
    print(f"Hello at the root")
    return jsonify({'main endpoint' : 'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
    data = request.json
    name = data.get('name')
    return jsonify({'message': f'Hello {name}'})


def get_factor(n):
    if n < 1:
        raise ValueError("Needs to be a positive int")
    if n == 1:
        return[1]
    
    
    factor = []
    remaindor = n
    dividor = 2 
    while dividor <= remaindor:
        while remaindor % dividor ==0:
            factor.append(dividor)
            remaindor //=dividor
        dividor +=1
    if len(factor) == 1 and factor[0] ==n:
        return factor
    factor.insert(0,1)
    return factor

@app.route('/factor', methods=['GET'])
def factor():
    raw = request.args.get('inINT')
    if raw == None:
        return jsonify({'error': 'missing inINT'}), 400
    try:
        n = int(raw)
    except ValueError:
        return jsonify({'error':  'inINT needs to be an int'}), 400
    if n < 1:
        return jsonify({'error': 'inINT needs to be a positive int'}), 400
    return jsonify({'inINT': n, 'factor': get_factor(n)})

@app.route('/submit', methods=['POST'])
def submit():
    data = request.json
    name = data.get('name')
    address = data.get('address')
    print(f"Entered: Name={name}, Address={address}")
    return jsonify({'message': f'Name: {name} & address: {address}'})

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
