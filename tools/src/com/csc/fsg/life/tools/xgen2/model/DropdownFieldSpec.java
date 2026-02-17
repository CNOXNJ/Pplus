
package com.csc.fsg.life.tools.xgen2.model;


/**
   Represents a single or multi select control.
   (i.e. dropdown, listbox, shuttle listbox)
**/
public class DropdownFieldSpec
	extends FieldSpec
{
	private boolean m_multiSelect = false;
	private boolean m_mover = false;


	public DropdownFieldSpec(String name, String label, int datatype)
	{
		super(name,label, datatype, CONTROLTYPE_DROPDOWN);
	}

	public DropdownFieldSpec(String name, String label, int datatype, boolean multi)
	{
		super(name,label, datatype, CONTROLTYPE_LISTBOX);
		m_multiSelect = multi;
	}

	public DropdownFieldSpec(String name, String label, int datatype, boolean multi, boolean mover)
	{
		super(name,label, datatype, CONTROLTYPE_SHUTTLE_LISTBOX);
		m_multiSelect = multi;
		m_mover = mover ; 
	}

	
	/**
	   Is this a multiple selection dropdown.
	**/
	public boolean isMultiSelect()
	{
		return m_multiSelect;
	}
	/**
	   Is this a mover control or a multiple selection list box.
	**/
	public boolean isMover()
	{
		return m_mover;
	}
}
