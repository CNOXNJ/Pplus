package com.csc.fsg.life.xg.engine;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.copybook.output.*;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.engine.core.*;
import com.csc.fsg.life.xg.engine.handlers.*;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.numeric.utils.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.schema.*;

/**
 * The Class GatewayCentral.
 */
public class GatewayCentral implements IXGEngine {

	private static final Log log = LogFactory.getLog(GatewayCentral.class);
	/** The DEBUG flag. */
	private boolean DEBUG = false;

	/**
	 * The Constructor.
	 */
	public GatewayCentral() {
		this(false);
	}

	/**
	 * The Constructor.
	 * 
	 * @param debug the debug
	 */
	public GatewayCentral(boolean debug) {
		this(debug, null);
	}

	/**
	 * The Constructor.
	 * 
	 * @param debug the debug
	 * @param loader the class loader
	 */
	public GatewayCentral(boolean debug, ClassLoader loader) {
		super();
		DEBUG = debug;
		if (loader == null) {
			loader = this.getClass().getClassLoader();
		}
		EnvironmentInitializer.init(loader);
	}

	/**
	 * Turns ON the debug.
	 */
	public void debugOn() {
		DEBUG = true;
	}

	/**
	 * Turns OFF the debug.
	 */
	public void debugOff() {
		DEBUG = false;
	}

	/**
	 * Checks if debugging is turn ON or OFF.
	 * 
	 * @return true, if debug flag is true
	 */
	public boolean isDebugging() {
		return DEBUG;
	}

	/**
	 * Transforms the input(XML or JBO or COPYBOOK) to another output format
	 * (XML or JBO or COPYBOOK) based on the map.
	 * 
	 * @param xgeInput the XG engine input
	 * @return the XG engine output
	 * @throws XGException the XG exception
	 */
	public XGEngineOutput map(XGEngineInput xgeInput) throws XGException {
		XGEngineOutput retValue = null;
		GatewayInput input = new GatewayInput(xgeInput);
		long startT = System.currentTimeMillis();
		// Set user name and password for engine DB access.
		// DatabaseCache.setUser(xgeInput.getUsername(),
		// xgeInput.getPassword());
		if (input.getMapLabel() == null || input.getInput() == null) {
			log.error("Exiting....Reason :Invalid input");
			return null;
		}
		try {
			List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(input);
			startT = input.profile("Got Map Sources", startT);

			ModelHandler inputHandler = ModelHandlerFactory.getSourceModelHandler(mapSources, input);
			startT = input.profile("Got source handler", startT);

			Object processedInput = inputHandler.buildSourceModel(mapSources);
			startT = input.profile("Built source model", startT);

			List<Object> subtrees = null;
			if (processedInput instanceof List) {
				subtrees = (List<Object>) processedInput;
			} else {
				subtrees = new ArrayList<Object>();
				subtrees.add(processedInput);
			}
			// Build a source list for selectors.
			List<DataSource> dataSources = new ArrayList<DataSource>();
			Schema targetSchema = null;
			for (MapSourceRecord record : mapSources) {
				// System.out.println(record);
				if ("S".equals(record.getMsrcType())) {
					dataSources.add(record.getDataSourceObj());
				} else {
					// If the target is XML, get the schema to use
					// in ordering the target model.
					if ("X".equals(record.getDsrcType())) {
						targetSchema = new Schema();
						targetSchema.setName(record.getDataSource());
						targetSchema.setRoot(record.getSchemaRoot());
						targetSchema.setSystem(record.getDataSourceObj().getSystem());
					}
				}
			}
			MapElementHandler2 mapHandler = new MapElementHandler2(input,
					dataSources, targetSchema);

			mapHandler.getCurrentContext().setUserContext(xgeInput.getUserContext());
			mapHandler.getCurrentContext().setSeriviceParam(xgeInput.getServiceParam());
			for (Object object : subtrees) {
				XGTreeModel tempModel = (XGTreeModel) object;
				mapHandler.handle((ITreeModel) tempModel);
			}
			startT = input.profile("Processed sub trees", startT);
			IHandler transportHandler = new TransportHandler(input);
			retValue = new XGEngineOutput();
			retValue.setResult(transportHandler.handle(null));
			startT = input.profile("Handled transport", startT);
			// Dump profile info.
			if (input.isProfiling()) {
				log.info("Profile Info:\n" + input.getProfileBuf());
			}
			// Dump mapping debug info.
			if (input.isDebugMappings()) {
				log.info("Mapper Debug Location:" + System.getProperty("user.dir"));
				writeMapperDebugBuffer("MapperDebug.txt", input.getDebugBuf());
			}
		} catch (XGException xge) {
			throw xge;
		} catch (Exception e) {
			ExceptionObject eo = new ExceptionObject();
			eo.setException(e);
			e.printStackTrace();
			XGException xge = new XGException(e.getMessage());
			xge.addException(eo);
			throw xge;
		}
		return retValue;
	}

	/**
	 * Writes mapper debug buffer.
	 * 
	 * @param debugBuf the debug buf
	 * @param filename the filename
	 */
	private void writeMapperDebugBuffer(String filename, String debugBuf) {
		String debugFile = System.getProperty("user.dir") + File.separator
				+ filename;
		FileOutputStream writer = null;
		try {
			writer = new FileOutputStream(debugFile, true);
			writer.write(debugBuf.getBytes());

			StringBuffer cacheMsg = new StringBuffer(250);
			cacheMsg.append("Rule Cache Size:").append(DatabaseCache.getRuleObjects().size());
			cacheMsg.append(Constants.NEXTLINE).append("Function Cache Size:");
			cacheMsg.append(DatabaseCache.getFunctionObjects().size());
			writer.write(cacheMsg.toString().getBytes());

		} catch (Exception e) {
			log.error("Failed to write document to: " + debugFile, e);
		} finally {
			try {
				FileUtil.safeClose(writer);
			} catch (Exception e) {
				log.error("Failed to close the outputstream: ", e);
			}
		}
	}

	/**
	 * Gets the all records from the input.
	 * 
	 * @param f the f
	 * @return the all records from the input
	 * @throws Exception the exception
	 */
	public static final List<String> getAllRecordsFromTheInput(String f)
			throws Exception {
		// assumption :
		// In case of copybook the input comes from the File
		FileReader fReader = null;
		BufferedReader bReader = null;
		List<String> allRecords = new ArrayList<String>();
		try {
			File inFile = new File(f);
			fReader = new FileReader(inFile);
			bReader = new BufferedReader(fReader);
			String record = null;
			while (true) {
				record = bReader.readLine();
				if (record == null) {
					break;
				}
				allRecords.add(record);
			}
		} finally {
			FileUtil.safeClose(bReader);
			FileUtil.safeClose(fReader);
		}
		return allRecords;
	}

	public static void main(String[] args) {
		if (args.length < 5) {
			log.info("Usage: <map> <user> <pwd> <input.file> <isASCII(true|false)> [output.file]");
			System.exit(1);
		}

		// For loop is for testing performance.
		IXGEngine engine = new GatewayCentral(true);
		for (int i = 0; i < 1; i++) {
			// GatewayInput input = new GatewayInput();
			XGEngineInput xgeInput = new XGEngineInput();
			UserContext uc = new UserContext();
			xgeInput.setMap(args[0]);
			uc.setUserId(args[1]);
			uc.setPasswordE(args[2]);
			xgeInput.setUserContext(uc);

			NamespaceInfo nsInfo = new NamespaceInfo();
			xgeInput.setNamespaceInfo(nsInfo);
			GatewayInput input = new GatewayInput(xgeInput);
			FormatHandler.setAscii(Boolean.getBoolean(args[4]));

			long startT = System.currentTimeMillis();
			Document doc = null;
			try {
				boolean xmlMap = true;
				// DatabaseCache.setUser(input.getUsername(),
				// input.getPassword());
				List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(input);
				for (MapSourceRecord record : mapSources) {
					if ("S".equals(record.getMsrcType())) {
						if ("X".equals(record.getDsrcType())) {
							xmlMap = true;
						} else {
							xmlMap = false;
						}
					}
				}
				if (xmlMap) {
					DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
					factory.setNamespaceAware(true);
					DocumentBuilder builder = factory.newDocumentBuilder();
					doc = builder.parse(args[3]);
					xgeInput.setInput(doc);
				} else {
					File inFile = new File(args[3]);
					CopybookData data = new CopybookData();
					String record = getAllRecordsFromTheInput(args[3]).get(0);
					data.setName(inFile.getName());
					data.setByteArray(record.getBytes());
					List<CopybookData> al = new ArrayList<CopybookData>();
					al.add(data);
					xgeInput.setInput(al);
				}
				// NOTE: If the output is to be written to
				// a file the debug level must be at least 1.
				xgeInput.setDebugLevel(2);
				XGEngineOutput xgeOutput = engine.map(xgeInput);
				Object mappedOutput = xgeOutput.getResult();
				String outputfile = null;
				if (args.length > 5) {
					outputfile = args[5];
				}
				if (mappedOutput != null) {
					if (mappedOutput instanceof Document) {
						StringBuffer sb = DOMUtil.getDocumentAsBuffer((Document) mappedOutput);
						if (outputfile != null) {
							// DOMTreeModel.printDocument((Document)mappedOutput,
							// out);
							BufferedWriter out = new BufferedWriter(
									new FileWriter(outputfile));
							out.write(sb.toString(), 0, sb.length());
							out.close();
						} else {
							log.info(sb.toString());
						}
					} else {
						List copybookData = (List) mappedOutput;
						storeMapperOutput(copybookData);
						List<CopybookData> copybookResult = (List<CopybookData>) mappedOutput;
						BufferedWriter writer = null;
						if (outputfile != null) {
							writer = new BufferedWriter(new FileWriter(
									outputfile));
						}
						for (CopybookData cpData : copybookResult) {
							StringBuffer asciiBuf = cpData.getAsciiTree();
							// System.out.println(asciiBuf.toString());
							if (writer != null) {
								writer.write(asciiBuf.toString(), 0, asciiBuf.length());
							} else {
								log.info(asciiBuf.toString());
							}
						}
						if (writer != null) {
							writer.close();
						}
					}
				}
			} catch (Throwable e) {
				log.error("", e);
			}
			long endT = System.currentTimeMillis();
			log.info("Mapping Time: " + ((endT - startT) / 1000.0));
		}
		log.info("Mapping done");
		System.exit(0);
	}

	/**
	 * Stores mapper output to a file.
	 * 
	 * @param dataList the data list
	 */
	private static final void storeMapperOutput(List dataList) {
		if (dataList == null || dataList.isEmpty()) {
			log.info("Mapper output is NULL");
			return;
		}
		Iterator iter = dataList.iterator();
		while (iter.hasNext()) {
			Object element = iter.next();
			if (!(element instanceof CopybookData)) {
				return;
			}
			CopybookData data = (CopybookData) element;
			String filename = data.getName() + data.getSequenceNumber();
			writeCopybookToFile(filename, data.getByteArray());
		}
	}

	/**
	 * Writes copybook to file.
	 * 
	 * @param concatenatedBuffer the concatenated buffer
	 * @param filename the filename
	 */
	private static void writeCopybookToFile(String filename,
			byte concatenatedBuffer[]) {
		String userDir = System.getProperty("user.dir");
		String debugFile = userDir + File.separator + filename;

		// String debugFile = "c:\\temp\\" + filename;
		log.info("Saving errors to: " + debugFile);
		FileOutputStream writer = null;
		try {
			writer = new FileOutputStream(debugFile);
			writer.write(concatenatedBuffer, 0, concatenatedBuffer.length);
		} catch (Exception e) {
			log.error("Failed to write document to: " + debugFile, e);
		} finally {
			try {
				FileUtil.safeClose(writer);
			} catch (IOException e) {
				log.error("Failed to close the outputstream: ", e);
			}
		}
	}
}
