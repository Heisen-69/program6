package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest{
    public void testapp(){
        double num1 = 5;
        double num2 = 10;
        double expectedSum = num1 + num2;
        double actualSum = num1 + num2;
        assertEquals(expectedSum,actualSum,0.01);
    }
}