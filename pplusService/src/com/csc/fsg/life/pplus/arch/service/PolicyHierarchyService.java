package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;

//TODO: Uncomment and complete all metadata specifications.

//@ServiceMetaData(functionalId = "???")
public interface PolicyHierarchyService
	extends Service
{
	/**
	 * Retrieve a list of POLHIER table rows matching values in <em>model</em>.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return A list of POLHIER table rows matching values in <em>model</em>.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<PolhierModel> getAccounts(ServiceParam param, PolhierModel model)
		throws BusinessException;
}
