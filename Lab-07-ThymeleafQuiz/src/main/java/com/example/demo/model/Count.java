package com.example.demo.model;

public class Count {

    public int count = 0; // questions
    public int correct = 0; //correct answer
    public int total =0; //answers
    public int getCount() {
        return count;
    }
    public int getCorrect() {
        return correct;
    }
    public int getTotal() {
        return total;
    }
    public void recordAnswer(boolean isCorrect) {
        total++;
        if (isCorrect){
            correct++;
        }
    }
    public double getScorePercent(){
        return total == 0 ? 0.0 : (100.0 * correct / total);
    }
}