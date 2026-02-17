/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.remapper;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.managers.SchemaModelManager;
import com.csc.fsg.life.xg.remapper.RemapReportData;
import com.csc.fsg.life.xg.serverutils.DataSourceUtil;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;
import com.csc.fsg.life.xg.servlet.mapper.TreeModels;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

/**
 * Servlet used to open and save a remapping.
 */
public class RemapServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -5075494600128251017L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req, HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req, HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			UserData userData = sessionData.getUserData();
			String envKey = userData.getEnvironment();
			String user = userData.getUsername();
			List list = (List) getObjectFromClient(req, true);
			String op = (String) list.get(0);
			RemapListHelper rHelper = new RemapListHelper(envKey);
			RemapDataSource remapDataSource = null;

			if (op.equalsIgnoreCase("OPEN")) {
				String remapKey = (String) list.get(1);
				List<Object> sendList = new ArrayList<Object>();

				RemapListHelper remapListHelper = new RemapListHelper(envKey);
				List<Object> inputs = remapListHelper.getDataSources(remapKey);
				ITreeModelUserObject source = (ITreeModelUserObject) inputs.get(0);
				ITreeModelUserObject target = (ITreeModelUserObject) inputs.get(1);
				remapDataSource = (RemapDataSource) inputs.get(2);

				buildAndAddModels(envKey, source, target, sendList);
				RemapHelper remapHelper = new RemapHelper(envKey);
				// Add the "used in map(s)" data to the send list.
				List<RemapUsedPath> usedInMap = remapHelper.getRemappingUsedInMap(remapDataSource, source, target, user);
				sendList.add(usedInMap);

				// Add any remmappings that have already been built.
				String remappings = getRemapping(remapDataSource, envKey);
				sendList.add(remappings);

				// Send the remapping data to the client.
				sendObjectToClient(res, sendList, true);
			} else if (op.equalsIgnoreCase("NEW")) {
				ITreeModelUserObject source = (ITreeModelUserObject) list.get(1);
				ITreeModelUserObject target = (ITreeModelUserObject) list.get(2);
				List<Object> sendList = new ArrayList<Object>();

				buildAndAddModels(envKey, source, target, sendList);

				remapDataSource = rHelper.createNewRemap(source, target, user);

				RemapHelper remapHelper = new RemapHelper(envKey);
				// Add the "used in map(s)" data to the send list.
				List<RemapUsedPath> usedInMap = remapHelper.getRemappingUsedInMap(remapDataSource, source, target, user);
				sendList.add(usedInMap);

				// NO REMAP DATA YET, JUST SEND EMPTY STRING..CLIENT EXPECTS IT
				sendList.add("");
				// send the Key for the "new" remap
				sendList.add(remapDataSource.getIdentifier());
				// Send the remapping data to the client.
				sendObjectToClient(res, sendList, true);
			} else if (op.equalsIgnoreCase("GET-LIST")) {
				List<Object> sendList = new ArrayList<Object>();
				RemapListHelper helper = new RemapListHelper(envKey);
				sendList.add(helper.getRemapsListModel());
				// Send the remapping data to the client.
				sendObjectToClient(res, sendList, true);
			} else if (op.equalsIgnoreCase("APPLY")) {
				String remapKey = (String) list.get(1);
				RemapListHelper remapListHelper = new RemapListHelper(envKey);
				List<Object> inputs = remapListHelper.getDataSources(remapKey);
				ITreeModelUserObject source = (ITreeModelUserObject) inputs.get(0);
				ITreeModelUserObject target = (ITreeModelUserObject) inputs.get(1);
				remapDataSource = (RemapDataSource) inputs.get(2);
				
				boolean isSrcXML = source instanceof Schema;
				boolean isTrgXML = target instanceof Schema;

				if (isSrcXML)
					addSchemaRoot(source, envKey);
				if (isTrgXML)
					addSchemaRoot(target, envKey);

				RemapApplyHelper applyHelper = new RemapApplyHelper(userData, remapDataSource);
				List<Object> sendList = applyHelper.processRemap(source, target);
				// Send the remapping data to the client.
				sendObjectToClient(res, sendList, true);
			} else if (op.equalsIgnoreCase("SAVE-REPORT")) {
				RemapReportData remapResults = (RemapReportData) list.get(1);
				RemapReportHelper reportHelper = new RemapReportHelper(remapResults);
				StringBuffer report = reportHelper.getConflictReport();
				
				List<Object> sendList = new ArrayList<Object>();
				sendList.add(report);
				sendObjectToClient(res, sendList, true);
			} else {
				String response = null;
				if (op.equalsIgnoreCase("SAVE")) {
					String xml = (String) list.get(1);
					String remapKey = (String) list.get(2);

					response = saveRemapping(remapKey, xml, envKey, user);
				} else {
					log.info("Unknown operation for RemapServlet: " + op);
					response = "Unknown operation for RemapServlet: " + op;
				}

				// Send a response to the client.
				sendObjectToClient(res, response, true);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	private void buildAndAddModels(String envKey, Object source, Object target, List<Object> returnList)
			throws ParserConfigurationException, SAXException, IOException, Exception {
		boolean isSrcXML = source instanceof Schema;
		boolean isTrgXML = target instanceof Schema;

		if (isSrcXML)
			addSchemaRoot(source, envKey);
		if (isTrgXML)
			addSchemaRoot(target, envKey);

		String srcRemapType = isSrcXML ? Constants.SCHEMA : Constants.COPYBOOK;
		String trgRemapType = isTrgXML ? Constants.SCHEMA : Constants.COPYBOOK;

		TreeModels srcTreeModels = new TreeModels(srcRemapType, envKey);
		TreeModels trgTreeModels = new TreeModels(trgRemapType, envKey);

		Object sourceModel = null;
		SchemaModelManager schemaManager = SchemaModelManager.getInstance(envKey);
		try {
			sourceModel = isSrcXML ? schemaManager.getSchemaTreeModel((Schema)source, true) : srcTreeModels.getModel(source);
		} catch (Exception ex) {
			String message = "Unable to build the tree for your source:";
			message = message + Constants.NEXTLINE + ex.getMessage();
			throw new Exception(message);
		}
		Object targetModel = null;
		try {
			targetModel = isTrgXML ? schemaManager.getSchemaTreeModel((Schema)target, true) : trgTreeModels.getModel(target);
		} catch (Exception ex) {
			String message = "Unable to build the tree for your target:";
			message = message + Constants.NEXTLINE + ex.getMessage();
			throw new Exception(message);
		}

		// Add the old/new versions of the data source.
		returnList.add(source);
		returnList.add(target);
		returnList.add(sourceModel);
		returnList.add(targetModel);
	}

	private void addSchemaRoot(Object schemaSrc, String envKey) throws ParserConfigurationException, SAXException, IOException {

		Schema schema = (Schema) schemaSrc;

		DataSourceUtil dsUtil = DataSourceUtil.getInstance(envKey);
		DataSource schemaDS = new DataSource();
		schemaDS.setSystem(schema.getSystem());
		schemaDS.setDataSource(schema.getName());
		schemaDS.setType(DataSource.XML_DOC);

		schemaDS = dsUtil.getDatasourceFromCache(schemaDS);
		if (schemaDS == null)
			throw new IOException("Problem loading schema:" + schema.getIdentifier());
		schema.setRoot(schemaDS.getSchemaRoot());
	}

	/**
	 * Get any remappings already built and return the XML string of them.
	 * 
	 * @param envKey
	 */
	private String getRemapping(RemapDataSource remapDataSource, String envKey) {

		// Add existing remappings for this remapping.
		String remappingDir = RemapHelper.getRemappingFolder(envKey, remapDataSource);

		// Load the remappings from the file if it exists
		File f = new File(remappingDir, RemapHelper.MAPPINGS_FILE);
		log.info("Remapping file: " + f.getName());
		if (f.exists())
			return RemapListHelper.getFileContents(f);

		// No current remapping data to return.
		return "";
	}

	/**
	 * Saves the remapping data to a file.
	 * 
	 * @param envKey
	 * @throws Exception
	 */
	private String saveRemapping(String remapKey, String xml, String envKey, String changeUser) throws Exception {

		// Write out the file.
		String response = "This remapping has been successfully saved";
		try {
			RemapListHelper remapListHelper = new RemapListHelper(envKey);
			RemapDataSource remapDataSource = remapListHelper.updateRemapDataSource(remapKey, changeUser,RemapDataSource.STATUS_PENDING);

			// Get the remap dir.
			String remappingDir = RemapHelper.getRemappingFolder(envKey, remapDataSource);
			log.info("Remapping file: " + remappingDir);

			saveXmlFile(remappingDir, RemapHelper.MAPPINGS_FILE, xml);
		} catch (IOException ioe) {
			log.error("", ioe);
			response = "ERROR! A system problem prevented this map from being saved. \n" + "Please contact your systems administrator";
		}

		return response;
	}
	/**
	 * Saves XML to a file.
	 */
	private void saveXmlFile(String directory, String filename, String xml) throws IOException {

		String contents = "<?xml version=\"1.0\"?>\n" + xml;
		File destinationDir = new File(directory);
		File destinationFile = new File(directory, filename);
		if (!destinationDir.exists())
			destinationDir.mkdirs();
		BufferedWriter writer = new BufferedWriter(new FileWriter(destinationFile));
		writer.write(contents, 0, contents.length());
		writer.close();
	}
}
