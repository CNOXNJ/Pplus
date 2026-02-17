package com.csc.fsg.life.webapp.avm.environment;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.avm.common.*;

// business objects
import com.csc.fsg.life.avm.arch.bo.*;



// business services
import com.csc.fsg.life.avm.arch.service.*;

/**
 * Basic backing bean for the EnvironmentMaintenance event.
 */
public class EnvironmentMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvenvModel Business Object. */
	protected AvenvModel avenvModel;
	
	/** List supporting table for object EnvironmentIndex. */
	protected List environmentIndex = new ArrayList();

	/** Presentation only field for property runningTxtFile. */
	protected boolean runningTxtFile;
	
	/** Presentation only field for property fileNetDirectory. */
	protected boolean fileNetDirectory;
	
	/** Presentation only field for property itPrintDirectory. */
	protected boolean itPrintDirectory;
	
	/** Presentation only field for property bizlinkDirectory. */
	protected boolean bizlinkDirectory;
	
	/** Presentation only field for property outputDirectory. */
	protected boolean outputDirectory;
	
	/** Presentation only field for property inputDirectory. */
	protected boolean inputDirectory;
	
	/** Presentation only field for property inputAML. */
	protected boolean inputAML;
	
	/** Presentation only field for property inputPPSDone. */
	protected boolean inputPPSDone;
	
	/** Presentation only field for property inputDSSCDone. */
	protected boolean inputDSSCDone;
	
	/** Presentation only field for property inputDSSSDone. */
	protected boolean inputDSSSDone;
	
	/** Presentation only field for property inputPPS. */
	protected boolean inputPPS;
	
	/** Presentation only field for property inputDSSC. */
	protected boolean inputDSSC;
	
	/** Presentation only field for property inputDSSS. */
	protected boolean inputDSSS;
	
	/** Presentation only field for property renameAMLFiles. */
	protected boolean renameAMLFiles;
	
	/** Presentation only field for property runningAML. */
	protected boolean runningAML;
	
	/** Presentation only field for property deleteFlag. */
	protected boolean deleteFlag;
	
	/** Presentation only field for property listFlag. */
	protected boolean listFlag;
	
	/** Presentation only field for property countFlag. */
	protected boolean countFlag;
	
	/** Presentation only field for property timerFlag. */
	protected boolean timerFlag;
	
	/** Presentation only field for property filesList. */
	protected String filesList;
	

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
		submitAuthority = checkSubmitAuthority();
		
		avenvModel = (AvenvModel)initObject(avenvModel, AvenvModel.class);

		setInitialized(true);	
	}

	/**
	 * Gets the EnvironmentMaintenanceService business service.
	 * @return The service.
	 */
	public EnvironmentMaintenanceService getEnvironmentMaintenanceService()
	{
		return (EnvironmentMaintenanceService)getService("environmentMaintenanceService");
	}

	/**
	 * Returns the AvenvModel business object.
	 * @return the AvenvModel business object.
	 * @see #setAvenvModel
	 */
	public AvenvModel getAvenvModel()
	{
		return avenvModel;
	}
	
	/**
	 * Sets the AvenvModel business object.
	 * @param avenvModel the new value for the AvenvModel business object.
	 * @see #getAvenvModel
	 */
	public void setAvenvModel(AvenvModel avenvModel)
	{
		this.avenvModel = avenvModel;
	}

	/**
	 * Returns the list of EnvironmentIndex objects. 
	 * @return the list of EnvironmentIndex objects. 
	 */
	public List getEnvironmentIndex()
	{
		return environmentIndex;
	}

	/**
	 * Returns the RunningTxtFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunningTxtFile presentation only field.
	 * @see #setRunningTxtFile
	 */
	public boolean getRunningTxtFile()
	{
		return runningTxtFile;
	}
		
	/**
	 * Sets the RunningTxtFile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunningTxtFile presentation only field.
	 * @see #getRunningTxtFile
	 */
	public void setRunningTxtFile(boolean value)
	{
		runningTxtFile = value;
	}

	/**
	 * Returns the FileNetDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FileNetDirectory presentation only field.
	 * @see #setFileNetDirectory
	 */
	public boolean getFileNetDirectory()
	{
		return fileNetDirectory;
	}
		
	/**
	 * Sets the FileNetDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FileNetDirectory presentation only field.
	 * @see #getFileNetDirectory
	 */
	public void setFileNetDirectory(boolean value)
	{
		fileNetDirectory = value;
	}

	/**
	 * Returns the ItPrintDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ItPrintDirectory presentation only field.
	 * @see #setItPrintDirectory
	 */
	public boolean getItPrintDirectory()
	{
		return itPrintDirectory;
	}
		
	/**
	 * Sets the ItPrintDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ItPrintDirectory presentation only field.
	 * @see #getItPrintDirectory
	 */
	public void setItPrintDirectory(boolean value)
	{
		itPrintDirectory = value;
	}

	/**
	 * Returns the BizlinkDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BizlinkDirectory presentation only field.
	 * @see #setBizlinkDirectory
	 */
	public boolean getBizlinkDirectory()
	{
		return bizlinkDirectory;
	}
		
	/**
	 * Sets the BizlinkDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BizlinkDirectory presentation only field.
	 * @see #getBizlinkDirectory
	 */
	public void setBizlinkDirectory(boolean value)
	{
		bizlinkDirectory = value;
	}

	/**
	 * Returns the OutputDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OutputDirectory presentation only field.
	 * @see #setOutputDirectory
	 */
	public boolean getOutputDirectory()
	{
		return outputDirectory;
	}
		
	/**
	 * Sets the OutputDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OutputDirectory presentation only field.
	 * @see #getOutputDirectory
	 */
	public void setOutputDirectory(boolean value)
	{
		outputDirectory = value;
	}

	/**
	 * Returns the InputDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputDirectory presentation only field.
	 * @see #setInputDirectory
	 */
	public boolean getInputDirectory()
	{
		return inputDirectory;
	}
		
	/**
	 * Sets the InputDirectory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputDirectory presentation only field.
	 * @see #getInputDirectory
	 */
	public void setInputDirectory(boolean value)
	{
		inputDirectory = value;
	}

	/**
	 * Returns the InputAML presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputAML presentation only field.
	 * @see #setInputAML
	 */
	public boolean getInputAML()
	{
		return inputAML;
	}
		
	/**
	 * Sets the InputAML presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputAML presentation only field.
	 * @see #getInputAML
	 */
	public void setInputAML(boolean value)
	{
		inputAML = value;
	}

	/**
	 * Returns the InputPPSDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputPPSDone presentation only field.
	 * @see #setInputPPSDone
	 */
	public boolean getInputPPSDone()
	{
		return inputPPSDone;
	}
		
	/**
	 * Sets the InputPPSDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputPPSDone presentation only field.
	 * @see #getInputPPSDone
	 */
	public void setInputPPSDone(boolean value)
	{
		inputPPSDone = value;
	}

	/**
	 * Returns the InputDSSCDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputDSSCDone presentation only field.
	 * @see #setInputDSSCDone
	 */
	public boolean getInputDSSCDone()
	{
		return inputDSSCDone;
	}
		
	/**
	 * Sets the InputDSSCDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputDSSCDone presentation only field.
	 * @see #getInputDSSCDone
	 */
	public void setInputDSSCDone(boolean value)
	{
		inputDSSCDone = value;
	}

	/**
	 * Returns the InputDSSSDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputDSSSDone presentation only field.
	 * @see #setInputDSSSDone
	 */
	public boolean getInputDSSSDone()
	{
		return inputDSSSDone;
	}
		
	/**
	 * Sets the InputDSSSDone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputDSSSDone presentation only field.
	 * @see #getInputDSSSDone
	 */
	public void setInputDSSSDone(boolean value)
	{
		inputDSSSDone = value;
	}

	/**
	 * Returns the InputPPS presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputPPS presentation only field.
	 * @see #setInputPPS
	 */
	public boolean getInputPPS()
	{
		return inputPPS;
	}
		
	/**
	 * Sets the InputPPS presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputPPS presentation only field.
	 * @see #getInputPPS
	 */
	public void setInputPPS(boolean value)
	{
		inputPPS = value;
	}

	/**
	 * Returns the InputDSSC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputDSSC presentation only field.
	 * @see #setInputDSSC
	 */
	public boolean getInputDSSC()
	{
		return inputDSSC;
	}
		
	/**
	 * Sets the InputDSSC presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputDSSC presentation only field.
	 * @see #getInputDSSC
	 */
	public void setInputDSSC(boolean value)
	{
		inputDSSC = value;
	}

	/**
	 * Returns the InputDSSS presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InputDSSS presentation only field.
	 * @see #setInputDSSS
	 */
	public boolean getInputDSSS()
	{
		return inputDSSS;
	}
		
	/**
	 * Sets the InputDSSS presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InputDSSS presentation only field.
	 * @see #getInputDSSS
	 */
	public void setInputDSSS(boolean value)
	{
		inputDSSS = value;
	}

	/**
	 * Returns the RenameAMLFiles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenameAMLFiles presentation only field.
	 * @see #setRenameAMLFiles
	 */
	public boolean getRenameAMLFiles()
	{
		return renameAMLFiles;
	}
		
	/**
	 * Sets the RenameAMLFiles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenameAMLFiles presentation only field.
	 * @see #getRenameAMLFiles
	 */
	public void setRenameAMLFiles(boolean value)
	{
		renameAMLFiles = value;
	}

	/**
	 * Returns the RunningAML presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RunningAML presentation only field.
	 * @see #setRunningAML
	 */
	public boolean getRunningAML()
	{
		return runningAML;
	}
		
	/**
	 * Sets the RunningAML presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RunningAML presentation only field.
	 * @see #getRunningAML
	 */
	public void setRunningAML(boolean value)
	{
		runningAML = value;
	}

	/**
	 * Returns the DeleteFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeleteFlag presentation only field.
	 * @see #setDeleteFlag
	 */
	public boolean getDeleteFlag()
	{
		return deleteFlag;
	}
		
	/**
	 * Sets the DeleteFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeleteFlag presentation only field.
	 * @see #getDeleteFlag
	 */
	public void setDeleteFlag(boolean value)
	{
		deleteFlag = value;
	}

	/**
	 * Returns the ListFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ListFlag presentation only field.
	 * @see #setListFlag
	 */
	public boolean getListFlag()
	{
		return listFlag;
	}
		
	/**
	 * Sets the ListFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ListFlag presentation only field.
	 * @see #getListFlag
	 */
	public void setListFlag(boolean value)
	{
		listFlag = value;
	}

	/**
	 * Returns the CountFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountFlag presentation only field.
	 * @see #setCountFlag
	 */
	public boolean getCountFlag()
	{
		return countFlag;
	}
		
	/**
	 * Sets the CountFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountFlag presentation only field.
	 * @see #getCountFlag
	 */
	public void setCountFlag(boolean value)
	{
		countFlag = value;
	}

	/**
	 * Returns the TimerFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimerFlag presentation only field.
	 * @see #setTimerFlag
	 */
	public boolean getTimerFlag()
	{
		return timerFlag;
	}
		
	/**
	 * Sets the TimerFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimerFlag presentation only field.
	 * @see #getTimerFlag
	 */
	public void setTimerFlag(boolean value)
	{
		timerFlag = value;
	}

	/**
	 * Returns the FilesList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FilesList presentation only field.
	 * @see #setFilesList
	 */
	public String getFilesList()
	{
		return filesList;
	}
		
	/**
	 * Sets the FilesList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FilesList presentation only field.
	 * @see #getFilesList
	 */
	public void setFilesList(String value)
	{
		filesList = value;
	}



	/**
	 * Selected rows for environmentIndex table.
	 */
	private String environmentIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the EnvironmentIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setEnvironmentIndexSelectedRows
	 */
	public String getEnvironmentIndexSelectedRows()
	{
		return environmentIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void environmentIndexClearSelectedRows(ActionEvent e)	
	{
		environmentIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the EnvironmentIndex table. 
	 * @param value the new selected rows.
	 * @see #getEnvironmentIndexSelectedRows
	 */
	public void setEnvironmentIndexSelectedRows(String value)
	{
		environmentIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table environmentIndex.
	 * @return the selected object from table environmentIndex.
	 */
	protected AvenvModel getEnvironmentIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getEnvironmentIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvenvModel)environmentIndexTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable environmentIndexData;
    
    public HtmlDataTable getEnvironmentIndexData()
    {
        return environmentIndexData;
    }
    
    public void setEnvironmentIndexData(HtmlDataTable environmentIndexData)
    {
        this.environmentIndexData = environmentIndexData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void environmentIndexDataClearSelectedPage()
    {
    	if (environmentIndexData != null)
    		environmentIndexData.setFirst(0);
    }
    
    private transient HtmlDataScroller environmentIndexDataScroller;
    
    public HtmlDataScroller getEnvironmentIndexDataScroller()
    {
        return environmentIndexDataScroller;
    }
    
    public void setEnvironmentIndexDataScroller(HtmlDataScroller environmentIndexDataScroller)
    {
        this.environmentIndexDataScroller = environmentIndexDataScroller;
    }
    
    /**
     *	Set the EnvironmentIndexDataScroller to the last page.
     */
    public void setEnvironmentIndexDataScrollerToLastPage()
    {
		int rows = environmentIndexDataScroller.getRows();
		int pageCount = environmentIndexDataScroller.getPageCount();
		if (pageCount > 0)
			environmentIndexData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for environmentIndex table.
	 */
	protected SortHelper environmentIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the EnvironmentIndex table.
	 * @return the SortHelper object for the EnvironmentIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEnvironmentIndexSorter()
	{
		return environmentIndexSorter;
	}
	
	/**
	 * Data model for environmentIndex table.
	 */
	protected List environmentIndexTableModel = null;

    /**
	 * Returns the data model for the environmentIndex table.
	 * @return the data model for the environmentIndex table.
	 */
	public List getEnvironmentIndexTableModel()
	{	
		List valuesBO = getEnvironmentIndex();

		// Build a new list so sorting doesn't affect business object.
		environmentIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			environmentIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		environmentIndexSorter.sort(environmentIndexTableModel);

		return environmentIndexTableModel;
	}
	

    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	@Override
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}