# Quiz Question Lab

## Requirements
- npm
- node.js

## Background information

The lab is a version of the quiz application. All I did was make soem adjustments and some corrections to the React component and into a 'controller' folder, so the business logic can be tested. 

Changes that were made: 

-Refactored scoring into controller
- Add unit tests for the controller 
- Add functional test for the Quiz
- Add secondf Indtroduction page 
- Style the app w 'App.css'

## How to run

npm install
npm start
open 'http://localhost:3000' on browser

## How to run the tests

Unit tests:

    CI=true npm test -- --testPathPattern=scoreController

Functional tests:

    CI=true npm test -- --testPathPattern=Quiz.test

All tests once:

    CI=true npm test -- --watchAll=false

## Project structure

    src/
      controllers/
        scoreController.js
        scoreController.test.js
      components/
        Quiz.js
        Quiz.test.js
        IntroductionPage.jsx
      model/
        basic_questions.json
      App.js
      App.css

## Expected outcome
Unit tests:           10 passed
Functional tests:     2 passed