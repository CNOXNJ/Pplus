package com.csc.fsg.life.tools.xgen2.model;

import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;



/**
   A marker class - all classes that specifically extend this class and
   not FieldSpec affect layout (JSP/HTML) only.
   These are ignored by Ax, JBO, etc. generators.
**/
abstract public class LayoutFieldSpec
	extends ConditionHolder
{
	private String m_label = null;
	private boolean m_dynamicLabel = false;
	private int    m_colspan = 1;
	private int    m_htmlRow = -1;
	private int    m_htmlCol = -1;
	private boolean m_flip   = false;
	private String  htmlAlign = null;
	private String  occurrence = "";
	private int     tabIndex = -1;

	public static final int SUM = 0;
	public static final int COUNT = 1;
	public static final int DIFF = 2;
    private int  total = -1;

    private String  mapping = null;
    
    /**
	 **/
	public LayoutFieldSpec(String label)
	{
		m_label = label;
	}

	/**
	   Copy all data into the target.
	**/
	public void copyInto(LayoutFieldSpec target)
	{
		super.copyInto(target);

		target.m_label = m_label;
		target.m_dynamicLabel = m_dynamicLabel;
		target.m_colspan = m_colspan;
		target.m_htmlRow = m_htmlRow;
		target.m_htmlCol = m_htmlCol;
		target.m_flip = m_flip;
		target.htmlAlign = htmlAlign;
	}

	public void setOccurrence(int o)
	{
		occurrence = String.valueOf(o);
	}

	public String getOccurrence()
	{
		return occurrence;
	}

	/**
	   Sets the row/col that this field should appear in in the
	   layout.
	**/
	public void setRowCol(String s)
	{
		try {
			int split = s.indexOf(".");
			String r = s.substring(0,split);
			String c = s.substring(split+1);
			//System.out.println("Row " + r + ", Col " + c);
			m_htmlRow = Integer.parseInt(r);
			m_htmlCol = Integer.parseInt(c);
		}
		catch (Exception e) {
		}
	}

	/**
	   Gets the row this field should appear in.
	**/
	public int getRow()
	{
		return m_htmlRow;
	}

	/**
	   Gets the col this field should appear in.
	**/
	public int getCol()
	{
		return m_htmlCol;
	}

	/**
	 * Gets the horizontal alignment HTML.
	 *
	 * @return The value
	 */
	public String getHtmlAlign()
	{
		return htmlAlign;
		/*
		if (htmlAlign!=null && htmlAlign.length()>0)
			return "align=\"" + htmlAlign + "\"";
		else
			return "";
		*/
	}


	/**
	 * Sets the horizontal alignment HTML
	 * @param s The alignment string  (left|center|right)
	 */
	public void setHtmlAlign(String s)
	{
		if (s!=null && s.length()>1)
			htmlAlign = s;
	}

	/**
	 *  Sets the Label attribute of the Field object
	 *
	 * @param  label  The new Label value
	 */
	public void setLabel(String label)
	{
		m_label = label;
	}

	/**
	 *  Gets the Label attribute of the Field object
	 *
	 * @return    The Label value
	 */
	public String getLabel()
	{
		return m_label;
	}

	/**
	 * Sets the label dynamic attribute.  A dynamic label puts out
	 * an identifier around it so it can be changed dynamically.
	 *
	 * @param v True for dynamic, false for not.
	 */
	public void setDynamicLabel(boolean v)
	{
		m_dynamicLabel = v;
	}

	/**
	 *  Gets the label dynamic attribute.
	 */
	public boolean getDynamicLabel()
	{
		return m_dynamicLabel;
	}
	

	/**
	 *  Sets the column span for layout (default is 1).
	 *
	 * @param  colspan the number of columns to span
	 */
	public void setColSpan(int colspan)
	{
		m_colspan = colspan;
	}

	/**
	 *  Gets the number of columns to span.
	 *
	 * @return The colspan value
	 */
	public int getColSpan()
	{
		return m_colspan;
	}

	public int getNumCellsUsed()
	{
		return getColSpan()+1;
	}

	/**
	   Should we swap the label and the control.
	   False means label followed by control.
	   True means control followed by label.
	**/
	public boolean getFlip()
	{
		return m_flip;
	}

	/**
	   Should we swap the label and the control.
	   False means label followed by control.
	   True means control followed by label.
	**/
	public void setFlip(boolean f)
	{
		m_flip = f;
	}
	
	/**
	 * Used to determine if the field's parent is a table.
	 */
	public boolean isInTable()
	{
		AbstractCodeSpec parent = getParent();
		if (parent instanceof PresentationGroupSpec)
		{
			PresentationGroupSpec pgroupParent = (PresentationGroupSpec)parent;
			return pgroupParent.isTableLayout();
		}
		else
		{
			return false;
		}
	}

	/**
	   Used for debugging.
	**/
	public void dumpAttributes(int debugLevel)
	{
		dumpAttributes(debugLevel, "   ");
	}

	/**
	   Used for debugging.
	**/
	public void dumpAttributes(int debugLevel, String indent)
	{
		System.out.println("");
		System.out.print(indent);
		System.out.print(" lbl=" + getLabel());
		System.out.print(" row=" + m_htmlRow);
		System.out.print(" col=" + m_htmlCol);
		System.out.print(" flip=" + m_flip);
		System.out.println("");
	}

    /**
     * Returns true if the field's name is fully qualified.  
     * A field is considered fully qualified if it is utilizing dot
     * notation.
     * <p>
     * ex: "SampleBusinessObject.SampleListObject.field1" is fully
     *      qualified, but "field1" is not.
     */
    public boolean isFullyQualified()
    {
        String fieldName = getName();
        if (fieldName != null && fieldName.indexOf(".") > 0)
            return true;
        
        return false;
    }
    
    public String getBOName()
    {
    	String fieldName = getName();
    	int boEndPointIndicator = fieldName.indexOf(".");
        if (boEndPointIndicator == -1)
            return null;
    	return fieldName.substring(0, boEndPointIndicator);
    }

    public String getBOFieldName()
    {
    	String fieldName = getName();
    	int boEndPointIndicator = fieldName.lastIndexOf(".");
    	if (boEndPointIndicator == -1)
    		return fieldName;
    	return fieldName.substring(boEndPointIndicator + 1);
    }
    
    public String getFieldUIComponentName()
    {
    	String fieldName = getName()+"Component";
    	int boEndPointIndicator = fieldName.lastIndexOf(".");
    	if (boEndPointIndicator == -1)
    		return fieldName;
    	return fieldName.substring(boEndPointIndicator + 1);
    }
    
    public String getBOMappedFieldName()
    {
        int boEndPointIndicator = mapping.lastIndexOf(".");
        if (boEndPointIndicator == -1)
            return mapping;
        return mapping.substring(boEndPointIndicator + 1);
    }
	
	/**
	   Get the depth fo this fields's BO.  The followin example clarify how this method works:
		  field = Depth of 0
	      Obj1.field = Depth of 1
		  Obj2.Obj1.field = Depth of 2
		  Obj3.Obj2.Obj1.field = Depth of 3
	**/
	public int getBODepth()
	{
        String fieldName = getName();
        String[] fieldParts = fieldName.split("\\.");
        return fieldParts.length - 1;
	}
    
    /**
     * AnnPayment.AnnPaymentErrorCodes.errorCode will return
     * AnnPayment.AnnPaymentErrorCodes
     */
    public String getObjectPath()
    {
        String fieldName = getName();
        
        String[] fieldParts = fieldName.split("\\.");
        if (fieldParts.length < 2)
            return fieldName;
        
        StringBuffer sb = new StringBuffer();
        sb.append(fieldParts[0]);
        for (int i = 1; i < fieldParts.length-1; i++) {
            sb.append(".");
            sb.append(fieldParts[i]);
        }
      
        return sb.toString();
    }

    /**
     * AnnPayment.AnnPaymentErrorCodes.errorCode will return
     * annPayment.annPaymentErrorCodes
     */
    public String getObjectPathLowercase()
    {
        String fieldName = getName();
        
        String[] fieldParts = fieldName.split("\\.");
        if (fieldParts.length < 2)
            return fieldName;
        
        StringBuffer sb = new StringBuffer();
        sb.append(AbstractCodeGenerator.lowerCaseFirstChar(fieldParts[0]));
        for (int i = 1; i < fieldParts.length-1; i++) {
            sb.append(".");
            sb.append(AbstractCodeGenerator.lowerCaseFirstChar(fieldParts[i]));
        }
      
        return sb.toString();
    }
    
    /**
     * Retrieve the name of the list from the field name.
     * <p>
     * For example, "AnnPayment.ErrorCodes.errorCode" will return "ErrorCodes"
     */
    public String getBOListName()
    {
        String fieldName = getName();
        
        String[] fieldParts = fieldName.split("\\.");
        if (fieldParts.length < 2)
            return fieldName;
        
        return fieldParts[fieldParts.length-2];
    }

	/**
	 * Retrieve the name of the list class from this field. 
	 * In this class it is the same as the getter, but in derived classes
	 * it isn't necessarily the same.
	 **/
	public String getBOListClassName()
	{
		return getBOListName();
	}
    
    public String getBOMappedListName()
    {      
        String[] fieldParts = mapping.split("\\.");
        if (fieldParts.length < 2)
            return getName();
        
        String temp = fieldParts[fieldParts.length-2];
        if (isMappedToListElement())
            return temp.substring(0, temp.indexOf("["));
        
        return temp;
    }

    /**
     * Get the list index of this field if it is mapped, otherwise return
     * null.
     * <p>
     * For example, "AnnPayment.ErrorCodes[0].errorCode" will return "0"
     * @return
     */
    public String getBOListIndex()
    {
        if (mapping != null)
            return mapping.substring(mapping.indexOf("[")+1, mapping.indexOf("]"));
        
        return null;
    }
    
    public int getTotal()
    {
        return total;
    }

    public void setTotal(String t)
    {
		if (t.equalsIgnoreCase("sum"))
			total = SUM;
		else if (t.equalsIgnoreCase("count"))
			total = COUNT;
		else if (t.equalsIgnoreCase("difference"))
			total = DIFF;
		else
			System.out.println("Unknown total type: " + t);
    }
    
    public boolean hasTotal()
    {
        return (total >= 0);
    }
    
    public boolean isButton()
    {
        return false;
    }
    
    public String getMapping()
    {
        return mapping;
    }

    public void setMapping(String mapping)
    {
        this.mapping = mapping;
    }
    
    /**
     * Returns true if the field is mapped to an element in a list.
     * <p>
     * For example, "AnnPayment.ErrorCodes[0].errorCode" is mapped to
     * the errorCode field in the first occurrence of the ErrorCodes list.
     */
    public boolean isMappedToListElement()
    {
        return (mapping != null && mapping.indexOf("[") > 0);
    }

	public int getTabIndex() 
	{
		return tabIndex;
	}

	public void setTabIndex(int v)
	{
		tabIndex = v;
	}
}
