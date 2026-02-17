package com.csc.fsg.life.tools.xgen2.model;

public class RadioButtonGroupFieldSpec extends FieldSpec
{
	private boolean m_pageCondition;
	private boolean m_percentCurrencyController;
	private boolean m_vertical = false;

	/**
	   Field span indicates if there should be the whole group
	   in a layout table cell, or one radio per layout table cell.
	**/
	private boolean m_fieldSpan = false;

	/**
	   This varaible is used when field spanning is on.  It indicates
	   which radio in the group this object represents.
	**/
	private int m_fieldSpanRadio = -1;

	/**
	   Each radio button in the group is defined by the
	   allowable values.
	**/
	public RadioButtonGroupFieldSpec(String name,
									 String label)
	{
		super(name, label, DATATYPE_STRING, CONTROLTYPE_RADIO);
	}

	/**
	   Make a clone of the radio field spec.  Note it may not deep copy
	   all attributes - check the base classes copyInto() methods for
	   more details.
	**/
	public Object clone()
	{
		RadioButtonGroupFieldSpec newFs =
			new RadioButtonGroupFieldSpec(this.getName(), this.getLabel());

		copyInto(newFs);

		return newFs;
	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(RadioButtonGroupFieldSpec target)
	{
		super.copyInto(target);
		target.m_pageCondition = m_pageCondition;
		target.m_vertical = m_vertical;
		target.m_fieldSpan = m_fieldSpan;
		target.m_fieldSpanRadio = m_fieldSpanRadio;
	}


	public String getPageElementName()
	{
		return "RadioButtonGroupPE";
	}

	public String getPageElementParams()
	{
		return "";
	}

	public boolean isVertical()
	{
		return m_vertical;
	}

	public void setVertical()
	{
		m_vertical = true;
	}

	public boolean isFieldSpan()
	{
		return m_fieldSpan;
	}

	public void setFieldSpan(boolean val)
	{
		m_fieldSpan = val;
	}


	public int getFieldSpanRadio()
	{
		return m_fieldSpanRadio;
	}

	public void setFieldSpanRadio(int val)
	{
		// TODO: Someday bounds check on allowable values?
		m_fieldSpanRadio = val;
	}


	// methods for putting onclick event only if page condition exists
	public void setPageCondition(boolean pageCondition)
	{
		m_pageCondition = pageCondition;
	}

	public boolean hasPageCondition()
	{
		return m_pageCondition;
	}

	public void setPercentCurrencyController(boolean percentCurrencyController){
		m_percentCurrencyController = percentCurrencyController;
	}
	
	public boolean isPercentCurrencyController(){
		return m_percentCurrencyController;
	}
}


