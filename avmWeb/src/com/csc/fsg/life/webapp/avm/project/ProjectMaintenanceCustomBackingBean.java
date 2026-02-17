package com.csc.fsg.life.webapp.avm.project;

import java.util.*;

import javax.faces.model.*;

import org.springframework.util.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * The custom bean supporting Project Maintenance pages.
 */
public class ProjectMaintenanceCustomBackingBean
	extends ProjectMaintenanceBackingBean 
    implements LifeInitBean 
{
	private String mode = null;
	private final static String MODE_ADD = "A";
	private final static String MODE_UPDATE = "U";

	private FacesErrorUtil errorUtil = null;

	// should the results table be refreshed?
	private boolean refreshResults = true;
	
	/**
	 * Constructor
	 */
	public ProjectMaintenanceCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.project.ProjectMaintenanceCustom");
	}

   	/**
	   Lifecycle method used to initialize any beans prior to
	   page load.
	   @throws BusinessException If there is an exception during initialization.
	 */
	public void init()
		throws BusinessException
	{
		if (refreshResults)
			viewResults();
		
		if (isInitialized())
			return;
		
		super.init();
		clearSummary();
		projectSearchOption = "I";
	}

	/**
	 * Fetch all project using the given selection criteria.
	 */
	public String viewResults()
	{
		ProjectIndexModel model = (ProjectIndexModel) getBean("projectIndexModel");
		if (StringUtils.hasText(applicationId))
			model.setApplKey(applicationId);
		else
			model.setApplKey(null);
		
		if (searchText != null && searchText.trim().length() > 0) {
			searchText = searchText.trim();
			if (projectSearchOption != null && projectSearchOption.equalsIgnoreCase("D"))
				model.setProjectDesc(searchText.toUpperCase());
			else
				model.setProjectId(searchText);
		}
		
		if (!viewDisabledProjects)
			model.setStatusInd("A");

		avProjectList = getProjectMaintenanceService().getMatchingProjectList(buildServiceParam(), model);
		avProjectListDataClearSelectedPage();
		refreshResults = false;
		
		// refresh page
		return null;
}
	
    /**
    Build list of choices for projectSearchOption.
    @return the list of choices.
     **/
	public List getProjectSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProjectSearchBy", true);
	}
 
	/**
	 * Return a flag indicating the page is in Add mode.
	 * 
	 * @return boolean
	 */
	public boolean isAddMode()
	{
		return mode.equalsIgnoreCase(MODE_ADD);
	}

	/**
	 * Return a flag indicating the page is in Update mode.
	 * 
	 * @return boolean
	 */
	public boolean isUpdateMode()
	{
		return mode.equalsIgnoreCase(MODE_UPDATE);
	}

	/**
	 * Respond to click on the Cancel button.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancel()
	{
		return "INDEX";
	}

	public String addProject()
	{
		// get new instance of AvailablePagesModel
		projectIndexModel = (ProjectIndexModel) getBean("projectIndexModel");
		setavProjectListSelectedRows("");
		mode = MODE_ADD;
		return "ADD";
	}
	
	public String updateProject()
	{
		projectIndexModel = getavProjectListSelectedObject();
		mode = MODE_UPDATE;
		
		return "UPDATE";
	}
	
	/**
	 * Process button was clicked, so update or insert the Project.
	 */
	public String process()
	{
		try {
			AvprojModel model = buildProjectModel(projectIndexModel);
			
			if (isUpdateMode())
				return update(model);
			else
				return add(model);
		} catch(Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		return null;
	}
	
	/**
	 * Add a new Project.
	 * 
	 * @return String Used for navigation.
	 */
	private String add(AvprojModel model)
	{
		try	{
			getProjectMaintenanceService().add(buildServiceParam(), model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		return "INDEX";
	}

	/**
	 * Update a Project.
	 * 
	 * @return String Used for navigation.
	 */
	private String update(AvprojModel model)
	{
		try {
			getProjectMaintenanceService().update(buildServiceParam(), model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		return "INDEX";
	}

	/**
	 * Delete the Project.
	 * 
	 * @return String Used for navigation.
	 */
	public String delete()
	{
		try	{
			AvprojModel model = buildProjectModel(projectIndexModel);
			getProjectMaintenanceService().delete(buildServiceParam(), model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		} catch (Exception e)	{
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		refreshResults = true;
		setavProjectListSelectedRows("");
		
		return "INDEX";
	}
	
	/**
	 * Create a new instance of AvprojModel, and fill it with data matching the
	 * currently-selected Project index row.
	 * 
	 * @param indexModel
	 *            The instance of ProjectIndexModel, holding data representing
	 *            the currently-selected row.
	 * 
	 * @return AvprojModel Project model equivalent to the selected indexModel,
	 *         and suitable for processing by Project Maintenance service.
	 */
	private AvprojModel buildProjectModel(ProjectIndexModel indexModel)
	{
		AvprojModel model = (AvprojModel) getBean("avprojModel");
		model.setProjectId(indexModel.getProjectId());
		model.setProjectDesc(indexModel.getProjectDesc());
		model.setApplKey(indexModel.getApplKey());
		model.setStatusInd(indexModel.getStatusInd());
		return model;
	}

	/**
	   Build list of choices for applicationId.
	   @return the list of choices.
	**/
	public List getApplicationIdOptions()
	{
		AvapplModel avapplModel = (AvapplModel)getBean("avapplModel");
		List applications = getApplicationMaintenanceService().getMatchingApplicationList(buildServiceParam(), avapplModel);
				
		List resultList = new ArrayList();
		if (applications == null)
			return resultList;
		
		// iterate of applications and create select items
		for (Iterator itt = applications.iterator(); itt.hasNext();) {
			AvapplModel model = (AvapplModel)itt.next();
			
			SelectItem item = new SelectItem(model.getApplKey(), model.getApplId());
			resultList.add(item);
		}
		
		return resultList;
	}

    /**
     * Build list of choices for projectIndexModelStatusInd.
     * @return the list of choices.
     */
    public List getProjectIndexModelStatusIndOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "ProjectStatus", true);
    }
	
	/**
	   Build list of choices for availablePagesModelApplKey.
	   @return the list of choices.
	**/
	public List getProjectIndexModelApplKeyOptions()
	{
		return getApplicationIdOptions();
	}
	
	/**
	 * Get value of applicationMaintenanceService.
	 * 
	 * @return    An instance of ApplicationMaintenanceService, to be used to
	 *            access Application-related functionality.
	 */
	public ApplicationMaintenanceService getApplicationMaintenanceService()
	{
		return (ApplicationMaintenanceService)getService("applicationMaintenanceService");
	}
}
