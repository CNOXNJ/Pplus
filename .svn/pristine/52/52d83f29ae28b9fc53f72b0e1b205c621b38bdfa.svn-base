package com.csc.fsg.life.webapp.avm.application;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.webapp.util.*;


/**
 * The custom bean supporting Application Maintenance pages.
 */
public class ApplicationMaintenanceCustomBackingBean
	extends ApplicationMaintenanceBackingBean
	implements LifeInitBean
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
	public ApplicationMaintenanceCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.application.ApplicationMaintenanceCustom");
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
		clearSummary();
	}

	/**
	 * Fetch the list of applications.
	 * 
	 * @return String Used for navigation.
	 */
	public String inquire()
	{
		try
		{
			AvapplModel model = (AvapplModel) getBean("avapplModel");
			ServiceParam param = buildServiceParam();
			avApplList = getApplicationMaintenanceService().getMatchingApplicationList(param, model);
		}
		catch (Exception e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (avApplList == null)
			avApplList = new ArrayList();

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_INDEX";
	}

	/**
	 * Respond to a click on the Add button.
	 * 
	 * @return String Used for navigation.
	 */
	public String addApplication()
	{
		AvapplModel model = (AvapplModel) getBean("avapplModel");
		setAvapplModel(model);
		setavApplListSelectedRows("");
		pageMode = PAGE_MODE_ADD;
		return "APPLICATION_DETAIL";
	}

	/**
	 * Respond to a click on the Maintain button.
	 * 
	 * @return String Used for navigation.
	 */
	public String maintainApplication()
	{
		AvapplModel model = getavApplListSelectedObject();
		if (model == null)
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("no_application_selected");
			return "FAILURE";
		}

		String appKey = model.getApplKey();
		if (appKey.equals(ALL_APPL_KEY) || appKey.equals(AVM_APPL_KEY))
		{
			isErrorReported = true;
			errorUtil.addBundleMessage("immutable_application_selected");
			return "FAILURE";
		}

		setAvapplModel(model);
		pageMode = PAGE_MODE_UPDATE;
		return "APPLICATION_DETAIL";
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
	 * Add a new Application.
	 * 
	 * @return String Used for navigation.
	 */
	private String add()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			AvapplModel model = getAvapplModel();
			getApplicationMaintenanceService().add(param, model);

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

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_INDEX";
	}

	/**
	 * Update an Application.
	 * 
	 * @return String Used for navigation.
	 */
	private String update()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			AvapplModel model = getAvapplModel();
			getApplicationMaintenanceService().update(param, model);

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

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_INDEX";
	}

	/**
	 * Respond to click on the Cancel button.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancel()
	{
		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_INDEX";
	}
}