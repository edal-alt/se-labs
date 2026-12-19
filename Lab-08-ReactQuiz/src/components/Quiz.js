import React from 'react';
import quizPageStyle from '../QuizPageStyle';
import my_questions from '../model/basic_questions.json';
import {
  calculateScore,
  countAnswered,
  buildScore,
} from '../controllers/scoreController';

class Quiz extends React.Component {
  state = {
    answers: {},
    result: null,
  };

  handleAnswer = (questionId, answerText) => {
    this.setState(function (prev) {
      const next = Object.assign({}, prev.answers);
      next[questionId] = answerText;
      return { answers: next };
    });
  };

  handleSubmit = () => {
    const score = calculateScore(my_questions, this.state.answers);
    const total = countAnswered(this.state.answers);
    const message = buildScore(score, total);
    this.setState({ result: message });
    alert(message);
  };

  render() {
    const self = this;
    return (
      <div style={quizPageStyle}>
        <h1>Question Quiz</h1>
        {my_questions.map(function (quest) {
          return (
            <div id="outer-div" key={quest.id}>
              <h2>{quest.question}</h2>
              {quest.answers.map(function (ans) {
                return (
                  <div id="mid-div" key={ans.answer}>
                    <label>
                      <input
                        type="radio"
                        name={quest.id}
                        onChange={function () {
                          self.handleAnswer(quest.id, ans.answer);
                        }}
                      />
                      {ans.answer}
                    </label>
                    <br />
                  </div>
                );
              })}
            </div>
          );
        })}
        <br />
        <button onClick={this.handleSubmit}>Done</button>
        {this.state.result && <p>{this.state.result}</p>}
      </div>
    );
  }
}

export default Quiz;
