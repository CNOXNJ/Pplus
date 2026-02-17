package com.csc.fsg.life.tools.xgen2.model;

/**
 * This class represents a currency field.
 */
public class CurrencyFieldSpec extends TextFieldSpec
{
	public CurrencyFieldSpec(String name, String label)
	{
		super(name,label, DATATYPE_CURRENCY);
	}

	/**
	   Make a clone of the currency field spec.  Note it may not deep copy
	   all attributes - check the base classes copyInto() methods for
	   more details.
	**/
	public Object clone()
	{
		CurrencyFieldSpec newFs =
			new CurrencyFieldSpec(this.getName(), this.getLabel());

		copyInto(newFs);

		return newFs;
	}
    
    /**
     * Returns the maximum number of characters this field can contain.
     */
    public int getMaxLength()
    {
        int length = super.getMaxLength();
        
        // determine the appropriate number of commas
        int integerLength = length - 3;
        return length + (integerLength / 3 - 1);
    }
    
    /**
     * Returns the size/width of the field in characters.
     */
    public int getSize()
    {
        return getMaxLength() + 1;
    }
}
