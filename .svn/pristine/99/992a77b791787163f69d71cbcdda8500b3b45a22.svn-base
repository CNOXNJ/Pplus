package com.csc.fsg.life.xg.exportimport;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.DataSourceUtil;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * The Class ImportMapSources.
 */
public class ImportMapSources {

	private Import imprt;

	/**
	 * The Constructor.
	 * 
	 * @param imprt the imprt
	 */
	public ImportMapSources(Import imprt) {

		this.imprt = imprt;
	}

	public void importDefinitions(String extractDir) throws XGException {
		importMapSourceDef(extractDir, true);
		importMapSourceDef(extractDir, false);
	}

	private void importMapSourceDef(String extractDir, boolean schemas) throws XGException {

		try {
			DataSourceUtil dsUtil = DataSourceUtil.getInstance(imprt.getEnv().getEnvKey());

			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();

			String type = schemas ? "Schemas" : "Copybooks";
			File sourceRootFolder = new File(extractDir, "Datasources" + File.separator + type + File.separator + "Definition");
			File[] systems = sourceRootFolder.listFiles();
			
			if (systems == null) {
				return;
			}
			for (File file : systems) {
				
				if (file.isDirectory()) {
					File listFile = new File(file, "list.xml");
					if (listFile.exists()) {
						Document listDOM = builder.parse(listFile);
						Element datasourcesList = listDOM.getDocumentElement();
						NodeList datasources = datasourcesList.getElementsByTagName("datasource");
						for (int j = 0; j < datasources.getLength(); j++) {
							Element sourceDOM = (Element) datasources.item(j);
							DataSource expDS = DataSource.buildFromXMLElement(sourceDOM);
							DataSource fromCache = dsUtil.getDatasourceFromCache(expDS);
							// expDS.setType(schemas?"X":"C");
							boolean add = (fromCache == null);
							dsUtil.updateDatasourceXML(expDS, add);
						}
					}
				}
			}
		} catch (Exception ex) {
			throw new XGException("Unable to write DataSource definitions: " + ex.toString());
		}
	}

	/**
	 * Copies schemas to schemas directory and copybooks to source copy books
	 * directory from zip file.
	 * 
	 * @param archiveName archive file name
	 * @param extractDir directory where archive is extracted
	 * 
	 * @throws XGException the XG exception
	 */
	public void copyMapSources(String extractDir, String archiveName) throws XGException {

		copySchemas(extractDir, archiveName);
		copySrcCbs(extractDir, archiveName);
		copyCbMetadata(extractDir, archiveName);
	}

	/**
	 * Copies schemas to schemas directory from zip file.
	 * 
	 * @param archiveName archive file name
	 * @param extractDir directory where archive is extracted
	 * 
	 * @throws XGException the XG exception
	 */
	private void copySchemas(String extractDir, String archiveName) throws XGException {

		File extrSchemaDir = new File(extractDir + File.separator + "Datasources" + File.separator + "Schemas" + File.separator
				+ "Source");
		if (!extrSchemaDir.exists()) {
			imprt.errorOut("*** Schemafiles directory does not exist.", null);
			return;
		}
		File[] systems = extrSchemaDir.listFiles();
		
		for (File file : systems) {
			if (file.isDirectory()) {
				File[] schemas = file.listFiles();

				String schemaSysDir = imprt.getEnv().getSchemasDir() + file.getName() + File.separator;
				File schemaBackupDir = new File(schemaSysDir + archiveName);
				// if backup folder already exists, create another one by adding
				// 1 to it
				while (schemaBackupDir.exists()) {
					schemaBackupDir = new File(schemaBackupDir.getAbsolutePath() + "1");
				}
				
				for (File schemaFile : schemas) {
					// check if schema exists in schemas folder, if so take a
					// back up
					File existingSchema = new File(schemaSysDir + schemaFile.getName());
					if (existingSchema.exists()) {
						// Move the file to back up folder
						FileUtil.moveTo(existingSchema, schemaBackupDir);
						imprt.reportOut(existingSchema + " is moved to back up dir " + schemaBackupDir);
					}
					FileUtil.copyTo(schemaFile, schemaSysDir);
					imprt.reportOut(schemaFile + " is copied to " + schemaSysDir);
				}
				imprt.reportOut(" ");
			}
		}
	}

	/**
	 * Copies copybook info from zip file to sourcecopybook directory.
	 * 
	 * @param archiveName archive file name
	 * @param extractDir directory where archive is extracted
	 * 
	 * @throws XGException the XG exception
	 */
	private void copySrcCbs(String extractDir, String archiveName) throws XGException {

		File extrSrcCbDir = new File(extractDir + File.separator + "Datasources" + File.separator + "Copybooks" + File.separator
				+ "Source");
		if (!extrSrcCbDir.exists()) {
			imprt.errorOut("*** Source copybooks directory does not exist.", null);
			return;
		}

		File[] systems = extrSrcCbDir.listFiles();
		for (File file : systems) {
			String cbSysDir = imprt.getEnv().getSourceCopybooksDir() + file.getName() + File.separator;
			if (file.isDirectory()) {
				File[] srcCbs = file.listFiles();
				File srcCbBackupDir = new File(cbSysDir + archiveName);
				// if backup folder already exists, create another one by adding
				// 1 to it
				while (srcCbBackupDir.exists()) {
					srcCbBackupDir = new File(srcCbBackupDir.getAbsolutePath() + "1");
				}
				copyCbs(srcCbs, cbSysDir, srcCbBackupDir);
				imprt.reportOut(" ");
			}
		}

	}

	private void copyCbMetadata(String extractDir, String archiveName) throws XGException {

		File extrSrcCbDir = new File(extractDir + File.separator + "Datasources" + File.separator + "Copybooks" + File.separator
				+ "Meta-data");
		if (!extrSrcCbDir.exists()) {
			imprt.errorOut("*** Copybooks meta directory does not exist.", null);
			return;
		}

		File[] systems = extrSrcCbDir.listFiles();
		
		for (File file : systems) {
			String cbSysDir = imprt.getEnv().getCopybookMetaDir() + file.getName() + File.separator;
			if (file.isDirectory()) {
				File[] srcCbs = file.listFiles();
				File srcCbBackupDir = new File(cbSysDir + archiveName);
				// if backup folder already exists, create another one by adding
				// 1 to it
				while (srcCbBackupDir.exists()) {
					srcCbBackupDir = new File(srcCbBackupDir.getAbsolutePath() + "1");
				}
				copyCbs(srcCbs, cbSysDir, srcCbBackupDir);
				imprt.reportOut(" ");
			}
		}

	}

	/**
	 * Copy cbs.
	 * 
	 * @param cbBackupDir the cb backup dir
	 * @param srcCbDir the src cb dir
	 * @param copybooks the copybooks
	 * 
	 * @throws XGException the XG exception
	 */
	private void copyCbs(File[] copybooks, String srcCbDir, File cbBackupDir) throws XGException {

		for (File srcCb : copybooks) {
			if (!srcCb.isDirectory()) {
				// copyCbs(srcCb.listFiles(), srcCbDir + srcCb.getName() +
				// File.separator, new File(cbBackupDir, srcCb.getName()));
				// } else {
				// check if copybook file exists in copybooks folder, if so take
				// a back up
				File existingSrcCb = new File(srcCbDir + srcCb.getName());
				// if directory and exists then skip, other wise move the folder
				if (existingSrcCb.exists()) {
					// Move the file to back up folder
					FileUtil.moveTo(existingSrcCb, cbBackupDir);
					imprt.reportOut(existingSrcCb + " is moved to back up dir " + cbBackupDir);
				}
				FileUtil.copyTo(srcCb, srcCbDir);
				imprt.reportOut(srcCb + " is copied to " + srcCbDir);
			}
		}
	}
}
