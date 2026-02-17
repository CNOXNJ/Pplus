/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.engine.utils;

import java.io.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.context.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.engine.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * The Class CopybookMapper.
 *
 * @author mgandham
 */
public class CopybookMapper {

	private static final Log log = LogFactory.getLog(CopybookMapper.class);
	/**
	 * The Constructor.
	 */
	public CopybookMapper() {

		super();
	}

	public static void main(String[] args) {

		long startT = System.currentTimeMillis();
		if (args.length < 5) {
			log.error("Usage: <map> <user> <pwd> <input.file> <true|false> [output.file]");
			System.exit(1);
		}
		IXGEngine engine = new GatewayCentral(true);
		XGEngineInput xgeInput = new XGEngineInput();
        UserContext uc = new UserContext();
        xgeInput.setMap(args[0]);
        uc.setUserId(args[1]);
        uc.setPasswordE(args[2]);
        xgeInput.setUserContext(uc);

		try {
			//File inFile = new File(args[3]);
			List<String> cpyRecords = GatewayCentral.getAllRecordsFromTheInput(args[4]);

			// CURRENTLY IF INPUT IS ASCII THE OUTPUT WILL BE ASCII
			// AND VICE-VERSA
			boolean inputAscii = (Boolean.valueOf(args[4])).booleanValue();
			xgeInput.setInputAscii(inputAscii);
			boolean outputAscii = (Boolean.valueOf(args[4])).booleanValue();
			xgeInput.setOutputAscii(outputAscii);

			boolean cpyMap = true;
			// DatabaseCache.setUser(input.getUsername(), input.getPassword());
			GatewayInput input = new GatewayInput(xgeInput);
			List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(input);
			String cpySourceName = null;
			String cpySystem = null;
			for (Iterator<MapSourceRecord> itt = mapSources.iterator(); itt.hasNext();) {
				MapSourceRecord record = itt.next();
				if ("S".equals(record.getMsrcType())) {
					if ("C".equals(record.getDsrcType())) {
						cpyMap = true;
						cpySourceName = record.getDataSource();
						cpySystem = record.getSystem();
					} else {
						cpyMap = false;
						break;
					}
				} else if ("D".equals(record.getMsrcType())) {
					if ("C".equals(record.getDsrcType())) {
						cpyMap = true;
					} else {
						cpyMap = false;
						break;
					}
				}
			}
			if (cpyMap) {
				List finalOutput = new ArrayList();
				for (Iterator<String> iter = cpyRecords.iterator(); iter.hasNext();) {
					CopybookData data = new CopybookData();
					String cpString = iter.next();
					data.setName(cpySourceName);
					data.setByteArray(cpString.getBytes());
					ArrayList<CopybookData> al = new ArrayList<CopybookData>();
					al.add(data);
					xgeInput.setInput(al);
					// DEBUG FLAG
					xgeInput.setDebugLevel(1);
					XGEngineOutput xgeOutput = engine.map(xgeInput);
					Object mappedOutput = xgeOutput.getResult();
					if (mappedOutput != null) {
						// if (mappedOutput instanceof Document) {
						// StringBuffer sb =
						// DOMUtil.getDocumentAsBuffer((Document) mappedOutput);
						// BufferedWriter out = new BufferedWriter(new
						// FileWriter("C:\\temp\\murali.xml"));
						// out.write(sb.toString(), 0, sb.length());
						// out.close();
						// }
						// }
						// else{
						finalOutput.addAll(((List) mappedOutput));
					}
				}
				// STORE OUTPUT
				List copybookData = finalOutput;
				String outputfile = null;
				if (args.length > 5) {
					outputfile = args[5];
				}

				// ACTUAL OUTPUT
				storeMapperOutput(copybookData, outputfile);

				// ASCII OUTPUT
				// List copybookResult = (List) finalOutput;
				// BufferedWriter writer = null;
				// if (outputfile != null){
				// writer = new BufferedWriter(new FileWriter(outputfile));
				// for (Iterator itt = copybookResult.iterator();
				// itt.hasNext();) {
				// CopybookData cpData = (CopybookData) itt.next();
				// StringBuffer asciiBuf = cpData.getAsciiTree();
				// //System.out.println(asciiBuf.toString());
				// if (outputfile != null)
				// writer.write(asciiBuf.toString(), 0, asciiBuf.length());
				// else System.out.println(asciiBuf.toString());
				// }
				// writer.close();
				// }
			} else {
				log.error("Only for COPYBOOK to COPYBOOK maps");
				System.exit(1);
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		long endT = System.currentTimeMillis();
		log.info("Mapping Time: " + ((endT - startT) / 1000.0));
		System.exit(0);
	}

	/**
	 * Writes mapper output to a file.
	 *
	 * @param outputFile the out file name
	 * @param dataList the data list
	 */
	private static final void storeMapperOutput(List dataList, String outputFile) {

		if (dataList == null || dataList.isEmpty()) {
			log.info("Mapper output is NULL");
		}
		Iterator iter = dataList.iterator();

		String outFileName = "c:\\temp\\";
		if (outputFile == null || outputFile.trim().length() == 0) {
			outFileName = outFileName + "cpyMapperOut.txt";
		} else {
			outFileName = outputFile;
		}

		FileOutputStream writer = null;
		try {
			log.info("Saving output to: " + outFileName);
			writer = new FileOutputStream(outFileName, false);
		} catch (FileNotFoundException e1) {
			log.error("", e1);
		}

		while (iter.hasNext()) {
			Object element = iter.next();
			if (!(element instanceof CopybookData)) {
				return;
			}
			CopybookData data = (CopybookData) element;
			byte[] concatenatedBuffer = data.getByteArray();
			// String outS = new String(concatenatedBuffer);
			// System.out.println("Output:\n"+outS);
			try {
				writer.write(concatenatedBuffer, 0, concatenatedBuffer.length);
				writer.write("\r\n".getBytes());
			} catch (IOException e2) {
				log.error("", e2);
			}
		}

		try {
			writer.flush();
			FileUtil.safeClose(writer);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Write copybook to file.
	 *
	 * @param filename the filename
	 * @param concatenatedBuffer the concatenated buffer
	 */
	private static void writeCopybookToFile(String filename,
	        byte concatenatedBuffer[]) {

		String debugFile = "c:\\temp\\" + filename;
		log.info("Saving output to: " + debugFile);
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
				log.error("Failed to close the writer.", e);
			}
		}
	}
}
