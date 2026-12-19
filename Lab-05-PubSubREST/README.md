# Lab - 05
The lab's goal was to build with a Python Flask. Subscriber (the name + URL) are stored in the server, and it prints out the object to notify the subscribers.

## Downloads
Flask (pip install flask)

# How to run

#1 python app.py

#2 make sure its running on http://127.0.0.1:5000

#3 Open new terminal (test endpoints)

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

```

## Architecture Diagram

```
+--------------------+   POST /add-subscriber     +--------------------------+
|  Publisher (curl)  | -------------------------> |                          |
+--------------------+                            |     Flask app.py         |
                                                  |                          |
+--------------------+   POST /update-and-notify |  Subscriber store        |
|  Publisher (curl)  | -------------------------> |  name -> URI             |
+--------------------+                            |                          |
                                                  |  for each subscriber:    |
+--------------------+   GET /list-subscribers   |    print notification    |
|  Publisher (curl)  | <-----------------------> |                          |
+--------------------+                            |                          |
                                                  +--------------------------+
```

## Pattern Discussion 
- Publish-Subsribe (Observer): server is the publisher that keeps a list of subscribers (name + URI).
POST update and notify goes through the list and notifies everyone (prints on the backend). Adding
or removing subscribers changes the list but not the publish code (publisher doesn't need to know who
to listen to).
- REST reaource style: each action has its own endpoint (add-subscriber, delete-subscriber, list-subscribers,
update-and-notify) and uses JSON for the request body.
- Controller (MVC): Flask route functions are the controller, the subscriber list is the model and JSON response is the view.
