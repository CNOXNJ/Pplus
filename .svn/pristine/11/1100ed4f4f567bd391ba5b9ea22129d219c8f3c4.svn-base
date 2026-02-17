package com.csc.fsg.life.tools.xgen2.model;

public class TextFieldSpec
	extends FieldSpec
	implements Cloneable
{
	private int m_visiblePicSize = -1;

    /**
     * Suggestion box associated with this field.
     */
    private SuggestionBoxSpec suggestionBox = null;

	/**
	 **/
	public TextFieldSpec(String name, String label)
	{
		super(name,label);
	}

	/**
	 **/
	protected TextFieldSpec(String name, String label, int dataType)
	{
		super(name,label,dataType);
	}

	/**
	 **/
	protected TextFieldSpec(String name, String label, int dataType, int controlType)
	{
		super(name, label, dataType, controlType);
	}

	/**
	   Make a clone of the text field spec.  Note it may not deep copy
	   all attributes - check the base classes copyInto() methods for
	   more details.
	**/
	public Object clone()
	{
		TextFieldSpec newFs =
			new TextFieldSpec(this.getName(), this.getLabel());

		copyInto(newFs);

		return newFs;
	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(TextFieldSpec target)
	{
		super.copyInto(target);
		target.m_visiblePicSize = m_visiblePicSize;
	}

	/**
	 **/
	public boolean hasVisiblePicSize()
	{
		return (m_visiblePicSize > 0);
	}

	/**
	 **/
	public void setVisiblePicSize(int size)
	{
		m_visiblePicSize = size;
	}

	/**
	 **/
	public int getVisiblePicSize()
	{
		return m_visiblePicSize;
	}

	/**
	 **/
	public String getPageElementName()
	{
		return "TextBoxPE";
	}

	/**
	 **/
	public String getPageElementParams()
	{
		return ", PageElement.VAL_STRING, 40";
	}
    
    public void setSuggestionBox(SuggestionBoxSpec suggestionBox)
    {		
    	this.suggestionBox = suggestionBox;
    }
    
    public SuggestionBoxSpec getSuggestionBox()
    {
    	return suggestionBox;
    }
}
