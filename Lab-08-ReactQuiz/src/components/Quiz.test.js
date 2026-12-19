import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import Quiz from './Quiz';

test('renders the quiz questions and Done button', function () {
  render(
    <MemoryRouter>
      <Quiz />
    </MemoryRouter>
  );

  expect(screen.getByText(/Question Quiz/i)).toBeInTheDocument();
  expect(screen.getByText(/What is the capital of Connecticut/i)).toBeInTheDocument();
  expect(screen.getByText(/Done/i)).toBeInTheDocument();
});

test('selecting answers and clicking Done shows a score', function () {
  const alertMock = jest.spyOn(window, 'alert').mockImplementation(function () {});

  render(
    <MemoryRouter>
      <Quiz />
    </MemoryRouter>
  );

  fireEvent.click(screen.getByLabelText('Hartford'));
  fireEvent.click(screen.getByLabelText('4'));
  fireEvent.click(screen.getByLabelText('prime'));
  fireEvent.click(screen.getByText('Done'));

  expect(alertMock).toHaveBeenCalled();
  expect(screen.getByText(/Total score: 3\/3/i)).toBeInTheDocument();

  alertMock.mockRestore();
});
