/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package main;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author audia
 */
public class FractionTest {
    
    public FractionTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of shortValue method, of class Fraction.
     */
    @Test
    public void testShortValue() {
        System.out.println("shortValue");
        Fraction instance = null;
        short expResult = 0;
        short result = instance.shortValue();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of byteValue method, of class Fraction.
     */
    @Test
    public void testByteValue() {
        System.out.println("byteValue");
        Fraction instance = null;
        byte expResult = 0;
        byte result = instance.byteValue();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNumerator method, of class Fraction.
     */
    @Test
    public void testGetNumerator() {
        System.out.println("getNumerator");
        Fraction instance = null;
        int expResult = 0;
        int result = instance.getNumerator();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDenominator method, of class Fraction.
     */
    @Test
    public void testGetDenominator() {
        System.out.println("getDenominator");
        Fraction instance = null;
        int expResult = 0;
        int result = instance.getDenominator();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sum method, of class Fraction.
     */
    @Test
    public void testSum_Fraction() {
        System.out.println("sum");
        Fraction fraction = null;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.sum(fraction);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sum method, of class Fraction.
     */
    @Test
    public void testSum_int() {
        System.out.println("sum");
        int number = 0;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.sum(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of minus method, of class Fraction.
     */
    @Test
    public void testMinus_Fraction() {
        System.out.println("minus");
        Fraction fraction = null;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.minus(fraction);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of minus method, of class Fraction.
     */
    @Test
    public void testMinus_int() {
        System.out.println("minus");
        int number = 0;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.minus(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of multiply method, of class Fraction.
     */
    @Test
    public void testMultiply_Fraction() {
        System.out.println("multiply");
        Fraction fraction = null;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.multiply(fraction);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of multiply method, of class Fraction.
     */
    @Test
    public void testMultiply_int() {
        System.out.println("multiply");
        int number = 0;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.multiply(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of divide method, of class Fraction.
     */
    @Test
    public void testDivide_Fraction() {
        System.out.println("divide");
        Fraction fraction = null;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.divide(fraction);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of divide method, of class Fraction.
     */
    @Test
    public void testDivide_int() {
        System.out.println("divide");
        int number = 0;
        Fraction instance = null;
        Fraction expResult = null;
        Fraction result = instance.divide(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class Fraction.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Fraction instance = null;
        String expResult = "";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
