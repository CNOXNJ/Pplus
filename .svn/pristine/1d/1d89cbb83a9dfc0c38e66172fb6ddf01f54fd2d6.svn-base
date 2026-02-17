package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;


public interface ProducerAgreementQTService extends Service
{
	public void findSuperiorAgentInfo(HindexModel hindexModel,  ServiceParam param);
	
	public List<Acrs1Model> inquireACRS1(Acrs1Model model, UserContext context)
	throws DataAccessException;
}
