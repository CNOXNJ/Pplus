package com.csc.fsg.life.xg.exportimport;

import java.io.*;
import java.util.*;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.*;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;

/**
 * The Class Import.
 */
public class Import extends ExportImport {

	private final Log reportOut = LogFactory.getLog(LogConstants.IMPORT_OUT);
	private final Log errorOut = LogFactory.getLog(LogConstants.IMPORT_ERROR);

	private ImportMaps maps;
	private ImportMapSources mapSources;
	private ImportExpressions expressions;
	private String userName;
	private String importName;

	/**
	 * Creates a new instance of MapImport.
	 * 
	 * @param envKey the env key
	 * @param userName
	 * 
	 * @throws XGException Thrown when the instantiation fails.
	 */
	public Import(String envKey, String userName) throws XGException {

		super(envKey);
		this.userName = userName;
	}

	/**
	 * Imports maps, rules, functions and schemas from Zip.
	 * 
	 * @param impFiles list of zip files
	 * @param importName name given for this import session *
	 * 
	 * @throws IOException thrown when zip extract fails
	 * @throws XGException Thrown when the export process fails.
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 */
	public void importAll(List<String> impFiles, String importName) throws XGException, IOException, SAXException,
			ParserConfigurationException {

		this.importName = importName;
		StringBuffer errors = null;
		try {
			// loop thro the list of zips
			for (String archiveFile : impFiles) {
				reportOut("Importing " + archiveFile);
				errorOut("Importing " + archiveFile, null);

				String archiveName = FileUtil.getName(archiveFile);
				String extractDir = env.getUploadDir() + archiveName;
				File importDir = new File(extractDir);
				if (importDir.exists()) {
					errorOut(archiveFile + " is already imported, skipping...", null);
					if (errors == null) {
						errors = new StringBuffer();
					}
					errors.append(archiveFile + " is already imported, skipped.|");
					continue;
				}
				// extract the zip file
				ZipUtils.setLog(reportOut);
				ZipUtils.extract(env.getUploadDir() + archiveFile, extractDir);
				maps = new ImportMaps(this);
				mapSources = new ImportMapSources(this);
				expressions = new ImportExpressions(this);
				expressions.copyExpressions(extractDir, archiveName);
				// copy rules and functions from zip to local Dir
				expressions.copyRulesNFuncs(extractDir, archiveName);
				expressions.copyTransformationExpressions(extractDir, archiveName);
				expressions.copyTranslationExpressions(extractDir, archiveName);

				// insert map info to database from xml
				importFromXml(extractDir);
				expressions.importRulesNFuncs(extractDir);
				expressions.importTransformations(extractDir);
				expressions.importTranslations(extractDir);
				mapSources.importDefinitions(extractDir);

				// copy maps from zip to local Dir
				maps.copyMaps(extractDir, archiveName);
				// copy schema files and source copybooks from zip to local Dir
				mapSources.copyMapSources(extractDir, archiveName);

				reportOut("Importing done for " + archiveFile);
				errorOut("Importing done for " + archiveFile, null);
			}
		} finally {

			reportOut("Import process completed.");
			if (errors != null) {
				errors.insert(0, "Import process completed with warnings.|");
				throw new XGException(errors.toString());
			}
		}
	}

	/**
	 * Imports the contents of the given xml file. Xml file contains rules,
	 * functions, transformations and translations information
	 * 
	 * @param extractDir directory where the archive is extracted.
	 * 
	 * @throws XGException Thrown when the export process fails.
	 */
	private void importFromXml(String extractDir) throws XGException {
		try {
			// Open the import document.
			Element root = parseInput(new File(extractDir + Constants.SLASH + "MapExport.xml"));
			maps.importMaps(root);
		} catch (XGException xge) {
			FileUtil.deleteDir(extractDir);
			throw xge;
		}
	}

	/**
	 * @return the userName
	 */
	public String getUserName() {

		return userName;
	}
	/**
	 * Report out.
	 * 
	 * @param message the message
	 */
	public void reportOut(String message) {

		reportOut.info(importName + " : " + message);
	}

	/**
	 * Error out.
	 * 
	 * @param message the message
	 * @param th the th
	 */
	public void errorOut(String message, Throwable th) {

		if (th != null) {
			errorOut.error(importName + " : " + message, th);
		} else {
			errorOut.error(importName + " : " + message);
		}
	}
}
