package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAO;
import com.csc.fsg.life.pplus.arch.dao.CgrpDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Cgrps1DAO;
import com.csc.fsg.life.pplus.arch.dao.Cgrps1DAOImpl;



@Service("compensationElementTableIndexService")
public class CompensationElementTableIndexServiceImpl extends BusinessService
    implements CompensationElementTableIndexService
{

	public List<CgrpModel> selectListFromCGRP(UserContext userContext,
			CgrpModel requestModel) throws DataAccessException{
		return getCgrpDao(userContext).selectListFromCGRP(requestModel);
	}

	public void deleteCGRP(UserContext userContext, CgrpModel model)
			throws DataAccessException {
		getCgrpDao(userContext).deleteCGRP(model);
	}

	public void deleteCGRPS1(UserContext userContext, Cgrps1Model model)
			throws DataAccessException {
		getCgrps1Dao(userContext).deleteCGRPS1(model);
	}

	public void insertCGRP(UserContext userContext, CgrpModel model)
			throws DataAccessException {
		getCgrpDao(userContext).insertCGRP(model);
	}

	public List<Cgrps1Model> selectListFromCGRPS1(UserContext userContext,
			Cgrps1Model model) throws DataAccessException {
		return getCgrps1Dao(userContext).selectListFromCGRPS1(model);
	}

	public void updateCGRP(UserContext userContext, CgrpModel model)
			throws DataAccessException {
		getCgrpDao(userContext).updateCGRP(model);
	}

	private CgrpDAO getCgrpDao(UserContext userContext) {
		return (new CgrpDAOImpl(userContext));
	}

	private Cgrps1DAO getCgrps1Dao(UserContext userContext) {
		return (new Cgrps1DAOImpl(userContext));
	}

	public void insertCGRPS1(UserContext userContext, Cgrps1Model cgrps1)
			throws DataAccessException {
		getCgrps1Dao(userContext).insertCGRPS1(cgrps1);
	}

	public void updateCGRPS1(UserContext userContext, Cgrps1Model cgrps1)
			throws DataAccessException {
		getCgrps1Dao(userContext).updateCGRPS1(cgrps1);
	}
}
