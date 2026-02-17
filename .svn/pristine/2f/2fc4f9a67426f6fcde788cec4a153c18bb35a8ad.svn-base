package com.csc.fsg.life.avm.arch.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.springframework.util.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentImportModel;
import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPromoteModel;
import com.csc.fsg.life.avm.arch.bo.AvaepModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldModel;
import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.avm.arch.bo.AvfldModel;
import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.bo.AvrngModel;
import com.csc.fsg.life.avm.arch.bo.AvvalModel;
import com.csc.fsg.life.avm.arch.bo.ExportOptionsModel;
import com.csc.fsg.life.avm.arch.bo.FieldPageIndexModel;
import com.csc.fsg.life.avm.arch.bo.PromoteAvalfldModel;
import com.csc.fsg.life.avm.arch.dao.AvaepDAO;
import com.csc.fsg.life.avm.arch.dao.AvalfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvapenDAO;
import com.csc.fsg.life.avm.arch.dao.AvfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvpfldDAO;
import com.csc.fsg.life.avm.arch.dao.AvrngDAO;
import com.csc.fsg.life.avm.arch.dao.AvvalDAO;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BundleMessage;
import com.csc.fsg.life.biz.exception.BundleMessageFactory;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.tools.xml.simple.SimpleXMLElementFactory;
import com.csc.fsg.life.tools.xml.simple.SimpleXMLEncoder;

/* Modifications: CCCV-E799 */
public class ApplicationEnvironmentExportServiceImpl
	extends AvmBusinessService
	implements ApplicationEnvironmentExportService
{
	private static final String XML_FILE_EXTENSION = ".xml";

	private BundleMessageFactory messageFactory;

	private ApplicationMaintenanceService applicationMaintenanceService;
	private EnvironmentMaintenanceService environmentMaintenanceService;
	private ProjectMaintenanceService projectMaintenanceService;
	private PageMaintenanceService pageMaintenanceService;

	private AvfldDAO avfldDAO;
	private AvalfldDAO avalfldDAO;
	private AvvalDAO avvalDAO;
	private AvrngDAO avrngDAO;
	private AvpfldDAO avpfldDAO;
	private AvaepDAO avaepDAO;
	private AvapenDAO avapenDAO;

	/**
	 * Constructor
	 */
	public ApplicationEnvironmentExportServiceImpl()
	{
		super();
		messageFactory = new BundleMessageFactory("com.csc.fsg.life.avm.arch.service.ApplicationEnvironmentExportService");
	}

	/**
	 * Set value of applicationMaintenanceService.
	 * 
	 * @param applicationMaintenanceService
	 *            An instance of ApplicationMaintenanceService.
	 */
	public void setApplicationMaintenanceService(ApplicationMaintenanceService applicationMaintenanceService)
	{
		this.applicationMaintenanceService = applicationMaintenanceService;
	}

	/**
	 * Set value of environmentMaintenanceService.
	 * 
	 * @param environmentMaintenanceService
	 *            An instance of EnvironmentMaintenanceService.
	 */
	public void setEnvironmentMaintenanceService(EnvironmentMaintenanceService environmentMaintenanceService)
	{
		this.environmentMaintenanceService = environmentMaintenanceService;
	}

	/**
	 * Set value of projectMaintenanceService.
	 * 
	 * @param projectMaintenanceService
	 *            An instance of projectMaintenanceService.
	 */
	public void setProjectMaintenanceService(ProjectMaintenanceService projectMaintenanceService)
	{
		this.projectMaintenanceService = projectMaintenanceService;
	}

	/**
	 * Set value of pageMaintenanceService.
	 * 
	 * @param pageMaintenanceService
	 *            An instance of pageMaintenanceService.
	 */
	public void setPageMaintenanceService(PageMaintenanceService pageMaintenanceService)
	{
		this.pageMaintenanceService = pageMaintenanceService;
	}

	/**
	 * @param avalfldDAO
	 *            An instance of avalfldDAO.
	 */
	public void setAvalfldDAO(AvalfldDAO avalfldDAO)
	{
		this.avalfldDAO = avalfldDAO;
	}

	/**
	 * @param avfldDAO
	 *            An instance of avfldDAO.
	 */
	public void setAvfldDAO(AvfldDAO avfldDAO)
	{
		this.avfldDAO = avfldDAO;
	}

	/**
	 * @param avrngDAO
	 *            An instance of avrngDAO.
	 */
	public void setAvrngDAO(AvrngDAO avrngDAO)
	{
		this.avrngDAO = avrngDAO;
	}

	/**
	 * @param avvalDAO
	 *            An instance of avvalDAO.
	 */
	public void setAvvalDAO(AvvalDAO avvalDAO)
	{
		this.avvalDAO = avvalDAO;
	}

	/**
	 * @param avpfldDAO
	 *            An instance of avpfldDAO.
	 */
	public void setAvpfldDAO(AvpfldDAO avpfldDAO)
	{
		this.avpfldDAO = avpfldDAO;
	}

	/**
	 * @param avaepDAO
	 *            An instance of avaepDAO.
	 */
	public void setAvaepDAO(AvaepDAO avaepDAO)
	{
		this.avaepDAO = avaepDAO;
	}

	/**
	 * @param avapenDAO
	 *            An instance of AvapenDAO.
	 */
	public void setAvapenDAO(AvapenDAO avapenDAO) {
		this.avapenDAO = avapenDAO;
	}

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
	 */
	public void exportData(ServiceParam param, ApplicationEnvironmentPromoteModel exportModel)
		throws BusinessObjectException
	{
		messageFactory.loadBundle(param.getUserContext().getLocale());

		String exportLocation = exportModel.getExportLocation();
		System.out.println("Exporting to " + exportLocation + "...");

		// Build XML DOM representation of the exported data
		Document document = buildExportDocument(param, exportModel);

		// Write export file to specified location
		writeExportFile(document, exportLocation, exportModel.getExportFileName());
		
		// Record the export to information
		String userId = param.getUserContext().getUserId8().toUpperCase();
		recordExportOccurrence(param, exportModel, userId);
	}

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
	public Document buildExportDocument(ServiceParam param, ApplicationEnvironmentPromoteModel exportModel)
		throws BusinessObjectException
	{
		AvapplModel avapplModel = fetchApplicationModel(param, exportModel.getApplicationKey());
		List avprojModelList = fetchProjectModels(param, exportModel.getApplicationKey());
		List avpageModelList = fetchApplicationPages(param, exportModel.getApplicationKey());

		// Create a document containing only the root element
		Document document = createXmlDocument();
		Element expElement = document.createElement("export");
		expElement.setAttribute("file-name", exportModel.getExportFileName());
		document.appendChild(expElement);

		// Export metadata information
		Element metaDataElement = document.createElement("metadata");
		expElement.appendChild(metaDataElement);
		metaDataElement.appendChild(exportOptionsToXML(param, document, exportModel, avapplModel));

		// Create data
		Element dataElement = document.createElement("data");
		expElement.appendChild(dataElement);

		// Export Application record (AVAPPL)
		Element applDataElement = document.createElement("application-data");
		dataElement.appendChild(applDataElement);
		Element applElement = modelToXml(document, avapplModel);
		applDataElement.appendChild(applElement);

		// Export Project records for Application (AVPROJ)
		for (Iterator i = avprojModelList.iterator(); i.hasNext();)
		{
			AvprojModel avprojModel = (AvprojModel) i.next();
			Element projectElement = modelToXml(document, avprojModel);
			applDataElement.appendChild(projectElement);
		}

		// Export Pages defined for Application (AVPAGE)
		for (Iterator i = avpageModelList.iterator(); i.hasNext();)
		{
			AvpageModel avpageModel = (AvpageModel) i.next();
			Element projectElement = modelToXml(document, avpageModel);
			applDataElement.appendChild(projectElement);
		}

		// Export Field information
		exportFieldData(document, dataElement, exportModel);

		// Return the populated XML DOM Document
		return document;
	}

	/**
	 * Create an empty XML Document tree, which will be used to build the export
	 * data.
	 * 
	 * @return Document Root of the new XML Document tree.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error occurs when creating the new Document.
	 */
	private Document createXmlDocument()
		throws BusinessObjectException
	{
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = null;

		try
		{
			db = dbf.newDocumentBuilder();
		}
		catch (ParserConfigurationException pcE)
		{
			BundleMessage message = messageFactory.getBundleMessage("document_creation_exception", pcE.getMessage());
			throw new BusinessObjectException(message);
		}

		Document document = db.newDocument();
		return document;
	}

	/**
	 * Export Field data.
	 * 
	 * @param document
	 *            The XML DOM Document object.
	 * 
	 * @param dataElement
	 *            The XML Document tree node, to which all Field data nodes are
	 *            attached, directly or indirectly.
	 * 
	 * @param exportModel
	 *            The selection of data to be exported.
	 */
	private void exportFieldData(Document document, Element dataElement, ApplicationEnvironmentPromoteModel exportModel)
	{
		Element fieldDataElement = document.createElement("field-data");
		dataElement.appendChild(fieldDataElement);

		for (Iterator i = exportModel.getPromoteAvalfldModelList().iterator(); i.hasNext();)
		{
			PromoteAvalfldModel exportField = (PromoteAvalfldModel) i.next();
			Element fieldElement = document.createElement("field");
			fieldDataElement.appendChild(fieldElement);

			AvfldModel avfldModel = fetchAvfldModel(exportField);
			Element avfldElement = modelToXml(document, avfldModel);
			fieldElement.appendChild(avfldElement);

			AvalfldModel avalfldModel = fetchAvalfldModel(exportField);
			Element avalfldElement = modelToXml(document, avalfldModel);
			fieldElement.appendChild(avalfldElement);

			if (avfldModel.getFieldType().equals("L"))
			{
				List avvalModelList = fetchAvvalModelList(exportField);
				for (Iterator iAvval = avvalModelList.iterator(); iAvval.hasNext();)
				{
					AvvalModel avvalModel = (AvvalModel) iAvval.next();
					Element avvalElement = modelToXml(document, avvalModel);
					fieldElement.appendChild(avvalElement);
				}
			}
			else
			{
				List avrngModelList = fetchAvrngModelList(exportField);
				for (Iterator iAvrng = avrngModelList.iterator(); iAvrng.hasNext();)
				{
					AvrngModel avrngModel = (AvrngModel) iAvrng.next();
					Element avrngElement = modelToXml(document, avrngModel);
					fieldElement.appendChild(avrngElement);
				}
			}

			List avpfldidxModelList = fetchAvpfldidxModelList(exportField);
			for (Iterator iAvpfldidx = avpfldidxModelList.iterator(); iAvpfldidx.hasNext();)
			{
				FieldPageIndexModel fieldPageIndexModel = (FieldPageIndexModel) iAvpfldidx.next();
				fieldPageIndexModel.setFieldName(exportField.getFieldName());
				List avpfldModelList = fetchAvpfldModelList(exportField, fieldPageIndexModel);
				for (Iterator iAvpfld = avpfldModelList.iterator(); iAvpfld.hasNext();)
				{
					AvpfldModel avpfldModel = (AvpfldModel) iAvpfld.next();
					Element avpfldElement = modelToXml(document, avpfldModel);
					fieldElement.appendChild(avpfldElement);
				}
			}

			for (Iterator iAvpfldidx = avpfldidxModelList.iterator(); iAvpfldidx.hasNext();)
			{
				FieldPageIndexModel fieldPageIndexModel = (FieldPageIndexModel) iAvpfldidx.next();
				List avaepModelList = fetchAvaepModelList(exportField, fieldPageIndexModel);
				for (Iterator iAvaep = avaepModelList.iterator(); iAvaep.hasNext();)
				{
					AvaepModel avaepModel = (AvaepModel) iAvaep.next();
					Element avaepElement = modelToXml(document, avaepModel);
					fieldElement.appendChild(avaepElement);
				}
			}
		}
	}

	/**
	 * Build the XML Element EXPORTOPTIONDATA, along with attribute values
	 * reflecting the selected export options.
	 * 
	 * @param param
	 *            Run-time information.
	 * 
	 * @param document
	 *            Root node of the processed XML document.
	 * 
	 * @param promoteModel
	 *            The container with information selected for export.
	 * 
	 * @param avapplModel
	 *            Model of the Application, whose data is being exported.
	 * 
	 * @return Element This is the new XML Element.
	 */
	private Element exportOptionsToXML(ServiceParam param, Document document, ApplicationEnvironmentPromoteModel promoteModel, AvapplModel avapplModel)
	{
		ExportOptionsModel optionsModel = (ExportOptionsModel) getBean("exportOptionsModel");

		optionsModel.setApplId(avapplModel.getApplId());
		optionsModel.setApplKey(avapplModel.getApplKey());
		optionsModel.setFromEnvKey(promoteModel.getEnvironmentKey());

		AvenvModel fromEnv = (AvenvModel) getBean("avenvModel");
		fromEnv.setEnvrnmntKey(promoteModel.getEnvironmentKey());
		fromEnv = fetchEnvironmentModel(param, fromEnv);
		optionsModel.setFromEnvId(fromEnv.getEnvrnmntId());

		optionsModel.setExportOption(promoteModel.getPromotionOption());
		optionsModel.setExportDesc(promoteModel.getPromotionDesc());
		optionsModel.setExportChgDate(promoteModel.getPromotionChgDate());
		optionsModel.setExportProject(promoteModel.getPromotionProject());
		optionsModel.setExportType("F");

		String toEnvKey = "";
		if (StringUtils.hasText(promoteModel.getToEnvironmentId()))
		{
			AvenvModel toEnv = (AvenvModel) getBean("avenvModel");
			toEnv.setEnvrnmntId(promoteModel.getToEnvironmentId());
			toEnv = fetchEnvironmentModel(param, toEnv);
			toEnvKey = toEnv.getEnvrnmntKey();
		}
		optionsModel.setToEnvKey(toEnvKey);

		return modelToXml(document, optionsModel);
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
	private void recordExportOccurrence(ServiceParam param,
									    ApplicationEnvironmentPromoteModel exportModel,
			                            String userId) 
	{
		// Fetch Application Environment
		AvapenModel avapenModel = (AvapenModel) getBean("avapenModel");
		avapenModel.setApplKey(exportModel.getApplicationKey());
		avapenModel.setEnvrnmntKey(exportModel.getEnvironmentKey());
		avapenModel = avapenDAO.selectByPrimaryKey(avapenModel);

		// Update Application Environment
		avapenModel.setToPrmtBy(param.getUserContext().getUserId8().toUpperCase());
		avapenModel.setToPrmtChgDate(exportModel.getPromotionChgDate());
		avapenModel.setToPrmtChgProj(exportModel.getPromotionProject());
		avapenModel.setToPrmtDate(new Date());
		avapenModel.setToPrmtTimestamp(new Timestamp(avapenModel.getToPrmtDate().getTime()));
		avapenModel.setToPrmtEnvrm(null);
		avapenModel.setToPrmtOption(exportModel.getPromotionOption());
		avapenModel.setToExportFile(exportModel.getExportFileName() + ".xml");

		avapenModel.setLstChangedBy(userId);
		avapenModel.setLstChangeDate(null);
		avapenModel.setTimeStamp(null);
		avapenDAO.updateAVAPEN(avapenModel);
	}

	/**
	 * Build an XML Element, along with attribute values reflecting contents of
	 * model.
	 * 
	 * @param document
	 *            Root element of the XML Document tree.
	 * 
	 * @param model
	 *            Container with data to be used for construction.
	 * 
	 * @return Element The new XML Element.
	 */
	private Element modelToXml(final Document document, Object model)
	{
		SimpleXMLElementFactory elementFactory = new SimpleXMLElementFactory()
		{
			/**
			 * @see Document#createElement(String) createElement
			 */
			public Element createElement(String tagName)
			{
				return document.createElement(tagName);
			}
		};

		SimpleXMLEncoder encoder = new SimpleXMLEncoder();
		Element element = encoder.buildXML(model, elementFactory);
		return element;
	}

	/**
	 * Retrieve the Application, whose key matches appKey.
	 * 
	 * @param param
	 *            Run-time information.
	 * 
	 * @param appKey
	 *            Key to use on fetch.
	 * 
	 * @return AvapplModel This is the retrieved Application.
	 */
	private AvapplModel fetchApplicationModel(ServiceParam param, String appKey)
	{
		AvapplModel model = (AvapplModel) getBean("avapplModel");
		model.setApplKey(appKey);
		List appList = applicationMaintenanceService.getMatchingApplicationList(param, model);
		model = (AvapplModel) appList.get(0);
		return model;
	}

	/**
	 * Retrieve the list of Environments matching the given input.
	 * 
	 * @param param
	 *            Run-time information.
	 * 
	 * @param model
	 *            Container with input information.
	 * 
	 * @return List This is the list of retrieved Projects.
	 */
	private AvenvModel fetchEnvironmentModel(ServiceParam param, AvenvModel model)
	{
		List envList = environmentMaintenanceService.fetchEnvironments(param, model);
		model = (AvenvModel) envList.get(0);
		return model;
	}

	/**
	 * Retrieve the list of Projects, whose keys match appKey.
	 * 
	 * @param param
	 *            Run-time information.
	 * 
	 * @param appKey
	 *            Key to use on fetch.
	 * 
	 * @return List This is the list of retrieved Projects.
	 */
	private List fetchProjectModels(ServiceParam param, String appKey)
	{
		AvprojModel model = (AvprojModel) getBean("avprojModel");
		model.setApplKey(appKey);
		List projList = projectMaintenanceService.getMatchingProjectList(param, model);
		return projList;
	}

	/**
	 * Retrieve the list of Pages, whose keys match appKey.
	 * 
	 * @param param
	 *            Run-time information.
	 * 
	 * @param appKey
	 *            Key to use on fetch.
	 * 
	 * @return List This is the list of retrieved Pages.
	 */
	private List fetchApplicationPages(ServiceParam param, String appKey)
	{
		AvpageModel model = (AvpageModel) getBean("avpageModel");
		model.setApplKey(appKey);
		List pageList = pageMaintenanceService.getMatchingPageList(param, model);
		return pageList;
	}

	/**
	 * Retrieve the Avfld row matching exportField.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return AvfldModel The fetched row data.
	 */
	private AvfldModel fetchAvfldModel(PromoteAvalfldModel exportField)
	{
		AvfldModel model = (AvfldModel) getBean("avfldModel");
		model.setFieldKey(exportField.getFieldKey());
		model = avfldDAO.selectByPrimaryKey(model);
		return model;
	}

	/**
	 * Retrieve the Avalfld row matching exportField.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return AvalfldModel The fetched row data.
	 */
	private AvalfldModel fetchAvalfldModel(PromoteAvalfldModel exportField)
	{
		AvalfldModel model = (AvalfldModel) getBean("avalfldModel");
		model.setApplKey(exportField.getApplKey());
		model.setEnvrnmntKey(exportField.getEnvrnmntKey());
		model.setFieldKey(exportField.getFieldKey());
		model = avalfldDAO.selectByPrimaryKey(model);
		return model;
	}

	/**
	 * Retrieve a list of Avval rows matching exportField.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvvalModelList(PromoteAvalfldModel exportField)
	{
		AvvalModel model = (AvvalModel) getBean("avvalModel");
		model.setFieldKey(exportField.getFieldKey());
		List avvalList = avvalDAO.selectListFromAVVAL(model);
		return avvalList;
	}

	/**
	 * Retrieve a list of Avrng rows matching exportField.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvrngModelList(PromoteAvalfldModel exportField)
	{
		AvrngModel model = (AvrngModel) getBean("avrngModel");
		model.setFieldKey(exportField.getFieldKey());
		List avvalList = avrngDAO.selectListFromAVRNG(model);
		return avvalList;
	}

	/**
	 * Retrieve a list of Avpfldidx rows matching exportField.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvpfldidxModelList(PromoteAvalfldModel exportField)
	{
		FieldPageIndexModel model = (FieldPageIndexModel) getBean("fieldPageIndexModel");
		model.setApplKey(exportField.getApplKey());
		model.setEnvrnmntKey(exportField.getEnvrnmntKey());
		model.setFieldName(exportField.getFieldName());
		List avpfldidxList = avpfldDAO.selectPagesForField(model);
		return avpfldidxList;
	}

	/**
	 * Retrieve a list of Avpfld rows matching data in fieldPageIndexModel.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @param fieldPageIndexModel
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvpfldModelList(PromoteAvalfldModel exportField, FieldPageIndexModel fieldPageIndexModel)
	{
		AvpfldModel model = (AvpfldModel) getBean("avpfldModel");
		model.setEnvrnmntKey(exportField.getEnvrnmntKey());
		model.setPageKey(fieldPageIndexModel.getPageKey());
		model.setFieldName(fieldPageIndexModel.getFieldName());
		List avpfldList = avpfldDAO.selectListFromAVPFLD(model);
		return avpfldList;
	}

	/**
	 * Retrieve a list of Avaep rows matching data in fieldPageIndexModel.
	 * 
	 * @param exportField
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @param fieldPageIndexModel
	 *            Container for data used to identify the row to fetch.
	 * 
	 * @return List The fetched rows data.
	 */
	private List fetchAvaepModelList(PromoteAvalfldModel exportField, FieldPageIndexModel fieldPageIndexModel)
	{
		AvaepModel model = (AvaepModel) getBean("avaepModel");
		model.setApplKey(exportField.getApplKey());
		model.setEnvrnmntKey(exportField.getEnvrnmntKey());
		model.setPageKey(fieldPageIndexModel.getPageKey());
		List avaepList = avaepDAO.selectList(model);
		return avaepList;
	}

	/**
	 * Transform the given document to a String representation, and write it to
	 * specified file at exportLocation.
	 * 
	 * @param document
	 *            Root node of the XML document to be transformed and written
	 *            out to a file.
	 * 
	 * @param exportLocation
	 *            This is the file system directory, where output file is to be
	 *            written.
	 * 
	 * @param filename
	 *            This is the file, where contents of the transformed XML
	 *            document will be written.
	 */
	private void writeExportFile(Document document, String exportLocation, String filename)
		throws BusinessObjectException
	{
		// If the export directory does not exist, create it
		File locFile = new File(exportLocation);
		if (!locFile.exists())
			locFile.mkdirs();

		// Transform the XML Document into a text representation, and write it
		// to the output location.
		FileOutputStream out = null;
		try
		{
			TransformerFactory tFactory = TransformerFactory.newInstance();
			Transformer transformer = tFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
			DOMSource source = new DOMSource(document);

			String path = exportLocation + filename + XML_FILE_EXTENSION;
			out = new FileOutputStream(path);
			StreamResult result = new StreamResult(out);
			transformer.transform(source, result);
		}
		catch (Exception e)
		{
			throw new BusinessObjectException(e.getMessage());
		}
		finally
		{
			if (out != null)
			{
				try
				{
					out.close();
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
			}
		}
	}
}
