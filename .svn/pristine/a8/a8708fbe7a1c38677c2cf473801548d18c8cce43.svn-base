package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;

@ServiceMetaData (functionalId="producer.performance.history")
public interface ProducerHistoryService
	extends Service
{
	@ServiceMetaData (eventType="INQUIRY")
	public List<AgthistAhfs1Model> getProducerHistoryAndDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException;

	@ServiceMetaData (eventType="INQUIRY")
	public List<AgthistAhfs1Model> getProducerHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException;

	@ServiceMetaData (eventType="INQUIRY")
	public List<AgthistAhfs1Model> getDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public Ahfs1Model selectByPrimaryKeyAhfs1Model (Ahfs1Model model, UserContext context)
	throws DataAccessException;
}
