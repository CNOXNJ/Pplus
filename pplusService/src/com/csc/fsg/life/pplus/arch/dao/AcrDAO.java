package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.AcrModel;

/**
	Data access interface for table ACR.
**/
public interface AcrDAO
{

	/**
	 *	Query ACR by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    agentId
     *    agentProfile
     *    terminationDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByPrimaryKey(AcrModel model);
	
	/**
	 *	Query ACR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AcrModel> selectListFromACR(AcrModel model);
	
	/**
	 *	Query ACR by using the Company Code and Legay id in the given model.
	 * 
	 *  @param model The object containing Company Code and Legay id values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByCompanyCodeLegacyId(AcrModel model);

	public List<AcrModel> selectAgentProfileFromACR(AcrModel acr);
}
