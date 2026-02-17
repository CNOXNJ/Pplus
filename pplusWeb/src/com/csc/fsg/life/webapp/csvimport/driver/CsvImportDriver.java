package com.csc.fsg.life.webapp.csvimport.driver;

import java.io.*;
import java.util.*;
import java.util.Map.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.exception.*;
import com.csc.fsg.life.webapp.csvimport.structure.*;

/**
 * This class is the primary driver of the facility to import
 * comma-separated-value (csv) input data into the system.
 */
public class CsvImportDriver
	implements Serializable
{
	private static final long serialVersionUID = -1098745657301734290L;

	private static final String RESPONSE_COLUMN_HEADER = "ERROR-AREA";

	private ServiceParam param = null;
	private ManagedBeanFactory beanFactory = null;

	/**
	 * This map is used for storage of column headers for each input csv file,
	 * which are required when a copy of the input is being restored in the
	 * process of construction of output reports, which include both copy of the
	 * original input, and any messages returned from Service Manager.
	 * <p>
	 * The following diagram illustrates sample associations between map
	 * elements:
	 * 
	 * <pre>
	 * entity type 1 --&gt; | column 1 header
	 *                   | column 2 header
	 *                   | column 3 header
	 *                   | ...
	 *                   
	 * entity type 2 --&gt; | column 1 header
	 *                   | column 2 header
	 *                   | ...
	 *                   
	 * ...
	 * </pre>
	 */
	private HashMap<CsvEntityType, String[]> columnHeaders = new HashMap<CsvEntityType, String[]>();

	/**
	 * Each of the elements of this map is a list of objects, each of which
	 * represents a single imported entity, i.e. one input line (other than the
	 * header) from a csv file. If the corresponding entity has not yet been
	 * processed (successfully or not), this object is also used as a wrapper
	 * for the corresponding copy object, which can best be described as another
	 * representation of this entity's data. It is the copy object, that
	 * eventually gets submitted to Service Manager.
	 * <p>
	 * The following diagram illustrates sample associations between map
	 * elements:
	 * 
	 * <pre>
	 * entity type 1 --&gt; | entity 1 of type 1
	 *                   | entity 2 of type 1
	 *                   | entity 3 of type 1
	 *                   | ...
	 *                   
	 * entity type 2 --&gt; | entity 1 of type 2
	 *                   | entity 2 of type 2
	 *                   | ...
	 *                   
	 * ...
	 * </pre>
	 */
	private HashMap<CsvEntityType, List<CsvEntity>> columnData = new HashMap<CsvEntityType, List<CsvEntity>>();

	/**
	 * This map is used for translation of the position of each transaction in
	 * the submitted sequence of transactions, to position of the corresponding
	 * element in the map <em>columnData</em>. Such translation is then used to
	 * identify source file lines, to which response messages are to be
	 * inserted.
	 * <p>
	 * The following diagram illustrates sample associations between map
	 * elements:
	 * 
	 * <pre>
	 * entity type 1 --&gt; | trx sequence line 1 --&gt; column data for entity type 1, item #3
	 *                   | trx sequence line 2 --&gt; column data for entity type 1, item #4
	 *                   | trx sequence line 3 --&gt; column data for entity type 1, item #6
	 *                   | ...
	 *                   
	 * entity type 2 --&gt; | trx sequence line 4 --&gt; column data for entity type 2, item #1
	 *                   | trx sequence line 5 --&gt; column data for entity type 2, item #2
	 *                   | ...
	 *                   
	 * ...
	 * </pre>
	 */
	private HashMap<CsvEntityType, HashMap<Integer, Integer>> trxSequenceMap = new HashMap<CsvEntityType, HashMap<Integer, Integer>>();

	/**
	 * This map is used to track logical connections between an entity, and its
	 * child entities.
	 * <p>
	 * The following illustrates sample association between map elements:
	 * 
	 * <pre>
	 * column data for top-level entity type 1, item #1, (child copy object in list accessed with method &quot;ABC&quot;, occurrence 0) 
	 *                          --&gt; column data for child entity type 5, item #7 
	 * column data for top-level entity type 2, item #7, (child copy object in list accessed with method &quot;DEF&quot;, occurrence 4) 
	 *                          --&gt; column data for child entity type 9, item #3 
	 * ...
	 * </pre>
	 */
	private HashMap<CsvEntityPointer, CsvEntityPointer> childEntityMap = new HashMap<CsvEntityPointer, CsvEntityPointer>();

	/**
	 * Constructor.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 */
	public CsvImportDriver(ServiceParam param, ManagedBeanFactory beanFactory)
	{
		this.param = param;
		this.beanFactory = beanFactory;
	}

	/**
	 * @param csvInput
	 *        A map associating each applicable entity type with a list of input
	 *        streams used to provide access to input files with contents of
	 *        matching type.
	 * 
	 * @return Unique identifier of the Batch Event.
	 * 
	 * @exception IOException
	 * @exception CsvNoDataException
	 * @exception CsvBinaryInputException
	 * @exception CsvDataPersistException
	 * @exception BusinessException
	 */
	public BatchId importAll(Map<CsvEntityType, List<BufferedReader>> csvInput)
		throws IOException, CsvNoDataException, CsvBinaryInputException, CsvDataPersistException, BusinessException
	{
		parseInputData(csvInput);
		BatchId batchId = submitToServiceManager();
		return batchId;
	}

	/**
	 * Read the input data and parse all fields. Store the parsed values in
	 * <em>allEntities</em>.
	 * 
	 * @param csvInput
	 *        A map associating each applicable entity type with a list of input
	 *        streams used to provide access to input files with contents of
	 *        matching type.
	 * 
	 * @exception IOException
	 * @exception CsvBinaryInputException
	 * @exception BusinessException
	 */
	private void parseInputData(Map<CsvEntityType, List<BufferedReader>> csvInput)
		throws IOException, CsvBinaryInputException, BusinessException
	{
		// Parse input data
		Set<Entry<CsvEntityType, List<BufferedReader>>> entrySet = csvInput.entrySet();
		for (Entry<CsvEntityType, List<BufferedReader>> entry : entrySet)
		{
			CsvEntityType type = entry.getKey();
			List<CsvEntity> entities = new ArrayList<CsvEntity>();
			for (BufferedReader reader : entry.getValue())
				entities.addAll(parseInputFile(type, reader));

			columnData.put(type, entities);
		}

		// Create structural connections
		CsvEntityStructuralizer[] structuralizers = CsvEntityStructuralizerFactory.getStructuralizerChain();
		for (CsvEntityStructuralizer structuralizer : structuralizers)
		{
			HashMap<CsvEntityPointer, CsvEntityPointer> structureMap = structuralizer.structuralize(columnData);
			childEntityMap.putAll(structureMap);
		}
	}

	/**
	 * Read all lines in the input csv file used to provide <em>input</em>
	 * reader's data, and create a list of objects representing each of these
	 * lines.
	 * 
	 * @param type
	 *        Type of the input csv file.
	 * 
	 * @param input
	 *        A Reader set up to provide contents of the input file.
	 * 
	 * @exception IOException
	 * @exception CsvBinaryInputException
	 */
	private List<CsvEntity> parseInputFile(CsvEntityType type, BufferedReader input)
		throws IOException, CsvBinaryInputException
	{
		List<CsvEntity> entities = new ArrayList<CsvEntity>();

		// First line contains column labels.
		String[] headers = buildHeadersArray(input);
		if (headers == null)
			return entities;
		else
			columnHeaders.put(type, headers);

		// Subsequent lines contain input data.
		int lineNbr = 2;
		String lineContents = input.readLine();
		while (lineContents != null)
		{
			// A line must contain plain text with no tabs.
			if (lineContents.matches("^.*\\p{Cntrl}.*$"))
				throw new CsvBinaryInputException();

			// A line must have at least one character other than white space
			// and a comma, in order to be considered source of data to import.
			if (lineContents.matches("^.*[^\\s,].*$"))
			{
				PPlusUserContext userContext = (PPlusUserContext) param.getUserContext();
				CsvEntity entity = CsvEntityFactory.getEntityInstance(userContext, beanFactory, type, headers, lineContents, lineNbr++);
				entities.add(entity);
			}

			lineContents = input.readLine();
		}

		return entities;
	}

	/**
	 * Read the first line of the input csv file, and create an array of String
	 * values, representing column header labels.
	 * 
	 * @param input
	 *        A Reader set up to provide contents of the input file.
	 * 
	 * @exception IOException
	 * @exception CsvBinaryInputException
	 */
	private String[] buildHeadersArray(BufferedReader input)
		throws IOException, CsvBinaryInputException
	{
		String headerRow = input.readLine();
		if (headerRow == null)
			return null;

		if (headerRow.matches("^.*\\p{Cntrl}.*$"))
			throw new CsvBinaryInputException();

		String[] headers = headerRow.split(",", -1);
		for (int i = 0, n = headers.length; i < n; i++)
			headers[i] = headers[i].trim();

		// If empty cells are found at the end of the header row, then remove
		// them.
		List<String> fixedHeaderList = Arrays.asList(headers);
		List<String> headerList = new ArrayList<String>(fixedHeaderList);
		for (int i = headerList.size() - 1; i >= 0; i--)
		{
			if (headerList.get(i).length() == 0)
				headerList.remove(i);
			else
				break;
		}

		// If the ERROR-AREA column is not already present in the input, then
		// add it as the last column.
		headers = headerList.toArray(new String[0]);
		if (!headers[headers.length - 1].trim().equals(RESPONSE_COLUMN_HEADER))
		{
			String[] headersWithResponseCol = new String[headers.length + 1];
			for (int i = 0, n = headers.length; i < n; i++)
				headersWithResponseCol[i] = headers[i];

			headersWithResponseCol[headersWithResponseCol.length - 1] = RESPONSE_COLUMN_HEADER;
			headers = headersWithResponseCol;
		}

		return headers;
	}

	/**
	 * Submit the uploaded and parsed values to Service Manager for back-end
	 * processing.
	 * <p>
	 * As the list of transactions, which will be sent out to Service Manager is
	 * constructed, also maintain a map of position of each transaction in the
	 * submitted sequence to position of the corresponding line of text in the
	 * input csv file. This map will be used to identify source file lines, to
	 * which response messages are to be inserted.
	 * 
	 * @return Unique identifier of the Batch Event.
	 * 
	 * @exception CsvNoDataException
	 * @exception CsvDataPersistException
	 * @exception BusinessException
	 */
	private BatchId submitToServiceManager()
		throws CsvNoDataException, CsvDataPersistException, BusinessException
	{
		List<BatchInputItem> importData = new ArrayList<BatchInputItem>();
		List<CsvEntity> finalEntitySequence = sortInputData();
		trxSequenceMap.clear();

		for (int i = 0, n = finalEntitySequence.size(); i < n; i++)
		{
			CsvEntity entity = finalEntitySequence.get(i);
			if (entity.isRootCopybook() && !entity.isStateCompleted() && !entity.isStateFailed())
			{
				HashMap<Integer, Integer> entityTypeTrxSequenceMap = trxSequenceMap.get(entity.getEntityType());
				if (entityTypeTrxSequenceMap == null)
				{
					entityTypeTrxSequenceMap = new HashMap<Integer, Integer>();
					trxSequenceMap.put(entity.getEntityType(), entityTypeTrxSequenceMap);
				}

				entityTypeTrxSequenceMap.put(new Integer(importData.size()), new Integer(entity.getListOrigin()));
				importData.add(entity.getImportInputItem());
			}
		}

		if (trxSequenceMap.isEmpty())
			throw new CsvNoDataException();

		CsvImportService service = beanFactory.getImportService();
		BatchId batchId = service.submitImportEvent(param, importData, columnHeaders, columnData, trxSequenceMap, childEntityMap);
		return batchId;
	}

	/**
	 * Sort input data. This is accomplished in three steps:
	 * <ol>
	 * <li>All elements of <code>columnData</code> are sorted in ascending
	 * <code>CsvEntityType</code> order. This will guarantee the basic order of
	 * transactions. For example, AgentPersonal information will be created
	 * before Contracts, which will be created before Agreements, etc.</li>
	 * <li>Real-time financial entity objects are sorted based on requirements
	 * originating on the COBOL side of the system.</li>
	 * <li>All objects are combined into a single list. At this point each
	 * object is equipped with a pointer, which can be used to determine the
	 * original position in <code>columnData</code>. This information is
	 * essential for construction of <code>trxSequenceMap</code>, which will be
	 * used to point status and error information returned in XGREPOS from
	 * service manager, back to the original <code>CsvEntity</code> objects,
	 * which will then be used to produce the output report.</li>
	 * </ol>
	 */
	private List<CsvEntity> sortInputData()
	{
		List<CsvEntity> finalList = new ArrayList<CsvEntity>();
		List<CsvRealTimeFinancialEntity> realTimeFinancialEntities = new ArrayList<CsvRealTimeFinancialEntity>();

		// Sort the list of Map Entry objects in CsvEntityType order.
		List<Entry<CsvEntityType, List<CsvEntity>>> sortedListOfEntityLists = new ArrayList<Entry<CsvEntityType, List<CsvEntity>>>(columnData.entrySet());
		Collections.sort(sortedListOfEntityLists, new Comparator<Entry<CsvEntityType, List<CsvEntity>>>() {
			public int compare(Entry<CsvEntityType, List<CsvEntity>> e1, Entry<CsvEntityType, List<CsvEntity>> e2)
			{
				return e1.getKey().compareTo(e2.getKey());
			};
		});

		for (int i = 0, n1 = sortedListOfEntityLists.size(); i < n1; i++)
		{
			Entry<CsvEntityType, List<CsvEntity>> mapItem = sortedListOfEntityLists.get(i);
			List<CsvEntity> entityList = mapItem.getValue();

			for (int j = 0, n2 = entityList.size(); j < n2; j++)
			{
				CsvEntity entity = entityList.get(j);
				entity.setListOrigin(j);

				if (entity.isRealTimeFinancialEntity())
					realTimeFinancialEntities.add((CsvRealTimeFinancialEntity) entity);
				else
					finalList.add(entity);
			}
		}

		// Sort real-time financial entities according to the criteria expected
		// on the COBOL side.
		Collections.sort(realTimeFinancialEntities, new Comparator<CsvRealTimeFinancialEntity>() {
			public int compare(CsvRealTimeFinancialEntity e1, CsvRealTimeFinancialEntity e2)
			{
				return e1.compareTo(e2);
			};
		});

		// Combine all entities into one list, while preserving the order
		// established by the above sort.
		for (int i = 0, n = realTimeFinancialEntities.size(); i < n; i++)
			finalList.add(realTimeFinancialEntities.get(i));

		return finalList;
	}

	/**
	 * @param type
	 *        Type of the input csv file.
	 * 
	 * @return The total number of entities of type <em>type</em>.
	 */
	public int getTotalCountForEntityType(CsvEntityType type)
	{
		List<CsvEntity> allRows = columnData.get(type);

		if (allRows == null)
			return 0;
		else
			return allRows.size();
	}

	/**
	 * @param type
	 *        Type of the input csv file.
	 * 
	 * @return Summary report of import outcome for entity type <em>type</em>.
	 */
	public ImportReportSummary getReportSummary(CsvEntityType type)
	{
		int totalCount = 0;
		int successCount = 0;
		int failureCount = 0;

		List<CsvEntity> allRows = columnData.get(type);
		if (allRows != null)
		{
			for (CsvEntity row : allRows)
			{
				totalCount++;
				if (row.isStateCompleted())
					successCount++;
				if (row.isStateFailed())
					failureCount++;
			}
		}

		return new ImportReportSummary(totalCount, successCount, failureCount);
	}

	/**
	 * @param type
	 *        Type of the input csv file.
	 * 
	 * @return A string value equivalent to the input csv file of the type
	 *         matching <em>type</em>, with error messages in the last column.
	 *         Include only entities corresponding to csv input file rows, which
	 *         were used to produce transactions, which failed. No output will
	 *         be provided for transactions, which were completed successfully.
	 */
	public String getReport(CsvEntityType type)
	{
		List<CsvEntity> entityList = columnData.get(type);
		if (entityList == null)
			return null;

		StringBuffer buf = buildHeaderRow(type);
		for (int i = 0, n = entityList.size(); i < n; i++)
		{
			CsvEntity entity = entityList.get(i);
			if (!entity.isStateCompleted())
			{
				buf.append(entity.toCsv());
				buf.append("\n");
			}
		}

		return buf.toString();
	}

	/**
	 * @param type
	 *        Type of the input csv file.
	 * 
	 * @return A StringBuffer representation of the header row from the first
	 *         row of the input csv file, matching <em>type</em>.
	 */
	private StringBuffer buildHeaderRow(CsvEntityType type)
	{
		StringBuffer buf = new StringBuffer();
		String[] headers = columnHeaders.get(type);

		if (headers != null)
		{
			for (int i = 0, n = headers.length; i < n; i++)
			{
				buf.append(headers[i]);
				if (i < n - 1)
					buf.append(',');
			}
		}

		buf.append("\n");
		return buf;
	}

	/**
	 * When navigating directly to the reports page, the relevant portion of
	 * internal state of this object needs to be restored to reflect the state
	 * at the time the most recent import was submitted. The state may have been
	 * lost since then, because the user had the opportunity to navigate to
	 * other pages, and even to start a new browser session, possibly from a
	 * different computer.
	 * 
	 * @param batchId
	 *        Unique identifier of the Batch Event used to wrap all submitted
	 *        transaction into one unit of work.
	 * 
	 * @exception CsvDataPersistException
	 */
	public void restorePersistedImportInput(BatchId batchId)
		throws CsvDataPersistException
	{
		CsvImportService service = beanFactory.getImportService();

		try
		{
			Serializable[] restoredInput = service.getPersistedImportInput(param, batchId);

			@SuppressWarnings("unchecked")
			HashMap<CsvEntityType, String[]> restoredColumnHeaders = (HashMap<CsvEntityType, String[]>) restoredInput[0];
			columnHeaders = restoredColumnHeaders;

			@SuppressWarnings("unchecked")
			HashMap<CsvEntityType, List<CsvEntity>> restoredColumnData = (HashMap<CsvEntityType, List<CsvEntity>>) restoredInput[1];
			columnData = restoredColumnData;

			@SuppressWarnings("unchecked")
			HashMap<CsvEntityType, HashMap<Integer, Integer>> restoredTrxSequenceMap = (HashMap<CsvEntityType, HashMap<Integer, Integer>>) restoredInput[2];
			trxSequenceMap = restoredTrxSequenceMap;

			@SuppressWarnings("unchecked")
			HashMap<CsvEntityPointer, CsvEntityPointer> restoredChildEntityMap = (HashMap<CsvEntityPointer, CsvEntityPointer>) restoredInput[3];
			childEntityMap = restoredChildEntityMap;
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			throw new CsvDataPersistException(e.getMessage());
		}
		finally
		{
			if (columnHeaders == null)
				columnHeaders = new HashMap<CsvEntityType, String[]>();
			if (columnData == null)
				columnData = new HashMap<CsvEntityType, List<CsvEntity>>();
			if (trxSequenceMap == null)
				trxSequenceMap = new HashMap<CsvEntityType, HashMap<Integer, Integer>>();
		}
	}

	/**
	 * Retrieve any messages that may have been generated in the course of the
	 * import process on the host system, and apply them to the image of the
	 * input data, which will be made available for the user do download and
	 * examine.
	 * 
	 * @param batchId
	 *        Unique identifier of the Batch Event used to wrap all submitted
	 *        transaction into one unit of work.
	 * 
	 * @exception BusinessException
	 */
	public void retrieveHostSystemMessages(BatchId batchId)
		throws BusinessException
	{
		if (columnData == null || columnData.isEmpty())
			return;

		CsvImportService service = beanFactory.getImportService();
		Map<Integer, BatchEventTrxReport> allTrxReports = service.getBatchEventMessages(param, batchId);
		if (allTrxReports == null || allTrxReports.isEmpty())
			return;

		for (Entry<CsvEntityType, HashMap<Integer, Integer>> trxSequenceMapEntry : trxSequenceMap.entrySet())
		{
			CsvEntityType entityType = trxSequenceMapEntry.getKey();
			HashMap<Integer, Integer> sequenceMap = trxSequenceMap.get(entityType);
			List<CsvEntity> inputItems = columnData.get(entityType);

			for (Entry<Integer, Integer> sequenceEntry : sequenceMap.entrySet())
			{
				Integer oneBasedAllTrxIdx = new Integer(sequenceEntry.getKey().intValue() + 1);
				BatchEventTrxReport trxReport = allTrxReports.get(oneBasedAllTrxIdx);

				if (trxReport != null)
				{
					Integer curTypeTrxIdx = sequenceEntry.getValue();
					CsvEntity inputItem = inputItems.get(curTypeTrxIdx.intValue());
					indicateEntityImportOutcome(entityType, curTypeTrxIdx, inputItem, trxReport);
				}
			}
		}
	}

	/**
	 * Examine data corresponding to every line in each of the imported csv
	 * files, and identify all lines, whose Parent CSV Entity key matches that
	 * of the given <em>inputItem</em>.<br>
	 * Apply import outcome information provided in <em>trxReport</em> to each
	 * of the identified lines.
	 * <p>
	 * The result information may be applied to multiple input lines, because
	 * some transactions are comprised of several copybooks, which may be
	 * constructed based on input of many CSV Entity types. Import status, and
	 * any error messages reported by the host system are equally applicable to
	 * each of these input rows.
	 */
	private void indicateEntityImportOutcome(CsvEntityType entityType, Integer trxIdx, CsvEntity inputItem, BatchEventTrxReport trxReport)
	{
		indicateOutcomeForSpecificEntity(entityType, trxIdx, inputItem, trxReport);

		CsvEntityKey compareKey = inputItem.getParentEntityKey();
		for (Entry<CsvEntityType, List<CsvEntity>> columnDataEntry : columnData.entrySet())
		{
			for (CsvEntity inputRow : columnDataEntry.getValue())
			{
				if (!inputRow.isRootCopybook() && inputRow.isMatchingParentEntityKey(compareKey))
				{
					if (trxReport.isFailed())
					{
						if (inputItem.isParentEntity())
							inputRow.indicateFailure(entityType);
					}
					else
					{
						indicateOutcomeForSpecificEntity(entityType, trxIdx, inputRow, trxReport);
					}
				}
			}
		}
	}

	/**
	 * Apply import outcome information provided in <em>trxReport</em> to the
	 * specific entity identified as <em>inputItem</em>.
	 */
	private void indicateOutcomeForSpecificEntity(CsvEntityType entityType, Integer trxIdx, CsvEntity inputItem, BatchEventTrxReport trxReport)
	{
		if (trxReport.isCancelled())
		{
			inputItem.indicateCancelled();
		}
		else if (trxReport.isSkipped())
		{
			inputItem.indicateSkipped();
		}
		else if (trxReport.isSuccessful())
		{
			inputItem.indicateSuccess();
		}
		else
		{
			for (BusinessMessage message : trxReport.getMessages())
			{
				Long errorFieldDisplacement = trxReport.getFieldDisplacement(message);
				if (errorFieldDisplacement == null || errorFieldDisplacement.longValue() == 0L)
				{
					// No field information received; message will be applied
					// the top-level entity.
					inputItem.indicateFailure(message);
				}
				else
				{
					// Use field displacement to better identify the entity, to
					// which
					// the error is to be applied.
					indicateFailureForSpecificField(entityType, trxIdx, inputItem, message, errorFieldDisplacement);
				}
			}
		}
	}

	/**
	 * Apply import failure information provided in <em>trxReport</em> to the
	 * entity identified as <em>inputItem</em>, or one of its external groups,
	 * pointed to by <code>errorFieldDisplacement</code>.
	 */
	private void indicateFailureForSpecificField(CsvEntityType entityType, Integer trxIdx, CsvEntity inputItem, BusinessMessage message, Long errorFieldDisplacement)
	{
		CopyObjectExternalGroupPointer errorPointer = MetaDataHelper.getExternalGroupPointerForOffset(inputItem.getCopyObjectClass(), errorFieldDisplacement.intValue());

		CsvEntityPointer keyPointer = new CsvEntityPointer(entityType, trxIdx, errorPointer);
		CsvEntityPointer childPointer = childEntityMap.get(keyPointer);

		if (childPointer == null)
		{
			// Field in error is in top-level copybook.
			inputItem.indicateFailure(message);
		}
		else
		{
			// Field in error is in an external-group copybook; find the
			// instance of CsvEntity representing this copybook, and indicate
			// failure of the transaction it represents.
			CsvEntityType childType = childPointer.getEntityType();
			List<CsvEntity> childEntities = columnData.get(childType);
			CsvEntity childInputItem = childEntities.get(childPointer.getColumnDataIdx().intValue());
			childInputItem.indicateFailure(message);

			String childDifferentiator = childInputItem.getChildEntityDifferentiator();
			inputItem.indicateFailure(childType, childDifferentiator);
		}
	}
}
