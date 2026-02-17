package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;

@ServiceMetaData (functionalId="rules.product.producthierarchy")
public interface ProductHierarchyIndexService extends Service
{

	@ServiceMetaData (eventType="INQUIRY")
	public List<PrhiModel> selectListFromPRHI(UserContext userContext,
			PrhiModel model)throws DataAccessException;

	@ServiceMetaData (eventType="INQUIRY")
	public List<Prhis1Model> selectListFromPRHIS1(UserContext userContext,
			Prhis1Model model)throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public void insertPRHI(UserContext userContext, PrhiModel prhiModel)
	throws DataAccessException;

	@ServiceMetaData (eventType="UPDATE")
	public void updatePRHI(UserContext userContext, PrhiModel prhiModel)
	throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public void insertPRHIS1(UserContext userContext,
			Prhis1Model prhis1TempModel)throws DataAccessException;

	@ServiceMetaData (eventType="UPDATE")
	public void updatePRHIS1(UserContext userContext,
			Prhis1Model prhis1TempModel)throws DataAccessException;

	@ServiceMetaData (eventType="DELETE")
	public void deletePRHIS1(UserContext userContext,
			Prhis1Model prhis1TempModel)throws DataAccessException;

	@ServiceMetaData (eventType="DELETE")
	public void deletePRHI(UserContext userContext, PrhiModel prhiModel)
	throws DataAccessException;
}
