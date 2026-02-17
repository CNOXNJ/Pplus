package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;


@Service("policyAdjustmentsService")
public class PolicyAdjustmentsServiceImpl extends BusinessService
implements PolicyAdjustmentsService
{

	public PolicyAdjustmentsServiceImpl() {
		eventId = "E0205";
	}
	
	//Inquire
	public Object getPolicyHierarchy(ServiceParam param,InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0227", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("PolicyAdjustmentsService.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);
	}
	
	//Inquire
	public void updatePolicyHierarchy(ServiceParam param,PolicyHierarchyRecord policyHierarchyRecord)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0227", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyAdjustmentsService.update");
		smi.addInputObject(policyHierarchyRecord);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

	
	// Add
	public void add(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("PolicyAdjustmentsService.add");
		smi.addInputObject(agentPolicyCommissionAdjustment);
		
		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	//  Update
	public void update(ServiceParam param, AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("PolicyAdjustmentsService.update");
		smi.addInputObject(agentPolicyCommissionAdjustment);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
}
