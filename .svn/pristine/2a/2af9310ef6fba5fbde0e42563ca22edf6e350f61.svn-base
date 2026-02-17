package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.csc.fsg.life.pplus.arch.bo.HieruplModel;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmNameSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmTaxIdSearchModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;

// TODO: Uncomment and complete all metadata specifications.

@ServiceMetaData (functionalId="masschanges.hierarchy.hierarchymanagement")
public interface HierarchyManagementService
	extends Service
{
	/**
	 * Value to be used be a caller to indicate the process type of
	 * <em>Replace</em>.
	 */
	public static final String PROCESS_TYPE_REPLACE = "R";

	/**
	 * Value to be used be a caller to indicate the process type of
	 * <em>Change</em>.
	 */
	public static final String PROCESS_TYPE_CHANGE = "C";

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
	 * @exception BusinessException
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List<HmTaxIdSearchModel> searchProducersByTaxId(ServiceParam param, HmTaxIdSearchModel model)
		throws BusinessException;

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
	 * @exception BusinessException
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List<HmNameSearchModel> searchProducersByName(ServiceParam param, HmNameSearchModel model)
		throws BusinessException;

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
	 * @exception BusinessException
	 */
    @ServiceMetaData (eventType="INQUIRY")
	public List<HmDownlineSearchModel> searchHierarchyDownline(ServiceParam param, HmDownlineSearchModel model)
		throws BusinessException;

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
	@ServiceMetaData (eventType="INQUIRY")
	public List<HieruplModel> searchHierarchyUpline(ServiceParam param, HiermngModel model)
		throws BusinessException;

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
	@ServiceMetaData (eventType="UPDATE")
	public List<HiermngModel> process(ServiceParam param, String processType, List<HiermngModel> allMoves)
		throws BusinessException;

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
	@ServiceMetaData (eventType="INQUIRY")
	public List<HmReportModel> getEntireHierarchyReportData(ServiceParam param, HiermngModel model)
		throws BusinessException;
}
