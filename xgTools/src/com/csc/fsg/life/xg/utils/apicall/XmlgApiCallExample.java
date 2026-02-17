package com.csc.fsg.life.xg.utils.apicall;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.w3c.dom.Document;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.xg.api.IXGEngine;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.api.XGEngineOutput;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.engine.GatewayCentral;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.utils.DOMUtil;
import com.csc.fsg.life.xg.engine.utils.DatabaseCache;
import com.csc.fsg.life.xg.engine.utils.MapSourceRecord;
import com.csc.fsg.life.xg.numeric.utils.FormatHandler;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * The Class XmlgApiCallExample.
 */
public class XmlgApiCallExample {

	private static final Log log = LogFactory.getLog(XmlgApiCallExample.class);

	/**
	 * The Constructor.
	 */
	public XmlgApiCallExample() {

		super();
	}

	/**
	 * Initialize the configuration file.
	 */
	private static void initConfig() {

		// initialize the config file
		ApplicationContext context = new ClassPathXmlApplicationContext(
				new String[] { "config/xmlg-config.xml" });
		EnvironmentFactory.setAppContext(context);
		EnvironmentFactory.setApplicationConfig((ApplicationConfig) context
				.getBean("xmlgConfig"));
		EnvironmentInitializer.init(null);
	}

	/**
	 * @param mappedOutput
	 * @param outputfile
	 * @param inputAscii
	 * @throws IOException
	 */
	private static void handleOutput(Object mappedOutput, String outputfile,
			boolean inputAscii) throws IOException {

		if (mappedOutput != null) {
			if (mappedOutput instanceof Document) {
				StringBuffer sb = DOMUtil
						.getDocumentAsBuffer((Document) mappedOutput);
				if (outputfile != null) {
					BufferedWriter out = new BufferedWriter(new FileWriter(
							outputfile));
					out.write(sb.toString(), 0, sb.length());
					out.close();
				} else {
					log.info(sb.toString());
				}
			} else {
				List copybookData = (List) mappedOutput;
				storeMapperOutput(copybookData, outputfile, inputAscii);
			}
		}
	}

	/**
	 * Writes mapper output to a file.
	 * 
	 * @param outputFile the out file name
	 * @param dataList the data list
	 * @param inputAscii input file is in ASCII format or not
	 */
	private static final void storeMapperOutput(List dataList,
			String outputFile, boolean inputAscii) {

		if (dataList == null || dataList.isEmpty()) {
			log.warn("Mapper output is NULL");
		}
		BufferedOutputStream writer = null;

		try {
			if (outputFile == null || outputFile.trim().length() == 0) {
				log.info("No output file specified, writing to console.");
				writer = new BufferedOutputStream(System.out);
			} else {
				log.info("Saving output to: " + outputFile);
				writer = new BufferedOutputStream(new FileOutputStream(
						outputFile, false));
			}
		} catch (FileNotFoundException e1) {
			log.error("", e1);
		}

		Iterator iter = dataList.iterator();
		while (iter.hasNext()) {
			Object element = iter.next();
			if (!(element instanceof CopybookData)) {
				return;
			}
			CopybookData data = (CopybookData) element;
			try {
				if (inputAscii) {
					StringBuffer asciiTree = data.getAsciiTree();
					writer.write(asciiTree.toString().getBytes(), 0, asciiTree
							.length());
				} else {
					byte concatenatedBuffer[] = data.getByteArray();
					writer.write(concatenatedBuffer, 0,
							concatenatedBuffer.length);
				}
				writer.write("\r\n".getBytes());
			} catch (IOException e2) {
				log.error("", e2);
			}
		}

		try {
			writer.flush();
			writer.close();
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public static void main(String[] args) {

		long startT = System.currentTimeMillis();
		if (args.length < 3) {
			log
					.fatal("Usage: <map> <input.file> <isInputASCII(true|false)> [output.file]");
			System.exit(1);
		}
		initConfig();

		IXGEngine engine = new GatewayCentral(true);
		// create xg engine input
		XGEngineInput xgeInput = new XGEngineInput();
		UserContext uc = new UserContext();
		xgeInput.setMap(args[0]);
		uc.setUserId(args[1]);
		uc.setPasswordE(args[2]);
		xgeInput.setUserContext(uc);

		NamespaceInfo nsInfo = new NamespaceInfo();
		xgeInput.setNamespaceInfo(nsInfo);

		try {
			List<String> cpyRecords = GatewayCentral
					.getAllRecordsFromTheInput(args[1]);

			// If the input is in ASCII format, output will be in ASCII
			// AND VICE-VERSA
			boolean inputAscii = (new Boolean(args[2])).booleanValue();
			xgeInput.setInputAscii(inputAscii);
			boolean outputAscii = (new Boolean(args[2])).booleanValue();
			xgeInput.setOutputAscii(outputAscii);
			FormatHandler.setAscii(Boolean.getBoolean(args[2]));

			boolean cpyMap = true;
			GatewayInput input = new GatewayInput(xgeInput);
			List<MapSourceRecord> mapSources = DatabaseCache
					.getMapSources(input);
			String cpySourceName = null;
			for (Iterator<MapSourceRecord> itt = mapSources.iterator(); itt
					.hasNext();) {
				MapSourceRecord record = itt.next();
				if ("S".equals(record.getMsrcType())) {
					if ("C".equals(record.getDsrcType())) {
						cpyMap = true;
						cpySourceName = record.getDataSource();
					} else {
						cpyMap = false;
						break;
					}
				}
				// else if ("D".equals(record.getMsrcType())) {
				// if ("C".equals(record.getDsrcType())) {
				// cpyMap = true;
				// } else {
				// cpyMap = false;
				// break;
				// }
				// }
			}
			if (cpyMap) {

				List finalOutput = new ArrayList();
				// STORE OUTPUT
				String outputfile = null;
				if (args.length > 3) {
					outputfile = args[3];
				}

				for (Iterator<String> iter = cpyRecords.iterator(); iter
						.hasNext();) {
					CopybookData data = new CopybookData();
					data.setName("ONFS_ANNT2");
					String cpString = iter.next();
					data.setName(cpySourceName);
					data.setByteArray(cpString.getBytes());
					List<CopybookData> al = new ArrayList<CopybookData>();
					al.add(data);
					xgeInput.setInput(al);
					// DEBUG FLAG
					xgeInput.setDebugLevel(1);
					XGEngineOutput xgeOutput = engine.map(xgeInput);
					Object mappedOutput = xgeOutput.getResult();

					if (mappedOutput != null) {
						if (mappedOutput instanceof Document) {
							handleOutput(mappedOutput, outputfile, inputAscii);
						} else {
							finalOutput.addAll(((List) mappedOutput));
						}
					}
				}

				// ACTUAL OUTPUT
				List copybookData = finalOutput;
				storeMapperOutput(copybookData, outputfile, inputAscii);

			} else {

				DocumentBuilderFactory factory = DocumentBuilderFactory
						.newInstance();
				factory.setNamespaceAware(true);
				DocumentBuilder builder = factory.newDocumentBuilder();
				Document doc = null;
				doc = builder.parse(args[1]);
				xgeInput.setInput(doc);

				xgeInput.setDebugLevel(1);
				XGEngineOutput xgeOutput = engine.map(xgeInput);
				Object mappedOutput = xgeOutput.getResult();
				String outputfile = null;
				if (args.length > 3) {
					outputfile = args[3];
				}
				handleOutput(mappedOutput, outputfile, inputAscii);
				System.exit(1);
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		long endT = System.currentTimeMillis();
		log.info("Mapping Time: " + ((endT - startT) / 1000.0));
		System.exit(0);
	}
}
