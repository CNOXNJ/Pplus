package com.csc.fsg.life.avm.arch.service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.w3c.dom.Document;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentImportModel;
import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPromoteModel;
import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldModel;
import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.avm.arch.bo.AvrngModel;
import com.csc.fsg.life.avm.arch.bo.AvvalModel;
import com.csc.fsg.life.avm.arch.dao.AvalfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvapenDAO;
import com.csc.fsg.life.avm.arch.dao.AvenvDAO;
import com.csc.fsg.life.avm.arch.dao.AvfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvrngDAO;
import com.csc.fsg.life.avm.arch.dao.AvvalDAO;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.service.ServiceParam;

/* Modifications: CCCV-E799 */

public class ApplicationEnvironmentPromoteServiceImpl
	extends AvmBusinessService
	implements ApplicationEnvironmentPromoteService
{
	private AvenvDAO avenvDAO;
	private AvfldDAO avfldDAO;
	private AvalfldDAO avalfldDAO;
	private AvvalDAO avvalDAO;
	private AvrngDAO avrngDAO;
	private AvapenDAO avapenDAO;

	private ApplicationEnvironmentExportService applicationEnvironmentExportService;
	private ApplicationEnvironmentImportService applicationEnvironmentImportService;

	/**
	 * Set value of avenvDAO.
	 * 
	 * @param avenvDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvenvDAO(AvenvDAO avenvDAO)
	{
		this.avenvDAO = avenvDAO;
	}

	/**
	 * Set value of avfldDAO.
	 * 
	 * @param avfldDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvfldDAO(AvfldDAO avfldDAO)
	{
		this.avfldDAO = avfldDAO;
	}

	/**
	 * Set value of avalfldDAO.
	 * 
	 * @param avalfldDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvalfldDAO(AvalfldDAO avalfldDAO)
	{
		this.avalfldDAO = avalfldDAO;
	}

	/**
	 * Set value of avvalDAO.
	 * 
	 * @param avvalDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvvalDAO(AvvalDAO avvalDAO)
	{
		this.avvalDAO = avvalDAO;
	}

	/**
	 * Set value of avrngDAO.
	 * 
	 * @param avrngDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvrngDAO(AvrngDAO avrngDAO)
	{
		this.avrngDAO = avrngDAO;
	}

	/**
	 * @param avapenDAO
	 *            An instance of AvapenDAO.
	 */
	public void setAvapenDAO(AvapenDAO avapenDAO) {
		this.avapenDAO = avapenDAO;
	}

	/**
	 * Set value of applicationEnvironmentExportService.
	 * 
	 * @param applicationEnvironmentExportService
	 *            An instance of a service object, used for building
	 *            representation of data to be promoted.
	 */
	public void setApplicationEnvironmentExportService(ApplicationEnvironmentExportService applicationEnvironmentExportService)
	{
		this.applicationEnvironmentExportService = applicationEnvironmentExportService;
	}

	/**
	 * Set value of applicationEnvironmentImportService.
	 * 
	 * @param applicationEnvironmentImportService
	 *            An instance of a service object, used for importing data into
	 *            the target environment.
	 */
	public void setApplicationEnvironmentImportService(ApplicationEnvironmentImportService applicationEnvironmentImportService)
	{
		this.applicationEnvironmentImportService = applicationEnvironmentImportService;
	}

	/**
	 * Fetch and return from the database all Available Fields, whose data
	 * matches the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Applications to be fetched.
	 * 
	 * @return List A list of Available Fields fetched according to input
	 *         criteria.
	 */
	public List getPromotionFieldsList(ServiceParam param, AvalfldModel model)
	{
		List avalFields = avalfldDAO.fetchPromotionFields(model);
		return avalFields;
	}

	/**
	 * Promote an Application/Environment data, as indicated in promoteModel.
	 * 
	 * @param param
	 *            The run-time information
	 * 
	 * @param promoteModel
	 *            The container with information selected for promotion.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error occurs in the course of the promotion
	 *                process.
	 */
	public void promoteData(ServiceParam param, ApplicationEnvironmentPromoteModel promoteModel)
		throws BusinessObjectException
	{
		// Perform the promotion as a combination of export immediately followed
		// by import.
		Document promoteDataDoc = applicationEnvironmentExportService.buildExportDocument(param, promoteModel);
		ApplicationEnvironmentImportModel importModel = buildImportModel(promoteModel);
		applicationEnvironmentImportService.importData(param, importModel, promoteDataDoc);

		// For promotions to Base environment, delete duplicate data.
		if (importModel.getEnvironmentKey().equals(BASE_ENV_KEY))
			deleteFieldsInSourceEnvironments(importModel);
		
		// Record the promotion to information
		String userId = param.getUserContext().getUserId8().toUpperCase();
		recordPromotionOccurrence(param, promoteModel, importModel, userId);
	}

	/**
	 * Build an instance of ApplicationEnvironmentImportModel, which will be
	 * used to drive the Import part of this promotion.
	 * 
	 * @param promoteModel
	 *            The model used as a source of data to populate new import
	 *            model.
	 * 
	 * @return ApplicationEnvironmentImportModel New instance of the import
	 *         model.
	 */
	private ApplicationEnvironmentImportModel buildImportModel(ApplicationEnvironmentPromoteModel promoteModel)
	{
		ApplicationEnvironmentImportModel importModel = (ApplicationEnvironmentImportModel) getBean("applicationEnvironmentImportModel");

		importModel.setApplicationKey(promoteModel.getApplicationKey());
		importModel.setExportOption(promoteModel.getPromotionOption());
		importModel.setExportDesc(promoteModel.getPromotionDesc());
		importModel.setExportChgDate(promoteModel.getPromotionChgDate());
		importModel.setExportProject(promoteModel.getPromotionProject());
		importModel.getPromoteAvalfldModelList().addAll(promoteModel.getPromoteAvalfldModelList());

		String environmentId = fetchEnvironmentId(promoteModel.getEnvironmentKey());
		importModel.setFromEnvironmentId(environmentId);

		String environmentKey = fetchEnvironmentKey(promoteModel.getToEnvironmentId());
		importModel.setEnvironmentKey(environmentKey);

		return importModel;
	}

	/**
	 * Translate Environment Key to the corresponding Environment ID.
	 */
	private String fetchEnvironmentId(String environmentKey)
	{
		AvenvModel model = (AvenvModel) getBean("avenvModel");
		model.setEnvrnmntKey(environmentKey);
		model = avenvDAO.selectByPrimaryKey(model);
		return model.getEnvrnmntId();
	}

	/**
	 * Translate Environment ID to the corresponding Environment Key.
	 */
	private String fetchEnvironmentKey(String environmentId)
	{
		AvenvModel model = (AvenvModel) getBean("avenvModel");
		model.setEnvrnmntId(environmentId);
		List modelList = avenvDAO.selectListFromAVENV(model);

		if (modelList.size() > 0)
		{
			model = (AvenvModel) modelList.get(0);
			return model.getEnvrnmntKey();
		}
		else
		{
			return null;
		}
	}

	/**
	 * Delete field-related data in the source environment.
	 * 
	 * @param importModel
	 *            Container with parameters defining the flow of the import side
	 *            of the promotion.
	 */
	private void deleteFieldsInSourceEnvironments(ApplicationEnvironmentImportModel importModel)
	{
		for (Iterator i = importModel.getPromoteAvalfldModelList().iterator(); i.hasNext();)
		{
			AvalfldModel avalfldModel = (AvalfldModel) i.next();
			String fieldKey = avalfldModel.getFieldKey();

			// Delete matching AVVAL rows
			AvvalModel avvalModel = (AvvalModel) getBean("avvalModel");
			avvalModel.setFieldKey(fieldKey);
			deleteAvvalRows(avvalModel);

			// Delete matching AVRNG rows
			AvrngModel avrngModel = (AvrngModel) getBean("avrngModel");
			avrngModel.setFieldKey(fieldKey);
			deleteAvrngRows(avrngModel);

			// Delete matching AVALFLD rows in the "From" Environment.
			deleteAvalfldRow(avalfldModel);

			// Delete matching AVFLD row
			AvFieldIndexModel avFieldIndexModel = (AvFieldIndexModel) getBean("avFieldIndexModel");
			avFieldIndexModel.setFieldKey(fieldKey);
			deleteAvfldRow(avFieldIndexModel);
		}
	}

	/**
	 * Update the Application/Environment in the database with information about
	 * this import.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param userId
	 *            ID of the user executing the Import function
	 */
	private void recordPromotionOccurrence(ServiceParam param,
										   ApplicationEnvironmentPromoteModel promoteModel,
										   ApplicationEnvironmentImportModel model, 
			                               String userId) 
	{
		// Fetch Application Environment
		AvapenModel avapenModel = (AvapenModel) getBean("avapenModel");
		avapenModel.setApplKey(promoteModel.getApplicationKey());
		avapenModel.setEnvrnmntKey(promoteModel.getEnvironmentKey());
		avapenModel = avapenDAO.selectByPrimaryKey(avapenModel);

		// Update Application Environment
		avapenModel.setToPrmtBy(param.getUserContext().getUserId8().toUpperCase());
		avapenModel.setToPrmtChgDate(model.getExportChgDate());
		avapenModel.setToPrmtChgProj(model.getExportProject());
		avapenModel.setToPrmtDate(new Date());
		avapenModel.setToPrmtTimestamp(new Timestamp(avapenModel.getToPrmtDate().getTime()));
		avapenModel.setToPrmtEnvrm(promoteModel.getToEnvironmentId());
		avapenModel.setToPrmtOption(model.getExportOption());
		avapenModel.setToExportFile(model.getImportFileName());

		avapenModel.setLstChangedBy(userId);
		avapenModel.setLstChangeDate(null);
		avapenModel.setTimeStamp(null);
		avapenDAO.updateAVAPEN(avapenModel);
	}

	/**
	 * Delete all AVVAL rows matching the given data contained in model
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	private void deleteAvvalRows(AvvalModel model)
	{
		avvalDAO.deleteAVVAL(model);
	}

	/**
	 * Delete all AVRNG rows matching the given data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	private void deleteAvrngRows(AvrngModel model)
	{
		avrngDAO.deleteAVRNG(model);
	}

	/**
	 * Delete AVALFLD row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvalfldRow(AvalfldModel model)
	{
		avalfldDAO.deleteAVALFLD(model);
	}

	/**
	 * Delete AVFLD row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvfldRow(AvFieldIndexModel model)
	{
		avfldDAO.deleteAVFLD(model);
	}
}
