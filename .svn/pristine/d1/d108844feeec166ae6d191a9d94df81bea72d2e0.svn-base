package com.csc.fsg.life.webapp.pplus.organization;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;

/**
 * Basic backing bean for the OfficeNotepad event.
 */
public class OfficeNotepadBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "office.maintenance.officenotepad";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** NotepadMain Business Object. */
	protected NotepadMain notepadMain;
	
	/** Notepad Business Object. */
	protected Notepad notepad;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property notepadData. */
	protected String notepadData;


	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		
		notepadMain = (NotepadMain)initObject(notepadMain, NotepadMain.class);
		notepad = (Notepad)initObject(notepad, Notepad.class);

		setInitialized(true);	
	}

	/**
	 * Gets the OfficeNotepadService business service.
	 * @return The service.
	 */
	public OfficeNotepadService getOfficeNotepadService()
	{
		return (OfficeNotepadService)getService("officeNotepadService");
	}

	/**
	 * Returns the NotepadMain business object.
	 * @return the NotepadMain business object.
	 * @see #setNotepadMain
	 */
	public NotepadMain getNotepadMain()
	{
		return notepadMain;
	}
	
	/**
	 * Sets the NotepadMain business object.
	 * @param notepadMain the new value for the NotepadMain business object.
	 * @see #getNotepadMain
	 */
	public void setNotepadMain(NotepadMain notepadMain)
	{
		this.notepadMain = notepadMain;
	}

	/**
	 * Returns the Notepad business object.
	 * @return the Notepad business object.
	 * @see #setNotepad
	 */
	public Notepad getNotepad()
	{
		return notepad;
	}
	
	/**
	 * Sets the Notepad business object.
	 * @param notepad the new value for the Notepad business object.
	 * @see #getNotepad
	 */
	public void setNotepad(Notepad notepad)
	{
		this.notepad = notepad;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value)
	{
		operation = value;
	}

	/**
	 * Returns the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NotepadData presentation only field.
	 * @see #setNotepadData
	 */
	public String getNotepadData()
	{
		return notepadData;
	}
		
	/**
	 * Sets the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NotepadData presentation only field.
	 * @see #getNotepadData
	 */
	public void setNotepadData(String value)
	{
		notepadData = value;
	}



	/**
	 * Selected rows for notepadMainNotepadArea table.
	 */
	private String notepadMainNotepadAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the NotepadMainNotepadArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setNotepadMainNotepadAreaSelectedRows
	 */
	public String getNotepadMainNotepadAreaSelectedRows()
	{
		return notepadMainNotepadAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void notepadMainNotepadAreaClearSelectedRows(ActionEvent e)	
	{
		notepadMainNotepadAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the NotepadMainNotepadArea table. 
	 * @param value the new selected rows.
	 * @see #getNotepadMainNotepadAreaSelectedRows
	 */
	public void setNotepadMainNotepadAreaSelectedRows(String value)
	{
		notepadMainNotepadAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table notepadMainNotepadArea.
	 * @return the selected object from table notepadMainNotepadArea.
	 */
	protected NotepadMainNotepadArea getNotepadMainNotepadAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getNotepadMainNotepadAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (NotepadMainNotepadArea)notepadMainNotepadAreaTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for notepadMainNotepadArea table.
	 */
	protected SortHelper notepadMainNotepadAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the NotepadMainNotepadArea table.
	 * @return the SortHelper object for the NotepadMainNotepadArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getNotepadMainNotepadAreaSorter()
	{
		return notepadMainNotepadAreaSorter;
	}
	
	/**
	 * Data model for notepadMainNotepadArea table.
	 */
	protected List notepadMainNotepadAreaTableModel = null;

    /**
	 * Returns the data model for the notepadMainNotepadArea table.
	 * @return the data model for the notepadMainNotepadArea table.
	 */
	public List getNotepadMainNotepadAreaTableModel()
	{	
		List valuesBO = getNotepadMain().getNotepadMainNotepadArea();

		// Build a new list so sorting doesn't affect business object.
		notepadMainNotepadAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			notepadMainNotepadAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		notepadMainNotepadAreaSorter.sort(notepadMainNotepadAreaTableModel);

		return notepadMainNotepadAreaTableModel;
	}
	

	/**
	 * Build list of choices for notepadNoteType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getNotepadNoteTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getNotepad(), "noteType", getNotepad().getNoteType());
	}
	


	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}