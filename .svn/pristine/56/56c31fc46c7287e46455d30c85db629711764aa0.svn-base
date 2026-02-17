package com.csc.fsg.life.avm.arch.service;

import org.w3c.dom.Document;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentImportModel;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing Application/Environment import
 * services.
 */
public interface ApplicationEnvironmentImportService extends Service
{
	/**
	 * Analyse an exported Application/Environment data file, and return
	 * applicable contents.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @return ApplicationEnvironmentImportModel A view of the exported data.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if any errors should occur during the import
	 *                process.
	 */
	@ServiceMetaData (eventType="INQUIRY", transaction=true)
	public ApplicationEnvironmentImportModel reviewImport(ServiceParam param, ApplicationEnvironmentImportModel model)
		throws BusinessObjectException;

	/**
	 * Import the Application/Environment data specified in the model.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if any errors should occur during the import
	 *                process.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void importData(ServiceParam param, ApplicationEnvironmentImportModel model)
		throws BusinessObjectException;

	/**
	 * Import the Application/Environment data specified in the model.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param doc
	 *            XML DOM document, which contains the data to be imported.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if any errors should occur during the import
	 *                process.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void importData(ServiceParam param, ApplicationEnvironmentImportModel model, Document doc)
		throws BusinessObjectException;
}
