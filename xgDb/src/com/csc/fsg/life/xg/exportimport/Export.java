package com.csc.fsg.life.xg.exportimport;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.ZipUtils;

/**
 * The Class Export.
 */
public class Export extends ExportImport {

	private final Log reportOut = LogFactory.getLog(LogConstants.EXPORT_OUT);
	private final Log errorOut = LogFactory.getLog(LogConstants.EXPORT_ERROR);

	private ZipUtils zipUtils = null;
	private String extractName = null;

	/**
	 * Creates a new instance of Export.
	 * 
	 * @param envKey the env key
	 * 
	 * @throws XGException Thrown when the instantiation fails.
	 */
	public Export(String envKey) throws XGException {

		super(envKey);
		zipUtils = new ZipUtils();
		// set logger of zip utils to go to export logger
		ZipUtils.setLog(reportOut);
	}

	/**
	 * Exports the given list of maps to an xml file. This export includes the
	 * xml file of the map itself and xml entries for all rules, functions,
	 * transformations, translations, map sources and selectors referenced by
	 * the map.
	 * 
	 * @param extractName Contains a name that will be used as a prefix in
	 *            identifying output from this export.
	 * @param maps List of map names to be exported.
	 * @throws Exception
	 */
	public void export(List<String> maps, String extractName) throws Exception {

		this.extractName = extractName;
		try {
			reportOut("Exporting MAPS...");
			// Establish a timestamp for this process.
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhssS");
			String timeStamp = sdf.format(new java.util.Date());

			zipUtils.createArchive(env.getUploadDir() + extractName + "Export" + timeStamp + ".zip");

			// Establish the export output document.
			Document outputDoc = getDocBuild().newDocument();
			Element root = outputDoc.createElement("mapexport");
			outputDoc.appendChild(root);

			ExportMaps expMaps = new ExportMaps(this);
			expMaps.exportMaps(maps, outputDoc, root);
			ExportMapSources mapSources = new ExportMapSources(this);
			mapSources.exportMapSources(root, outputDoc);
			ExportExpressions expressions = new ExportExpressions(this);
			expressions.exportRuleNFuncs(root, outputDoc);

			// Write the export output document to the stringbuffer.
			XmlWriter xw = new XmlWriter(outputDoc);

			// add it to zip file
			zipUtils.addEntry("MapExport.xml", xw.outputString(), "");
		} finally {
			zipUtils.closeArchive();
			reportOut("Export process completed.");
		}
	}

	/**
	 * Exports the given list of Expressions to an xml file. This export
	 * includes the xml entries for all rules, functions, transformations and
	 * translations.
	 * 
	 * @param extractName Contains a name that will be used as a prefix in
	 *            identifying output from this export.
	 * @param maps List of map names to be exported.
	 * @throws Exception
	 */
	public void exportJustExpr(List exprNames, String extractName) throws Exception {

		try {
			// Establish a timestamp for this process.
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhssS");
			String timeStamp = sdf.format(new java.util.Date());
			zipUtils.createArchive(env.getUploadDir() + extractName + "ExprExport" + timeStamp + ".zip");

			// Establish the export output document.
			Document outputDoc = getDocBuild().newDocument();
			Element root = outputDoc.createElement("expressionexport");
			outputDoc.appendChild(root);

			ExportExpressions expressions = new ExportExpressions(this);
			expressions.exportRuleNFuncs(root, outputDoc);

			// Write the export output document to the stringbuffer.
			StringBuffer sb = new StringBuffer();
			XmlWriter xw = new XmlWriter(outputDoc);
			xw.printDOM(outputDoc, sb);

			// add it to zip file
			zipUtils.addEntry("ExprExport.xml", sb.toString(), "");
			reportOut("Export process completed.");
		} finally {
			zipUtils.closeArchive();
			reportOut.info("Export Expressions process completed.");
		}
	}

	/**
	 * Adds file to the relative path location on the zip file.
	 * 
	 * @param file file name to be added to ZIP file
	 * @param relativePath relative path to the root of ZIP file
	 * 
	 * @throws IOException the IO exception
	 */
	public void addToZip(String file, String relativePath) throws IOException {

		boolean added = zipUtils.addEntry(file, relativePath);
		if(!added) {
			reportOut.warn(extractName + " : " + "File/Directory Does not exist, skipping adding : " + file);
		}
	}

	public ZipUtils getZipUtils() {
		return zipUtils;
	}

	/**
	 * Report out.
	 * 
	 * @param message the message
	 */
	public void reportOut(String message) {

		reportOut.info(extractName + " : " + message);
	}

	/**
	 * Error out.
	 * 
	 * @param message the message
	 * @param th the th
	 */
	public void errorOut(String message, Throwable th) {

		if (th != null) {
			errorOut.error(extractName + " : " + message, th);
		} else {
			errorOut.error(extractName + " : " + message);
		}
	}
}
