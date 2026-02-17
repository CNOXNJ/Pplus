package com.csc.fsg.life.avm.arch.service;

import org.w3c.dom.Document;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPromoteModel;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing Application/Environment export
 * services.
 */
public interface ApplicationEnvironmentExportService extends Service
{
	/**
	 * Export data in exportModel to a text file.
	 * 
	 * @param param
	 *            The run-time information
	 * 
	 * @param exportModel
	 *            The container with information selected for export.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error occurs in the course of the export
	 *                process.
	 * 
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public void exportData(ServiceParam param, ApplicationEnvironmentPromoteModel exportModel)
		throws BusinessObjectException;

	/**
	 * Export data in exportModel to an XML DOM Document.
	 * 
	 * @param param
	 *            The run-time information
	 * 
	 * @param exportModel
	 *            The container with information selected for export.
	 * 
	 * @return Document The document containing all exported data.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error occurs in the course of the export
	 *                process.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public Document buildExportDocument(ServiceParam param, ApplicationEnvironmentPromoteModel exportModel)
		throws BusinessObjectException;
}
