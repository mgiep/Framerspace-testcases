package com.framespace.test;
import org.testng.annotations.Test;
import com.framespace.base.BaseTest;
public class SampleTest extends BaseTest {
	@Test
	public void testSampleFlow() {
	driver.get("https://fsui.framerspace.com/");
	
	
	System.out.println("Sample test executed successfully.");
}
}

