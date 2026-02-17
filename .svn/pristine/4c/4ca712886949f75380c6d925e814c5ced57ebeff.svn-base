package com.csc.fsg.life.tools.xgen2.model;

/**
   Class that represents a reference used for accessing a table driven
   business rule.
**/
public class TableRef
{
	/** Constant for the AART date. **/
	public static final int AART = 0;
	/** Constant for when the date is not applicable. **/
	public static final int NOTAPPLICABLE = 1;
	/** Constant indicating to get the date from the page. **/
	public static final int PAGE = 2;
	/** Constant indicating to get the date as the policy effective date. **/
	public static final int POLICY = 3;
    
    /** Constant for literal identifier AART. **/
	public static final String AART_LIT = "AART";
    /** Constant for literal identifier Not applicable. **/
	public static final String NOTAPPLICABLE_LIT = "Not.Applicable";
    /** Constant for literal identifier Page. **/
	public static final String PAGE_LIT = "Page";
    /** Constant for literal identifier Policy. **/
	public static final String POLICY_LIT = "Policy";
	
	private String m_number = "";
	private String m_field = "";
	private int m_effectiveDate = NOTAPPLICABLE;

	/**
	   Create a TableRef object.
	 **/
	public TableRef(String tableNumber,String field,String effectiveDate)
	{
		m_number = tableNumber;
		m_field = field;
        if(effectiveDate.equals(AART_LIT))
         	m_effectiveDate = AART;
        else if(effectiveDate.equals(POLICY_LIT))
         	m_effectiveDate = POLICY;
        else if(effectiveDate.equals(PAGE_LIT))
         	m_effectiveDate = PAGE;
        else 
         	m_effectiveDate = NOTAPPLICABLE;
	}

	/**
	   Returns the table numer. 
	**/
    public String getNumber()
	{
		return m_number;
	}

	/**
	   Returns the column in the table.
	**/
	public String getField()
	{
		return m_field;
	}
	
	/**
	   Returns the effective date as a string. 
	**/
	public String getEffectiveDateStr()
	{
		if(m_effectiveDate == 0)
			return AART_LIT;
		else if(m_effectiveDate == 1)
			return NOTAPPLICABLE_LIT;
		else if(m_effectiveDate == 2)
			return PAGE_LIT;
		else 
			return POLICY_LIT;
	}
}
