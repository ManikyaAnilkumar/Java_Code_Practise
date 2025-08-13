package com.kodewala.calculator;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;
import java.util.Date;

public class CalculatorTest {
	
@BeforeClass
  public static void init()
  {
	System.out.println("Before All Test cases....");
	System.out.println("Started Test : "+ new Date() );
  }
	
	
@Test
	public void testAddNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.addNumbers(5, 7);
        assertEquals( "Addition failed",12,result);
}
        
        @Test
    	public void testSubNumbers() {
            Calculator calculator = new Calculator();
            int result = calculator.subNumbers(4, 2);
            assertEquals( "Substraction failed",2,result);
}
        
        @Test
    	public void testMulNumbers() {
            Calculator calculator = new Calculator();
            int result = calculator.mulNumbers(4, 2);
            assertEquals( "Multiplication failed",8,result);
}
        
        @Test
        public void testDivNumbers() {
            Calculator calculator = new Calculator();
            int result = calculator.divNumbers(2, 2);
            assertEquals("Division failed", 1, result); 
        }
        
        
        @Before
        public void beforeEach() {
        	System.out.println("Before Each Test Case ..."+ new Date() );
        }
        
       
        @AfterClass
        public static void cleanUp() {
            System.out.println("After All Test cases....");
            System.out.println("Finished Test : " + new Date());
        }
}
