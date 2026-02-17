package com.csc.fsg.life.pplus.sm.service;
import java.util.List;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.AgentProfileService;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileKey;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileProducerInfo;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileKeyCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentProfileProducerInfoCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/**
 * The Class AgentProfileInquiryObjectService.
 */
public class AgentProfileInquiryObjectService extends XgObjectService {

	protected AgentProfileService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		AgentProfileKey agentProfilekey =(AgentProfileKeyCopyObject)copyObject; 
		
		AgentProfileCopyObject agentProfile =(AgentProfileCopyObject)service.inquire(param, agentProfilekey);
		
		List<AgentProfileProducerInfo> agentProfileProducerInfo = agentProfile.getAgentProfileProducerInfo();
		
		for (int i=0; i<agentProfileProducerInfo.size();i++)
		{
			AgentProfileProducerInfoCopyObject agtProfileProducerInfoCpyObj =(AgentProfileProducerInfoCopyObject)agentProfileProducerInfo.get(i);
			if(agtProfileProducerInfoCpyObj.equals("")){
				agentProfileProducerInfo.remove(agtProfileProducerInfoCpyObj);
			}
		}
		return agentProfile;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentProfileService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentProfileService service) {

		this.service = service;
	}
}
