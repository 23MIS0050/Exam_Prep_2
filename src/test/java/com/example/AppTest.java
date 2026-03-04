package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest{

    @Test
    public void subTest()
    {
        App ob = new App();
        assertEquals(10,ob.sub(20,10));
    }
}