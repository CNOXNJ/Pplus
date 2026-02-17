package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

public class TableGroupSpec
	extends PresentationGroupSpec
{

	private Vector m_OTATotalFieldSpec = new Vector();

	// Table functions.
	private boolean m_tableDblClick = false;
    private boolean m_tableAdd = false;
    private boolean m_tableAddMultiple = false;
    private boolean m_tableDelete = false;
	private int m_targetTotalRow = -1;

	// Sorting attributes.
	private boolean m_sort = true;
	private String  m_sortCol = null;
	private boolean m_sortDir = true;  // True = Ascending, False = Descending.

	// Selection attributes.
	private String  m_selection = "none";  // Values: "none", "single", "multi"
	private boolean m_selectionEvent = false;

	// Post call method Name
	private String  m_postSelectionCallback = null;

	// cell layout attribute
	private boolean m_cellLayout = false;

	// tableAdd attribute
    private boolean m_tableAddFund = false;
	
	/**
	   Tab order - options are row tabbing (default) or column tabbing.
	   Row tabbing tabs across a row for all fields in the row and then
	   goes to the next row, column tabbing tabs to all fields in the 
	   first column, and then the next, etc.
	**/
	private boolean m_rowTabbing = true;
	

	public TableGroupSpec(String name)
	{
		super(name, "table");
	}

	/**
	   Make a clone of the table group.  Note it may not deep copy
	   all attributes - check the base classes copyInto() methods for
	   more details.
	**/
	public Object clone()
	{
		TableGroupSpec newGs =
			new TableGroupSpec(this.getName());

		copyInto(newGs);

		return newGs;
	}

	public Vector getTotalFieldSpec()
	{
		return m_OTATotalFieldSpec;
	}


	public boolean isControlField(FieldSpec fs)
	{
		// If not readonly or
		// readonly but not a text field.
		return ( !fs.isReadOnly()  ||
				 ( !(fs instanceof TextFieldSpec) ) );
	}

	public void setTableDoubleClick(boolean dblClick)
	{
		m_tableDblClick = dblClick;
	}

	public boolean isTableDoubleClick()
	{
		return m_tableDblClick;
	}
    
    public void setTableAdd(boolean add)
    {
        m_tableAdd = add;
    }

    public boolean isTableAdd()
    {
        return m_tableAdd;
    }

	public void setTableSort(boolean value)
	{
		m_sort = value;
	}

	public boolean getTableSort()
	{
		return m_sort;
	}

	public void setSortCol(String col)
	{
		m_sortCol = col;
	}

	public String getSortCol()
	{
		return m_sortCol;
	}
    
    public boolean hasSortCol()
    {
        return m_sortCol != null;
    }

    /**
     * Gets the last node of the sort column name.
     */
    public String getSortColName()
    {
        if (m_sortCol.indexOf(".") >= 0)
            return m_sortCol.substring(m_sortCol.lastIndexOf(".")+1);
        return m_sortCol;
    }
    
	public void setTableSortDir(boolean dir)
	{
		m_sortDir = dir;
	}

	public boolean getTableSortDir()
	{
		return m_sortDir;
	}

	public void setSelection(String selection)
	{
		m_selection = selection;
	}

	public String getSelection()
	{
		return m_selection;
	}

	public void setSelectionEvent(boolean val)
	{
		m_selectionEvent = val;
	}

	public boolean getSelectionEvent()
	{
		return m_selectionEvent;
	}


    public boolean isTableSelectable()
    {
        if (m_selection.equals("single") ||
                m_selection.equals("multi"))
            return true;
        
        return false;
    }
    
    public boolean isTableMultiSelect()
    {
        if (m_selection.equals("multi"))
            return true;
        
        return false;
    }
    
	public void setPostSelectionCallback(String methodName)
	{
		m_postSelectionCallback = methodName;
	}

	public String getPostSelectionCallback()
	{
		return m_postSelectionCallback;
	}

	public void setCellLayout(boolean selection)
	{
		m_cellLayout = selection;
	}

	public boolean getCellLayout()
	{
		return m_cellLayout;
	}


	/**
	   If there is a target total row this property specified that.
	   So for example if there is a target # that the column entries 
	   need to add to this is the row that contains that value.
	   Typically the first row in the table would be this row and the
	   last row would be the total of what was entered in the data rows.
	**/
	public void setTargetTotalRow(int val)
	{
		m_targetTotalRow = val;
	}

	public int getTargetTotalRow()
	{
		return m_targetTotalRow;
	}

	/**
	   Tab order - options are row tabbing (default) or column tabbing.
	   Row tabbing tabs across a row for all fields in the row and then
	   goes to the next row, column tabbing tabs to all fields in the 
	   first column, and then the next, etc.
	**/
	public void setRowTabbing(boolean v)
	{
		m_rowTabbing = v;
	}

	public boolean isRowTabbing()
	{
		return m_rowTabbing;
	}

    public void setTableAddFund(boolean addFund) {
        m_tableAddFund = addFund;
    }

    public boolean isTableAddFund() {
        return m_tableAddFund;
    }

    public boolean isTableDelete()
    {
        return m_tableDelete;
    }

    public void setTableDelete(boolean delete)
    {
        m_tableDelete = delete;
    }

    public boolean isTableAddMultiple()
    {
        return m_tableAddMultiple;
    }

    public void setTableAddMultiple(boolean addMultiple)
    {
        m_tableAddMultiple = addMultiple;
    }
    
    public String getTableName()
    {
        return getDataGroup().getTableName();
    }
}