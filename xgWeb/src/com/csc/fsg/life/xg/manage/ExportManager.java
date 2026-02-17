package com.csc.fsg.life.xg.manage;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.xg.exportimport.Export;
import com.csc.fsg.life.xg.serverutils.XGFileFilter;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;

public class ExportManager {

	private String envKey;

	public ExportManager(String envKey) {

		this.envKey = envKey;
	}

	/**
	 * Gets the exportable maps info.
	 * 
	 * @param envKey the env key
	 * @return the export maps info
	 * @throws Exception the exception
	 */
	public List<Object> getExportMapsInfo() throws Exception {

		FileFilter xmlFilter = new XGFileFilter("xml");
		File directory = new File(
				EnvironmentInitializer.getInstance(envKey).getMapsLocation());
		File[] files = directory.listFiles(xmlFilter);

		String[] columns = { "Select", "Map Files" };
		Set<ManagerRow> rows = new TreeSet<ManagerRow>();
		for (int i = 0; i < files.length; i++) {
			File xmlFile = files[i];
			int index = 0;
			ManagerRow mr = new ManagerRow(columns);
			mr.setValue(Boolean.FALSE, index++);
			mr.setValue(xmlFile.getName(), index++);
			rows.add(mr);
		}
		List<Object> outlist = new ArrayList<Object>();
		outlist.add(columns);
		outlist.add(new Vector<ManagerRow>(rows));
		return outlist;
	}

	/**
	 * Export.
	 * 
	 * @param mapNames the map names
	 * @param exportName the export name
	 * @return the response array list
	 * @throws Exception the exception
	 */
	public List<String> export(List<String> mapNames, String exportName)
			throws Exception {

		Export me = new Export(envKey);
		me.export(mapNames, exportName);
		List<String> outlist = new ArrayList<String>();
		outlist.add("Successfully exported the maps.");
		return outlist;
	}
}
