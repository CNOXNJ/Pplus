package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;

public interface LicenseLoaDAO {
	
	public List <LicenseLoaModel> selectListFromLicenseLoa(LicenseLoaModel model)
	throws DataAccessException;

}
