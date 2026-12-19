package com.example.demo.model;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class GreetingTest {
    @Test
    void defaulysAreZeroAndNull(){
        Greeting g = new Greeting();
        assertEquals(0L, g.getId());
        assertNull(g.getContent());
    }

    @Test
    void IdStoresValue(){
        Greeting g = new Greeting();
        g.setId(42L);
        assertEquals(42L, g.getId());
    }
    @Test
    void ContnetStoreValues(){
        Greeting g = new Greeting();
        g.setContent("hello");
        assertEquals("hello", g.getContent());
    }
    @Test
    void setterRepeat(){
        Greeting g = new Greeting();
        g.setId(1L);
        g.setId(2L);
        g.setContent("a");
        g.setContent("b");
        assertEquals(2L, g.getId());
        assertEquals("b", g.getContent()); 
    }
}
