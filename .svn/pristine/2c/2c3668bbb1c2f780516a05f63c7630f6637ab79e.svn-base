package com.csc.fsg.life.webapp.avm.promotion;

import java.util.*;

import org.springframework.beans.support.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.avm.context.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.webapp.util.*;

/* Modifications: CCCV-E799 */

/**
 * The custom bean supporting Application/Environment Promote pages.
 */
public class ApplicationEnvironmentPromoteCustomBackingBean
	extends ApplicationEnvironmentPromoteBackingBean
{
	private final static String PAGE_MODE_INDEX = "I";
	private final static String PAGE_MODE_PROMOTE = "P";
	private final static String PAGE_MODE_EXPORT = "E";

	private FacesErrorUtil errorUtil = null;
	private AvmApplicationConfigBean avmApplicationConfigBean;

	private String fromEnvId = null;
	private String pageMode = null;

	public ApplicationEnvironmentPromoteCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.promotion.ApplicationEnvironmentPromoteCustom");
	}

	/**
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (pageMode != null && pageMode.equals(PAGE_MODE_PROMOTE))
			getApplicationEnvironmentPromoteModel().setExportFileName(null);

		if (isInitialized())
			return;

		super.init();

		getApplicableEnvironments();
		getFromEnvId();
		pageMode = PAGE_MODE_INDEX;
	}

	/**
	 * Set value of avmApplicationConfigBean.
	 * 
	 * @param avmApplicationConfigBean
	 *            The new value of avmApplicationConfigBean.
	 */
	public void setAvmApplicationConfigBean(AvmApplicationConfigBean avmApplicationConfigBean)
	{
		this.avmApplicationConfigBean = avmApplicationConfigBean;
	}

	/**
	 * Get value of projectMaintenanceService.
	 * 
	 * @return   The value of projectMaintenanceService.
	 */
	public ProjectMaintenanceService getProjectMaintenanceService()
	{
		return (ProjectMaintenanceService)getService("projectMaintenanceService");
	}

	/**
	 * Get value of applicationEnvironmentMaintenanceService.
	 * 
	 * @return The value of applicationEnvironmentMaintenanceService.
	 */
	public ApplicationEnvironmentMaintenanceService getApplicationEnvironmentMaintenanceService()
	{
		return (ApplicationEnvironmentMaintenanceService)getService("applicationEnvironmentMaintenanceService");
	}

	/**
	 * Get value of environmentMaintenanceService.
	 * 
	 * @return The value of environmentMaintenanceService.
	 */
	public EnvironmentMaintenanceService getEnvironmentMaintenanceService()
	{
		return (EnvironmentMaintenanceService)getService("environmentMaintenanceService");
	}

	/**
	 * Get value of applicationEnvironmentExportService.
	 * 
	 * @return The value of applicationEnvironmentExportService.
	 */
	public ApplicationEnvironmentExportService getApplicationEnvironmentExportService()
	{
		return (ApplicationEnvironmentExportService)getService("applicationEnvironmentExportService");
	}

	/**
	 * Build list of choices for promotionOption.
	 * 
	 * @return List The list of choices.
	 */
	public List getPromotionOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PromoteOption", true);
	}

	/**
	 * Build list of choices for promotionProject.
	 * 
	 * @return List The list of choices.
	 */
	public List getPromotionProjectOptions()
	{
		ProjectIndexModel model = (ProjectIndexModel) getBean("projectIndexModel");
		model.setApplKey(getUserContext().getAvmApplicationKey());
		model.setStatusInd("A");

		ServiceParam param = buildServiceParam();
		List projectList = getProjectMaintenanceService().getMatchingProjectList(param, model);
		PropertyComparator.sort(projectList, new MutableSortDefinition("projectId", true, true));

		List options = new ArrayList();
		options.add("");

		for (Iterator i = projectList.iterator(); i.hasNext();) {
			model = (ProjectIndexModel) i.next();
			options.add(model.getProjectId());
		}

		return SelectHelper.setUpSelectItem(options);
	}

	/**
	 * Build the list of potential target environments, i.e. those Environments,
	 * which are associated with the current Application.
	 */
	private void getApplicableEnvironments()
	{
		List avAppEnvList = null;
		UserContext context = getUserContext();

		try {
			AvapenModel model = (AvapenModel) getBean("avapenModel");
			ServiceParam param = buildServiceParam();

			String applKey = context.getAvmApplicationKey();
			model.setApplKey(applKey);

			avAppEnvList = getApplicationEnvironmentMaintenanceService().getMatchingApplicationEnvironmentList(param, model);
			PropertyComparator.sort(avAppEnvList, new MutableSortDefinition("envrnmntId", true, true));
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (avAppEnvList == null)
			applicationEnvironmentIndexModel = new ArrayList();
		else
			applicationEnvironmentIndexModel = avAppEnvList;

		// Remove the From environment from the list of potential To
		// environments.
		String fromEnvKey = context.getAvmEnvironmentKey();
		for (Iterator i = applicationEnvironmentIndexModel.iterator(); i.hasNext();) {
			ApplicationEnvironmentIndexModel model = (ApplicationEnvironmentIndexModel) i.next();
			if (model.getEnvrnmntKey().equals(fromEnvKey)) {
				i.remove();
				break;
			}
		}
	}

	/**
	 * Fetch the Id of the currently-selected environment.
	 */
	private void getFromEnvId()
	{
		fromEnvId = "";
		AvenvModel model = (AvenvModel) getBean("avenvModel");
		model.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());

		ServiceParam param = buildServiceParam();
		List environments = getEnvironmentMaintenanceService().fetchEnvironments(param, model);
		if (environments.size() > 0) {
			// Since the primary key was used for search, at this point there
			// should always be exacly one environment in the list.
			model = (AvenvModel) environments.get(0);
			fromEnvId = model.getEnvrnmntId();
		}
	}

	/**
	 * Respond to click on the Review Promotion button.
	 * 
	 * @return String Used for navigation.
	 */
	public String reviewPromotion()
	{
		UserContext context = getUserContext();
		String environmentKey = context.getAvmEnvironmentKey();
		if (environmentKey.equals(BASE_ENV_KEY)) {
			errorUtil.addBundleMessage("promote_from_base_not_allowed");
			return "FAILURE";
		}

		if (getApplicationEnvironmentIndexModelSelectedRows().trim().length() == 0) {
			errorUtil.addBundleMessage("promote_to_environment_not_selected");
			return "FAILURE";
		}

		String toEnvKey = getApplicationEnvironmentIndexModelSelectedObject().getEnvrnmntKey();
		if (toEnvKey.equals(BASE_ENV_KEY) && !promotionOption.equals("P")) {
			errorUtil.addBundleMessage("only_all_changes_allowed_on_promote_to_base");
			return "FAILURE";
		}

		if (promotionOption.equals("P") && promotionProject.trim().length() == 0) {
			errorUtil.addBundleMessage("project_not_selected_when_promoting_by_project");
			return "FAILURE";
		}

		if (promotionOption.equals("D") && promotionChgDate == null) {
			errorUtil.addBundleMessage("date_not_entered_when_promoting_by_date");
			return "FAILURE";
		}

		try {
			List avAppEnvList = null;
			AvapenModel model = (AvapenModel) getBean("avapenModel");
			ServiceParam param = buildServiceParam();
			String applicationKey = context.getAvmApplicationKey();
			model.setApplKey(applicationKey);
			model.setEnvrnmntKey(environmentKey);

			avAppEnvList = getApplicationEnvironmentMaintenanceService().getMatchingApplicationEnvironmentList(param, model);
			model = (ApplicationEnvironmentIndexModel) avAppEnvList.get(0);
			Date toPrmtDate = model.getToPrmtDate();
			if (promotionOption.equals("C") && toPrmtDate == null) {
				errorUtil.addBundleMessage("no_changes_since_last_promotion_because_never_promoted");
				return "FAILURE";
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		String fromPrmtEnv = getApplicationEnvironmentIndexModelSelectedObject().getFromPrmtEnvrm();
		if (promotionOption.equals("C")) {
			if (fromPrmtEnv == null || !fromPrmtEnv.equals(fromEnvId)) {
				errorUtil.addBundleMessage("no_changes_since_last_promotion_because_environment_mismatch");
				return "FAILURE";
			}
		}

		return buildReviewPage(PAGE_MODE_PROMOTE);
	}

	/**
	 * Respond to click on the Review Export button.
	 * 
	 * @return String Used for navigation.
	 */
	public String reviewExport()
	{
		List avAppEnvList = null;
		UserContext context = getUserContext();

		String environmentKey = context.getAvmEnvironmentKey();
		if (environmentKey.equals(BASE_ENV_KEY) && !promotionOption.equals("F")) {
			errorUtil.addBundleMessage("only_full_promotion_on_export_of_base");
			return "FAILURE";
		}

		try {
			AvapenModel model = (AvapenModel) getBean("avapenModel");
			ServiceParam param = buildServiceParam();
			String applicationKey = context.getAvmApplicationKey();
			model.setApplKey(applicationKey);
			model.setEnvrnmntKey(environmentKey);

			avAppEnvList = getApplicationEnvironmentMaintenanceService().getMatchingApplicationEnvironmentList(param, model);
			model = (ApplicationEnvironmentIndexModel) avAppEnvList.get(0);
			Date toPrmtDate = model.getToPrmtDate();
			if (promotionOption.equals("C") && toPrmtDate == null) {
				errorUtil.addBundleMessage("no_changes_since_last_promotion_because_never_promoted");
				return "FAILURE";
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return buildReviewPage(PAGE_MODE_EXPORT);
	}

	/**
	 * Build contents of the Promotion Review page based on the selected
	 * options.
	 * 
	 * @param targetPageMode
	 *            Page mode to be set after the Review page has been set up
	 *            successfully.
	 * 
	 * @return String Used for navigation.
	 */
	private String buildReviewPage(String targetPageMode)
	{
		ApplicationEnvironmentIndexModel selEnvironment = getApplicationEnvironmentIndexModelSelectedObject();
		UserContext context = getUserContext();
		String applicationKey = context.getAvmApplicationKey();
		String environmentKey = context.getAvmEnvironmentKey();

		ApplicationEnvironmentPromoteModel resultModel = (ApplicationEnvironmentPromoteModel) getBean("applicationEnvironmentPromoteModel");
		setApplicationEnvironmentPromoteModel(resultModel);
		resultModel.setExportLocation(avmApplicationConfigBean.getImportExportLocation());
		resultModel.setApplicationKey(applicationKey);
		resultModel.setEnvironmentKey(environmentKey);
		resultModel.setPromotionOption(promotionOption);
		resultModel.setPromotionDesc(promotionDesc);
		resultModel.setPromotionChgDate(promotionChgDate);
		resultModel.setPromotionProject(promotionProject);
		if (selEnvironment != null)
			resultModel.setToEnvironmentId(selEnvironment.getEnvrnmntId());

		try {
			AvalfldModel model = (AvalfldModel) getBean("avalfldModel");
			model.setApplKey(applicationKey);
			model.setEnvrnmntKey(environmentKey);

			if (promotionOption != null) {
				if (promotionOption.equals("P"))
					model.setFieldProject(promotionProject);
				else if (promotionOption.equals("C")) {
					List avAppEnvList = null;
					try {
						AvapenModel apenmodel = (AvapenModel) getBean("avapenModel");
						ServiceParam param = buildServiceParam();
						apenmodel.setApplKey(applicationKey);
						apenmodel.setEnvrnmntKey(environmentKey);

						avAppEnvList = getApplicationEnvironmentMaintenanceService().getMatchingApplicationEnvironmentList(param, apenmodel);
						apenmodel = (ApplicationEnvironmentIndexModel) avAppEnvList.get(0);
						model.setTimeStamp(apenmodel.getToPrmtTimestamp());
					}
					catch (Exception e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(e.getMessage());
					}
				}
				else if (promotionOption.equals("D"))
					model.setLstChangeDate(promotionChgDate);
			}

			ServiceParam param = buildServiceParam();
			List promotionFields = getApplicationEnvironmentPromoteService().getPromotionFieldsList(param, model);
			resultModel.getPromoteAvalfldModelList().addAll(promotionFields);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		pageMode = targetPageMode;
		return "REVIEW_PROMOTION";
	}

	/**
	 * Respond to click on the Export button.
	 * 
	 * @return String Used for navigation.
	 */
	public String exportValues()
	{
		String fileName = getApplicationEnvironmentPromoteModel().getExportFileName();
		if (fileName == null || fileName.trim().length() == 0) {
			errorUtil.addBundleMessage("file_name_required_for_export");
			return "FAILURE";
		}

		try {
			ServiceParam param = buildServiceParam();
			ApplicationEnvironmentPromoteModel exportModel = getApplicationEnvironmentPromoteModel();
			getApplicationEnvironmentExportService().exportData(param, exportModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		setApplicationEnvironmentIndexModelSelectedRows("");

		pageMode = PAGE_MODE_INDEX;
		return "PROMOTION_INFORMATION";
	}

	/**
	 * Respond to click on the Promote button.
	 * 
	 * @return String Used for navigation.
	 */
	public String promoteValues()
	{
		try {
			ServiceParam param = buildServiceParam();
			ApplicationEnvironmentPromoteModel promoteModel = getApplicationEnvironmentPromoteModel();
			getApplicationEnvironmentPromoteService().promoteData(param, promoteModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		setApplicationEnvironmentIndexModelSelectedRows("");

		pageMode = PAGE_MODE_INDEX;
		return "PROMOTION_INFORMATION";
	}

	/**
	 * Respond to click on the Cancel button on the Promotion Review page.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancelReview()
	{
		setApplicationEnvironmentIndexModelSelectedRows("");
		pageMode = PAGE_MODE_INDEX;
		return "PROMOTION_INFORMATION";
	}

	/**
	 * Return a flag indicating whether the page is currently in the Promote
	 * mode.
	 * 
	 * @return boolean
	 */
	public boolean isPromoteMode()
	{
		return (pageMode != null && pageMode.equals(PAGE_MODE_PROMOTE));
	}

	/**
	 * Return a flag indicating whether the page is currently in the Export
	 * mode.
	 * 
	 * @return boolean
	 */
	public boolean isExportMode()
	{
		return (pageMode != null && pageMode.equals(PAGE_MODE_EXPORT));
	}
}