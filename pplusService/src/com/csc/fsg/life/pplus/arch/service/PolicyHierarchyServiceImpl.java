package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.dao.PolhierDAO;
import com.csc.fsg.life.pplus.arch.dao.PolhierDAOImpl;

@Service("policyHierarchyService")
public class PolicyHierarchyServiceImpl
	extends BusinessService
	implements PolicyHierarchyService
{
	private static final long serialVersionUID = 7568356525309543814L;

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
		throws BusinessException
	{
		
		List<PolhierModel> queryOutput = null;

		try
		{
			PolhierDAO dao = new PolhierDAOImpl(param.getUserContext());
			queryOutput = dao.selectListFromPOLHIER(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (queryOutput == null)
			queryOutput = new ArrayList<PolhierModel>();

		return queryOutput;
	}
}
