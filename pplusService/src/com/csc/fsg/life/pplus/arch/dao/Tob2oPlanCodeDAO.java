package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Tob2oPlanCodeModel;

/**
 * Data access interface for PlanCode values on table TOB2O.
 * SHK 01/13/2011 123460
 */
public interface Tob2oPlanCodeDAO {
	public List<Tob2oPlanCodeModel> selectPlanCodeListFromTOB2O(Tob2oPlanCodeModel model);
}
