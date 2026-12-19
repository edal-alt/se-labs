package com.example.demo.model;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


public class CountTest {
   @Test
   void CountToZero() {
    Count c = new Count();
    assertEquals(0, c.count);
    assertEquals(0, c.getCount());
   } 
   @Test
   void countFieldandGetter() {
    Count c = new Count();
    c.count = 5;
    assertEquals(5, c.getCount());
   } 

   @Test
   void IncrementingCount() {
    Count c = new Count();
   c.count = c.count +1;
   c.count = c.count +1;
   assertEquals(2, c.getCount());
   }
   @Test
   void AcceptNegVal() {
    Count c = new Count();
    c.count = -3;
    assertEquals(-3, c.getCount());
   }
   @Test
   void recordAnswerCorrect() {
    Count c = new Count();
    c.recordAnswer(true);
    c.recordAnswer(false);
    c.recordAnswer(true);
    assertEquals(2, c.getCorrect());
    assertEquals(3, c.getTotal());
   }
  @Test
   void scoreCorrect() {
      Count c = new Count();
      c.recordAnswer(true);
      c.recordAnswer(true);
      c.recordAnswer(false);
      c.recordAnswer(false);
      assertEquals(50.0, c.getScorePercent(), 0.001);
   }
   @Test
   void HighScore() {
      Count c = new Count();
      c.recordAnswer(true);
      c.recordAnswer(true);
      c.recordAnswer(true);
      assertEquals(100.0, c.getScorePercent(), 0.001);
   }
@Test
   void ScoreisZero() {
      Count c = new Count();      
      assertEquals(0.0, c.getScorePercent(), 0.001);
   }





}
