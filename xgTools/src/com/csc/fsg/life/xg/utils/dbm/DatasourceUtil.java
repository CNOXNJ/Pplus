/*
 * Created on Feb 27, 2008
 */
package com.csc.fsg.life.xg.utils.dbm;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.copybook.install.CIPTBL;
import com.csc.fsg.life.xg.copybook.translator.TranslatorException;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.ConnUtils;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.Selector;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.serverutils.RegExFilenameFilter;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.utils.dbm.dao.XGDSRCDAO;
import com.csc.fsg.life.xg.utils.dbm.model.XGDSRCModel;
import com.csc.fsg.life.xg.utils.dbm.model.XGSELECTORModel;

public class DatasourceUtil {

	private static final String SCHEMA_FILES = "schemafiles";
	private static final String SRC_CBS = "sourceCopybooks";
	private static final String CB_META_DATA = "Meta-data";
	private static final String CB_EXT = ".CPY";
	private static final String XML_EXT = ".xml";

	private String envKey = null;

	public DatasourceUtil(String envKey) {
		this.envKey = envKey;
	}

	/**
	 * Gets the data sources info.
	 * 
	 * @param envKey the env key
	 * 
	 * @return the data sources info
	 * 
	 * @throws Exception the exception
	 */
	public List getDataSourcesInfo() throws Exception {

		// Get list of map sources from DB.
		XGDSRCDAO dao = new XGDSRCDAO(envKey);
		DAOModelCollection<XGDSRCModel> mapList = dao.getList();

		String[] columns = { "System", "Name", "Type", "Data Source",
				"Alias Path", "Schema Root", "Description" };

		Vector<ManagerRow> rows = new Vector<ManagerRow>();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		EnvironmentInitializer envInstance = EnvironmentInitializer
				.getInstance(envKey);
		String copybookXMLsLoc = envInstance.getCopybookDefDir();
		String schemaXMLsLoc = envInstance.getSchemaDefDir();

		for (Iterator<XGDSRCModel> itt = mapList.iterator(); itt.hasNext();) {
			XGDSRCModel nextMap = itt.next();
			int index = 0;
			ManagerRow mr = new ManagerRow(columns);
			mr.setValue(DAOUtils.safeString(nextMap.getSystem()), index++);
			mr.setValue(nextMap.getLabel(), index++);
			mr.setValue(nextMap.getType(), index++);
			mr.setValue(nextMap.getDataSource(), index++);
			mr.setValue(DAOUtils.safeString(nextMap.getAliasPath()), index++);
			mr.setValue(DAOUtils.safeString(nextMap.getSchemaRoot()), index++);
			mr.setValue(DAOUtils.safeString(nextMap.getDescription()), index++);
			rows.add(mr);

			// to XML
			moveDataSources(nextMap, envInstance);
			moveMetaData(nextMap, envInstance);

			String xmlsDir = schemaXMLsLoc;
			boolean isCopybook = false;
			if (nextMap.getType().equalsIgnoreCase("C")) {
				xmlsDir = copybookXMLsLoc;
				isCopybook = true;
			}

			xmlsDir = xmlsDir + File.separator + nextMap.getSystem();
			File xmlsDirObj = new File(xmlsDir);
			if (!xmlsDirObj.exists())
				xmlsDirObj.mkdirs();

			File listFile = new File(xmlsDirObj, "list.xml");
			DataSource ds = buildDataSource(nextMap);

			Document tDom = null;
			Node datasourceList = null;
			if (listFile.exists()) {
				tDom = builder.parse(listFile);
				datasourceList = tDom.getDocumentElement();
			} else {
				tDom = builder.newDocument();
				datasourceList = tDom.createElement("datasourcelist");
				tDom.appendChild(datasourceList);
			}
			FileWriter fw = new FileWriter(listFile, false);
			Element dsElement = ds.toXMLElement(tDom);
			datasourceList.appendChild(dsElement);
			// nextMap.toXMLDOM(tDom);
			XmlWriter writer = new XmlWriter(tDom);
			StringBuffer contentsSB = new StringBuffer();
			writer.printDOM(tDom, contentsSB);
			fw.write(contentsSB.toString());
			fw.flush();
			fw.close();
			// to XML
			// copy cache file
			String oldCacheDir = "";
			String newCacheDir = "";
			RegExFilenameFilter filter = null;
			if (isCopybook) {
				oldCacheDir = envInstance.getXmlgDir() + "Objects"
						+ File.separator + "Copybooks" + File.separator;
				newCacheDir = envInstance.getCopybookDir() + ds.getSystem();
				filter = new RegExFilenameFilter(ds.getDataSource() + "-"
						+ ds.getSystem() + "*", false, false);
			} else {
				oldCacheDir = envInstance.getXmlgDir() + "Objects"
						+ File.separator + "Schemas" + File.separator;
				newCacheDir = envInstance.getXsdDir() + ds.getSystem();
				filter = new RegExFilenameFilter(ds.getDataSource() + "*",
						false, false);
			}
			File dir = new File(oldCacheDir);
			File[] cacheFiles = dir.listFiles(filter);
			for (File cacheFile : cacheFiles) {
				try {
					System.out.println("Copying " + cacheFile);
					FileUtil.copyTo(cacheFile, newCacheDir);
				} catch (Exception e) {
					System.err.println(e.getMessage());
				}
			}
		}
		List outlist = new ArrayList();
		outlist.add(columns);
		outlist.add(rows);
		return outlist;
	}

	private void moveDataSources(XGDSRCModel nextMap,
			EnvironmentInitializer envInstance) {

		String copybookSrcLoc = envInstance.getSourceCopybooksDir();
		String schemaSrcLoc = envInstance.getSchemasDir();
		String sourceDir = schemaSrcLoc;
		String dsFilePath = envInstance.getXmlgDir() + SCHEMA_FILES
				+ File.separator + nextMap.getDataSource();

		if (nextMap.getType().equalsIgnoreCase("C")) {
			sourceDir = copybookSrcLoc;
			dsFilePath = envInstance.getXmlgDir() + SRC_CBS + File.separator
					+ nextMap.getSystem() + File.separator
					+ nextMap.getDataSource() + CB_EXT;
		}
		sourceDir = sourceDir + File.separator + nextMap.getSystem();
		File sourceDirObj = new File(sourceDir);
		if (!sourceDirObj.exists())
			sourceDirObj.mkdirs();

		try {
			FileUtil.copyTo(dsFilePath, sourceDir);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		if (!nextMap.getType().equalsIgnoreCase("C")) {
			moveSchemaDepd(sourceDir, dsFilePath, envInstance);
		}
	}

	private void moveSchemaDepd(String sourceDir, String schemaFileName,
			EnvironmentInitializer envInstance) {

		Element element = null;
		try {
			File file = new File(schemaFileName);
			if (!file.exists()) {
				return;
			}
			element = parseInput(file);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		NodeList dataSources = element.getElementsByTagName("xsd:include");
		int length = dataSources.getLength();
		for (int i = 0; i < length; i++) {
			Element e = (Element) dataSources.item(i);
			String depSchemaName = e.getAttribute("schemaLocation");
			String depSchemaFile = envInstance.getXmlgDir() + SCHEMA_FILES
					+ File.separator + depSchemaName;
			try {
				FileUtil.copyTo(depSchemaFile, sourceDir);

			} catch (Exception ex) {
				System.err.println("Error exporting schema file "
						+ depSchemaName + ex.getMessage());
			}
			moveSchemaDepd(sourceDir, depSchemaFile, envInstance);
		}
	}

	public Element parseInput(File f) throws Exception {

		// Read the passed file.
		FileReader fileReader = new FileReader(f);
		int size = (int) f.length();
		char[] data = new char[size];
		int charsRead = 0;
		while (charsRead < size) {
			charsRead += fileReader.read(data, charsRead, size);
		}
		fileReader.close();
		// Parse the file's content into an xml document.
		InputSource source = new InputSource(new ByteArrayInputStream(
				new String(data).getBytes()));
		// Establish an xml document builder.
		DocumentBuilder docBuild = DocumentBuilderFactory.newInstance()
				.newDocumentBuilder();

		return docBuild.parse(source).getDocumentElement();
	}

	private void moveMetaData(XGDSRCModel nextMap,
			EnvironmentInitializer envInstance) {

		if (nextMap.getType().equalsIgnoreCase("C")) {
			String cbMetadataLoc = envInstance.getCopybookMetaDir()
					+ nextMap.getSystem();
			;
			String metaXmlFilePath = envInstance.getXmlgDir() + SRC_CBS
					+ File.separator + CB_META_DATA + File.separator
					+ nextMap.getSystem() + File.separator
					+ nextMap.getDataSource() + XML_EXT;
			File sourceDirObj = new File(cbMetadataLoc);
			if (!sourceDirObj.exists())
				sourceDirObj.mkdirs();

			try {
				FileUtil.copyTo(metaXmlFilePath, cbMetadataLoc);
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}

	}

	private DataSource buildDataSource(XGDSRCModel model) {
		// EnvironmentInitializer env =
		// EnvironmentInitializer.getInstance(envKey);
		DataSource ds = new DataSource(model.getLabel(), model.getDataSource(),
				model.getType(), model.getAliasPath(), model.getSchemaRoot(),
				model.getSystem(), model.getDescription());

		// Add Selectors
		DAOModelCollection<XGSELECTORModel> selectorModels = model
				.getSelectorModels();
		List<Selector> selectors = new ArrayList<Selector>();
		if (!selectorModels.isEmpty()) {
			for (Iterator<XGSELECTORModel> itt = selectorModels.iterator(); itt
					.hasNext();) {
				XGSELECTORModel nextSelector = itt.next();
				Selector selectorObj = new Selector();
				selectorObj.setSelectorFunctn(nextSelector.getSelectorFunctn());
				selectorObj.setSelectorType(nextSelector.getSelectorType());
				selectorObj.setSourcePath(nextSelector.getSourcePath());
				selectorObj.setTargetPath(nextSelector.getTargetPath());
				selectors.add(selectorObj);
			}
		}
		ds.setSelectorList(selectors);
		return ds;
	}

	public void saveAllCopybooks(String schema) throws Exception {
		List<CopyBook> copybooks = getAllCopyBooks(schema);
		for (Iterator<CopyBook> iter = copybooks.iterator(); iter.hasNext();) {
			CopyBook element = iter.next();
			List<FieldDefinitionEntry> fdeList = null;
			try {
				fdeList = getCopyBookData(element, schema);
			} catch (Exception e) {
				System.out.println(element.getName() + " : " + e.getMessage());
			}
			if (fdeList == null || fdeList.isEmpty())
				continue;
			FieldDefinitionEntry[] fdeArray = new FieldDefinitionEntry[0];
			FieldDefinitionEntry[] fdeArray2 = fdeList.toArray(fdeArray);
			new CIPTBL(envKey).saveFieldEntriesToXML(element, fdeArray2);
		}
	}

	public synchronized List<FieldDefinitionEntry> getCopyBookData(
			CopyBook copybook, String schema) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		List<FieldDefinitionEntry> aryList = new ArrayList<FieldDefinitionEntry>();
		try {
			StringBuffer sb = new StringBuffer();
			sb
					.append("SELECT  XGC1.DATA_SOURCE, XGC.FIELD_ID, XGC.FIELD_NAME, XGC.PARENT_FIELD_ID, ");
			sb.append("XGC.FIELD_TYPE, XGC.FIELD_OFFSET, XGC.DATA_LTH, ");
			sb.append("XGC.DATA_TYPE, XGC.DATA_SCALE, XGC.NUM_OF_OCCURS, ");
			sb.append("XGC.REDEF_FIELD_ID ");
			sb.append("FROM ").append(schema).append(".XGCIP XGC, ");
			sb.append(schema).append(".XGDSRC XGC1 ");
			sb.append("WHERE XGC.COPYBOOK_ID=XGC1.XGID ");
			sb.append("AND XGC.COPYBOOK_ID = ")
					.append(copybook.getIdentifier()).append(
							" ORDER BY XGC.FIELD_ID");

			String query = sb.toString();

			conn = getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				FieldDefinitionEntry tfde = getFieldDefinition(rs);
				aryList.add(tfde);
			}
			if (aryList.isEmpty())
				throw new Exception(
						"Unable to retrieve records for copybook(id) :"
								+ copybook.getIdentifier());
		} catch (Exception e) {
			System.err.println("getCopyBookData" + e.getMessage());
			throw new TranslatorException(e);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closeStatement(stmt);
			ConnUtils.releaseConnection(conn);
		}
		return aryList;
	}

	private final Connection getConnection() throws SQLException {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		javax.sql.DataSource ds = env.getJndiDataSource();
		return ds.getConnection();
	}

	private static FieldDefinitionEntry getFieldDefinition(ResultSet rs)
			throws TranslatorException {
		// these fields are define in the exact same order as described in the
		// store procedure
		// FieldDefinitionEntry fde;
		FieldDefinitionEntry tdElement;
		try {
			// the following info is in the exact order with the CIPTBL(copybook
			// Interpreter table)
			String copyBookName = safeTrim(rs.getString(1));
			int fieldId = rs.getInt(2);
			String fieldName = safeTrim(rs.getString(3));
			int parentFieldId = rs.getInt(4);
			String fieldType = safeTrim(rs.getString(5));
			int fieldOffset = rs.getInt(6);
			int dataLength = rs.getInt(7);
			String dataType = safeTrim(rs.getString(8));
			int dataScale = rs.getInt(9);
			int numOfOccurs = rs.getInt(10);
			int redefFieldId = rs.getInt(11);
			tdElement = new FieldDefinitionEntry(copyBookName, dataLength,
					dataScale, dataType, null, null, fieldId, fieldName,
					fieldType, numOfOccurs, fieldOffset, parentFieldId,
					redefFieldId);
		} catch (Exception e) {
			throw new TranslatorException(e);
		} // end catch
		// return fde;
		return tdElement;
	} // end of getFieldDefinition()

	public static String safeTrim(String string) {
		if (string == null)
			return ("");
		else if (string.equals(" "))
			return (string);
		else
			return (string.trim());
	}

	public synchronized List<CopyBook> getAllCopyBooks(String schema)
			throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		List<CopyBook> aryList = new ArrayList<CopyBook>();
		try {
			StringBuffer sb = new StringBuffer();
			sb
					.append("SELECT XGC.XGID, XGC.XGSYSTEM, XGC.DATA_SOURCE, XGC.XGLABEL FROM ");
			sb.append(schema);
			sb.append(".XGDSRC XGC WHERE  XGC.TYPE = 'C' ");

			conn = getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sb.toString());

			while (rs.next()) {
				CopyBook cb = new CopyBook();
				cb.setIdentifier(rs.getString(1));
				cb.setSystem(rs.getString(2));
				cb.setName(rs.getString(3));
				cb.setDescription(rs.getString(4));
				// cb.setIdentifier( cb.getSystem()+"-"+cb.getName());
				aryList.add(cb);
			}
		} catch (Exception e) {
			throw new TranslatorException(e);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closeStatement(stmt);
			ConnUtils.releaseConnection(conn);
		}
		return aryList;
	}

	public static void main(String[] args) {

		ClassPathXmlApplicationContext appContext = new ClassPathXmlApplicationContext(
				new String[] { "config/xmlg-config.xml",
						"config/jndi-config.xml" });
		EnvironmentFactory.setAppContext(appContext);
		EnvironmentFactory.setApplicationConfig((ApplicationConfig) appContext
				.getBean("xmlgConfig"));
		EnvironmentInitializer.init(null);

		try {
			DatasourceUtil util = new DatasourceUtil("WMA");
			util.getDataSourcesInfo();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
