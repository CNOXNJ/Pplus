package com.csc.fsg.life.tools.xgen2.model;

public class DateFieldSpec extends FieldSpec
{
	protected String dateDefault = null;

	public DateFieldSpec(String name, String label, int datatype)
	{
		super(name,label, datatype, CONTROLTYPE_DATE);
	}

	public String getPageElementName()
	{
		return "DatePE";
	}

	public String getPageElementParams()
	{
		return ", false";
	}

	public String getDateDefault()
	{
		return dateDefault;
	}

	public void setDateDefault(String s)
	{
		dateDefault = s;
	}

	public boolean getBackDateReasonApplicable() 
	{
		UseCaseSpec root = (UseCaseSpec)getRoot();
		return root.getBackDateReasonApplicable();
	}
}
