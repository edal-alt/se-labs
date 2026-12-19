# Lab 7 — Thymeleaf Quiz (Spring Boot)

CSE 2102 Software Engineering — Lab 7

## What it does

A server-rendered true/false quiz using Spring Boot + Thymeleaf. The controller
serves home.html, question.html, and result.html. A Count object (kept in the
session via @SessionAttributes) tracks question number and score; a GetQuestion
model supplies each QuestionTrueFalse. On POST, the submitted answer is compared
against the question's correct answer, the Count is updated, and the next
question is rendered.

## Routes

| Method | Path | Behavior |
|--------|------|----------|
| GET  | / | home page |
| GET  | /get_question | show next question, increment count |
| POST | /get_question | record answer, show next question |
| GET  | /result | show final score |

## Run

    cd Lab-07-ThymeleafQuiz
    .\mvnw.cmd spring-boot:run

Then open http://localhost:8080 in a browser.

## Test

    .\mvnw.cmd test

Tests cover:
- WebsiteApplicationTests (context loads)
- HomeControllerTest (controller HTTP tests)
- CountTest, GetQuestionTest, GreetingTest, MyStringTest (model unit tests)
- QuestionTrueFalseTest (question model)

## Architecture

Model (server: Count, GetQuestion, QuestionTrueFalse, MyString) feeds the
Controller (HomeController with @Controller + @SessionAttributes); the
Controller renders Thymeleaf templates as the View (browser HTML). Score lives
in the Count model and is updated by the controller on each POST.

Flow:
1. Browser GET / -> home.html
2. Browser GET /get_question -> HomeController builds a question from
   GetQuestion + Count, puts them in the session, returns question.html
3. Browser POST /get_question -> controller compares submitted answer with the
   QuestionTrueFalse answer, calls count.recordAnswer, returns question.html
4. Browser GET /result -> result.html with final score

### Pattern discussion

- MVC: Spring's @Controller is the C; the model classes (Count, GetQuestion,
  QuestionTrueFalse, MyString) are the M; the Thymeleaf templates
  (home/question/result/greeting) are the V. The controller returns a template
  name, not HTML — Thymeleaf renders the view server-side.
- Session state: @SessionAttributes({"count", "myString"}) keeps the running
  score and current question in the session across requests, so the quiz is
  stateful without a database.
- Testable model: the model classes have their own JUnit tests (CountTest,
  GetQuestionTest, QuestionTrueFalseTest), so the quiz logic is verified
  independently of the HTTP layer.

## Architecture Diagram
```
+---------------------------+  GET/POST /get_question  +------------------+
| View: Thymeleaf templates | <-----------------------> |  HomeController  |
| (home / question / result)|                           | @Controller      |
+---------------------------+                           | @SessionAttrs    |
                                                        +--------+---------+
                                                                 |
                                            reads / writes       v
                                                        +------------------+
                                                        | Model: Count,    |
                                                        | GetQuestion,     |
                                                        | QuestionTrueFalse|
                                                        | MyString         |
                                                        +------------------+
```
