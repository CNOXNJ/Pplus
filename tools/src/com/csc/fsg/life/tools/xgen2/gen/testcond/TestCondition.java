package com.csc.fsg.life.tools.xgen2.gen.testcond;

import java.util.*;

/**
 *  This class supports Test Conditions.
**/
public class TestCondition
{
	private String testDescription = "";
    private String expectedResult = "";

	/**
	 **/
	public TestCondition()
	{
	}
	
	/**
	 **/
	public TestCondition(String testDesc, String expectedRslt)
	{
        testDescription = testDesc;
        expectedResult = expectedRslt;
	}
	
	/**
	   Gets the test description.
	**/
	public String getTestDescription()
	{
		return testDescription;
	}

	/**
	   Gets the expected result.
	**/
	public String getExpectedResult()
	{
		return expectedResult;
	}
}
