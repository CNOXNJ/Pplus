package com.csc.fsg.life.avm.arch.dao;

import java.util.*;

import com.csc.fsg.life.avm.arch.bo.*;


public interface AvprojDAO
{
	/**
	 * Query AVPROJ by using the primary keys in the given model. Primary Keys
	 * are: projectId projectDesc applKey statusInd lstChangedBy lstChangeDate
	 * timeStamp
	 */
	public AvprojModel selectByPrimaryKey(AvprojModel model);

	/**
	 * Query AVPROJ for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 */
	public List selectListFromAVPROJ(AvprojModel model);

	/**
	 * Query joined AVPROJ and AVAPPL for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 */
	public List selectListFromAvProjAppl(ProjectIndexModel model);

	/**
	 * Insert a record into AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void insertAVPROJ(AvprojModel model);

	/**
	 * Update a record in AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void updateAVPROJ(AvprojModel model);

	/**
	 * Delete a record from AVPROJ utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object to insert.
	 */
	public void deleteAVPROJ(AvprojModel model);
}
