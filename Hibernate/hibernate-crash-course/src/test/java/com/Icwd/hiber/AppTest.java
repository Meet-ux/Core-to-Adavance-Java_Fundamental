package com.Icwd.hiber;

//import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.junit.Test;
/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
	StudentService student = new StudentService();
	@Test
	public void getStudentTest() {
		System.out.println("Test Ran Successfully");
		assertTrue(true);
	}
}
