package com.example.demo.model;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyStringTest{

    @Test
    void setMyStringStoresValues(){
        MyString m = new MyString();
        m.setMyString("hello");
        assertEquals("hello", m.getMyString());
    }

    @Test
    void startsAsNull(){
        MyString m = new MyString();
        assertNull(m.getMyString());
    }

    @Test
    void setMyStringAcceptsEmpty(){
        MyString m = new MyString();
        m.setMyString("");
        assertEquals("", m.getMyString());
    }
    @Test
    void setMyStringOverwritesPrev(){
        MyString m = new MyString();
        m.setMyString("first");
        m.setMyString("second");
        assertEquals("second", m.getMyString());
    }
    @Test
    void AcceptNull(){
        MyString m = new MyString();
        m.setMyString("x");
        m.setMyString(null);
        assertNull(m.getMyString());
    }
}