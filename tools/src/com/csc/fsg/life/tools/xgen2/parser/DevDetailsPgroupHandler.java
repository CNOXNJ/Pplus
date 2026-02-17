package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;
import com.csc.fsg.life.tools.xgen2.model.*;


public class DevDetailsPgroupHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public DevDetailsPgroupHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	/**
	 * @see TagHandler#handle(Element, Object)
	 **/
	public void handle(Element tag, Object userData) throws ParseException {

		TableGroupSpec tgspec = null;
		PresentationGroupSpec group = (PresentationGroupSpec)userData;

		if(!(group.getNumRows() > 1 &&
			 group.getLayoutDesc().equals("table")))
			throw new ParseException("Occurance should be more than one and Layout " +
									 "should be table to have dev.details.pgroup");


		tgspec = (TableGroupSpec)group;
		tgspec.setTableDoubleClick(getOptionalBooleanValue(tag,"table.dblclick", false));
        
        boolean tableAdd = getOptionalBooleanValue(tag,"table.add", false);
        tgspec.setTableAdd(tableAdd);
        
        // If only the "table.add" attribute is specified and it is set to "Y", 
        // both an "Add" and "Delete" button will be created.  If the "table.delete"
        // attribute is specified, use that to determine if the delete button should
        // be created.
        String tableDeleteStr = getValue(tag, "table.delete", false);
        if (tableDeleteStr == null || tableDeleteStr.equals("")) {
            if (tableAdd)
                tgspec.setTableDelete(true);
        } else {
            tgspec.setTableDelete(getOptionalBooleanValue(tag,"table.delete",false));        
        }
        
        tgspec.setTableAddMultiple(getOptionalBooleanValue(tag,"table.addMultiple", false));
        
		tgspec.setTargetTotalRow(getOptionalInt(tag, "table.target.total.row", -1));
		tgspec.setRowTabbing(getOptionalBooleanValue(tag,"table.rowTabbing",true));

		// Is sorting available, yes by default.
		tgspec.setTableSort(getOptionalBooleanValue(tag, "sort", true));

		// Is celleLayout available, no by default.
		tgspec.setCellLayout(getOptionalBooleanValue(tag, "cellBorders", false));

		// Set the initial sort column if they specified one.
		String sortCol = getOptionalValue(tag, "sortCol");
		if (sortCol != null && sortCol.trim().length() > 0)
			tgspec.setSortCol(sortCol);

		// Only set the sort direction if there is one.
		String sortDir = getValue(tag, "sortDir", false);
		if (sortDir != null)
			if (sortDir.equalsIgnoreCase("ascending"))
				tgspec.setTableSortDir(true);
			else if (sortDir.equalsIgnoreCase("descending"))
				tgspec.setTableSortDir(false);

		// Only set the selection if there is one.
		String selection = getValue(tag, "selection", false);
		if (selection != null)
			if (selection.equalsIgnoreCase("single") ||
				selection.equalsIgnoreCase("multi"))
				tgspec.setSelection(selection);

		tgspec.setSelectionEvent(getOptionalBooleanValue(tag, "use.selection.event", false)); 

		// Only set the postSelectionCallback if there is one.
		String postSelectionCallback = getValue(tag, "postSelectionCallback", false);
		if (selection != null
        &&  postSelectionCallback != null)
			tgspec.setPostSelectionCallback(postSelectionCallback);

        tgspec.setTableAddFund(getOptionalBooleanValue(tag, "table.addfund", false));
	}

}

