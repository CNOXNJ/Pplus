package com.csc.fsg.life.tools.xgen2.model;

/**
 * This class represents a percent field.
 */
public class PercentFieldSpec
	extends TextFieldSpec
{
	public PercentFieldSpec(String name, String label)
	{
		super(name,label, DATATYPE_PERCENT);
	}

	/**
	 *
	 **/
	protected PercentFieldSpec(String name, String label, int dataType)
	{
		super(name,label,dataType);
	}

	/**
	 *
	 * Make a clone of the percent field spec.  Note it may not deep copy
	 *
	 * all attributes - check the base classes copyInto() methods for
	 *
	 * more details.
	 *
	 **/
	public Object clone()
	{
		PercentFieldSpec newFs =
		new PercentFieldSpec(this.getName(), this.getLabel());
		copyInto(newFs);
		return newFs;
	}

}