package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;

public interface AcrHindexDAO {

	public List <AcrHindexModel> selectListFromAcrHindex(AcrHindexModel model)
	throws DataAccessException;
// SHK
	public List<AcrHindexModel> heierarchyListFromAcrHindex(AcrHindexModel model) throws DataAccessException;
// SHK
}
