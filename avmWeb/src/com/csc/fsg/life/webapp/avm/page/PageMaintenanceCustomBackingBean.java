package com.csc.fsg.life.webapp.avm.page;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.model.SelectItem;

import com.csc.fsg.life.avm.arch.bo.AvailablePagesModel;
import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.avm.arch.service.ApplicationMaintenanceService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
   Basic backing bean for the PageMaintenance event.
**/
public class PageMaintenanceCustomBackingBean 
    extends PageMaintenanceBackingBean 
    implements LifeInitBean 
{	
	// the mode to use - ADD or UPDATE
	private String mode = null;
	private static String MODE_ADD = "add";
	private static String MODE_UPDATE = "update";
	
	// should the results table be refreshed?
	private boolean refreshResults = true;
	
   	/**
	   Lifecycle method used to initialize any beans prior to
	   page load.
	   @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (refreshResults)
			viewResults();
		
		if (isInitialized())
			return;
		
		super.init();
		clearSummary();		
		pageSearchOption = "I";
	}
	
	/**
	 * Fetch all pages using the given selection criteria.
	 */
	public String viewResults()
	{
		AvpageModel model = (AvpageModel)getBean("avpageModel");
		
		model.setApplKey(applicationId);
		
		if (searchText != null && searchText.trim().length() > 0) {
			if (pageSearchOption != null && pageSearchOption.equalsIgnoreCase("D")) {
				// page description
				model.setPageDesc(searchText);
			} else {
				// assume id
				model.setPageId(searchText);
			}
		}
		
		pageIndex = getPageMaintenanceService().fetchPages(buildServiceParam(), model);
		pageIndexDataClearSelectedPage();
		refreshResults = false;
		
		// refresh page
		return null;
	}
	
    /**
       Build list of choices for pageSearchOption.
       @return the list of choices.
    **/
    public List getPageSearchOptionOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "PageSearchBy", true);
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
	 * Return a flag indicating if the page is in Update mode.
	 * 
	 * @return boolean
	 */
	public boolean isUpdateMode()
	{
		return mode.equalsIgnoreCase(MODE_UPDATE);
	}
	
	public String cancel()
	{
		return "INDEX";
	}
	
	public String addPage()
	{
		// get new instance of AvailablePagesModel
		availablePagesModel = (AvailablePagesModel)getBean("availablePagesModel");
		setPageIndexSelectedRows("");
		mode = MODE_ADD;
		return "ADD";
	}
	
	public String updatePage()
	{
		availablePagesModel = getPageIndexSelectedObject();
		mode = MODE_UPDATE;
		
		return "UPDATE";
	}
	
	/**
	 * Process button was clicked, so update or insert the Page.
	 */
	public String process()
	{
		try {
			AvpageModel model = buildAvpageModel(availablePagesModel);
			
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
	 * Add a new Page.
	 * 
	 * @return String Used for navigation.
	 */
	private String add(AvpageModel model)
	{
		try	{
			getPageMaintenanceService().add(buildServiceParam(), model);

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
	 * Update the Page.
	 * 
	 * @return String Used for navigation.
	 */
	private String update(AvpageModel model)
	{
		try	{
			getPageMaintenanceService().update(buildServiceParam(), model);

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
	 * Delete the Page.
	 * 
	 * @return String Used for navigation.
	 */
	public String delete()
	{
		try	{
			AvpageModel model = buildAvpageModel(availablePagesModel);
			getPageMaintenanceService().delete(buildServiceParam(), model);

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
		setPageIndexSelectedRows("");
		
		return "INDEX";
	}
	
	/**
	 * Build an AvpageModel from an AvailablePagesModel
	 * 
	 * @param apm	AvailablePagesModel to use when building AvpageModel
	 */
	private AvpageModel buildAvpageModel(AvailablePagesModel apm)
	{
		AvpageModel model = (AvpageModel)getBean("avpageModel");
		
		model.setApplKey(apm.getApplKey());
		model.setPageDesc(apm.getPageDesc());
		model.setPageId(apm.getPageId());
		model.setPageKey(apm.getPageKey());
		model.setLstChangedBy(getUserContext().getUserId8().toUpperCase());
		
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
	   Build list of choices for availablePagesModelApplKey.
	   @return the list of choices.
	**/
	public List getAvailablePagesModelApplKeyOptions()
	{
		return getApplicationIdOptions();
	}
	
	public ApplicationMaintenanceService getApplicationMaintenanceService()
	{
		return (ApplicationMaintenanceService)getService("applicationMaintenanceService");
	}
}