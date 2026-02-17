package com.csc.fsg.life.xg.manage;

import java.io.*;
import java.util.*;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.exportimport.Import;
import com.csc.fsg.life.xg.serverutils.XGFileFilter;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;

public class ImportManager {

	private String envKey;

	public ImportManager(String envKey) {

		this.envKey = envKey;
	}

	/**
	 * Gets the importable maps info.
	 * 
	 * @param envKey the env key
	 * 
	 * @return the import maps info
	 * 
	 * @throws Exception the exception
	 */
	public List<Object> getImportMapsInfo() throws Exception {

		FileFilter zipFilter = new XGFileFilter("zip");
		File directory = new File(EnvironmentInitializer.getInstance(envKey).getUploadDir());
		File[] files = directory.listFiles(zipFilter);

		String[] columns = {"Select", "Import Files"};
		Set<ManagerRow> rows = new TreeSet<ManagerRow>();
		for (int i = 0; i < files.length; i++) {
			File zipFile = files[i];
			int index = 0;
			ManagerRow mr = new ManagerRow(columns);
            mr.setValue(Boolean.FALSE, index++);
			mr.setValue(zipFile.getName(), index++);
			rows.add(mr);
		}

		List<Object> outlist = new ArrayList<Object>();
		outlist.add(columns);
		outlist.add(new Vector<ManagerRow>(rows));
		return outlist;
	}

	/**
	 * Import maps.
	 * 
	 * @param zipNames the zip names
	 * @param userName the user name
	 * @param importName the import name
	 * 
	 * @return the array list
	 * @throws IOException 
	 * @throws XGException 
	 * @throws ParserConfigurationException 
	 * @throws SAXException 
	 * 
	 * @throws Exception the exception
	 */
	public List<String> importMaps(List<String> zipNames, String importName,
			String userName) throws XGException, IOException, SAXException, ParserConfigurationException {

		Import imp = new Import(envKey, userName);
		imp.importAll(zipNames, importName);
		List<String> outlist = new ArrayList<String>();
		outlist.add("Successfully imported the maps.");
		return outlist;
	}
}
