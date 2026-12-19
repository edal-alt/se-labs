import {
  calculateScore,
  countAnswered,
  reset,
  buildScore,
} from './scoreController';

const testData = [
  {
    id: 1,
    question: 'Q1',
    answers: [
      { answer: 'A', isCorrect: true },
      { answer: 'B', isCorrect: false },
    ],
  },
  {
    id: 2,
    question: 'Q2',
    answers: [
      { answer: 'C', isCorrect: false },
      { answer: 'D', isCorrect: true },
    ],
  },
];

describe('scoreController', function () {
  describe('calculateScore', function () {
    test('all correct returns full score', function () {
      expect(calculateScore(testData, { 1: 'A', 2: 'D' })).toBe(2);
    });

    test('one correct one wrong returns partial score', function () {
      expect(calculateScore(testData, { 1: 'A', 2: 'C' })).toBe(1);
    });

    test('all wrong returns zero', function () {
      expect(calculateScore(testData, { 1: 'B', 2: 'C' })).toBe(0);
    });

    test('unanswered questions do not count', function () {
      expect(calculateScore(testData,{})).toBe(0);
    });

    test('empty questions returns zero', function () {
      expect(calculateScore([], { 1: 'A' })).toBe(0);
    });

    test('null inputs return null', function () {
      expect(calculateScore(null, null)).toBe(0);
    });
  });

  describe('countAnswered', function () {
    test('counts answered questions', function () {
      expect(countAnswered({ 1: 'A', 2: null, 3: 'B' })).toBe(2);
    });

    test('empty object returns null', function () {
      expect(countAnswered({})).toBe(0);
    });
  });

  describe('reset', function () {
    test('returns zero', function () {
      expect(reset()).toBe(0);
    });
  });

  describe('buildScore', function () {
    test('formats score string', function () {
      expect(buildScore(3, 5)).toBe('Total score: 3/5');
    });
  });
});
