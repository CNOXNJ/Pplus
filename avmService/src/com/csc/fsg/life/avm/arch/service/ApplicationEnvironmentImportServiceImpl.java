package com.csc.fsg.life.avm.arch.service;

import java.io.File;
import java.util.Date;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentImportModel;
import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvaepModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldModel;
import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.avm.arch.bo.AvfldModel;
import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.bo.AvrngModel;
import com.csc.fsg.life.avm.arch.bo.AvvalModel;
import com.csc.fsg.life.avm.arch.bo.AvvalPresentationModel;
import com.csc.fsg.life.avm.arch.bo.ExportOptionsModel;
import com.csc.fsg.life.avm.arch.bo.FieldImportModel;
import com.csc.fsg.life.avm.arch.bo.PromoteAvalfldModel;
import com.csc.fsg.life.avm.arch.dao.AvaepDAO;
import com.csc.fsg.life.avm.arch.dao.AvalfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvapenDAO;
import com.csc.fsg.life.avm.arch.dao.AvfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvpageDAO;
import com.csc.fsg.life.avm.arch.dao.AvpfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvprojDAO;
import com.csc.fsg.life.avm.arch.dao.AvrngDAO;
import com.csc.fsg.life.avm.arch.dao.AvvalDAO;
import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BundleMessage;
import com.csc.fsg.life.biz.exception.BundleMessageFactory;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.tools.xml.simple.SimpleXMLEncoder;

/* Modifications: CCCV-D920, CCCV-E799 */

public class ApplicationEnvironmentImportServiceImpl 
	extends AvmBusinessService
	implements ApplicationEnvironmentImportService 
{
	private static final String STATUS_DELETED = "D";
	private BundleMessageFactory messageFactory;
	private FieldMaintenanceService fieldMaintenanceService;
	private AvapenDAO avapenDAO;
	private AvprojDAO avprojDAO;
	private AvpageDAO avpageDAO;
	private AvfldDAO avfldDAO;
	private AvalfldDAO avalfldDAO;
	private AvvalDAO avvalDAO;
	private AvrngDAO avrngDAO;
	private AvpfldDAO avpfldDAO;
	private AvaepDAO avaepDAO;

	public ApplicationEnvironmentImportServiceImpl() {
		super();
		messageFactory = new BundleMessageFactory(
				"com.csc.fsg.life.avm.arch.service.ApplicationEnvironmentImportService");
	}

	/**
	 * @param fieldMaintenanceService
	 *            An instance of FieldMaintenanceService.
	 */
	public void setFieldMaintenanceService (
			FieldMaintenanceService fieldMaintenanceService) {
		this.fieldMaintenanceService = fieldMaintenanceService;
	}

	/**
	 * @param avapenDAO
	 *            An instance of AvapenDAO.
	 */
	public void setAvapenDAO(AvapenDAO avapenDAO) {
		this.avapenDAO = avapenDAO;
	}

	/**
	 * @param avprojDAO
	 *            An instance of AvprojDAO.
	 */
	public void setAvprojDAO(AvprojDAO avprojDAO) {
		this.avprojDAO = avprojDAO;
	}

	/**
	 * @param avpageDAO
	 *            An instance of AvpageDAO.
	 */
	public void setAvpageDAO(AvpageDAO avpageDAO) {
		this.avpageDAO = avpageDAO;
	}

	/**
	 * @param avalfldDAO
	 *            An instance of AvalfldDAO.
	 */
	public void setAvalfldDAO(AvalfldDAO avalfldDAO) {
		this.avalfldDAO = avalfldDAO;
	}

	/**
	 * @param avfldDAO
	 *            An instance of AvfldDAO.
	 */
	public void setAvfldDAO(AvfldDAO avfldDAO) {
		this.avfldDAO = avfldDAO;
	}

	/**
	 * @param avrngDAO
	 *            An instance of AvrngDAO.
	 */
	public void setAvrngDAO(AvrngDAO avrngDAO) {
		this.avrngDAO = avrngDAO;
	}

	/**
	 * @param avvalDAO
	 *            An instance of AvvalDAO.
	 */
	public void setAvvalDAO(AvvalDAO avvalDAO) {
		this.avvalDAO = avvalDAO;
	}

	/**
	 * @param avpfldDAO
	 *            An instance of AvpfldDAO.
	 */
	public void setAvpfldDAO(AvpfldDAO avpfldDAO) {
		this.avpfldDAO = avpfldDAO;
	}

	/**
	 * @param avaepDAO
	 *            An instance of AvaepDAO.
	 */
	public void setAvaepDAO(AvaepDAO avaepDAO) {
		this.avaepDAO = avaepDAO;
	}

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
	public ApplicationEnvironmentImportModel reviewImport(ServiceParam param,
			                                              ApplicationEnvironmentImportModel model)
		throws BusinessObjectException 
	{
		messageFactory.loadBundle(param.getUserContext().getLocale());

		// Get the XML DOM tree
		String location = model.getImportLocation();
		String importFileName = model.getImportFileName();
		Document doc = getImportFileAsDocument(location, importFileName);

		// Build Promotion information
		String exportOptionsClassName = getModelTypeName("exportOptionsModel");
		NodeList exportOptionNodeList = doc
				.getElementsByTagName(exportOptionsClassName);
		Element exportOptionElement = (Element) exportOptionNodeList.item(0);

		ExportOptionsModel exportOptionsModel = (ExportOptionsModel) modelFromXml(exportOptionElement);

		model.setFromEnvironmentId(exportOptionsModel.getFromEnvId());
		model.setExportOption(exportOptionsModel.getExportOption());
		model.setExportDesc(exportOptionsModel.getExportDesc());
		model.setExportChgDate(exportOptionsModel.getExportChgDate());
		model.setExportProject(exportOptionsModel.getExportProject());

		NodeList applNodeList = doc.getElementsByTagName("application-data");
		Element applElement = (Element) applNodeList.item(0);
		AvapplModel avapplModel = avapplModelFromXML(applElement);

		String promotionApplKey = exportOptionsModel.getApplKey();
		String exportApplKey = avapplModel.getApplKey();
		String importApplKey = model.getApplicationKey();
		if (!promotionApplKey.equals("INITIAL")
				&& !exportApplKey.equals(importApplKey)) {
			BundleMessage message = messageFactory
					.getBundleMessage("active_app_does_not_match_exported");
			throw new BusinessObjectException(message);
		}

		// Build Field Information
		List importAvalfldModelList = model.getPromoteAvalfldModelList();
		importAvalfldModelList.clear();
		NodeList fieldNodeList = doc.getElementsByTagName("field");
		for (int i = 0, iSize = fieldNodeList.getLength(); i < iSize; i++) {
			Element fieldElement = (Element) fieldNodeList.item(i);
			String avfldModelClassName = getModelTypeName("avfldModel");
			NodeList avfldModelNodeList = fieldElement
					.getElementsByTagName(avfldModelClassName);
			Element avfldModelElement = (Element) avfldModelNodeList.item(0);
			AvfldModel avfldModel = (AvfldModel) modelFromXml(avfldModelElement);

			String avalfldModelClassName = getModelTypeName("avalfldModel");
			NodeList AvalfldModelNodeList = fieldElement
					.getElementsByTagName(avalfldModelClassName);
			Element avalfldModelElement = (Element) AvalfldModelNodeList
					.item(0);
			AvalfldModel avalfldModel = (AvalfldModel) modelFromXml(avalfldModelElement);

			// When importing to Base environment, ignore deleted fields
			if (isImportingDeletedEntityToBase(model, avalfldModel
					.getFieldStatus()))
				continue;

			PromoteAvalfldModel importAvalfldModel = (PromoteAvalfldModel) getBean("promoteAvalfldModel");
			importAvalfldModel.setFieldName(avfldModel.getFieldName());

			if (avalfldModel.getPageKey().equals(ALL_PAGE_KEY)) {
				importAvalfldModel.setPageId(ALL_PAGE_ID);
			} else {
				List pageModelList = avpageModelListFromXml(applElement);
				for (int j = 0, jSize = pageModelList.size(); j < jSize; j++) {
					AvpageModel avpageModel = (AvpageModel) pageModelList
							.get(j);
					if (avalfldModel.getPageKey().equals(
							avpageModel.getPageKey()))
						importAvalfldModel.setPageId(avpageModel.getPageId()
								.toUpperCase());
				}
			}

			importAvalfldModel.setCompanyKey(avalfldModel.getCompanyKey());
			importAvalfldModel.setProduct(avalfldModel.getProduct());
			importAvalfldModel.setTrxCode(avalfldModel.getTrxCode());
			importAvalfldModel.setFieldProject(avalfldModel.getFieldProject());
			importAvalfldModel.setFieldStatus(avalfldModel.getFieldStatus());
			importAvalfldModel.setLstChangedBy(avalfldModel.getLstChangedBy());
			importAvalfldModel
					.setLstChangeDate(avalfldModel.getLstChangeDate());
			importAvalfldModelList.add(importAvalfldModel);
		}

		return model;
	}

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
	public void importData(ServiceParam param,
			               ApplicationEnvironmentImportModel model)
		throws BusinessObjectException 
	{
		// Get the XML DOM tree
		String location = model.getImportLocation();
		String importFileName = model.getImportFileName();
		Document doc = getImportFileAsDocument(location, importFileName);

		// Import data contained in the XML DOM tree
		importData(param, model, doc);
	}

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
	public void importData(ServiceParam param,
			               ApplicationEnvironmentImportModel model, 
			               Document doc)
		throws BusinessObjectException 
	{
    	// Is this a Page/Field Import
    	if (model.getExportOption() != null
    	&&  model.getExportOption().equals("PAGEFIELD")) {
    		NodeList applDataNodeList = doc.getElementsByTagName("application-data");
    		Element applDataNode = (Element) applDataNodeList.item(0);
    		String userId = param.getUserContext().getUserId8().toUpperCase();
    		loadPageFieldInformation(model, applDataNode, userId);
    		return;
    	}
		// Delete existing Page and Field data, if imported file represents a
		// Full Promotion export
		if (model.getExportOption() != null
		&&  model.getExportOption().equals("F"))
			deleteOldFieldsAndPages(param, model);

		NodeList applDataNodeList = doc
				.getElementsByTagName("application-data");
		Element applDataNode = (Element) applDataNodeList.item(0);
		String userId = param.getUserContext().getUserId8().toUpperCase();

		try {
			// Add any Projects that don't exist
			addNewProjects(model, applDataNode, userId);

			// Build list of pages to be imported
			List importAvpageModelList = avpageModelListFromXml(applDataNode);

			NodeList fieldNodeList = doc.getElementsByTagName("field");
			for (int i = 0, n = fieldNodeList.getLength(); i < n; i++) {
				// Get field information - AVFLD
				Element fieldElement = (Element) fieldNodeList.item(i);
				String avfldModelClassName = getModelTypeName("avfldModel");
				NodeList avfldModelNodeList = fieldElement
						.getElementsByTagName(avfldModelClassName);
				Element avfldModelElement = (Element) avfldModelNodeList
						.item(0);

				if (avfldModelElement != null) {
					AvfldModel avfldModel = (AvfldModel) modelFromXml(avfldModelElement);
					System.out.println("Domain : " + avfldModel.getFieldName());

					// Get Field Key information - AVALFLD
					String avalfldModelClassName = getModelTypeName("avalfldModel");
					NodeList avalfldModelNodeList = fieldElement
							.getElementsByTagName(avalfldModelClassName);
					Element avalfldModelElement = (Element) avalfldModelNodeList
							.item(0);
					AvalfldModel avalfldModel = (AvalfldModel) modelFromXml(avalfldModelElement);

					// When importing to Base environment, ignore deleted fields
					if (isImportingDeletedEntityToBase(model, avalfldModel.getFieldStatus()))
						continue;

					avalfldModel.setApplKey(model.getApplicationKey());
					avalfldModel.setEnvrnmntKey(model.getEnvironmentKey());

					// Get Values/Ranges information - AVVAL/AVRNG
					List avvalModelList = avvalModelListFromXml(fieldElement);
					List avrngModelList = avrngModelListFromXml(fieldElement);

					FieldImportModel existingFieldModel = fetchExistingFieldModel(
							avfldModel, avalfldModel, importAvpageModelList);
					if (existingFieldModel == null) {
						// Field does not exist; create a new one
						addNewField(param, model, avfldModel, avalfldModel,
								avvalModelList, avrngModelList, importAvpageModelList);
					} else {
						// Field already exists; update it with import
						// information
						updateExistingField(param, model, existingFieldModel,
								avfldModel, avalfldModel, avvalModelList,
								avrngModelList);
					}

					// Establish all associations with Pages, as indicated in
					// the imported file
					associateFieldWithPages(model, fieldElement, avalfldModel,
							importAvpageModelList, userId);
				}
			}

			// Indicate that the import has occurred.
			recordImportOccurrence(param, model, userId);
		} catch (Exception e) {
			throw new BusinessObjectException(e);
		}
	}

	/**
	 * Delete all Application/Environment fields in preparation for a full
	 * import.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 */
	private void deleteOldFieldsAndPages(ServiceParam param,
									     ApplicationEnvironmentImportModel model)
	{
		// Delete matching AVALFLD, AVFLD, AVVAL, and AVRNG rows
		AvalfldModel avalfldModel = (AvalfldModel) getBean("avalfldModel");
		avalfldModel.setApplKey(model.getApplicationKey());
		avalfldModel.setEnvrnmntKey(model.getEnvironmentKey());

		List avalfldModelList = fetchAvalfldModelList(avalfldModel);
		for (Iterator i = avalfldModelList.iterator(); i.hasNext();) {
			avalfldModel = (AvalfldModel) i.next();
			String fieldKey = avalfldModel.getFieldKey();

			// Delete matching AVVAL rows
			AvvalModel avvalModel = (AvvalModel) getBean("avvalModel");
			avvalModel.setFieldKey(fieldKey);
			deleteAvvalRows(avvalModel);

			// Delete matching AVRNG rows
			AvrngModel avrngModel = (AvrngModel) getBean("avrngModel");
			avrngModel.setFieldKey(fieldKey);
			deleteAvrngRows(avrngModel);

			// Delete the AVALFLD row
			deleteAvalfldRow(avalfldModel);

			// Delete matching AVFLD row
			AvFieldIndexModel avFieldIndexModel = (AvFieldIndexModel) getBean("avFieldIndexModel");
			avFieldIndexModel.setFieldKey(fieldKey);
			deleteAvfldRow(avFieldIndexModel);
		}

		// Delete matching AVPFLD and AVAEP rows
		AvaepModel avaepModel = (AvaepModel) getBean("avaepModel");
		avaepModel.setApplKey(model.getApplicationKey());
		avaepModel.setEnvrnmntKey(model.getEnvironmentKey());

		List avaepModelList = fetchAvaepModelList(avaepModel);
		for (Iterator i = avaepModelList.iterator(); i.hasNext();) {
			avaepModel = (AvaepModel) i.next();
			deleteAvpfldRows(avaepModel);
			deleteAvaepRow(avaepModel);
			AvpageModel avpageModel = (AvpageModel) getBean("avpageModel");
			avpageModel.setPageKey(avaepModel.getPageKey());
			deleteAvpageRow(avpageModel);
		}
	}

	/**
	 * Load Page/Field for Base environment usage only, which are referenced in the data to be imported
	 * 
	 * @param model
	 *            Information indicating what data is to be imported.
	 * 
	 * @param parent
	 *            This is the XML DOM tree element, which is parent of all
	 *            AVPAGEModel elements.
	 * 
	 * @param userId
	 *            ID of the user executing the Import function
	 * 
	 * @exception BusinessObjectException
	 */
    protected void loadPageFieldInformation(ApplicationEnvironmentImportModel model,
            Element parent, 
            String userId) 
    	throws BusinessObjectException 
    {
   	  /**
		// Delete matching AVPFLD and AVAEP rows
		AvaepModel avaepModel = (AvaepModel) getBean("avaepModel");
		avaepModel.setApplKey(model.getApplicationKey());
		avaepModel.setEnvrnmntKey(model.getEnvironmentKey());

		List avaepModelList = fetchAvaepModelList(avaepModel);
		for (Iterator i = avaepModelList.iterator(); i.hasNext();) {
			avaepModel = (AvaepModel) i.next();
			deleteAvpfldRows(avaepModel);
			deleteAvaepRow(avaepModel);
			AvpageModel avpageModel = (AvpageModel) getBean("avpageModel");
			avpageModel.setPageKey(avaepModel.getPageKey());
			deleteAvpageRow(avpageModel);
		}
	  */
		
		List avpageModelList = avpageModelListFromXml(parent);
		for (Iterator i = avpageModelList.iterator(); i.hasNext();) {
			AvpageModel avpageModel = (AvpageModel)i.next();
			avpageModel.setApplKey(model.getApplicationKey());

			// get list of fields attached to page from LstChangeBy parameter
			String fieldListString = avpageModel.getLstChangedBy();
			
			// see if page exists in application and if it is attached to environment, add if not
			avpageModel.setPageId(avpageModel.getPageId().toUpperCase());
			avpageModel = addImportPage(model, avpageModel, "PAGELOAD");
			
			// loop through fields and attach them to the page
			if (fieldListString.trim().length() > 0) {
				String[] fieldList = fieldListString.split(",");
				for (int i2 = 0; i2 < fieldList.length; i2++) {
					// attach Field to the Page
					AvpfldModel avpfldModel = (AvpfldModel)getBean("avpfldModel");
					avpfldModel.setEnvrnmntKey(model.getEnvironmentKey());
					avpfldModel.setPageKey(avpageModel.getPageKey());
					avpfldModel.setFieldName(fieldList[i2]);
					avpfldModel.setLstChangedBy("PAGELOAD");
					avpfldModel.setLstChangeDate(new java.sql.Date(System
							.currentTimeMillis()));
					System.out.println("PageLoad: add PFLD: " + avpageModel.getPageId() + ", "
							+ avpfldModel.getFieldName());
					try {
						avpfldDAO.insertAVPFLD(avpfldModel);
					} catch (Exception sqlE) {
					}
				}
			}
		}
	}

	/**
	 * Create any Projects, which are referenced in the data to be imported, but
	 * currently do not exist in the database.
	 * 
	 * @param model
	 *            Information indicating what data is to be imported.
	 * 
	 * @param parent
	 *            This is the XML DOM tree element, which is parent of all
	 *            AVPROJModel elements.
	 * 
	 * @param userId
	 *            ID of the user executing the Import function
	 * 
	 * @exception BusinessObjectException
	 */
	private void addNewProjects(ApplicationEnvironmentImportModel model,
			                    Element parent, 
			                    String userId) 
		throws BusinessObjectException 
	{
		List avprojModelList = avprojModelListFromXml(parent);
		for (Iterator i = avprojModelList.iterator(); i.hasNext();) {
			AvprojModel avprojModel = (AvprojModel) i.next();
			avprojModel.setApplKey(model.getApplicationKey());

			AvprojModel keyAvprojModel = (AvprojModel) getBean("avprojModel");
			keyAvprojModel.setProjectId(avprojModel.getProjectId());
			keyAvprojModel.setApplKey(avprojModel.getApplKey());

			if (avprojDAO.selectListFromAVPROJ(keyAvprojModel).size() == 0) {
				avprojModel.setLstChangedBy(userId);
				avprojModel.setLstChangeDate(null);
				avprojModel.setTimeStamp(null);
				avprojDAO.insertAVPROJ(avprojModel);
			}
		}
	}

	/**
	 * Create any Pages, which are referenced in the data to be imported, but
	 * currently do not exist in the database.
	 * 
	 * @param model
	 *            Information indicating what data is to be imported.
	 * 
	 * @param page
	 *            This is the Page information on page to be added/verify
	 * 
	 * @param userId
	 *            ID of the user executing the Import function
	 * 
	 * @return AvpageModel the page model of the added/existing page .
	 * 
	 * @exception BusinessObjectException
	 */
	private AvpageModel addImportPage(ApplicationEnvironmentImportModel model,
			                   AvpageModel avpageModel,
							   String userId) 
		throws BusinessObjectException 
	{
		avpageModel.setApplKey(model.getApplicationKey());

		AvpageModel keyAvpageModel = (AvpageModel)getBean("avpageModel");
		keyAvpageModel.setApplKey(model.getApplicationKey());
		keyAvpageModel.setPageId(avpageModel.getPageId());

		// Is Page already attached to Application?
		List existingAvpageList = avpageDAO.selectListFromAVPAGE(keyAvpageModel);
		if (existingAvpageList.size() == 0) {
			if (avpageModel.getPageKey().trim().length() == 0
			||  avpageModel.getPageKey().trim().equals("AVPAGEXX"))
				avpageModel.setPageKey(
						UniqueNumberGenerator.getUniqueNumber("AVPAGE"));
			avpageModel.setLstChangedBy(userId);
			avpageModel.setLstChangeDate(null);
			avpageModel.setTimeStamp(null);
			System.out.println("Added Page: Id - " + avpageModel.getPageId() + ", Desc - " + avpageModel.getPageDesc());
			avpageDAO.insertAVPAGE(avpageModel);
			keyAvpageModel = avpageModel;
		} else {
			keyAvpageModel = (AvpageModel)existingAvpageList.get(0);
		} 

		// Is Page already attached to Application/Environment?
		AvaepModel avaepModel = (AvaepModel) getBean("avaepModel");
		avaepModel.setApplKey(model.getApplicationKey());
		avaepModel.setEnvrnmntKey(model.getEnvironmentKey());
		avaepModel.setPageKey(keyAvpageModel.getPageKey());
		if (avaepDAO.selectListForImportPageExistence(avaepModel).size() == 0) {
			avaepModel.setLstChangedBy(userId);
			avaepModel.setLstChangeDate(null);
			avaepModel.setTimeStamp(null);
			System.out.println("Attached Page to Env: Id - " + avpageModel.getPageId() + ", Env - " + model.getEnvironmentKey());
			avaepDAO.insert(avaepModel);
		}
		
		return keyAvpageModel;
	}

	/**
	 * Attempt to retrieve a Field corresponding to one inflated from import
	 * data, in order to see whether one already exists in the current instance
	 * of AVM.
	 * 
	 * @param importAvfldModel
	 *            An instance of AvfldModel, as reconstituted from the input XML
	 *            file.
	 * 
	 * @param importAvalfldModel
	 *            An instance of AvalfldModel, as reconstituted from the input
	 *            XML file.
	 * 
	 * @param importAvpageModelList
	 *            A list of all imported AvpageModel instances, as reconstituted
	 *            from the input XML file.
	 * 
	 * @return FieldImportModel An instance of this class is return if the field
	 *         is found in AVM. Otherwise null is returned.
	 */
	private FieldImportModel fetchExistingFieldModel(AvfldModel importAvfldModel, 
			                                         AvalfldModel importAvalfldModel,
			                                         List importAvpageModelList) 
	{
		FieldImportModel fieldImportModel = (FieldImportModel) getBean("fieldImportModel");
		fieldImportModel.setApplKey(importAvalfldModel.getApplKey());
		fieldImportModel.setEnvrnmntKey(importAvalfldModel.getEnvrnmntKey());

		String pageKey = importAvalfldModel.getPageKey();
		if (!pageKey.equals(ALL_PAGE_KEY)) {
			// fetch page key for page id in this instance of avm
			pageKey = getPageKeyWithinImport(importAvpageModelList,
					importAvalfldModel.getApplKey(), importAvalfldModel
							.getPageKey());
		}
		fieldImportModel.setPageKey(pageKey);

		fieldImportModel.setCompanyKey(importAvalfldModel.getCompanyKey());
		fieldImportModel.setProduct(importAvalfldModel.getProduct());
		fieldImportModel.setTrxCode(importAvalfldModel.getTrxCode());
		fieldImportModel.setFieldName(importAvfldModel.getFieldName()
				.toUpperCase());

		fieldImportModel = avalfldDAO.fetchImportedField(fieldImportModel);
		return fieldImportModel;
	}

	/**
	 * If the imported field does not exist in the current instance of AVM, this
	 * method is used to add it to the database, along with its allowable
	 * values/ranges.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param importAvfldModel
	 *            An instance of AvfldModel, as reconstituted from the input XML
	 *            file.
	 * 
	 * @param importAvalfldModel
	 *            An instance of AvalfldModel, as reconstituted from the input
	 *            XML file.
	 * 
	 * @param importAvvalModelList
	 *            A list of applicable Allowable Values, as reconstituted from
	 *            the input XML file.
	 * 
	 * @param importAvrngModelList
	 *            A list of applicable Ranges, as reconstituted from the input
	 *            XML file.
	 */
	private void addNewField(ServiceParam param,
			                 ApplicationEnvironmentImportModel model,
			                 AvfldModel importAvfldModel, 
			                 AvalfldModel importAvalfldModel,
			                 List importAvvalModelList, 
			                 List importAvrngModelList,
			                 List importAvpageModelList)
	 
		throws BusinessObjectException 
	{
		//if pagekey is utilized ensure page exists
		if (!importAvalfldModel.getPageKey().equals(ALL_PAGE_KEY)) {
			// Perform logic to add page if it doesn't exist in import to environment
			AvpageModel importPageModel = getAvpageModelWithinImport(importAvpageModelList,
																	 importAvalfldModel.getPageKey());
			if (importPageModel.getPageId() == null) {
				System.out.println("Page add due to use of page key, "
						+ importAvalfldModel.getPageKey()
						+ " , cannot occur. The Page does not exist in the import file.");
			} else {
				addImportPage(model, importPageModel, param.getUserContext().getUserId8().toUpperCase());
			}
		}

		
		// Build the field along with Allowable Values/Range, and insert it into
		// the database
		AvFieldIndexModel newFieldModel = buildImportedFieldModel(model,
				importAvfldModel, importAvalfldModel, importAvvalModelList,
				importAvrngModelList);
		newFieldModel.setLstChangedBy(param.getUserContext().getUserId8()
				.toUpperCase());
		newFieldModel.setLstChangeDate(null);
		fieldMaintenanceService.add(param, newFieldModel);
	}

	/**
	 * If the imported field already exists in the current instance of AVM, this
	 * method is used to update it, along with its allowable values/ranges, to
	 * reflect the import data.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param existingFieldModel
	 *            Data container with information corresponding to the actual
	 *            AVALFLD row existing in the current instance of AVM, which
	 *            corresponds to the imported Field.
	 * 
	 * @param importAvfldModel
	 *            An instance of AvfldModel, as reconstituted from the input XML
	 *            file.
	 * 
	 * @param importAvalfldModel
	 *            An instance of AvalfldModel, as reconstituted from the input
	 *            XML file.
	 * 
	 * @param importAvvalModelList
	 *            A list of applicable Allowable Values, as reconstituted from
	 *            the input XML file.
	 * 
	 * @param importAvrngModelList
	 *            A list of applicable Ranges, as reconstituted from the input
	 *            XML file.
	 */
	private void updateExistingField(ServiceParam param,
									 ApplicationEnvironmentImportModel model,
									 FieldImportModel existingFieldModel, 
									 AvfldModel importAvfldModel,
									 AvalfldModel importAvalfldModel, 
									 List importAvvalModelList,
									 List importAvrngModelList) 
	{
		String existingFieldKey = existingFieldModel.getFieldKey();

		// Delete existing Allowable Values
		AvvalModel avvalModel = (AvvalModel) getBean("avvalModel");
		avvalModel.setFieldKey(existingFieldKey);
		deleteAvvalRows(avvalModel);

		// Delete existing Allowable Range
		AvrngModel avrngModel = (AvrngModel) getBean("avrngModel");
		avrngModel.setFieldKey(existingFieldKey);
		deleteAvrngRows(avrngModel);

		// Build the field along with Allowable Values/Range, and use it to
		// update the database
		AvFieldIndexModel newFieldModel = buildImportedFieldModel(model,
				importAvfldModel, importAvalfldModel, importAvvalModelList,
				importAvrngModelList);
		newFieldModel.setFieldKey(existingFieldKey);

		// Assign value to initialState, in order to instruct Field Maintenance
		// Service to update the field
		if (newFieldModel instanceof BaseBusinessObject) {
			BaseBusinessObject field = (BaseBusinessObject) newFieldModel;
			field.setInitialState("");
		}

		newFieldModel.setLstChangedBy(param.getUserContext().getUserId8()
				.toUpperCase());
		newFieldModel.setLstChangeDate(null);
		fieldMaintenanceService.update(param, newFieldModel);
	}

	/**
	 * Build and return an instance of AvFieldIndexModel, which contains
	 * information about a Field along with Allowable Values/Range, in format
	 * suitable for processing by Field Maintenance Service.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param importAvfldModel
	 *            An instance of AvfldModel, as reconstituted from the input XML
	 *            file.
	 * 
	 * @param importAvalfldModel
	 *            An instance of AvalfldModel, as reconstituted from the input
	 *            XML file.
	 * 
	 * @param importAvvalModelList
	 *            A list of applicable Allowable Values, as reconstituted from
	 *            the input XML file.
	 * 
	 * @param importAvrngModelList
	 *            A list of applicable Ranges, as reconstituted from the input
	 *            XML file.
	 */
	private AvFieldIndexModel buildImportedFieldModel(ApplicationEnvironmentImportModel model,
			                                          AvfldModel importAvfldModel, 
			                                          AvalfldModel importAvalfldModel,
			                                          List importAvvalModelList, 
			                                          List importAvrngModelList) 
	{
		// Build Field model
		AvFieldIndexModel fieldModel = (AvFieldIndexModel) getBean("avFieldIndexModel");
		fieldModel.setApplKey(model.getApplicationKey());
		fieldModel.setEnvrnmntKey(model.getEnvironmentKey());
		fieldModel.setProjectId("");

		fieldModel.setFieldName(importAvfldModel.getFieldName());
		fieldModel.setFieldDesc(importAvfldModel.getFieldDesc());
		fieldModel.setFieldType(importAvfldModel.getFieldType());
		fieldModel.setFieldStatus(importAvalfldModel.getFieldStatus());
		fieldModel.setCompanyKey(importAvalfldModel.getCompanyKey());
		fieldModel.setProductKey(importAvalfldModel.getProduct());
		fieldModel.setTrxCodeKey(importAvalfldModel.getTrxCode());
		fieldModel.setPageKey(importAvalfldModel.getPageKey());

		fieldModel.setListDefault(importAvfldModel.getListDefault());
		fieldModel.setRangeDefault(importAvfldModel.getRangeDefault());

		// Build Allowable Values
		if (importAvfldModel.getFieldType().equals("L")) {
			List valueModelList = fieldModel.getAllowableValues();
			valueModelList.clear();
			for (Iterator i = importAvvalModelList.iterator(); i.hasNext();) {
				AvvalModel avvalModel = (AvvalModel) i.next();
				if (!isImportingDeletedEntityToBase(model, avvalModel
						.getAllvalStatus())) {
					AvvalPresentationModel avvalPresentationModel = (AvvalPresentationModel) getBean("avvalPresentationModel");
					avvalPresentationModel.setAvvalModel(avvalModel);
					if (avvalModel.getCoreValue() != null
					&& importAvfldModel.getListDefault() != null
					&& avvalModel.getCoreValue().equals(importAvfldModel.getListDefault()))
						avvalPresentationModel.setDefaultInd(true);
					valueModelList.add(avvalPresentationModel);
					fieldModel.setProjectId(avvalModel.getAllvalProject());
				}
			}
		} else {
			List rangeModelList = fieldModel.getAllowableRanges();
			rangeModelList.clear();
			for (Iterator i = importAvrngModelList.iterator(); i.hasNext();) {
				AvrngModel avrngModel = (AvrngModel) i.next();
				if (!isImportingDeletedEntityToBase(model, avrngModel
						.getAllrngStatus())) {
					rangeModelList.add(avrngModel);
					fieldModel.setProjectId(avrngModel.getAllrngProject());
				}
			}
		}

		return fieldModel;
	}

	/**
	 * Build associations between the newly-imported field and Pages.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param fieldElement
	 *            This is the XML DOM tree element, which is parent of all
	 *            AVPFLDModel elements for the current field.
	 * 
	 * @param importAvalfldModel
	 *            An instance of AvalfldModel, as reconstituted from the input
	 *            XML file.
	 * 
	 * @param importAvpageModelList
	 *            A list of AvpageModel instances, as reconstituted from the
	 *            input XML file.
	 * 
	 * @param userId
	 *            ID of the user executing the Import function
	 * 
	 * @exception BusinessObjectException
	 */
	private void associateFieldWithPages(ApplicationEnvironmentImportModel model, 
			                             Element fieldElement,
			                             AvalfldModel importAvalfldModel, 
			                             List importAvpageModelList,
			                             String userId) 
		throws BusinessObjectException 
	{
		// Get Field attachment to Page information - AVPFLD
		List avpfldModelList = avpfldModelListFromXml(fieldElement);

		// Page/Field Processing - AVPFLD
		for (Iterator i = avpfldModelList.iterator(); i.hasNext();) {
			AvpfldModel avpfldModel = (AvpfldModel) i.next();
			
			// Perform logic to add page if it doesn't exist in import to environment
			AvpageModel importPageModel = getAvpageModelWithinImport(importAvpageModelList,
                    				                                 avpfldModel.getPageKey());
			if (importPageModel.getPageId() == null) {
				System.out.println("Page attachement to Field, "
								+ avpfldModel.getFieldName()
								+ " , cannot occur. The Page does not exist in the import file.");
				continue;
			} else {
				addImportPage(model, importPageModel, userId);
			}

			// Check if Field is defined for FieldName supplied
			FieldImportModel importModel = (FieldImportModel) getBean("fieldImportModel");
			importModel.setApplKey(model.getApplicationKey());
			importModel.setEnvrnmntKey(model.getEnvironmentKey());
			importModel.setFieldName(avpfldModel.getFieldName());
			List importFieldExistCheckModelList = avalfldDAO
					.selectListForImportFieldExistence(importModel);

			if (importFieldExistCheckModelList.size() == 0) {
				System.out
						.println("Page attachement to Field, "
								+ avpfldModel.getFieldName()
								+ " , cannot occur. The Field is not defined for Application/Environment.");
				continue;
			}

			// Is field already attached to Page in Import envrnmnt (AVPFLD by
			// page key, envrnmnt key, and field name)
			String pageKey = getPageKeyWithinImport(importAvpageModelList,
					                                model.getApplicationKey(), 
					                                avpfldModel.getPageKey());
			if (pageKey != null) {
				avpfldModel.setPageKey(pageKey);
				avpfldModel.setEnvrnmntKey(model.getEnvironmentKey());
				List existingFieldPageList = avpfldDAO
						.selectListForImportPageExistance(avpfldModel);

				if (existingFieldPageList.size() == 0) {
					// Attach Field Name to Page in Import Environment
					avpfldModel.setLstChangedBy(userId);
					avpfldModel.setLstChangeDate(null);
					avpfldModel.setTimeStamp(null);
					avpfldDAO.insertAVPFLD(avpfldModel);
				}
			}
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
	private void recordImportOccurrence(ServiceParam param,
			                            ApplicationEnvironmentImportModel model, 
			                            String userId) 
	{
		// Fetch Application Environment
		AvapenModel avapenModel = (AvapenModel) getBean("avapenModel");
		avapenModel.setApplKey(model.getApplicationKey());
		avapenModel.setEnvrnmntKey(model.getEnvironmentKey());
		avapenModel = avapenDAO.selectByPrimaryKey(avapenModel);

		// Update Application Environment
		avapenModel.setFromPrmtBy(param.getUserContext().getUserId8().toUpperCase());
		avapenModel.setFromPrmtChgDate(model.getExportChgDate());
		avapenModel.setFromPrmtChgProj(model.getExportProject());
		avapenModel.setFromPrmtDate(new Date());
		avapenModel.setFromPrmtTimestamp(null);
		avapenModel.setFromPrmtEnvrm(model.getFromEnvironmentId());
		avapenModel.setFromPrmtOption(model.getExportOption());
		avapenModel.setFromExportFile(model.getImportFileName());

		avapenModel.setLstChangedBy(userId);
		avapenModel.setLstChangeDate(null);
		avapenModel.setTimeStamp(null);
		avapenDAO.updateAVAPEN(avapenModel);
	}

	/**
	 * Build an XML DOM document using the file to be imported.
	 * 
	 * @param location
	 *            The directory, where the imported file is located
	 * 
	 * @param importFileName
	 *            Name of the imported file.
	 * 
	 * @return Document This is the DOM document root object.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if errors occur while parsing the imported
	 *                document.
	 */
	private Document getImportFileAsDocument(String location,
											 String importFileName) 
		throws BusinessObjectException 
	{
		System.out.println("Importing from " + location + ": File - "
				+ importFileName);

		// If the import directory does not exist, create it
		File locFile = new File(location);
		if (!locFile.exists())
			locFile.mkdirs();

		String path = location + importFileName;
		File file = new File(path);
		Document doc = null;

		try {
			DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory
					.newInstance();
			DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
			doc = docBuilder.parse(file);
		} catch (Exception e) {
			throw new BusinessObjectException(e.getMessage());
		}

		return doc;
	}

	/**
	 * Return fully qualified name of the class associated with the
	 * Spring-managed bean associated with the name modelName.
	 */
	private String getModelTypeName(String modelName) 
	{
		Class type = getBeanType(modelName);
		String modelTypeName = type.getName();
		return modelTypeName;
	}

	/**
	 * Return a flag indicating whether the environment indicated in model is
	 * Base, and status is Deleted.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            values to be imported.
	 * 
	 * @param status
	 *            Status of the imported entity
	 * 
	 * @return boolean
	 */
	private boolean isImportingDeletedEntityToBase(ApplicationEnvironmentImportModel model, 
			                                       String status) 
	{
		return (model.getEnvironmentKey().equals(BASE_ENV_KEY) && (status
				.equals(STATUS_DELETED)));
	}

	/**
	 * Reconstitute an instance of AvapplModel from XML.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return AvapplModel The constructed model.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private AvapplModel avapplModelFromXML(Element parent)
		throws BusinessObjectException 
	{
		List list = new ArrayList();
		String avapplModelClassName = getModelTypeName("avapplModel");
		NodeList elems = parent.getElementsByTagName(avapplModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		// Exactly one application is always listed here, therefore the list
		// will always have one element.
		AvapplModel model = (AvapplModel) list.get(0);
		return model;
	}

	/**
	 * Reconstitute a list of AvprojModel instances from XML.
	 * 
	 * @param parent
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return parent The constructed list of models.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private List avprojModelListFromXml(Element parent)
		throws BusinessObjectException 
	{
		List list = new ArrayList();

		String avprojModelClassName = getModelTypeName("avprojModel");
		NodeList elems = parent.getElementsByTagName(avprojModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		return list;
	}

	/**
	 * Reconstitute a list of AvpageModel from XML.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return List The list of constructed models.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private List avpageModelListFromXml(Element parent)
		throws BusinessObjectException 
	{
		List list = new ArrayList();

		String avpageModelClassName = getModelTypeName("avpageModel");
		NodeList elems = parent.getElementsByTagName(avpageModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		return list;
	}

	/**
	 * Reconstitute an instance of a data model from exported XML data.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose attributes define the model to be
	 *            constructed and returned.
	 * 
	 * @return Object The constructed model.
	 * 
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private Object modelFromXml(Element element) 
		throws BusinessObjectException 
	{
		SimpleXMLEncoder encoder = new SimpleXMLEncoder();
		Object model = encoder.buildObject(element);
		return model;
	}

	/**
	 * Reconstitute a list of AvvalModel from XML.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return List The list of constructed models.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private List avvalModelListFromXml(Element parent)
		throws BusinessObjectException 
	{
		List list = new ArrayList();

		String avvalModelClassName = getModelTypeName("avvalModel");
		NodeList elems = parent.getElementsByTagName(avvalModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		return list;
	}

	/**
	 * Reconstitute a list of AvrngModel from XML.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return List The list of constructed models.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private List avrngModelListFromXml(Element parent)
			throws BusinessObjectException {
		List list = new ArrayList();

		String avrngModelClassName = getModelTypeName("avrngModel");
		NodeList elems = parent.getElementsByTagName(avrngModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		return list;
	}

	/**
	 * Reconstitute a list of AvpfldModel from XML.
	 * 
	 * @param element
	 *            The XML DOM tree node, whose children represent a list of
	 *            models to be constructed and returned.
	 * 
	 * @return List The list of constructed models.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error is detected while inflating a model
	 *                from XML.
	 */
	private List avpfldModelListFromXml(Element parent)
		throws BusinessObjectException 
	{
		List list = new ArrayList();

		String avpfldModelClassName = getModelTypeName("avpfldModel");
		NodeList elems = parent.getElementsByTagName(avpfldModelClassName);
		for (int i = 0, n = elems.getLength(); i < n; i++) {
			Element element = (Element) elems.item(i);
			Object model = modelFromXml(element);
			list.add(model);
		}

		return list;
	}

	/**
	 * Retrieve a list of Avaep rows matching the data contained in model.
	 * 
	 * @param model
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvaepModelList(AvaepModel model) {
		List avaepModelList = avaepDAO.selectList(model);
		return avaepModelList;
	}

	/**
	 * Retrieve a list of Avalfld rows matching the data contained in model.
	 * 
	 * @param model
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvalfldModelList(AvalfldModel model) {
		List avalfldModelList = avalfldDAO.selectListFromAVALFLD(model);
		return avalfldModelList;
	}

	/**
	 * Return the avpage model from the import data.
	 * 
	 * @param importAvpageModelList
	 *            A list of all imported AvpageModel instances, as reconstituted
	 *            from the input XML file.
	 * 
	 * @param importAvpageKey
	 *            Key value of a specific imported page; the method will return
	 *            the key of a corresponding page in the current instance of
	 *            AVM.
	 * 
	 * @return AvpageModel The AvpageModel from the import data.
	 */
	
	private AvpageModel getAvpageModelWithinImport(List importAvpageModelList,
			                                       String importAvpageKey) 
	{
		for (Iterator i = importAvpageModelList.iterator(); i.hasNext();) {
			AvpageModel avpageModel = (AvpageModel) i.next();
			if (avpageModel.getPageKey().equals(importAvpageKey)) {
				return avpageModel;
			}
		}

		return null;
	}

	/**
	 * Return the key of a page in the current instance of AVM, corresponding to
	 * the given page model created from the import data.
	 * 
	 * @param importAvpageModelList
	 *            A list of all imported AvpageModel instances, as reconstituted
	 *            from the input XML file.
	 * 
	 * @param importApplKey
	 *            Key value of the Application encompassing the imported page.
	 * 
	 * @param importAvpageKey
	 *            Key value of a specific imported page; the method will return
	 *            the key of a corresponding page in the current instance of
	 *            AVM.
	 * 
	 * @return String The retrieved Page key.
	 */
	private String getPageKeyWithinImport(List importAvpageModelList,
			                              String importApplKey, 
			                              String importAvpageKey) 
	{
		for (Iterator i = importAvpageModelList.iterator(); i.hasNext();) {
			AvpageModel avpageModel = (AvpageModel) i.next();
			if (avpageModel.getPageKey().equals(importAvpageKey)) {
				AvpageModel newAvpageModel = (AvpageModel) getBean("avpageModel");
				newAvpageModel.setApplKey(importApplKey);
				newAvpageModel.setPageId(avpageModel.getPageId().toUpperCase());
				List avpageModelList = avpageDAO
						.selectListFromAVPAGE(newAvpageModel);
				if (avpageModelList.size() > 0) {
					newAvpageModel = (AvpageModel) avpageModelList.get(0);
					return newAvpageModel.getPageKey();
				}
			}
		}

		return importAvpageKey;
	}

	/**
	 * Delete all AVPFLD rows for a given Environment, in any Page of the
	 * Application.
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	private void deleteAvpfldRows(AvaepModel model) {
		avpfldDAO.deleteAllAvpfldForApplicationPages(model);
	}

	/**
	 * Delete AVAEP row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvaepRow(AvaepModel model) {
		avaepDAO.delete(model);
	}

	/**
	 * Delete AVPAGE row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvpageRow(AvpageModel model) {
		avpageDAO.deleteAVPAGE(model);
	}

	/**
	 * Delete all AVVAL rows matching the given data contained in model
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	private void deleteAvvalRows(AvvalModel model) {
		avvalDAO.deleteAVVAL(model);
	}

	/**
	 * Delete all AVRNG rows matching the given data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the rows to be
	 *            deleted.
	 */
	private void deleteAvrngRows(AvrngModel model) {
		avrngDAO.deleteAVRNG(model);
	}

	/**
	 * Delete AVALFLD row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvalfldRow(AvalfldModel model) {
		avalfldDAO.deleteAVALFLD(model);
	}

	/**
	 * Delete AVFLD row matching the data contained in model.
	 * 
	 * @param model
	 *            The object containing values to identify the row to be
	 *            deleted.
	 */
	private void deleteAvfldRow(AvFieldIndexModel model) {
		avfldDAO.deleteAVFLD(model);
	}
}
