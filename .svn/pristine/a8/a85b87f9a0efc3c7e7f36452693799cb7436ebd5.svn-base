package com.csc.fsg.life.webapp.avm.environment;

import java.util.*;

import javax.faces.model.*;

import org.springframework.beans.support.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.webapp.avm.common.AvmSessionData;
import com.csc.fsg.life.webapp.util.*;


/**
 * The custom bean supporting Application/Environment Maintenance pages.
 */
public class ApplicationEnvironmentMaintenanceCustomBackingBean
	extends ApplicationEnvironmentMaintenanceBackingBean
{
	private final static String PAGE_MODE_INDEX = "I";
	private final static String PAGE_MODE_ADD = "A";
	private final static String PAGE_MODE_UPDATE = "U";

	private FacesErrorUtil errorUtil = null;

	private String pageMode = null;

	private boolean isErrorReported = false;

	/**
	 * Constructor
	 */
	public ApplicationEnvironmentMaintenanceCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.environment.ApplicationEnvironmentMaintenanceCustom");
	}

	/**
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (pageMode == null || pageMode.equals(PAGE_MODE_INDEX))
		{
			if (!isErrorReported)
				inquire();
		}

		isErrorReported = false;
		if (isInitialized())
			return;

		super.init();
		establishApplicationEnvironmentSelection();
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

	/**
	 * Get value of environmentMaintenanceService.
	 * 
	 * @return    An instance of EnvironmentMaintenanceService, to be used to
	 *            access Environment-related functionality.
	 */
	public EnvironmentMaintenanceService getEnvironmentMaintenanceService()
	{
		return (EnvironmentMaintenanceService)getService("environmentMaintenanceService");
	}

	/**
	 * Build list of choices for the Application dropdown.
	 * 
	 * @return List The list of choices.
	 */
	public List getAvapenModelApplKeyOptions()
	{
		AvapplModel model = (AvapplModel) getBean("avapplModel");
		List resultList = new ArrayList();
		List applications = getApplicationMaintenanceService().getMatchingApplicationList(buildServiceParam(), model);

		if (applications == null)
			return resultList;

		resultList.add(new SelectItem("", ""));

		for (Iterator itt = applications.iterator(); itt.hasNext();)
		{
			AvapplModel avapplModel = (AvapplModel) itt.next();
			String appKey = avapplModel.getApplKey();
			String appId = avapplModel.getApplId();
			resultList.add(new SelectItem(appKey, appId));
		}

		PropertyComparator.sort(resultList, new MutableSortDefinition("label", true, true));
		return resultList;
	}

	/**
	 * Build list of choices for the Environment dropdown.
	 * 
	 * @return List The list of choices.
	 */
	public List getAvapenModelEnvrnmntKeyOptions()
	{
		AvenvModel model = (AvenvModel) getBean("avenvModel");
		List resultList = new ArrayList();
		List environments = getEnvironmentMaintenanceService().fetchEnvironments(buildServiceParam(), model);

		if (environments == null)
			return resultList;

		resultList.add(new SelectItem("", ""));

		for (Iterator itt = environments.iterator(); itt.hasNext();)
		{
			AvenvModel avenvModel = (AvenvModel) itt.next();
			String envKey = avenvModel.getEnvrnmntKey();
			String envId = avenvModel.getEnvrnmntId();
			resultList.add(new SelectItem(envKey, envId));
		}

		PropertyComparator.sort(resultList, new MutableSortDefinition("label", true, true));
		return resultList;
	}

	/**
	 * Fetch a list of Application/Environments
	 * 
	 * @return String Used for navigation.
	 */
	private String inquire()
	{
		try {
			AvapenModel model = (AvapenModel) getBean("avapenModel");
			ServiceParam param = buildServiceParam();
			avAppEnvList = getApplicationEnvironmentMaintenanceService().getMatchingApplicationEnvironmentList(param, model);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (avAppEnvList == null)
			avAppEnvList = new ArrayList();

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_INDEX";
	}

	/**
	 * Return a flag indicating whether the page is currently in the Add mode.
	 * 
	 * @return boolean
	 */
	public boolean isAddMode()
	{
		return (pageMode != null && pageMode.equals(PAGE_MODE_ADD));
	}

	/**
	 * Return a flag indicating whether to diaable process.
	 * 
	 * @return boolean
	 */
	public boolean isDeleteDisable()
	{
		if (isAddMode())
			return true;

		AvapenModel avapenModel = getAvapenModel();
		String environment = avapenModel.getEnvrnmntKey();
		AvmSessionData sessionData = (AvmSessionData)getSessionData();
		return environment.equalsIgnoreCase(BASE_ENV_KEY) && !sessionData.getAllowBaseChg();
	}

	/**
	 * Respond to a click on the Add button.
	 * 
	 * @return String Used for navigation.
	 */
	public String addApplicationEnvironment()
	{
		AvapenModel model = (AvapenModel) getBean("avapenModel");
		setAvapenModel(model);
        
        setavAppEnvListSelectedRows(null);
        
		pageMode = PAGE_MODE_ADD;
		return "APPLICATION_ENVIRONMENT_DETAIL";
	}

	/**
	 * Respond to a click on the Maintain button.
	 * 
	 * @return String Used for navigation.
	 */
	public String maintainApplicationEnvironment()
	{
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();
		if (model == null)
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("no_application_environment_selected");
			return "FAILURE";
		}

		establishApplicationEnvironmentSelection();
		setAvapenModel(model);
		pageMode = PAGE_MODE_UPDATE;
		return "APPLICATION_ENVIRONMENT_DETAIL";
	}

	/**
	 * Respond to click on the Submit button.
	 * 
	 * @return String Used for navigation.
	 */
	public String submit()
	{
		if (pageMode.equals(PAGE_MODE_ADD))
			return add();
		else if (pageMode.equals(PAGE_MODE_UPDATE))
			return update();
		else
		{
			isErrorReported = true;
			return "FAILURE";
		}
	}

	/**
	 * Add a new Application/Environment.
	 * 
	 * @return String Used for navigation.
	 */
	private String add()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			AvapenModel model = getAvapenModel();
			getApplicationEnvironmentMaintenanceService().add(param, model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e)
		{
			isErrorReported = true;
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			isErrorReported = true;
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		setavAppEnvListSelectedRows(null);
		establishApplicationEnvironmentSelection();
		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_INDEX";
	}

	/**
	 * Update an Application/Environment.
	 * 
	 * @return String Used for navigation.
	 */
	private String update()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			AvapenModel model = getAvapenModel();
			getApplicationEnvironmentMaintenanceService().update(param, model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e)
		{
			isErrorReported = true;
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			isErrorReported = true;
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		establishApplicationEnvironmentSelection();
		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_INDEX";
	}

	/**
	 * Respond to click on the Delete button.
	 * 
	 * @return String Used for navigation.
	 */
	public String delete()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			AvapenModel model = getAvapenModel();
			getApplicationEnvironmentMaintenanceService().delete(param, model);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e)
		{
			isErrorReported = true;
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			isErrorReported = true;
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		setavAppEnvListSelectedRows(null);
		establishApplicationEnvironmentSelection();
		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_INDEX";
	}

	/**
	 * Respond to click on the Cancel button.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancel()
	{
		establishApplicationEnvironmentSelection();
		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_INDEX";
	}

	/**
	 * Respond to click on the View Pages button.
	 * 
	 * @return String Used for navigation.
	 */
	public String viewPages()
	{
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();
		if (model == null)
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("no_application_environment_for_view");
			return "FAILURE";
		}
		if (!isApplicableAppSelected())
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("invalid_application_environment_for_view");
			return "FAILURE";
		}

		// remove the application environment page maintenance backing bean from
		// session
		FacesUtils.resetManagedBean("ApplicationEnvironmentPageMaintenanceBackingBean");

		establishApplicationEnvironmentSelection();
		return "VIEW_PAGES";
	}

	/**
	 * Respond to click on the Promote/Export button.
	 * 
	 * @return String Used for navigation.
	 */
	public String exportFields()
	{
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();
		if (model == null)
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("no_application_environment_for_export");
			return "FAILURE";
		}
		if (!isApplicableAppSelected())
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("invalid_application_environment_for_export");
			return "FAILURE";
		}

		establishApplicationEnvironmentSelection();
		return "PROMOTE_APPLICATION_ENVIRONMENT";
	}

	/**
	 * Respond to click on the Import button.
	 * 
	 * @return String Used for navigation.
	 */
	public String importFields()
	{
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();
		if (model == null)
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("no_application_environment_for_import");
			return "FAILURE";
		}
		if (!isApplicableAppSelected())
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("invalid_application_environment_for_import");
			return "FAILURE";
		}

		establishApplicationEnvironmentSelection();
		return "IMPORT_APPLICATION_ENVIRONMENT";
	}

	/**
	 * Return a flag indicating whether the selected row corresponds to AVM or
	 * All Applications.
	 */
	private boolean isApplicableAppSelected()
	{
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();
		if (model == null)
			return false;

		String applKey = model.getApplKey().trim();
		return (!applKey.equals(AVM_APPL_KEY) && !applKey.equals(ALL_APPL_KEY));
	}

	/**
	 * Record in User Context the current selection of Application and
	 * Environment.
	 */
	private void establishApplicationEnvironmentSelection()
	{
		UserContext context = getUserContext();
		ApplicationEnvironmentIndexModel model = getavAppEnvListSelectedObject();

		if (model == null)
		{
			context.setAvmApplicationKey(null);
			context.setAvmEnvironmentKey(null);
			clearSummary();
		}
		else
		{
			context.setAvmApplicationKey(model.getApplKey());
			context.setAvmEnvironmentKey(model.getEnvrnmntKey());
			buildSummary(model.getApplKey(), model.getEnvrnmntKey());
		}
	}
	
	/**
	* Return a flag indicating if changes to the BASE environment are allowed.
	* 
	* @return boolean
	*/
	public boolean isBaseChangeAllowed()
	{
		if (isAddMode())
			return false;
		
		AvapenModel avapenModel = getAvapenModel();
		String environment = avapenModel.getEnvrnmntKey();
		AvmSessionData sessionData = (AvmSessionData)getSessionData();

		return environment.equalsIgnoreCase(BASE_ENV_KEY) && !sessionData.getAllowBaseChg();
	} 
	
	/**
	* Return a flag indicating if changes to the app/env are allowed.
	* 
	* @return boolean
	*/
	public boolean isUpdateMode()
	{
		AvapenModel avapenModel = getAvapenModel();
		String environment = avapenModel.getEnvrnmntKey();
		if (environment != null && environment.equalsIgnoreCase(BASE_ENV_KEY))
			return true;
		
		return (!isAddMode());
	} 
}
