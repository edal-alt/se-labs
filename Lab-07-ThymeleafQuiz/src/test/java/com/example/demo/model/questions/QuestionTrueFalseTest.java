package com.example.demo.model.questions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class QuestionTrueFalseTest {
    @Test 
    void constructorSetQuestionAnswer(){
        QuestionTrueFalse q = new QuestionTrueFalse("Grass is Green", true);
        assertEquals("Grass is Green", q.getQuestion());
        assertEquals(Boolean.TRUE, q.getAnswer());
    }

    @Test 
    void setQuestionUpdatesQuestion(){
        QuestionTrueFalse q = new QuestionTrueFalse("old", false);
        q.setQuestion("new question");
        assertEquals("new question", q.getQuestion());
    }

    @Test 
    void setAnswerUpdatesAnswer(){
        QuestionTrueFalse q = new QuestionTrueFalse("q", true);
        q.setAnswer(false);
        assertEquals(Boolean.FALSE, q.getAnswer());
    }

    @Test 
    void answerCanBeNull(){
        QuestionTrueFalse q = new QuestionTrueFalse("q", null);
        assertNull(q.getAnswer());
    }
}
