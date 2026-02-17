package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAO;
import com.csc.fsg.life.pplus.arch.dao.PrhiDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Prhis1DAO;
import com.csc.fsg.life.pplus.arch.dao.Prhis1DAOImpl;


@Service("productHierarchyIndexService")
public class ProductHierarchyIndexServiceImpl extends BusinessService
    implements ProductHierarchyIndexService
{

	public List<PrhiModel> selectListFromPRHI(UserContext userContext,
			PrhiModel model)throws DataAccessException {
		return getPrhiDao(userContext).selectListFromPRHI(model);
	}

	private PrhiDAO getPrhiDao(UserContext userContext) {
		return (new PrhiDAOImpl(userContext));
	}

	public List<Prhis1Model> selectListFromPRHIS1(UserContext userContext,
			Prhis1Model model)throws DataAccessException {
		return getPrhis1Dao(userContext).selectListFromPRHIS1(model);
	}

	private Prhis1DAO getPrhis1Dao(UserContext userContext) {
		return (new Prhis1DAOImpl(userContext));
	}

	public void deletePRHI(UserContext userContext, PrhiModel model)
			throws DataAccessException {
		getPrhiDao(userContext).deletePRHI(model);
		
	}

	public void deletePRHIS1(UserContext userContext,
			Prhis1Model model) throws DataAccessException {
		getPrhis1Dao(userContext).deletePRHIS1(model);
	}

	public void insertPRHI(UserContext userContext, PrhiModel model)
			throws DataAccessException {
		getPrhiDao(userContext).insertPRHI(model);
	}

	public void insertPRHIS1(UserContext userContext,
			Prhis1Model model) throws DataAccessException {
		getPrhis1Dao(userContext).insertPRHIS1(model);
	}

	public void updatePRHI(UserContext userContext, PrhiModel model)
			throws DataAccessException {
		getPrhiDao(userContext).updatePRHI(model);
	}

	public void updatePRHIS1(UserContext userContext,
			Prhis1Model model) throws DataAccessException {
		getPrhis1Dao(userContext).updatePRHIS1(model);
	}
}
