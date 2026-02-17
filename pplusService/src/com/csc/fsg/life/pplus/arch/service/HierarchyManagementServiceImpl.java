package com.csc.fsg.life.pplus.arch.service;

import java.sql.Timestamp;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BundleMessage;
import com.csc.fsg.life.biz.exception.BundleMessageFactory;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.pplus.arch.bo.HierarchyManagementAction;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.csc.fsg.life.pplus.arch.bo.HiermngModelImpl;
import com.csc.fsg.life.pplus.arch.bo.HieruplModel;
import com.csc.fsg.life.pplus.arch.bo.HieruplModelImpl;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmNameSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModelImpl;
import com.csc.fsg.life.pplus.arch.bo.HmTaxIdSearchModel;
import com.csc.fsg.life.pplus.arch.copyobject.HierarchyManagementActionCopyObject;
import com.csc.fsg.life.pplus.arch.dao.HierarchyManagementDAO;
import com.csc.fsg.life.pplus.arch.dao.HierarchyManagementDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.HiermngDAO;
import com.csc.fsg.life.pplus.arch.dao.HiermngDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.HieruplDAO;
import com.csc.fsg.life.pplus.arch.dao.HieruplDAOImpl;

public class HierarchyManagementServiceImpl
	extends BusinessService
	implements HierarchyManagementService
{
	private static final long serialVersionUID = 7585736237234184003L;

	private static final String ACTION_CODE_PROCESS_REPLACE = "1";
	private static final String ACTION_CODE_PROCESS_CHANGE = "2";
	private static final String ACTION_CODE_UPLINE_SEARCH = "3";
	private static final String ACTION_CODE_ENTIRE_HIERARCHY_REPORT = "4";

	private static final Log log = LogFactory.getLog("com.csc.fsg");
	private static final String DOWNLINE_HIERARCHY_SEARCH_RECORD_TYPE = "CX";

	/**
	 * Setting this flag to <em>true</em> will prevent clearing of any transient
	 * data in Hierarchy Management-related database tables.
	 */
	private boolean isUiDebugMode = false;

	/**
	 * Setting this flag to <em>true</em> will cause <code>DEBUG-IND</code> of
	 * <code>CXGDOHM1</code> to be set to <code>"Y"</code> in any request
	 * submitted to Service Manager.
	 */
	private boolean isSmDebugMode = false;

	/**
	 * @return Current value of the property <em>uiDebugMode</em>.
	 */
	public boolean isUiDebugMode()
	{
		return isUiDebugMode;
	}

	/**
	 * @param isUiDebugMode
	 *        New value of the property <em>uiDebugMode</em>.
	 */
	public void setUiDebugMode(boolean isUiDebugMode)
	{
		this.isUiDebugMode = isUiDebugMode;
	}

	/**
	 * @return Current value of the property <em>smDebugMode</em>.
	 */
	public boolean isSmDebugMode()
	{
		return isSmDebugMode;
	}

	/**
	 * @param isSmDebugMode
	 *        New value of the property <em>smDebugMode</em>.
	 */
	public void setSmDebugMode(boolean isSmDebugMode)
	{
		this.isSmDebugMode = isSmDebugMode;
	}

	/**
	 * @return String representation of the property <em>uiDebugMode</em>.
	 */
	private String getSmDebugModeFlag()
	{
		return isSmDebugMode ? "Y" : "N";
	}

	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by tax id.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer names and associated information.
	 * 
	 * @exception BusinessServiceException
	 */
	public List<HmTaxIdSearchModel> searchProducersByTaxId(ServiceParam param, HmTaxIdSearchModel model)
		throws BusinessServiceException
	{
		
		List<HmTaxIdSearchModel> queryOutput = null;

		try
		{
			HierarchyManagementDAO hmDAO = new HierarchyManagementDAOImpl(param.getUserContext());
			queryOutput = hmDAO.searchProducersByTaxId(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (queryOutput == null || queryOutput.size() == 0)
			throw new BusinessServiceException("No record found");

		return queryOutput;
	}

	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by name.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer names and associated information.
	 * 
	 * @exception BusinessServiceException
	 */
	public List<HmNameSearchModel> searchProducersByName(ServiceParam param, HmNameSearchModel model)
		throws BusinessServiceException
	{
		
		List<HmNameSearchModel> queryOutput = null;

		try
		{
			HierarchyManagementDAO hmDAO = new HierarchyManagementDAOImpl(param.getUserContext());
			queryOutput = hmDAO.searchProducersByName(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return queryOutput;
	}

	/**
	 * Perform hierarchy downline search.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.<br>
	 *        The model fields, which are expected to be set when this method is
	 *        invoked include: companyCode, superiorAgentId, superiorAgtPro,
	 *        compEffectiveDate, terminationDate, and effectiveDate.
	 * 
	 * @return The list of matching hierarchy downline rows.
	 * 
	 * @exception BusinessServiceException
	 */
	public List<HmDownlineSearchModel> searchHierarchyDownline(ServiceParam param, HmDownlineSearchModel model)
		throws BusinessServiceException
	{
		model.setRecordType(DOWNLINE_HIERARCHY_SEARCH_RECORD_TYPE);

		
		List<HmDownlineSearchModel> queryOutput = null;

		try
		{
			HierarchyManagementDAO hmDAO = new HierarchyManagementDAOImpl(param.getUserContext());
			queryOutput = hmDAO.searchHierarchyDownline(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return queryOutput;
	}

	/**
	 * Perform hierarchy upline search.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.<br>
	 *        The model fields, which are expected to be set when this method is
	 *        invoked include: companyCode, agentId, agentProfile, acrTermDate,
	 *        and effectiveDate.
	 * 
	 * @return The list of matching Hierarchy Upline table rows.
	 * 
	 * @exception BusinessException
	 */
	public List<HieruplModel> searchHierarchyUpline(ServiceParam param, HiermngModel model)
		throws BusinessException
	{
		// Write search input data to HIERMNG.
		Long taskKey = buildUplineSearchInput(param, model);

		// Build service manager event input.
		HierarchyManagementAction action = new HierarchyManagementActionCopyObject();
		action.init(param.getUserContext());
		action.setActionCode(ACTION_CODE_UPLINE_SEARCH);
		action.setTaskKeyIn(taskKey);
		action.setDebugInd(getSmDebugModeFlag());

		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("HierarchyManagementService.searchHierarchyUpline");
		smi.addInputObject(action);

		try
		{
			// Invoke the event using Service Manager.
			ServiceManagerResult result = invoke(param, smi);

			// Verify that we have a result.
			@SuppressWarnings("unchecked")
			List<HierarchyManagementAction> returnObjects = result.getReturnObjects();
			if (returnObjects == null || returnObjects.size() == 0)
				throw new BusinessServiceException("No response received");

			// Process return code.
			action = returnObjects.get(0);
			String returnStatus = action.getReturnStatus();
			if (returnStatus.length() > 0)
			{
				BusinessMessage errorMessage = buildServiceManagerActionErrorMessage(action);
				throw new BusinessServiceException(errorMessage);
			}

			// Retrieve return data.
			List<HieruplModel> searchOutput = retrieveUplineSearchOutput(param, taskKey);
			return searchOutput;
		}
		finally
		{
			deleteTransientRowsFromHiermng(param, taskKey);
			deleteTransientUplineSearchRows(param, taskKey);
		}
	}

	/**
	 * Build input for the hierarchy upline search. In addition to information
	 * about the producer, whose hierarchy is to be searched, several other
	 * parameters are generated, most notable the task key, which uniquely
	 * identifies the search task at subsequent invocation of the corresponding
	 * Service Manager event.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        The encapsulated input search data.
	 * 
	 * @return The generated number representing unique task key.
	 * @exception BusinessServiceException
	 */
	private Long buildUplineSearchInput(ServiceParam param, HiermngModel model)
		throws BusinessServiceException
	{
		Long taskKey = generateTaskKey();
		model.setTaskKey(taskKey);
		model.setTaskOrder(new Integer(1));
		model.setCmpEffectiveDte(new Integer(0));
		model.setFromSupAgentId("");
		model.setFromSupAgntProf("");
		model.setToSupAgentId("");
		model.setToSupAgentProf("");
		model.setAcrTimeStamp(new Timestamp(System.currentTimeMillis()));
		model.setHindexTimeStamp(new Timestamp(System.currentTimeMillis()));
		model.setStatusCode("");
		model.setMessageArea("");

		try
		{
			HiermngDAO hiermngDao = new HiermngDAOImpl(param.getUserContext());
			hiermngDao.insertHIERMNG(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return taskKey;
	}

	/**
	 * The task accomplished by this method is two-fold:
	 * <ol>
	 * <li>Retrieve from HIERUPL all rows representing outcome of the hierarchy
	 * upline search identified by <em>taskKey</em>.</li>
	 * <li>Clean up transient data from HIERUPL by deleting all rows that have
	 * just been retrieved.</li>
	 * </ol>
	 */
	private List<HieruplModel> retrieveUplineSearchOutput(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		HieruplModel model = new HieruplModelImpl();
		model.setTaskKey(taskKey);
		List<HieruplModel> searchOutput = null;

		try
		{
			HieruplDAO dao = new HieruplDAOImpl(param.getUserContext());
			searchOutput = dao.selectTaskOutcomeFromHIERUPL(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return searchOutput;
	}

	/**
	 * Process all moves entered through the Hierarchy Management page.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param processType
	 *        Indicator used to request either change or replace of ACR data to
	 *        occur when processing a hierarchy change.<br>
	 *        The interface <em>HierarchyManagementService</em> defines
	 *        acceptable values for this parameter: PROCESS_TYPE_REPLACE, and
	 *        PROCESS_TYPE_CHANGE.
	 * 
	 * @param allMoves
	 *        A list of model objects, each representing move of one node
	 *        representing a producer, from source hierarchy tree to the target.
	 * 
	 * @return A list of rows from database table HIERMNG, matching the given
	 *         <em>taskKey</em>. Information about process result of each
	 *         hierarchy change will be extracted from this list.
	 * 
	 * @exception BusinessException
	 */
	public List<HiermngModel> process(ServiceParam param, String processType, List<HiermngModel> allMoves)
		throws BusinessException
	{
		// Write process input data to HIERMNG.
		Long taskKey = buildProcessInput(param, allMoves);

		// Build service manager event input.
		HierarchyManagementAction action = new HierarchyManagementActionCopyObject();
		action.init(param.getUserContext());

		if (processType.equals(PROCESS_TYPE_REPLACE))
			action.setActionCode(ACTION_CODE_PROCESS_REPLACE);
		else
			action.setActionCode(ACTION_CODE_PROCESS_CHANGE);

		action.setTaskKeyIn(taskKey);
		action.setDebugInd(getSmDebugModeFlag());

		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("HierarchyManagementService.process");
		smi.addInputObject(action);

		try
		{
			// Invoke the event using Service Manager.
			ServiceManagerResult result = invoke(param, smi);

			// Verify that we have a result.
			@SuppressWarnings("unchecked")
			List<HierarchyManagementAction> returnObjects = result.getReturnObjects();
			if (returnObjects == null || returnObjects.size() == 0)
				throw new BusinessServiceException("No response received");

			List<HiermngModel> processStatusReport = buildProcessStatusReport(param, taskKey);
			return processStatusReport;
		}
		finally
		{
			deleteTransientRowsFromHiermng(param, taskKey);
		}
	}

	/**
	 * Build input for the process request.<br>
	 * One of the tasks performed in this methid is generation of task key,
	 * which uniquely identifies the process task at subsequent invocation of
	 * the corresponding Service Manager event. This task key is then returned
	 * to the caller.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param allMoves
	 *        List of all moves, which are to be processed.
	 * 
	 * @return The generated number representing unique task key.
	 * @exception BusinessServiceException
	 */
	private Long buildProcessInput(ServiceParam param, List<HiermngModel> allMoves)
		throws BusinessServiceException
	{
		Long taskKey = generateTaskKey();

		for (HiermngModel move : allMoves)
		{
			move.setTaskKey(taskKey);
			move.setStatusCode("");
			move.setMessageArea("");
		}

		try
		{
			HiermngDAO hiermngDao = new HiermngDAOImpl(param.getUserContext());
			hiermngDao.batchInsertHIERMNG(allMoves);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return taskKey;
	}

	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param taskKey
	 *        Key used to identify all hierarchy changes submitted in the
	 *        current request.
	 * 
	 * @return A list of rows from database table HIERMNG, matching the given
	 *         <em>taskKey</em>. Information about process result of each
	 *         hierarchy change will be extracted from this list.
	 */
	private List<HiermngModel> buildProcessStatusReport(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		List<HiermngModel> statusReport = null;
		HiermngModel model = new HiermngModelImpl();
		model.setTaskKey(taskKey);

		try
		{
			HiermngDAO hiermngDao = new HiermngDAOImpl(param.getUserContext());
			statusReport = hiermngDao.selectListFromHIERMNG(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return statusReport;
	}

	/**
	 * Build and return data used to print Entire Hierarchy report.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching rows from the report tables.
	 * 
	 * @exception BusinessException
	 */
	public List<HmReportModel> getEntireHierarchyReportData(ServiceParam param, HiermngModel model)
		throws BusinessException
	{
		// Write report input data to HIERMNG.
		Long taskKey = buildEntireHierarchyReportInput(param, model);

		// Build service manager event input.
		HierarchyManagementAction action = new HierarchyManagementActionCopyObject();
		action.init(param.getUserContext());
		action.setActionCode(ACTION_CODE_ENTIRE_HIERARCHY_REPORT);
		action.setTaskKeyIn(taskKey);
		action.setDebugInd(getSmDebugModeFlag());

		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("HierarchyManagementService.entireHierarchyReport");
		smi.addInputObject(action);

		try
		{
			// Invoke the event using Service Manager.
			ServiceManagerResult result = invoke(param, smi);

			// Verify that we have a result.
			@SuppressWarnings("unchecked")
			List<HierarchyManagementAction> returnObjects = result.getReturnObjects();
			if (returnObjects == null || returnObjects.size() == 0)
				throw new BusinessServiceException("No response received");

			// Process return code.
			action = returnObjects.get(0);
			String returnStatus = action.getReturnStatus();
			if (returnStatus.length() > 0)
			{
				BusinessMessage errorMessage = buildServiceManagerActionErrorMessage(action);
				throw new BusinessServiceException(errorMessage);
			}

			// Retrieve return data.
			List<HmReportModel> searchOutput = retrieveEntireHierarchyReportOutput(param, taskKey);
			return searchOutput;
		}
		finally
		{
			deleteTransientRowsFromHiermng(param, taskKey);
			deleteTransientPrintOutput(param, taskKey);
		}
	}

	/**
	 * Build input for generation of the entire hierarchy report. In addition to
	 * information about the producer, whose hierarchy is to be searched,
	 * several other parameters are generated, most notable the task key, which
	 * uniquely identifies the search task at subsequent invocation of the
	 * corresponding Service Manager event.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        The encapsulated input search data.
	 * 
	 * @return The generated number representing unique task key.
	 * @exception BusinessServiceException
	 */
	private Long buildEntireHierarchyReportInput(ServiceParam param, HiermngModel model)
		throws BusinessServiceException
	{
		Long taskKey = generateTaskKey();
		model.setTaskKey(taskKey);
		model.setTaskOrder(new Integer(1));
		model.setCmpEffectiveDte(new Integer(0));
		model.setFromSupAgentId("");
		model.setFromSupAgntProf("");
		model.setToSupAgentId("");
		model.setToSupAgentProf("");
		model.setAcrTimeStamp(new Timestamp(System.currentTimeMillis()));
		model.setHindexTimeStamp(new Timestamp(System.currentTimeMillis()));
		model.setStatusCode("");
		model.setMessageArea("");

		try
		{
			HiermngDAO hiermngDao = new HiermngDAOImpl(param.getUserContext());
			hiermngDao.insertHIERMNG(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return taskKey;
	}

	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param taskKey
	 *        Key used to identify all hierarchy changes submitted in the
	 *        current request.
	 * 
	 * @return Generated data matching the given <em>taskKey</em>, which will be
	 *         used to generate the entire hierarchy report.
	 * 
	 * @exception BusinessServiceException
	 */
	private List<HmReportModel> retrieveEntireHierarchyReportOutput(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		HmReportModel model = new HmReportModelImpl();
		model.setTaskKey(taskKey);
		List<HmReportModel> reportOutput = null;

		try
		{
			HierarchyManagementDAO dao = new HierarchyManagementDAOImpl(param.getUserContext());
			reportOutput = dao.selectEntireHierarchyReportOutput(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return reportOutput;
	}

	/**
	 * Build an error message suitable for display to the end user, with message
	 * indicating type of exception, which has been reported by Service Manager
	 * in the given <em>action</em>.<br>
	 * If no error condition is detected, this method will return a null value.
	 * 
	 * @param action
	 *        Data returned from Service Manager.
	 * 
	 * @return An instance of <em>BusinessMessage</em>, indicating the error
	 *         condition.
	 */
	private BusinessMessage buildServiceManagerActionErrorMessage(HierarchyManagementAction action)
	{
		// No message returned unless an error has occurred.
		if (action.getReturnStatus().length() == 0)
			return null;

		// Log the error condition.
		StringBuffer buf = new StringBuffer("\n\tHierarchy Management Service Manager action failure:");
		buf.append("\n\t\tReturn Status=");
		buf.append(action.getReturnStatus());
		buf.append(",\n\t\tError Count=");
		buf.append(String.valueOf(action.getErrorCount()));
		buf.append(",\n\t\tSuccess Count=");
		buf.append(String.valueOf(action.getSuccessCount()));
		buf.append(",\n\t\tReturn SQL Code=");
		buf.append(String.valueOf(action.getReturnSqlcode()));
		buf.append(",\n\t\tReturn Error Code=");
		buf.append(action.getReturnErrorCode());
		log.info(buf);

		// Create a message suitable for display to the user.
		String errorCode = action.getReturnErrorCode();
		BundleMessageFactory messageFactory = new BundleMessageFactory("com.csc.fsg.life.pplus.arch.service.HierarchyManagementService");
		BundleMessage message = null;

		if (errorCode.equalsIgnoreCase("E001"))
			message = messageFactory.getBundleMessage("service_error_E001");
		else if (errorCode.equalsIgnoreCase("E002"))
			message = messageFactory.getBundleMessage("service_error_E002");
		else if (errorCode.equalsIgnoreCase("E003"))
			message = messageFactory.getBundleMessage("service_error_E003");
		else if (errorCode.equalsIgnoreCase("E004"))
			message = messageFactory.getBundleMessage("service_error_E004");
		else if (errorCode.equalsIgnoreCase("E005"))
			message = messageFactory.getBundleMessage("service_error_E005");
		else
			message = messageFactory.getBundleMessage("service_error_other");

		return message;
	}

	/**
	 * Generate a new unique task key, to be used for communication with the
	 * Service Manager.
	 * 
	 * @return The value of the new task key.
	 */
	private Long generateTaskKey()
	{
		return new Long(UniqueNumberGenerator.getUniqueNumber());
	}

	/**
	 * Delete from HIERMNG rows indicated by contents of <em>model</em>.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 * 
	 * @exception BusinessServiceException
	 */
	private void deleteTransientRowsFromHiermng(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		if (isUiDebugMode)
			return;

		try
		{
			HiermngModel model = new HiermngModelImpl();
			model.setTaskKey(taskKey);

			HiermngDAO hiermngDao = new HiermngDAOImpl(param.getUserContext());
			hiermngDao.deleteFromHIERMNG(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	}

	/**
	 * Delete from HIERUPL rows corresponding to the hierarchy upline search
	 * indicated by contents of <em>model</em>.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 * 
	 * @exception BusinessServiceException
	 */
	private void deleteTransientUplineSearchRows(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		if (isUiDebugMode)
			return;

		try
		{
			HieruplModel model = new HieruplModelImpl();
			model.setTaskKey(taskKey);

			HieruplDAO hieruplDao = new HieruplDAOImpl(param.getUserContext());
			hieruplDao.deleteFromHIERUPL(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	}

	/**
	 * Delete from PRTSUB and PRTSUP rows corresponding to the entire hierarchy
	 * report indicated by contents of <em>model</em>.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 * 
	 * @exception BusinessServiceException
	 */
	private void deleteTransientPrintOutput(ServiceParam param, Long taskKey)
		throws BusinessServiceException
	{
		if (isUiDebugMode)
			return;

		try
		{
			HmReportModel model = new HmReportModelImpl();
			model.setTaskKey(taskKey);

			HierarchyManagementDAO hierarchyManagementDao = new HierarchyManagementDAOImpl(param.getUserContext());
			hierarchyManagementDao.deleteReportTransientData(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	}
}
