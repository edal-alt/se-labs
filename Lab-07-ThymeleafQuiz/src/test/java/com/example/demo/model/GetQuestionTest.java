package com.example.demo.model;
import org.junit.jupiter.api.Test;
import com.example.demo.model.questions.QuestionTrueFalse;

import static org.junit.jupiter.api.Assertions.*;


public class GetQuestionTest {
    @Test
    void nextQuestionNull(){
        GetQuestion gq = new GetQuestion();
        QuestionTrueFalse q = gq.nextQuestion(0);
        assertNotNull(q);
    } 

    @Test
    void nextQuestionReturnText(){
        GetQuestion gq = new GetQuestion();
        QuestionTrueFalse q = gq.nextQuestion(0);
        assertNotNull(q.getQuestion());
    }
    @Test
    void nextQuestionReturnSame(){
        GetQuestion gq = new GetQuestion();
        QuestionTrueFalse a = gq.nextQuestion(0);
        QuestionTrueFalse b = gq.nextQuestion(0);
        assertEquals(a.getQuestion(), b.getQuestion());
        assertEquals(a.getAnswer(), b.getAnswer());
    } 
}
