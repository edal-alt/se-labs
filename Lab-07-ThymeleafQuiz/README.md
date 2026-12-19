# Lab 7 

# What I added

## Unit tests for the models (25 tests)

JUnit 5 tests under `src/test/java/com/example/demo/model/`:

- QuestionTrueFalseTest — constructor, getters, setters, null answer
- CountTest — initial state, incrementing, negative values, answer recording,
  score percentage
- GetQuestionTest — nextQuestion() returns a non-null question with text and
  is stable for the same index
- GreetingTest — default id/content values, setter behavior
- MyStringTest — default null, set/overwrite, empty string, null handling

## Useful feature: tracking

Count now has correct and total fields plus:

- `recordAnswer(boolean isCorrect)` — increments totals
- `getScorePercent()` — returns the percentage of correct answers

`HomeController` calls `recordAnswer` on each submission and stores the updated
`Count` in the session via `@SessionAttributes({"count", "myString"})`.

`question.html` shows a live **Score N/M** badge. `result.html` shows the final
score and percentage.

### Functional tests (4 tests)

`HomeControllerTest` uses `@SpringBootTest` + `@AutoConfigureMockMvc` to verify:

- `GET /` → home view
- `GET /get_question` → question view with `count` and `myString`
- `POST /get_question` → question view with updated model (uses `MockHttpSession`)
- `GET /result` → result view with `count`

### UI

Bootstrap 5 (CDN) on `question.html` and `result.html`:
card layout, header badges, styled radio buttons, required answers,
full-width submit button, and a "See my score so far" link.

The unrelated `/greeting` demo endpoints were removed from `HomeController`.

## How to run

```bash
./mvnw spring-boot:run