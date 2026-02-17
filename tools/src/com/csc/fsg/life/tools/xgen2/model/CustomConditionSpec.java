package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/* Modifications: T0117 */

/**
   This class represents a custom condition written by the
   developer.
**/
public class CustomConditionSpec
	extends AbstractConditionSpec
{
	private String m_function;
    private int    m_type;
    private boolean m_onload;
	private String m_submitBasedOnExpression;
	private RerenderSpec rerender = null;

	public static final int JAVA = 0;
	public static final int JAVASCRIPT = 1;


	/**
	 **/
	public CustomConditionSpec(int action)
	{
		super(null, action);
	}

	/**
	 **/
	public void setFunction(String f)
	{
		m_function = f;
	}

	/**
	 **/
	public String getFunction()
	{
		return m_function;
	}

    /**
     **/
    public void setOnload(boolean onload)
    {
        m_onload = onload;
    }

    /**
     **/
    public boolean getOnload()
    {
        return m_onload;
    }

	/**
	 **/
	public void setType(String value)
		throws ParseException
	{
		if (value.equalsIgnoreCase("javascript"))
			m_type = JAVASCRIPT;
		else if (value.equalsIgnoreCase("java"))
			m_type = JAVA;
		else
			throw new ParseException("Custom condition type must be java or javascript.");
	}

	/**
	 **/
	public void setType(int t)
	{
		m_type = t;
	}

	/**
	 **/
	public void setSubmitBasedOnExpression(String sbo)
	{
		m_submitBasedOnExpression = sbo;
	}
	
	/**
	 **/
	public boolean isServerCondition()
	{
		return (m_type == JAVA);
	}

	/**
	 **/
	public boolean isClientCondition()
	{
		return (m_type == JAVASCRIPT);
	}

	/**
	 **/
	public int getType()
	{
		return m_type;
	}

    /**
     **/
    public String getTypeString()
    {
        if (m_type == JAVASCRIPT)
            return "Javascript";
        else if (m_type == JAVA)
            return "Java";
        else
            return "Unknown: " + m_type;
    }

    /**
     **/
    public String getOnloadString()
    {
        if (m_onload)
            return "true";
        return "false";
    }

	/**
	 **/
	public String getSubmitBasedOnExpression()
	{
		return m_submitBasedOnExpression;
	}
	
	/**
	 **/
	public boolean isSubmitBasedOnExpression()
	{
		return (m_submitBasedOnExpression != null 
			 && m_submitBasedOnExpression.trim().length() > 0);
	}
	
	/**
	 **/
	public void setRerender(RerenderSpec rerender)
		throws ParseException
	{
		if (rerender != null && !isServerCondition())
			throw new ParseException("Element rerender is supported only for custom conditions of type java.");
		
		this.rerender = rerender;
	}

	/**
	 **/
	public RerenderSpec getRerender()
	{
		return rerender;
	}
	
	/**
	 **/
	public void dumpAttributes(int debugLevel)
	{
		System.out.println("      Custom Cond: Function: " + getFunction() +
                           ", type: " + getTypeString() + 
                           ", onload: " + getOnloadString() + 
						   ", submit.based.on: " + getSubmitBasedOnExpression());
	}
}
