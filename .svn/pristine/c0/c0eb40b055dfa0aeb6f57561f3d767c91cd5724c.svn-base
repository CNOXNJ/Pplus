package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.parser.ParseException;

public class PresentationGroupSpec extends GroupSpec
{
    private String width = null;
    private String height = null;
    private String borderWidth = "N";
    protected String layoutDesc = null;
    private LayoutSpec layout = null;
    private String align = null;
    private String valign = null;
    private String label = "";
    private String link = null;
    private String doHeading = "N";
    private boolean m_merge = false;
    private boolean m_flip = false;
    private int m_beforeSpace = 0;
    private int m_afterSpace = 0;
    private boolean tablePageable = false;
    private int tableRows = 0;
    private boolean m_collapsible = false;
    private boolean isModalDialog = false;
    private String onEnter = null;
    private String onClick = null;
    private String rendered = null;
    /**
     * The data group this pgroup references (optional).
     */
    private GroupSpec m_dataGroup = null;

    private ComponentGroupSpec m_compGroup = null;

    public PresentationGroupSpec(String name, String layout)

    {
        // numRows set later if ref is to group w/ occurrence > 1
        super(name, 1);

        layoutDesc = layout;
        if (!(layout.equals("table") || layout.equals("tab") || layout.equals("multi.tab")))
		{
            int ncols = 2;

			// A composite group is always 1 column
			if (layout.equals("composite.group") || layout.equals("panel.bar"))
				ncols = 1;
			else
			{
				try {
					// Assumption: per DTD, layout is "1col", "2col", etc.
					String s = layout.substring(0, 1);
					ncols = Integer.parseInt(s);
					// System.out.println("NCOLS " + ncols);
				} catch (Exception e) {
					System.out.println("Group <" + name + ">: " + "problem parsing layout name for "
									   + "#cols; assuming 2 column");
				}
			}
			
            this.layout = new LayoutSpec(layout, ncols, false);
        }
    }

    /**
     * Make a clone of the pgroup. Note it may not deep copy all attributes -
     * check the base classes copyInto() methods for more details.
     */
    public Object clone()
    {
        PresentationGroupSpec newGs = new PresentationGroupSpec(this.getName(), layoutDesc);

        copyInto(newGs);

        return newGs;
    }

    public boolean isBusinessAttribute()
    {
        if (m_compGroup != null)
            return true;
        else
            return false;
    }

    public int getVerticalSpaceAfter()
    {
        return m_afterSpace;
    }

    public int getVerticalSpaceBefore()
    {
        return m_beforeSpace;
    }

    public void setVerticalSpaceBefore(int num)
    {
        m_beforeSpace = num;
    }

    public void setVerticalSpaceAfter(int num)
    {
        m_afterSpace = num;
    }

    /**
     * Copy all data into the target.
     */
    public void copyInto(PresentationGroupSpec target)
    {
        super.copyInto(target);

        target.width = width;
        target.height = height;
        target.borderWidth = borderWidth;
        target.layoutDesc  = layoutDesc;
        target.align       = align;
        target.valign      = valign;
        target.label       = label;
        target.doHeading   = doHeading;
        target.m_merge     = m_merge;
        target.m_flip      = m_flip;
        target.m_beforeSpace = m_beforeSpace;
        target.m_afterSpace = m_afterSpace;

        // Not currently copied !!!! Just referenced
        target.layout = layout;
        target.m_dataGroup = m_dataGroup;
    }

    /**
     * Dumps out debug information about this object.
     */
    public void dumpAttributes(int debugLevel)
    {
        dumpAttributes(debugLevel, "   ");
    }

    public void dumpAttributes(int debugLevel, String indent)
    {
        System.out.print(indent + "  pGroup:" + getName() + ", " + getScopedId());
        if (debugLevel >= 3) {
            System.out.print(" width:" + getWidth());
            System.out.print(" borderWidth:" + getBorderWidth());
            System.out.print(" layout: " + layoutDesc);
            System.out.print(" merge: " + m_merge);
            System.out.print(" flip=" + m_flip);
            System.out.print(" collapsible=" + m_collapsible);
            System.out.print(" isModalDialog=" + isModalDialog);
            System.out.println();
            System.out.print(indent + " dataGroup: "
                             + ((m_dataGroup == null) ? "null" : m_dataGroup.getName()));
            System.out.print(" compGroup: "
                             + ((m_compGroup == null) ? "null" : m_compGroup.getName()));
        }
        System.out.println();
        Iterator<AbstractCodeSpec> iter = getAllFields().iterator();
        while (iter.hasNext()) {
            AbstractCodeSpec spec = iter.next();
            if (spec instanceof PresentationGroupSpec)
                ((PresentationGroupSpec) spec).dumpAttributes(debugLevel, indent + "   ");
            else if (spec instanceof LayoutFieldSpec)
                ((LayoutFieldSpec) spec).dumpAttributes(debugLevel, indent + "   ");
            else
                spec.dumpAttributes(debugLevel);
        }
    }

	/**
	   Should a heading be generated for this pgroup.  Values:
	     Y - Yes, generate one and the label property holds the value
		 N - No, do not generate one.
		 D - Yes, generate a method that dynamically will create the heading.
	**/
    public void setHeading(String v)
    {
		if (doHeading != null)
			doHeading = v;
		else
			doHeading = "N";
    }

	public boolean isDynamicHeading()
	{
		return doHeading.equalsIgnoreCase("D");
	}

    public boolean doHeading()
    {
		return ( doHeading.equalsIgnoreCase("Y") ||
				 doHeading.equalsIgnoreCase("D") );
    }

    public void addLayoutField(LayoutFieldSpec fs)
        throws ParseException
    {
        checkBasicRowCol(fs);
        super.addChild(fs);
    }

    protected void checkBasicRowCol(LayoutFieldSpec fs)
        throws ParseException
    {

        /*
         * // Error check on row/col value. if ((fs.getRow() < 1) ||
         * (fs.getCol() < 1)) throw new ParseException("Row/Column must be 1 or
         * more '" + fs.getRow() + "/" + fs.getCol() + "' in pgroup: " +
         * getName());
         */
    }

    protected void checkRowCol(LayoutFieldSpec fs)
        throws ParseException
    {

        List<AbstractCodeSpec> allFields = getAllFields();
        int ncols = 1;
        if (!(layoutDesc.equals("table") || layoutDesc.equals("tab") || layoutDesc
              .equals("multi.tab")))
            ncols = getLayout().getNumColumns();
        int nfields = allFields.size();
        int nrows = (nfields / ncols) + 1;

        int row = fs.getRow();
        int col = fs.getCol();
        if ((row < 0) && (col < 0))
            return;

        checkBasicRowCol(fs);

        if (row > nrows)
            throw new ParseException("Row# (" + row + ") exceeds #rows (" + nrows + ") in pgroup: "
                                     + getName());

        if (col > ncols)
            throw new ParseException("Col# (" + col + ") exceeds #cols (" + ncols + ")in pgroup "
                                     + getName());
    }

    public void setAlign(String s)
    {
        align = s;
    }

    public void setValign(String s)
    {
        valign = s;
    }

    public String getAlign()
    {
        return align;
    }

    public String getValign()
    {
        return valign;
    }

    public void setBorderWidth(String w)
    {
        borderWidth = w;
    }

    public String getBorderWidth()
    {
        return borderWidth;
    }

    /**
     **/
    public List<AbstractCodeSpec> getAllFieldsInLayoutOrder()
        throws ParseException
    {
        return getAllFieldsInLayoutOrder(true, false);
    }

    /**
     * Gets all fields in the group (both real and layout only) and returns them
     * in a list in their layout order.
     * 
     * @param spanRadios If true, radio buttons will be spanned, if false they
     *            won't.
     * 
     */
    public List<AbstractCodeSpec> getAllFieldsInLayoutOrder(boolean spanRadios, boolean showHiddenfields)
        throws ParseException
    {
        // System.out.println("\nGet all fields for group: " + getName());

        // To get fields in layout order
        // build a sparse array of the fields that
        // have a specified row/col and then fill in
        // with fields that don't.
        List<AbstractCodeSpec> allFields = getAllFields();

        // Limit to only fields that are displayed.
        List<AbstractCodeSpec> displayFields = new ArrayList<AbstractCodeSpec>();
        for (Iterator<AbstractCodeSpec> itt = allFields.iterator(); itt.hasNext();) {
            AbstractCodeSpec s = itt.next();
            if (s instanceof FieldSpec) {
                FieldSpec fs = (FieldSpec) s;
                if (fs.isHidden() == false)
                    displayFields.add(fs);
                else if (fs.isHidden() == true && showHiddenfields == true)
                    displayFields.add(fs);
            } else
                displayFields.add(s);
        }
        allFields = displayFields;

        Map<LayoutFieldSpec, LayoutFieldSpec> usedFields = new HashMap<LayoutFieldSpec, LayoutFieldSpec>();
        int ncols = 1;
        if (!(layoutDesc.equals("table") || layoutDesc.equals("tab") || layoutDesc
              .equals("multi.tab")))
            ncols = getLayout().getNumColumns();
        int nfields = allFields.size();
        int nrows = (nfields / ncols) + 1;

        // Fill up the sparse array with specific row/col fields.
        // NOTE: The row/col technique may get screwed up by:
        // 1. fields that span more than one cell.
        // 2. fields that repeat, thus take up more than one cell.
        LayoutFieldSpec layout[][] = new LayoutFieldSpec[nrows][ncols];
        for (Iterator<AbstractCodeSpec> itt = allFields.iterator(); itt.hasNext();) {
            AbstractCodeSpec s = itt.next();
            if (s instanceof LayoutFieldSpec) {
                LayoutFieldSpec fs = (LayoutFieldSpec) s;

                checkRowCol(fs);
                if ((fs.getRow() < 0) && (fs.getCol() < 0))
                    continue;
                layout[fs.getRow() - 1][fs.getCol() - 1] = fs;
                usedFields.put(fs, fs);
            }
        }

        List<AbstractCodeSpec> fields = new ArrayList<AbstractCodeSpec>();
        List<BumpField> bumpList = new ArrayList<BumpField>();
        int count = 0;
        Iterator<AbstractCodeSpec> itt2 = allFields.iterator();
        for (int r = 0; r < nrows; r++) {
            for (int c = 0; c < ncols; c++) {
                int realRow = count / ncols;
                int realCol = count % ncols;
                // System.out.print("Real row/col[" + realRow + "][" + realCol +
                // "] ");

                // First, look on the bump list for the field.
                LayoutFieldSpec current = findBumpField(realRow, realCol, bumpList);
                if (current != null) {
                    // System.out.println(current.getName());
                    count += addLayoutField(fields, current, realRow, realCol, bumpList, spanRadios);
                    continue;
                }

                // If there is a field in the layout in this cell
                // then use it and continue.
                current = layout[r][c];
                if (current != null) {
                    // System.out.println(current.getName());
                    count += addLayoutField(fields, current, realRow, realCol, bumpList, spanRadios);
                    continue;
                }

                // Else, if there are more in the general list then
                // find one that hasn't been used yet and add it.
                while (itt2.hasNext()) {
                    AbstractCodeSpec s = itt2.next();
                    if (s instanceof LayoutFieldSpec) {
                        LayoutFieldSpec fs = (LayoutFieldSpec) s;
                        if (usedFields.get(fs) == null) {
                            // System.out.print(fs.getName());
                            count += addLayoutField(fields, fs, realRow, realCol, bumpList,
                                                    spanRadios);
                            break;
                        }
                    } else if (s instanceof PresentationGroupSpec) {
                        PresentationGroupSpec pgroup = (PresentationGroupSpec) s;

                        // System.out.print("Group: " + s.getName());

                        // If the group is merged it starts a new row, and
                        // takes up a whole row;
                        // if not then it just takes up a cell.
                        if (pgroup.getMerge()) {
                            // CAC: FIXME: Merged groups and row/col
                            // specifications don't work that well together.
                            fields.add(s);
                        } else {
                            fields.add(s);
                        }

                        count++;

                        break;
                    }
                }

                // System.out.println("");
            }
        }

		// Update the tab index of the fields in this group.
		updateTabIndex(fields);

        return fields;
    }

	/**
	   Sets tab index on each field in the layout.
	**/
	protected void updateTabIndex(List<AbstractCodeSpec> fields)
	{
		int count = 1;
		for(Iterator<AbstractCodeSpec> itt = fields.iterator(); itt.hasNext(); count++)
		{
			Object nextField = itt.next();
			if (nextField instanceof LayoutFieldSpec)
			{
				LayoutFieldSpec field = (LayoutFieldSpec)nextField;
				field.setTabIndex(count);
			}
		}
	}

    /**
     * Helper class used in the internall processing of layout a presentation
     * group.
     */
    private class BumpField
    {
        public LayoutFieldSpec field = null;
        public int row = -1;
        public int col = -1;
    }

    /**
     * Find a bumped field targeted for 'currentRow' and 'currentCol'
     */
    private LayoutFieldSpec findBumpField(int currentRow, int currentCol, List<BumpField> bumpList)
    {
        for (Iterator<BumpField> itt = bumpList.iterator(); itt.hasNext();) {
            BumpField bf = itt.next();
            if ((bf.row == currentRow) && (bf.col == currentCol))
                return bf.field;
        }
        return null;
    }

    /**
     * Helper method to add the field to the list and if it is a repeated field,
     * add it many times.
     * 
     * @param fields This list of fields to layout in order accumulated so far.
     *            This method generally will add one or more fields to this
     *            list.
     * 
     * @param lf The next field to add to the fields list (parameter 1).
     * 
     * @param currentRow The current row in the layout for field 'lf'.
     * @param currentCol The current column in the layout for field 'lf'.
     * 
     * @param bumpList A list of controls that are targeted for a specified
     *            row/col. This list contains objects of type BumpField.
     * 
     * @param spanRadios If true, radio buttons will be spanned, if false they
     *            won't.
     * 
     * @return the number of fields added; thus the number of cells in the
     *         layout taken up.
     */
    private int addLayoutField(List<AbstractCodeSpec> fields,
                               LayoutFieldSpec lf,
                               int currentRow,
                               int currentCol,
                               List<BumpField> bumpList,
                               boolean spanRadios)
        throws ParseException
    {
        // If it ins't a real field then it can't be repeated b/c
        // it doesn't have a pic size.
        if (!(lf instanceof FieldSpec)) {
            fields.add(lf);
            return 1;
        }

        // Get the picsize count.
        FieldSpec f = (FieldSpec) lf;
        PicSize ps = f.getPicSize();
        int count = ps.getCount();

        // If this is radio button group where they want one
        // radio per cell then add the next one.
        if (f instanceof RadioButtonGroupFieldSpec) {
            RadioButtonGroupFieldSpec rfs = (RadioButtonGroupFieldSpec) f;
            if (rfs.isFieldSpan() && (spanRadios == true)) {
                // Make sure there are allowable values.
                AllowableValuesSpec avsObj = rfs.getAllowableValuesSpec();
                List<AllowableValueSpec> avs = avsObj.getAllowableValues();
                if ( ! f.hasAllowableValues() )
                    throw new ParseException("Error: No allowable values specified "
                                             + "for radio button: " + rfs.getScopedId());

                // There are two options for field spanning - horizontal
                // and vertical.

                // Horizontal is easy, just add all of the
                // radio fields here.
                if (rfs.isVertical() == false) {
                    int radioCount = 0;
                    for (; radioCount < avs.size(); radioCount++) {
                        // Clone the radio button.
                        RadioButtonGroupFieldSpec nextRadio = (RadioButtonGroupFieldSpec) rfs
                            .clone();

                        nextRadio.setFieldSpanRadio(radioCount);
                        fields.add(nextRadio);
                    }
                    return radioCount;
                }

                // For vertical, add all of the
                else {
                    // Base case, we have already processed all radio's
                    // to the bump list, this was from the bumpt list so
                    // just add and continue.
                    if (rfs.getFieldSpanRadio() >= 0) {
                        fields.add(rfs);
                        return 1;
                    }

                    // Else we need to process the first radio, and add
                    // the rest to the bump list.
                    int radioCount = 0;
                    for (; radioCount < avs.size(); radioCount++) {
                        // Clone the radio button.
                        RadioButtonGroupFieldSpec nextRadio = (RadioButtonGroupFieldSpec) rfs
                            .clone();

                        nextRadio.setFieldSpanRadio(radioCount);

                        // If it is the first one add it to fields,
                        // else put it on the bump list.
                        if (radioCount == 0) {
                            fields.add(nextRadio);
                        } else {
                            BumpField bumpField = new BumpField();
                            bumpField.field = nextRadio;
                            bumpField.col = currentCol;
                            bumpField.row = currentRow + radioCount;
                            bumpList.add(bumpField);
                        }
                    }

                    return 1;
                }
            }
        }

        // If there is only one then just add the one and bail.
        if (count == 1) {
            fields.add(f);
            return 1;
        }

        // Else, we have a multiple, so add many fields.
        try {
            for (int i = 1; i <= count; i++) {
                FieldSpec newF = (FieldSpec) f.clone();

                // Change the name and label.
                newF.setLabel(newF.getLabel() + " " + i);
                newF.setName(newF.getName() + "_" + i);

                fields.add(newF);
            }
        } catch (CloneNotSupportedException e) {
            throw new ParseException("Multiple fields not yet supported for type:"
                                     + f.getClass().getName() + " field name '" + f.getName() + "'.");
        }

        return count;
    }

    /**
     * Gets the layout for this group.
     */
    public LayoutSpec getLayout()
    {
        return layout;
    }

    public String getLayoutDesc()
    {
        return layoutDesc;
    }

	/**
	   If this group is a composite group, return the
	   greatest number of columns of all of the sub-groups.
	**/
	public int getNumCompositeColumns()
	{
		int totalColumns = 1;
		if (layoutDesc.equals("composite.group"))
		{
			for(Iterator<AbstractCodeSpec> itt = getAllFields().iterator(); itt.hasNext();)
			{
				AbstractCodeSpec s = itt.next();
				if (s instanceof PresentationGroupSpec)
				{
					LayoutSpec ls = ((PresentationGroupSpec)s).getLayout();
					if ((ls != null) && (ls.getNumColumns() > totalColumns))
						totalColumns = ls.getNumColumns();
				}
			}
		}
		return totalColumns;
	}
	
    /**
     * Return true if it is a table layout, false otherwise.
     */
    public boolean isTableLayout()
    {
        return ((getNumRows() > 1) || layoutDesc.equals("table"));
    }

    public void setWidth(String w)
    {
		if ((w != null) && (w.trim().length() > 0))
			width = w;
    }

    public String getWidth()
    {
        return width;
    }

    public void setHeight(String h)
    {
        height = h;
    }

    public String getHeight()
    {
        return height;
    }

    public void setLabel(String l)
    {
        label = l;
    }

    public String getLabel()
    {
        return label;
    }

    /**
     * Should this layout be merged with its parent layout?
     * 
     * @return true if layouts should be merged, false otherwise.
     */
    public boolean getMerge()
    {
        return m_merge;
    }

    /**
     * Should this layout be merged with its parent layout?
     * 
     * @param m Pass true if layouts should be merged, false otherwise.
     */
    public void setMerge(boolean m)
    {
        m_merge = m;
    }

    /**
     * Should we swap the label and the control. False means label followed by
     * control. True means control followed by label.
     */
    public boolean getFlip()
    {
        return m_flip;
    }

    /**
     * Should we swap the label and the control. False means label followed by
     * control. True means control followed by label.
     */
    public void setFlip(boolean f)
    {
        m_flip = f;
    }

    /** Is this a collapsible group by the user **/
    public boolean isCollapsible() { return m_collapsible; }
    public void setCollapsible(boolean v) { m_collapsible = v; }

    /** Is this group at the topmost level of a modal dialog? **/
    public boolean isModalDialog() { return isModalDialog; }
    public void setModalDialog(boolean isModalDialog)
    	throws ParseException
    { 
    	if (isModalDialog)
    	{
    		if (this.getParent() == null || !(this.getParent() instanceof PageSpec))
                throw new ParseException("The attribute modal.dialog may be set to \"Y\" only for those <pgroup> elements, which are children of the <page> element; " + this.getName() + " is not a child of <page>.");
    	}
    					
    	this.isModalDialog = isModalDialog; 
    }
    
    /** Is this an element residing inside of a modal dialog? **/
    public boolean isInsideModalDialog()
    {
    	if (isModalDialog())
    		return true;
    	
    	AbstractCodeSpec parent = getParent();

    	if (parent == null)
    		return false;
    	else
    		return parent.isInsideModalDialog();
    }

    /** 
     * Use name of the first data group in this pgroup, to build the string, 
     * which will be used as the root of the id of modal dialog.
     */
    public String buildModalDialogIdRoot()
    {
    	if (hasDataGroup())
    	{
    		StringBuffer buf = new StringBuffer(nameToId(getDataGroup().getName().trim()));
   			buf.setCharAt(0, Character.toLowerCase(buf.charAt(0)));
    		return buf.toString();
    	}
    	
    	for (Iterator i = getChildren().iterator(); i.hasNext();)
    	{
    		Object child = i.next();
    		if (child instanceof PresentationGroupSpec)
    		{
    			PresentationGroupSpec pgroup = (PresentationGroupSpec) child;
    			String childName = pgroup.buildModalDialogIdRoot();
    			if (childName.length() > 0)
    				return childName;
    		}
    	}
    	
    	return "";
    }

    /**
     * The data group this pgroup references (optional).
     */
    public GroupSpec getDataGroup()
    {
        return m_dataGroup;
    }

	public boolean hasDataGroup()
	{
		return (m_dataGroup != null);
	}

	/**
	   If this pgroup is anonymous (no data group), then check the first 
	   child for conditions.
	**/
	public CustomConditionSpec getCustomHideJavaCondition()
	{
		// If there is a data group, then just use the default behavior
		if (hasDataGroup())
		{
			return super.getCustomHideJavaCondition();
		}
		else
		{
			// Check the first child that is a condition holder
			List<AbstractCodeSpec> allFields = getAllFields();
			for(Iterator<AbstractCodeSpec> itt = allFields.iterator(); itt.hasNext(); )
			{
				AbstractCodeSpec nextField = itt.next();
				if (nextField instanceof ConditionHolder)
				{
					return ((ConditionHolder)nextField).getCustomHideJavaCondition();
				}
			}
		}

		// Default to do what the super class does.
		return super.getCustomHideJavaCondition();
	}

    /**
     * The data group this pgroup references (optional).
     */
    public void setDataGroup(GroupSpec group)
    {
        m_dataGroup = group;
    }

    /**
     * The data group this pgroup references (optional).
     */
    public ComponentGroupSpec getCompGroup()
    {
        return m_compGroup;
    }

    /**
     * The data group this pgroup references (optional).
     */
    public void setCompGroup(ComponentGroupSpec group)
    {
        m_compGroup = group;
    }

    public int getTableRows()
    {
        return tableRows;
    }

    public void setTableRows(int tableRows)
    {
        this.tableRows = tableRows;
    }

    public boolean isTablePageable()
    {
        return tablePageable;
    }

    public void setTablePageable(boolean tablePageable)
    {
        this.tablePageable = tablePageable;
    }

    public String getLink()
    {
        return link;
    }

    public void setLink(String link)
    {
        this.link = link;
    }

	/**
	   Override from super class.  Get custom conditions from data group if present.
	**/
	public List<Object> getCustomConditions()
	{
	    if (m_dataGroup != null)
			return m_dataGroup.getCustomConditions();
		else
			return super.getCustomConditions();
	}
	
	/**
	 **/
	public boolean hasExistingJbo()
	{
		return hasValue(m_dataGroup.getExistingJbo());
	}

	/**
	 **/
	public boolean hasNoExistingJbo()
	{
		return !hasExistingJbo();
	}

	/**
	 * @return the onEnter
	 */
	public String getOnEnter() {
		return onEnter;
	}

	/**
	 * @param onEnter the onEnter to set
	 */
	public void setOnEnter(String onEnter) {
		this.onEnter = onEnter;
	}
	
	/**
	 * @return the onEnter
	 * @throws ParseException 
	 */
	public boolean hasOnEnter(boolean isPanelBar) throws ParseException {
		if(isPanelBar)
			return (onEnter!=null);
		else{
			if(onEnter!=null)
				throw new ParseException("group should exist in 'panel.bar' layout group for attrib 'onenter' ");
		}
		return false;
	}

	/**
	 * @return the rendered
	 */
	public String getRendered() {
		return rendered;
	}

	/**
	 * @param rendered the rendered to set
	 */
	public void setRendered(String rendered) {
		this.rendered = rendered;
	}
	
	/**
	 * @return the rendered
	 * @throws ParseException 
	 */
	public boolean hasRendered(boolean isPanelBar) throws ParseException {
		if(isPanelBar)
			return (rendered!=null);
		else{
			if(rendered!=null)
				throw new ParseException("group should exist in 'panel.bar' layout group for attrib 'rendered' ");
		}
		return false;
	}

	/**
	 * @return the onClick
	 */
	public String getOnClick() {
		return onClick;
	}

	/**
	 * @param onClick the onClick to set
	 */
	public void setOnClick(String onClick) {
		this.onClick = onClick;
	}

	/**
	 * @return the onClick
	 * @throws ParseException 
	 */
	public boolean hasOnClick(boolean isPanelBar) throws ParseException {
		if(isPanelBar)
			return (onClick!=null);
		else{
			if(onClick!=null)
				throw new ParseException("group should be a 'panel.bar' group for attrib 'onclick' ");
		}
		return false;
	}
}
