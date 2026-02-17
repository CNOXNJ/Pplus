package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;



@ServiceMetaData (functionalId="rules.product.productgroup")
public interface ProductGroupIndexService extends Service
{
	@ServiceMetaData (eventType="INQUIRY")
	public List<PrcgxPrhiModel> selectListFromPrcgxPrhi(UserContext userContext, PrcgxPrhiModel model)
	throws DataAccessException;

	@ServiceMetaData (eventType="DELETE")
	public void deletePRCGX(UserContext userContext, PrcgxModel model)
	throws DataAccessException;

	@ServiceMetaData (eventType="INQUIRY")
	public List<PrcgxModel> selectDistinctCompElementFromPRCGX(UserContext userContext, PrcgxModel model)
	throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public void insertPRCGX(UserContext userContext, PrcgxModel prcgxModel)
	throws DataAccessException;

}
