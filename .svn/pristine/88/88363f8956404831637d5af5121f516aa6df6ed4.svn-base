package com.csc.fsg.life.tools.xgen2.model;

public class TextAreaFieldSpec extends TextFieldSpec
{
    /**
     * Constructor for TextAreaFieldSpec
     */
    public TextAreaFieldSpec(String name, String label)
    {
        super(name, label, DATATYPE_STRING, CONTROLTYPE_TEXTAREA);
    }

    /**
     * Constructor for TextAreaFieldSpec
     */
    protected TextAreaFieldSpec(String name, String label, int dataType)
    {
        super(name, label, dataType, CONTROLTYPE_TEXTAREA);
    }

    /**
     * 
     * Make a clone of the percent field spec. Note it may not deep copy
     * 
     * all attributes - check the base classes copyInto() methods for
     * 
     * more details.
     * 
     */
    public Object clone()
    {
        TextAreaFieldSpec newFs = new TextAreaFieldSpec(this.getName(), this.getLabel());
        copyInto(newFs);

        return newFs;
    }

    /**
     * 
     */
    public String getPageElementName()

    {
        return "TextAreaPE";
    }

    /**
     * 
     */
    public String getPageElementParams()
    {
        return "";
    }
}