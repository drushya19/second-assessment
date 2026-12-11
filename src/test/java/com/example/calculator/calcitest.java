package com.example.calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class calcitest {
    private final calci c=new calci();
    @Test void testAddition(){assertEquals(15.0,c.add(10,5),0.000001);}
    @Test void testSubtraction(){assertEquals(5.0,c.subtract(10,5),0.000001);}
    @Test void testMultiplication(){assertEquals(50.0,c.multiply(10,5),0.000001);}
    @Test void testDivision(){assertEquals(2.0,c.divide(10,5),0.000001);}
    @Test void testDivisionByZero(){assertThrows(ArithmeticException.class,()->c.divide(10,0));}
    @Test void testNegativeNumbers(){assertEquals(-5.0,c.add(-10,5),0.000001);}
}
