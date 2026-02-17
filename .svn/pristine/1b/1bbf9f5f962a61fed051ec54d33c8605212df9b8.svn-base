/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.mapper;

import java.util.*;

import javax.swing.JOptionPane;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.DataSource;

public class DataSourceHelper {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private DNDFrame frame;
	private Map<String, List<DataSource>> dataSources = null;

	private List<String> xmlFileNames = null;
	private List<String> cpSystemNames = null;
	private List<String> xmlSystemNames = null;

	private List<DataSource> cpDs = null;
	private List<DataSource> xmlDs = null;

	private Map<String, DataSource> hash = null;

	public DataSourceHelper(DNDFrame frame) {
		this.frame = frame;
		dataSources = getDataSources();
		if (dataSources == null)
			dataSources = new HashMap<String, List<DataSource>>();
		readDataSources();
	}

	private Map<String, List<DataSource>> getDataSources() {

		List<String> toSend = new ArrayList<String>();
		toSend.add("DATASOURCESLIST");

		try {
			return (Map<String, List<DataSource>>) HttpObjectComm.postObject(frame.getParentFrame().getServerURL() + "servlet/SelectionPanelServlet", toSend,
					false, frame.getParentFrame().getWaitCursor());
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
			return null;
		}
	}

	private void readDataSources() {
		xmlFileNames = new ArrayList<String>();

		xmlSystemNames = new ArrayList<String>();
		cpSystemNames = new ArrayList<String>();

		xmlDs = dataSources.get(DataSource.XML_DOC);
		cpDs = dataSources.get(DataSource.COPYBOOK);

		if (xmlDs == null)
			xmlDs = new ArrayList<DataSource>();
		if (cpDs == null)
			cpDs = new ArrayList<DataSource>();

		hash = new Hashtable<String, DataSource>();

		for (int i = 0; i < cpDs.size(); i++) {
			DataSource src = cpDs.get(i);
			String systemName = src.getSystem();
			if (!cpSystemNames.contains(systemName)) {
				cpSystemNames.add(systemName);
			}
			hash.put(src.getIdentifier(), src);
		}

		for (int i = 0; i < xmlDs.size(); i++) {
			DataSource src = xmlDs.get(i);
			String systemName = src.getSystem();

			if (!xmlSystemNames.contains(systemName)) {
				xmlSystemNames.add(systemName);
			}
			hash.put(src.getIdentifier(), src);
		}
	}

	public List<String> getFileNames(String systemName, String type) {
		List<String> list = new ArrayList<String>();

		if (type.startsWith("C")) {
			for (int i = 0; i < cpDs.size(); i++) {
				DataSource ds = cpDs.get(i);
				if (ds.getSystem().equals(systemName)) {
					list.add(ds.getIdentifier());
				}
			}
		}
		if (type.startsWith("X")) {
			for (int i = 0; i < xmlDs.size(); i++) {
				DataSource ds = xmlDs.get(i);
				if (ds.getSystem().equals(systemName)) {
					list.add(ds.getIdentifier());
				}
			}
		}
		return list;
	}

	public List<DataSource> getCpDs() {
		return cpDs;
	}

	public List<String> getCpSystemNames() {
		return cpSystemNames;
	}

	public Map<String, DataSource> getHash() {
		return hash;
	}

	public List<DataSource> getXmlDs() {
		return xmlDs;
	}

	public List<String> getXmlFileNames() {
		return xmlFileNames;
	}

	public List<String> getXMLSystemNames() {
		return xmlSystemNames;
	}

	public void setCpDs(List<DataSource> cpDs) {
		this.cpDs = cpDs;
	}

	public void setCpSystemNames(List<String> cpSystemNames) {
		this.cpSystemNames = cpSystemNames;
	}

	public void setDataSources(HashMap<String, List<DataSource>> dataSources) {
		this.dataSources = dataSources;
	}

	public void setHash(Map<String, DataSource> hash) {
		this.hash = hash;
	}

	public void setXMLSystemNames(List<String> xmlSystemNames) {
		this.xmlSystemNames = xmlSystemNames;
	}

	public void setXmlDs(List<DataSource> xmlDs) {
		this.xmlDs = xmlDs;
	}

	public void setXmlFileNames(List<String> xmlFileNames) {
		this.xmlFileNames = xmlFileNames;
	}
}
