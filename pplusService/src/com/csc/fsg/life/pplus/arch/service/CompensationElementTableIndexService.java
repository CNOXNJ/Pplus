package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;

@ServiceMetaData (functionalId="rules.compensation.compensationelement")
public interface CompensationElementTableIndexService extends Service
{

	@ServiceMetaData (eventType="INQUIRY")
	public List<CgrpModel> selectListFromCGRP(UserContext userContext, CgrpModel requestModel)
	throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public void insertCGRP(UserContext userContext, CgrpModel cgrp)
	throws DataAccessException;

	@ServiceMetaData (eventType="UPDATE")
	public void updateCGRP(UserContext userContext, CgrpModel cgrp)
	throws DataAccessException;

	@ServiceMetaData (eventType="DELETE")
	public void deleteCGRP(UserContext userContext, CgrpModel cgrpDel)
	throws DataAccessException;

	@ServiceMetaData (eventType="DELETE")
	public void deleteCGRPS1(UserContext userContext, Cgrps1Model cgrps1Del)
	throws DataAccessException;

	@ServiceMetaData (eventType="INQUIRY")	
	public List<Cgrps1Model> selectListFromCGRPS1(UserContext userContext,
			Cgrps1Model cgrps1)throws DataAccessException;

	@ServiceMetaData (eventType="ADD")	
	public void insertCGRPS1(UserContext userContext, Cgrps1Model cgrps1)
	throws DataAccessException;

	@ServiceMetaData (eventType="UPDATE")
	public void updateCGRPS1(UserContext userContext, Cgrps1Model cgrps1)
	throws DataAccessException;
}
