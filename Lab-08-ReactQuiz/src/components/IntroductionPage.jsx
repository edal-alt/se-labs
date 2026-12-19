import React from 'react';
import { Link } from 'react-router-dom';

function IntroductionPage() {
  return (
    <div style={{
      padding: '40px 30px',
      maxWidth: '600px',
      margin: '40px auto',
      textAlign: 'center',
      background: '#1e3a8a',
      color: '1e3a8a',
      borderRadius: '12px',
      boxShadow: '0 4px 14px rgba(0, 0, 0, 0.15)'
    }}>
      <h1>Introduction to Quiz</h1>
      <p>
        This quiz is very simple and easy.
        Answer each question to the best of your ability, and then press <strong>Done</strong> to see your score.
      </p>
      <p>
        The scoring logic lives in a separate controller, which is unit-tested
        independently of the UI.
      </p>
      <Link
        to="/quiz"
        style={{
          display: 'inline-block',
          marginTop: '10px',
          padding: '10px 24px',
          background: 'white',
          color: '#1e3a8a',
          textDecoration: 'none',
          fontWeight: '600',
          borderRadius: '8px'
        }}
      >
        Start the Quiz
      </Link>
    </div>
  );
}

export default IntroductionPage;