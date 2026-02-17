package com.csc.fsg.life.xg.servlet.remapper;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

public class RemapListHelper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private static final String REMAPS_LIST_FILE = "remaps.xml";

	private final String envKey;

	public RemapListHelper(String envKey) {
		super();
		this.envKey = envKey;
	}

	public List<RemapDataSource> getRemapsListModel() throws FileNotFoundException, IOException, ParserConfigurationException, SAXException {
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();

		List<RemapDataSource> rList = new ArrayList<RemapDataSource>();
		File listFile = new File(remapDir, REMAPS_LIST_FILE);
		if (!listFile.exists()) {
			// listFile.createNewFile();
			return rList;
		} else {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document remapsDoc = builder.parse(listFile);
			Element root = remapsDoc.getDocumentElement();
			NodeList remapNodes = root.getChildNodes();
			int count = remapNodes.getLength();
			for (int i = 0; i < count; i++) {
				Node node = remapNodes.item(i);
				if (!(node instanceof Element))
					continue;
				Element remap = (Element) remapNodes.item(i);
				RemapDataSource remapDataSource = RemapDataSource.buildFromXMLElement(remap);
				rList.add(remapDataSource);
			}
			return rList;
		}
	}

	/**
	 * Return the contents of a file as a string.
	 */
	public static String getFileContents(File f) {
		FileReader in = null;
		try {
			StringBuffer sb = new StringBuffer();
			in = new FileReader(f);
			char[] buf = new char[512];
			int read;
			while ((read = in.read(buf)) >= 0) {
				String s = new String(buf, 0, read);
				sb.append(s);
			}

			return sb.toString();
		} catch (IOException ioe) {
			log.error("", ioe);
		} finally {
			try {
				FileUtil.safeClose(in);
			} catch (IOException e) {
				log.error("", e);
			}
		}
		return "";
	}

	public RemapDataSource createNewRemap(Object source, Object target, String user) throws IOException, ParserConfigurationException,
			SAXException {
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();
		File listFile = new File(remapDir, REMAPS_LIST_FILE);
		Document remapsDOM = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Element rootElem = null;
		if (!listFile.exists()) {
			remapsDOM = builder.newDocument();
			rootElem = remapsDOM.createElement("list");
			remapsDOM.appendChild(rootElem);
		} else {
			remapsDOM = builder.parse(listFile);
			rootElem = remapsDOM.getDocumentElement();
		}

		RemapDataSource remapDataSource = new RemapDataSource();
		remapDataSource.setCreatedUser(user);
		remapDataSource.setLastUser(user);
		String currentTime = String.valueOf(System.currentTimeMillis());
		remapDataSource.setCreationTime(currentTime);
		remapDataSource.setLastModified(currentTime);
		ITreeModelUserObject srcDS = (ITreeModelUserObject) source;
		ITreeModelUserObject trgDS = (ITreeModelUserObject) target;
		remapDataSource.setSrcName(srcDS.getName());
		remapDataSource.setSrcSystem(srcDS.getSystem());
		remapDataSource.setSrcType(srcDS instanceof Schema ? Constants.SCHEMA : Constants.COPYBOOK);
		remapDataSource.setTrgName(trgDS.getName());
		remapDataSource.setTrgSystem(trgDS.getSystem());
		remapDataSource.setTrgType(trgDS instanceof Schema ? Constants.SCHEMA : Constants.COPYBOOK);

		Element remapElement = remapDataSource.toXMLElement(remapsDOM);
		rootElem.appendChild(remapElement);

		updateRemapsListFile(listFile, remapsDOM);
		return remapDataSource;
	}

	private synchronized void updateRemapsListFile(File listFile, Document remapsDOM) throws IOException {
		XmlWriter writer = new XmlWriter(remapsDOM);
		FileUtil.writeFile(listFile, writer.outputString(), false);
	}

	public List<Object> getDataSources(String remapKey) throws Exception {
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();

		List<Object> rList = new ArrayList<Object>();
		File listFile = new File(remapDir, REMAPS_LIST_FILE);
		if (!listFile.exists()) {
			throw new Exception("Selected Re-Map entry is corrupted");
		} else {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document remapsDoc = builder.parse(listFile);
			Element root = remapsDoc.getDocumentElement();
			NodeList remapNodes = root.getChildNodes();
			int count = remapNodes.getLength();
			for (int i = 0; i < count; i++) {
				Node node = remapNodes.item(i);
				if (!(node instanceof Element))
					continue;

				Element remap = (Element) remapNodes.item(i);
				RemapDataSource remapDataSource = RemapDataSource.buildFromXMLElement(remap);
				if (remapDataSource.getIdentifier().equals(remapKey)) {
					boolean isSchema = remapDataSource.getSrcType().equals(Constants.SCHEMA);
					if (isSchema) {
						Schema source = new Schema();
						source.setName(remapDataSource.getSrcName());
						source.setSystem(remapDataSource.getSrcSystem());
						rList.add(source);
					} else {
						CopyBook source = new CopyBook();
						source.setName(remapDataSource.getSrcName());
						source.setSystem(remapDataSource.getSrcSystem());
						rList.add(source);
					}
					isSchema = remapDataSource.getTrgType().equals(Constants.SCHEMA);
					if (isSchema) {
						Schema target = new Schema();
						target.setName(remapDataSource.getTrgName());
						target.setSystem(remapDataSource.getTrgSystem());
						rList.add(target);
					} else {
						CopyBook target = new CopyBook();
						target.setName(remapDataSource.getTrgName());
						target.setSystem(remapDataSource.getTrgSystem());
						rList.add(target);
					}
					rList.add(remapDataSource);
					break;
				}
			}
			return rList;
		}
	}

	public void saveRemapDataSource(RemapDataSource remapDataSourceParam, String changeUser) throws Exception {
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();

		File listFile = new File(remapDir, REMAPS_LIST_FILE);
		if (!listFile.exists()) {
			throw new Exception("Re-Mapper configuration is corrupted");
		} else {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document remapsDoc = builder.parse(listFile);
			Element root = remapsDoc.getDocumentElement();
			NodeList remapNodes = root.getChildNodes();
			int count = remapNodes.getLength();
			for (int i = 0; i < count; i++) {
				Node node = remapNodes.item(i);
				if (!(node instanceof Element))
					continue;

				Element remap = (Element) remapNodes.item(i);
				RemapDataSource remapDataSource = RemapDataSource.buildFromXMLElement(remap);
				if (remapDataSource.getIdentifier().equals(remapDataSourceParam.getIdentifier())) {
					remap.setAttribute(RemapDataSource.LAST_MODIFIED, String.valueOf(System.currentTimeMillis()));
					remap.setAttribute(RemapDataSource.LAST_USER, changeUser);
					updateRemapsListFile(listFile, remapsDoc);
				}
			}
		}
	}

	public RemapDataSource updateRemapDataSource(String remapKey, String changeUser, String status) throws Exception {
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();

		File listFile = new File(remapDir, REMAPS_LIST_FILE);
		if (!listFile.exists()) {
			throw new Exception("Re-Mapper configuration is corrupted");
		} else {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document remapsDoc = builder.parse(listFile);
			Element root = remapsDoc.getDocumentElement();

			NodeList remapNodes = root.getChildNodes();
			int count = remapNodes.getLength();
			for (int i = 0; i < count; i++) {
				Node node = remapNodes.item(i);
				if (!(node instanceof Element))
					continue;

				Element remap = (Element) remapNodes.item(i);
				RemapDataSource remapDataSource = RemapDataSource.buildFromXMLElement(remap);
				if (remapDataSource.getIdentifier().equals(remapKey)) {
					remap.setAttribute(RemapDataSource.LAST_MODIFIED, String.valueOf(System.currentTimeMillis()));
					remap.setAttribute(RemapDataSource.LAST_USER, changeUser);
					remap.setAttribute(RemapDataSource.STATUS, status);
					updateRemapsListFile(listFile, remapsDoc);
					return remapDataSource;
				}
			}
		}
		return null;
	}

}
