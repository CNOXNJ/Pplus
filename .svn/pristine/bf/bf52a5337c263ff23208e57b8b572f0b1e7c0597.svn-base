package com.csc.fsg.life.webapp.pplus.csvimport;

import static com.csc.fsg.life.biz.service.BatchEventService.*;

import java.io.*;
import java.util.*;
import java.util.Map.*;
import java.util.zip.*;

import javax.faces.context.*;
import javax.servlet.http.*;

import org.richfaces.model.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.webapp.csvimport.driver.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.exception.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * This class serves as the backing bean used to support CSV Import page.
 */
public class CsvImportCustomBackingBean
	extends CsvImportBackingBean
{
	private static final long serialVersionUID = 984763853163724490L;

	public static final String IS_NAVIGATING_DIRECTLY_TO_REPORTS_KEY = "com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustomBackingBean.IS_NAVIGATING_DIRECTLY_TO_REPORTS_KEY";
	public static final String DIRECT_NAVIGATION_EVENT_BATCH_ID_KEY = "com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustomBackingBean.DIRECT_NAVIGATION_EVENT_BATCH_ID_KEY";

	private static final String CSV_FILE_EXTENSION = ".csv";
	private static final String ZIP_FILE_EXTENSION = ".zip";

	private FacesErrorUtil errorUtil = null;
	private boolean isInputSubmitted = false;

	/**
	 * In this map keys represent elements of the enum CsvEntityType, and values
	 * correspond to the required prefix of the corresponding input file names.
	 * Content type of each file is determined solely by matching the beginning
	 * of the file name against prefixes defined in this map.
	 */
	private Map<String, String> inputFileNamePrefixMap = new HashMap<String, String>();

	private BatchId batchId = null;
	private CsvImportDriver driver = null;
	private Map<CsvEntityType, String> outputReports = new HashMap<CsvEntityType, String>();

	private boolean isSubmittedToServiceManager = false;
	private int backEndImportPercentageComplete = BATCH_EVENT_NOT_STARTED;

	/**
	 * Constructor
	 */
	public CsvImportCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.csvimport.CsvImportCustom");
	}

	/**
	 * Set new value of the property <em>inputFileNamePrefixMap</em>.
	 * 
	 * @param inputFileNamePrefixMap
	 *        Injected new value of the property <em>inputFileNamePrefixMap</em>
	 */
	public void setInputFileNamePrefixMap(Map<String, String> inputFileNamePrefixMap)
	{
		this.inputFileNamePrefixMap = inputFileNamePrefixMap;
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	@Override
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();

		if (isNavigatingDirectlyToReports())
		{
			isSubmittedToServiceManager = true;
			ServiceParam param = buildServiceParam();
			ManagedBeanFactory beanFactory = getManagedBeanFactory();
			driver = new CsvImportDriver(param, beanFactory);
			checkImportCompletion();
		}
		else
		{
			isInputSubmitted = false;
		}
	}

	/**
	 * If a parameter map is present in request scope, then examine its
	 * contents, in order to determine whether the user is navigating directly
	 * to the reports page.
	 * <p>
	 * The existence of parameter map containing the element, whose key is
	 * IS_DIRECT_NAVIGATION_TO_REPORTS_KEY and value is Boolean.TRUE, is used to
	 * detect such navigation. The parameter map is constructed and placed in
	 * the request scope by CsvImportNavigationHandler.
	 * 
	 * @exception InvalidParameterException
	 */
	private boolean isNavigatingDirectlyToReports()
		throws InvalidParameterException
	{
		Map<String, ?> param = (Map<String, ?>) getParametersMap();

		if (param != null)
		{
			Boolean isNavigatingDirectlyToReports = (Boolean) param.get(IS_NAVIGATING_DIRECTLY_TO_REPORTS_KEY);
			if (isNavigatingDirectlyToReports != null && isNavigatingDirectlyToReports.booleanValue())
			{
				batchId = (BatchId) param.get(DIRECT_NAVIGATION_EVENT_BATCH_ID_KEY);
				return true;
			}
		}

		return false;
	}

	/**
	 * Upload the selected csv files, and start the import process.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String uploadAndAdd()
	{
		isSubmittedToServiceManager = false;
		backEndImportPercentageComplete = BATCH_EVENT_NOT_STARTED;

		if (!areSelectedFileNamesValid())
			return null;

		isInputSubmitted = true;
		Map<CsvEntityType, List<BufferedReader>> csvInput = null;

		ServiceParam param = buildServiceParam();
		ManagedBeanFactory beanFactory = getManagedBeanFactory();
		driver = new CsvImportDriver(param, beanFactory);

		try
		{
			csvInput = buildCsvInput();
			batchId = driver.importAll(csvInput);
			driver.retrieveHostSystemMessages(batchId);

			backEndImportPercentageComplete = BATCH_EVENT_COMPLETED;
			buildSummaryValues();
			buildOutcomeReports();
		}
		catch (IOException e)
		{
			String message = null;
			if (e.getCause() == null)
				message = e.getMessage();
			else
				message = e.getCause().getMessage();

			errorUtil.addBundleMessage("input_read_failure", message);
			e.printStackTrace();
			return null;
		}
		catch (CsvNoDataException e)
		{
			backEndImportPercentageComplete = BATCH_EVENT_INITIALIZED;
			buildSummaryValues();

			if (outputSummary.isEmpty())
			{
				errorUtil.addBundleMessage("no_data", e.getMessage());
				return null;
			}
			else
			{
				errorUtil.addBundleMessage("nothing_to_submit", e.getMessage());
				buildOutcomeReports();
			}
		}
		catch (CsvBinaryInputException e)
		{
			errorUtil.addBundleMessage("binary_input", e.getMessage());
			return null;
		}
		catch (CsvDataPersistException e)
		{
			errorUtil.addBundleMessage("persist_failure", e.getMessage());
			return null;
		}
		catch (BatchEventTimeoutException e)
		{
			batchId = e.getBatchId();
			isSubmittedToServiceManager = true;
			checkImportCompletion();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return null;
		}

		FacesUtils.setRequestAttribute("selectedNavItem", "CsvImport_ID");
		return "CSV_IMPORT_REPORT";
	}

	/**
	 * @return A new instance of a class implementing the interface
	 *         <code>ManagedBeanFactory</code>; this object will be supplied to
	 *         the import engine, and will remove from it dependency on
	 *         implementation of any specific type of import, thereby keeping
	 *         the engine generic.
	 */
	private ManagedBeanFactory getManagedBeanFactory()
	{
		ManagedBeanFactory beanFactory = new ManagedBeanFactory()
		{
			private static final long serialVersionUID = -3948571217368422374L;

			/**
			 * @return An instance of a managed bean, registered in the
			 *         framework under the indicated <em>name</em>.
			 */
			public Object getManagedBean(String name)
			{
				return getBean(name);
			}

			/**
			 * @return An instance of a managed service bean, suitable for
			 *         submission of the imported data to Service Manager for
			 *         COBOL-side processing.
			 */
			public CsvImportService getImportService()
			{
				return getCsvImportService();
			}
		};

		return beanFactory;
	}

	/**
	 * @return A flag indicating whether all selected input files have valid
	 *         names. A file name is considered valid, if its beginning matches
	 *         one of predefined prefixes. The matching prefix is used to
	 *         determine type of data imported in the input file.
	 *         <p>
	 *         A value of <em>false</em> is returned if no files are selected.
	 */
	private boolean areSelectedFileNamesValid()
	{
		boolean areFileNamesValid = true;
		int inputFileCount = 0;
		List<UploadItem> filesWithInvalidNames = new ArrayList<UploadItem>();

		if (uploadFiles != null)
		{
			for (UploadItem uploadFile : uploadFiles)
			{
				inputFileCount++;
				String actualFileName = extractBaseFileName(uploadFile.getFileName());
				if (getMatchingEntityType(actualFileName) == null)
				{
					areFileNamesValid = false;
					errorUtil.addBundleMessage("invalid_file_name", actualFileName);
					filesWithInvalidNames.add(uploadFile);
				}
			}
		}

		if (inputFileCount == 0)
		{
			errorUtil.addBundleMessage("no_files_selected");
			areFileNamesValid = false;
		}

		// uploadFiles.removeAll(filesWithInvalidNames);
		if (!filesWithInvalidNames.isEmpty())
			uploadFiles.clear();

		return areFileNamesValid;
	}

	/**
	 * @return The core part of the file name, extracted from the given
	 *         fully-qualified name. For example, if the supplied name is
	 *         "/usr/import/APR.csv", or "c:\import\APR.csv", in both cases the
	 *         returned string would be "APR.csv".
	 */
	private String extractBaseFileName(String fullyQualifiedFileName)
	{
		int lastPathSeparatorOffset = fullyQualifiedFileName.lastIndexOf('\\');
		if (lastPathSeparatorOffset < 0)
			lastPathSeparatorOffset = fullyQualifiedFileName.lastIndexOf('/');

		if (lastPathSeparatorOffset >= 0)
			fullyQualifiedFileName = fullyQualifiedFileName.substring(lastPathSeparatorOffset + 1);

		return fullyQualifiedFileName;
	}

	/**
	 * @return A map associating each input file's entity type with a list of
	 *         input streams used to provide access to contents of corresponding
	 *         input files.
	 * 
	 * @exception FileNotFoundException
	 */
	private Map<CsvEntityType, List<BufferedReader>> buildCsvInput()
		throws FileNotFoundException
	{
		Map<CsvEntityType, List<BufferedReader>> csvInput = new HashMap<CsvEntityType, List<BufferedReader>>();

		for (UploadItem uploadFile : uploadFiles)
		{
			CsvEntityType type = getMatchingEntityType(extractBaseFileName(uploadFile.getFileName()));
			List<BufferedReader> readerList = csvInput.get(type);

			if (readerList == null)
			{
				readerList = new ArrayList<BufferedReader>();
				csvInput.put(type, readerList);
			}

			readerList.add(createBufferedReader(uploadFile));
		}

		return csvInput;
	}

	/**
	 * @return An instance of BufferedReader, which can be used to access
	 *         contents of the uploaded file <em>uploadFile</em>.
	 * 
	 * @exception FileNotFoundException
	 */
	private BufferedReader createBufferedReader(UploadItem uploadFile)
		throws FileNotFoundException
	{
		InputStreamReader input = null;
		if (uploadFile.isTempFile())
		{
			File file = uploadFile.getFile();
			input = new FileReader(file);
		}
		else
		{
			InputStream byteStream = new ByteArrayInputStream(uploadFile.getData());
			input = new InputStreamReader(byteStream);
		}

		return new BufferedReader(input);
	}

	/**
	 * @return Entity type corresponding to the given <em>fileName</em>.
	 */
	private CsvEntityType getMatchingEntityType(String fileName)
	{
		String upshiftedFileName = fileName.toUpperCase();
		for (Entry<String, String> entry : inputFileNamePrefixMap.entrySet())
		{
			String prefix = entry.getValue().toUpperCase();
			if (upshiftedFileName.startsWith(prefix) && upshiftedFileName.endsWith(CSV_FILE_EXTENSION.toUpperCase()))
				return CsvEntityType.valueOf(entry.getKey());
		}

		return null;
	}

	/**
	 * @return A flag indicating whether the file upload control should be
	 *         disabled.
	 */
	public boolean isUploadDisabled()
	{
		return isInputSubmitted;
	}

	/**
	 * Check status of the import process on the COBOL side. If complete, then
	 * display applicable message.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String checkImportCompletion()
	{
		backEndImportPercentageComplete = BATCH_EVENT_NOT_STARTED;
		CsvImportService service = getCsvImportService();
		ServiceParam param = buildServiceParam();

		try
		{
			backEndImportPercentageComplete = service.getBatchEventProgressReport(param, batchId);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		try
		{
			if (isNotProcessingByServiceManager())
			{
				driver.restorePersistedImportInput(batchId);
				driver.retrieveHostSystemMessages(batchId);
				buildSummaryValues();
				buildOutcomeReports();
			}
			else
			{
				// errorUtil.addBundleMessage("import_submitted");
			}
		}
		catch (CsvDataPersistException e)
		{
			// Error in persisting input data
			errorUtil.addBundleMessage("persist_failure", e.getMessage());
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}

		return null;
	}

	/**
	 * @return A flag indicating whether the import process reports are
	 *         available for viewing. This can happen in one of two ways:
	 *         <ol>
	 *         <li>The front-side edits have failed, and the imported data will
	 *         not be submitted to the Service Manager</li>
	 *         <li>The front-side edits have successfully completed, the import
	 *         data has been submitted to the Service Manager, and the back-side
	 *         processing has been completed (successfully or unsuccessfully).</li>
	 *         </ol>
	 */
	public boolean isNotProcessingByServiceManager()
	{
		return !isProcessingByServiceManager();
	}

	/**
	 * @return A flag indicating whether the import process reports are not yet
	 *         available for viewing.
	 */
	public boolean isProcessingByServiceManager()
	{
		return isSubmittedToServiceManager && backEndImportPercentageComplete < BATCH_EVENT_COMPLETED;
	}

	/**
	 * Calculate import output summary values.
	 */
	private void buildSummaryValues()
	{
		@SuppressWarnings("unchecked")
		List<CsvImportReportPresentation> reports = (List<CsvImportReportPresentation>) outputSummary;
		reports.clear();

		int combinedSuccessfulCount = 0;
		int combinedFailedCount = 0;

		for (CsvEntityType type : CsvEntityType.values())
		{
			int successfulCount = 0;
			int failedCount = 0;

			if (driver.getTotalCountForEntityType(type) > 0)
			{
				ImportReportSummary summary = driver.getReportSummary(type);
				successfulCount = summary.getSuccessCount();
				failedCount = summary.getFailureCount();
				reports.add(new CsvImportReportPresentationImpl(type, successfulCount, failedCount));
			}

			combinedSuccessfulCount += successfulCount;
			combinedFailedCount += failedCount;
		}

		if (!reports.isEmpty())
			reports.add(0, new CsvImportReportPresentationImpl(null, combinedSuccessfulCount, combinedFailedCount));
	}

	/**
	 * Build reports suitable for display on the import outcome report page.
	 */
	private void buildOutcomeReports()
	{
		// Build a report for each imported file
		for (CsvEntityType key : CsvEntityType.values())
		{
			String report = driver.getReport(key);
			if (report != null)
				outputReports.put(key, report);
		}
	}

	/**
	 * @return A value indicating progress of the import process, cast to
	 *         Double, in order to facilitate display conversion to a percent
	 *         field.
	 */
	@Override
	public Double getImportPercentageComplete()
	{
		if (backEndImportPercentageComplete == BATCH_EVENT_NOT_STARTED)
			return new Double(0d);
		else
			return new Double(backEndImportPercentageComplete);
	}

	/**
	 * Return in the format of HTTP attachment contents of the import file of
	 * type indicated by row selection in the on-screen table.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String downloadReport()
	{
		CsvImportReportPresentation selectedRow = getOutputSummarySelectedObject();
		if (selectedRow == null)
		{
			errorUtil.addBundleMessage("report_row_selection_required");
			return null;
		}

		CsvEntityType type = selectedRow.getEntityType();
		if (type == null)
			return downloadCombinedReport();

		try
		{
			String fileName = getOutputReportFileName(type);
			HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();

			response.setContentType(FacesUtils.getServletContext().getMimeType(CSV_FILE_EXTENSION));
			response.setHeader("Content-Disposition", "attachment;filename=\"" + fileName + "\"");
			response.getWriter().write(outputReports.get(type));
			FacesContext.getCurrentInstance().responseComplete();
		}
		catch (IOException e)
		{
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Return in the format of HTTP attachment contents of all import files
	 * combined into a zip archive.<br>
	 * Default compression level and method are used during construction of the
	 * zip file.
	 * 
	 * @param type
	 *        Type of the input file, for which the report is to be returned.
	 */
	private String downloadCombinedReport()
	{
		ByteArrayOutputStream output = new ByteArrayOutputStream(1024);
		ZipOutputStream zip = new ZipOutputStream(output);

		try
		{
			for (CsvEntityType type : CsvEntityType.values())
			{
				String report = outputReports.get(type);
				if (report != null)
				{
					String fileName = getOutputReportFileName(type);
					ZipEntry entry = new ZipEntry(fileName);
					zip.putNextEntry(entry);
					zip.write(report.getBytes());
					zip.closeEntry();
				}
			}

			zip.close();

			HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
			response.setContentType(FacesUtils.getServletContext().getMimeType(ZIP_FILE_EXTENSION));

			String fileName = errorUtil.getMessage("combined_report_file_name");
			response.setHeader("Content-Disposition", "attachment;filename=\"" + fileName + ZIP_FILE_EXTENSION + ".\"");
			response.getOutputStream().write(output.toByteArray());
			FacesContext.getCurrentInstance().responseComplete();
		}
		catch (IOException e)
		{
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Build name of the file, in which output report specific to the supplied
	 * type of entity will be delivered.
	 * 
	 * @param type
	 *        Entity type, for which the output file name is to be constructed.
	 * 
	 * @return The file name to be used for output report.
	 */
	private String getOutputReportFileName(CsvEntityType type)
	{
		String prefix = inputFileNamePrefixMap.get(type.toString());
		String suffix = errorUtil.getMessage("report_file_name_suffix");

		return prefix + suffix + CSV_FILE_EXTENSION;
	}

	/**
	 * Respond to a click on the <em>Mark as Received</em> button, by marking
	 * the selected Batch Event as received.
	 * 
	 * @return A string literal used for JSF navigation.
	 */
	public String markAsReceived()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			BatchEventsIndexService service = (BatchEventsIndexService) getService("batchEventsIndexService");
			service.indicateBatchEventResponseReceived(param, batchId);

			outputReports.clear();
			isInputSubmitted = false;
			isSubmittedToServiceManager = false;
			backEndImportPercentageComplete = BATCH_EVENT_NOT_STARTED;

			return "CSV_IMPORT";
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * @return A flag indicating whether the <em>Mark as Received</em> button
	 *         should be disabled.
	 */
	public boolean isMarkAsReceivedDisabled()
	{
		if (batchId == null)
			return true;
		else
			return isProcessingByServiceManager() || outputReports.isEmpty();
	}
}