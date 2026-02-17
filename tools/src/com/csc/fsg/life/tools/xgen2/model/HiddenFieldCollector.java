package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/**
   Collects all hidden fields into a list.
**/
public class HiddenFieldCollector extends DataVisitor 
{
	private List<FieldSpec> hiddenFields = new ArrayList<FieldSpec>();

	public HiddenFieldCollector(AbstractCodeSpec obj) {
		super(obj);
	}

	public List<FieldSpec> getHiddenFields() 
	{ 
		return hiddenFields;
	}

	/**
	   Visit the specified field
	   @return true to continue visiting, false otherwise.
	**/
	public boolean visit(FieldSpec field)
	{
		// Add only hidden fields not in tables.
		if (field.isHidden() && !field.isInTable() )
			hiddenFields.add(field);
		return true;
	}

}
