package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalClientCentricDataCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

public class CommChangeObjectService extends XgObjectService {
	protected ProducerInqChgDelService service;
	protected ProducerTemplateAddInitService inquireService;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
		// get the key data to pass as input to the service
		//InquiryRequest commKey =(InquiryRequestCopyObject)copyObject; 
		AgentPersonal agentPersonalRecord= (AgentPersonalCopyObject)copyObject;
		String AgentId =agentPersonalRecord.getAgentId();
	
		InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
		
		inquiryRequest.init(getUserContext());

		inquiryRequest.setCompanyCode(agentPersonalRecord.getCompanyCode().toUpperCase());
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(DAOUtils.getJustifiedString(AgentId.trim().toUpperCase(), 10), 10));
		inquiryRequest.init(getUserContext());
		
		AgentPersonal agentPersonal=new AgentPersonalCopyObject();
		agentPersonal= (AgentPersonal) inquireService.inquireAgent(param, inquiryRequest);
		agentPersonalRecord.setAgentId(DAOUtils.getJustifiedString(AgentId.trim().toUpperCase(), 10));
		
		AgentPersonalClientCentricData agentPersonalClientCentricData=null;
		for(int i=0;i<agentPersonalRecord.getAgentPersonalClientCentricData().size();i++)
		{
			if(agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationType().trim().length()!=0){
				agentPersonalClientCentricData= new AgentPersonalClientCentricDataCopyObject();
				agentPersonalClientCentricData.setCommunicationNum(agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationNum());
				agentPersonalClientCentricData.setCommunicationType(agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationType());
			}
		}
		/*agentPersonalClientCentricData.setCommunicationNum(agentPersonalRecord.getAgentPersonalClientCentricData().get(0).getCommunicationNum());
		agentPersonalClientCentricData.setCommunicationType(agentPersonalRecord.getAgentPersonalClientCentricData().get(0).getCommunicationNum());*/
		for(int i=0;i<agentPersonal.getAgentPersonalClientCentricData().size();i++)
		{
			if(agentPersonal.getAgentPersonalClientCentricData().get(i).getCommunicationType().equalsIgnoreCase(agentPersonalClientCentricData.getCommunicationType()))
				{
				agentPersonal.getAgentPersonalClientCentricData().remove(i);
					break;
				}
			
		}
		
		agentPersonal.getAgentPersonalClientCentricData().add(agentPersonalClientCentricData);
		agentPersonal.setCltCentCtr(new Long(agentPersonal.getAgentPersonalClientCentricData().size()));
		
		service.updateComm(param, agentPersonal);
		
		return new Object();
		
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public ProducerInqChgDelService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(ProducerInqChgDelService service) {

		this.service = service;
	}
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public ProducerTemplateAddInitService getInquireService() {

		return inquireService;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setInquireService(ProducerTemplateAddInitService service) {

		this.inquireService = service;
	}
	
}

