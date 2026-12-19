# Lab - 05
The lab's goal was to build with a Python Flask. Subscriber (the name + URL) are stored in the server, and it prints out the object to notify the subscribers.

## Downloads
Flask (pip install flask)

# How to run

python app.py

make sure its running on http://127.0.0.1:5000

Open new terminal (test endpoints)

To Add a subscriber:

curl.exe -X POST -H "Content-Type: application/json" -d
"{"name\":"Grace\","URI\":"http://grace.example.com\"}" http://localhost:5000/add-subscriber

To List a subscriber: 

curl.exe http://localhost:5000/list-subscribers


To Delete a Subscribers: 

curl.exe -X DELETE -H "Content-Type: application/json" -d
"{"name":"Grace"}" http://localhost:5000/delete-subscriber

Publish: 

curl.exe -X POST -H "Content-Type: application/json" -d
"{"subject-update":"buy IBM"}" http://localhost:5000/update-and-notify