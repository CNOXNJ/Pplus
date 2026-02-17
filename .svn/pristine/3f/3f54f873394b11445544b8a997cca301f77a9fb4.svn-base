package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.avm.arch.bo.AvvalPresentationModel;
import com.csc.fsg.life.avm.arch.dao.AvapplDAO;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;


public class ApplicationMaintenanceServiceImpl
	extends AvmBusinessService
	implements ApplicationMaintenanceService
{
	private final static String BASE_ENVIRONMENT_DESC_SUFFIX = " Base Environment";

	private AvapplDAO avapplDAO;
	private ApplicationEnvironmentMaintenanceService applicationEnvironmentMaintenanceService;
	private FieldMaintenanceService fieldMaintenanceService;

	/**
	 * Set value of avapplDAO.
	 * 
	 * @param avapplDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvapplDAO(AvapplDAO avapplDAO)
	{
		this.avapplDAO = avapplDAO;
	}

	/**
	 * Set value of applicationEnvironmentMaintenanceService.
	 * 
	 * @param applicationEnvironmentMaintenanceService
	 *            An instance of a Service object, to be used for maintenance of
	 *            Application/Environment.
	 */
	public void setApplicationEnvironmentMaintenanceService(ApplicationEnvironmentMaintenanceService applicationEnvironmentMaintenanceService)
	{
		this.applicationEnvironmentMaintenanceService = applicationEnvironmentMaintenanceService;
	}

	/**
	 * Set value of fieldMaintenanceService.
	 * 
	 * @param fieldMaintenanceService
	 *            An instance of a Service object, to be used for maintenance of
	 *            Application/Environment.
	 */
	public void setFieldMaintenanceService(FieldMaintenanceService fieldMaintenanceService)
	{
		this.fieldMaintenanceService = fieldMaintenanceService;
	}

	/**
	 * Fetch and return from the database all Applications, whose data matches
	 * the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Applications to be fetched.
	 * 
	 * @return List A list of Applications fetched according to input criteria.
	 */
	public List getMatchingApplicationList(ServiceParam param, AvapplModel model)
	{
		List applications = avapplDAO.selectListFromAVAPPL(model);
		return applications;
	}

	/**
	 * Fetch and return from the database the id of the application with the
	 * given key.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * @param applicationKey
	 *            the key of the application to get the id for.
	 * 
	 * @return The id of the application with the given key.
	 */
	public String getApplicationId(ServiceParam param, String applicationKey)
	{
		AvapplModel avapplModel = (AvapplModel) getBean("avapplModel");
		avapplModel.setApplKey(applicationKey);
		List results = getMatchingApplicationList(param, avapplModel);

		if (results != null && results.size() > 0)
		{
			AvapplModel model = (AvapplModel) results.get(0);
			return model.getApplId();
		}

		return null;
	}

	/**
	 * Save a new Application to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Application to be saved.
	 */
	public void add(ServiceParam param, AvapplModel avapplModel)
	{
		// Build an Application
		avapplModel.setApplKey(UniqueNumberGenerator.getUniqueNumber("AVAPPL"));
		buildLastChangedBy(param, avapplModel);
		avapplDAO.insertAVAPPL(avapplModel);

		// Link the new Application with the corresponding Base Environment
		AvapenModel avapenModel = (AvapenModel) getBean("avapenModel");
		avapenModel.setApplKey(avapplModel.getApplKey());
		avapenModel.setEnvrnmntKey(BASE_ENV_KEY);
		avapenModel.setDescription(avapplModel.getApplId() + BASE_ENVIRONMENT_DESC_SUFFIX);
		applicationEnvironmentMaintenanceService.add(param, avapenModel);

		// Build required key domains corresponding to the new Application.
		insertKeyDomain(param, avapplModel, "AVMCompany", " Company Keys", "All Companies");
		insertKeyDomain(param, avapplModel, "AVMProduct", " Product Keys", "All Products");
		insertKeyDomain(param, avapplModel, "AVMTrxCode", " Transaction Code Keys", "All Transactions");
	}

	/**
	 * Build allowable values for an entity associated with a new Application
	 * (such as Company, Product, etc.)
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param avapplModel
	 *            A model representing the new Application.
	 * 
	 * @param keyName
	 *            Name of the allowable value key.
	 * 
	 * @param keyDesc
	 *            Description corresponding to the allowable value key.
	 * 
	 * @param keyDisplay
	 *            Display label for the allowable value key.
	 */
	private void insertKeyDomain(ServiceParam param, AvapplModel avapplModel, String keyName, String keyDesc, String keyDisplay)
	{
		AvFieldIndexModel avFieldIndexModel = (AvFieldIndexModel) getBean("avFieldIndexModel");
		avFieldIndexModel.setApplKey(avapplModel.getApplKey());
		avFieldIndexModel.setEnvrnmntKey(BASE_ENV_KEY);
		avFieldIndexModel.setPageKey(ALL_PAGE_KEY);
		avFieldIndexModel.setCompanyKey(ALL_COMPANY_KEY);
		avFieldIndexModel.setProductKey(ALL_PRODUCT_KEY);
		avFieldIndexModel.setTrxCodeKey(ALL_TRX_CODE_KEY);
		avFieldIndexModel.setFieldStatus("A");
		avFieldIndexModel.setProjectId(" ");

		avFieldIndexModel.setFieldName(keyName);
		avFieldIndexModel.setFieldDesc(avapplModel.getApplId() + keyDesc);
		avFieldIndexModel.setFieldType("L");
		avFieldIndexModel.setRangeDefault(new Double(-1.0));

		List fieldValues = avFieldIndexModel.getAllowableValues();
		AvvalPresentationModel avvalModel = (AvvalPresentationModel) getBean("avvalPresentationModel");
		avvalModel.setAllvalStatus("A");
		avvalModel.setCoreValue(ALL_AVVAL_CORE_VALUE);
		avFieldIndexModel.setListDefault(ALL_AVVAL_CORE_VALUE);
		avvalModel.setDisplayValue(keyDisplay);
		avvalModel.setAllvalProject(" ");
		fieldValues.add(avvalModel);

		fieldMaintenanceService.add(param, avFieldIndexModel);
	}

	/**
	 * Update an Application in the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Application to be updated.
	 */
	public void update(ServiceParam param, AvapplModel model)
	{
		buildLastChangedBy(param, model);
		avapplDAO.updateAVAPPL(model);
	}

	/**
	 * Build contents of the last-changed-by column, using data supplied in the
	 * user context.
	 */
	private void buildLastChangedBy(ServiceParam param, AvapplModel model)
	{
		String userId = param.getUserContext().getUserId8();
		model.setLstChangedBy(userId.toUpperCase());
	}
}
