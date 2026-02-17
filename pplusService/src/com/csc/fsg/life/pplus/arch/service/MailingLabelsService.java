package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;



// business objects
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;



@ServiceMetaData (functionalId="reports.mailing.mailinglabels")
public interface MailingLabelsService extends Service
{
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, MailingLabelRequestAdd mailingLabelRequestAdd)
    	throws BusinessException, ServiceManagerException;
}
