package com.csc.fsg.life.xg.servlet.transformation;

import java.util.Vector;

import javax.swing.JComboBox;


public class TransformationTableColumns {
	
	Vector functionValues = new Vector();
	Vector operatorValues = new Vector();
	Vector transFunctionValues = new Vector();

	
	public TransformationTableColumns()
	{
		
		loadFunctionvalues();
		loadOperatorValues();
		loadTransFunctionValues();
		
	}
	public Vector getFunctionValues()
	{
		return functionValues;
	}
	public Vector getOperatorValues()
	{
		return operatorValues;
	}
	public Vector getTransFunctionValues()
	{
		return transFunctionValues;
	}
	
	
	private void loadFunctionvalues()
	{
		//read properties file and load vector;		
		functionValues.add("DayOf");
		functionValues.add("MonthOf");
		functionValues.add("YearOf");				
		functionValues.add("LengthOf");				
		functionValues.add("MaxOf");				
		functionValues.add("MinOf");										
	}
	
	private void loadOperatorValues()
	{
    	//read properties file and load vector;
		operatorValues.add("=");
		operatorValues.add(">");
		operatorValues.add(">=");
		operatorValues.add("<");
		operatorValues.add("<=");
		operatorValues.add("!=");
		operatorValues.add("<>");
		operatorValues.add("IN");
		operatorValues.add("NOT IN");
	}
	
	private void loadTransFunctionValues()
	{
		//read properties file and load vector;		
		transFunctionValues.add("Append");
		transFunctionValues.add("Prepend");		
		transFunctionValues.add("TruncateFirst");				
		transFunctionValues.add("TruncateLast");				
		transFunctionValues.add("RetrieveFirst");				
		transFunctionValues.add("RetrieveLast");				
		transFunctionValues.add("MaxOf");				
		transFunctionValues.add("MinOf");										
	}
		
		

}

