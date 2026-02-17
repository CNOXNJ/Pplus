package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;


// business objects
@ServiceMetaData (functionalId="producer.maintenance.producersummary")
public interface ProducerSummaryService extends Service
{
	@ServiceMetaData (eventType="INQUIRY")
	public List<NpadModel> inquireNPAD(NpadModel model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public Object inquireProducerSummaryRecord(ServiceParam param, InquiryRequest InquiryRequest)
	throws BusinessException, ServiceManagerException;
	
}
