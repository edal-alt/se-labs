# Lab 8 — React Quiz with Scoring (JavaScript)

CSE 2102 Software Engineering — Lab 8

## What it does

A React quiz app where the scoring logic is refactored out of the components
into a controller module (src/controllers/scoreController.js). The quiz shows
questions from src/model/basic_questions.json, records the user's answers, and
displays a score. An Introduction page was added, and the UI was restyled.

## Run

    cd Lab-08-ReactQuiz
    npm install
    npm start

Open http://localhost:3000.

## Test

    npm test -- --watchAll=false

Test files:
- src/controllers/scoreController.test.js (unit tests for the score controller)
- src/components/Quiz.test.js (component / functional tests with React Testing Library)

## Architecture

IntroductionPage.jsx -> Quiz.js -> calls calculateScore in
src/controllers/scoreController.js. Questions come from
src/model/basic_questions.json. Answers are tracked via components/my_state.js
and model/MyState.js. The score display is derived from calculateScore.

### Pattern discussion

- MVC refactor: the scoring logic lives in scoreController.js (controller),
  the question data and MyState live in src/model (model), and the React
  components (Quiz, IntroductionPage) are the view. The quiz component calls
  calculateScore() instead of computing the score inline.
- Pure functions: calculateScore(questions, Answers) and countAnswered(answers)
  are pure — no React dependency — so they are directly unit-testable, which
  is what scoreController.test.js does.
- Functional testing: Quiz.test.js renders the component with React Testing
  Library and checks the user-visible score after answers are supplied.
- Separation of concerns: reset() and buildScore(score, total) keep score
  formatting out of the component; the component just renders the returned
  string.

## Architecture Diagram
```
+------------------+   renders   +---------+   calls   +--------------------+
| IntroductionPage | ----------> | Quiz.js | --------> | scoreController.js |
+------------------+             +---------+           |  calculateScore()  |
                                       |               +--------------------+
                                       | reads
                                       v
                                +----------------------+
                                | basic_questions.json |
                                +----------------------+
```
