package com.csc.fsg.life.xg.manage;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.tablemodels.*;

/**
 * The Class DataSourceManager.
 */
public class DataSourceManager {

	private String envKey;

	/**
	 * Instantiates a new data source manager.
	 * 
	 * @param envKey the env key
	 */
	public DataSourceManager(String envKey) {

		this.envKey = envKey;
	}

	/**
	 * Gets the data sources info.
	 * 
	 * @return the data sources info
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws SAXException the SAX exception
	 */
	public List<Object> getDataSourcesInfo() throws SAXException, IOException, ParserConfigurationException {


        String[] columns = {"System", "Name", "Type", "Data Source",
                "Alias Path", "Schema Root", "Description"};

        Set<ManagerRow> rows = new TreeSet<ManagerRow>();

        String copybookXMLsLoc = EnvironmentInitializer.getInstance(envKey).getCopybookDefDir();
        File sourceRootFolder = new File(copybookXMLsLoc);
        if( sourceRootFolder.exists() && sourceRootFolder.isDirectory() ){
            addManagerRows(sourceRootFolder,rows,columns);
        }
        String schemaXMLsLoc = EnvironmentInitializer.getInstance(envKey).getSchemaDefDir();
        sourceRootFolder = new File(schemaXMLsLoc);
        if( sourceRootFolder.exists() && sourceRootFolder.isDirectory() ){
            addManagerRows(sourceRootFolder,rows,columns);
        }

		List<Object> outlist = new ArrayList<Object>();
		outlist.add(columns);
		outlist.add(new Vector<ManagerRow>(rows));
		return outlist;
	}
    private void addManagerRows(File sourceRootFolder, Set<ManagerRow> rows, String[] columns) throws SAXException, IOException, ParserConfigurationException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        File[] systems = sourceRootFolder.listFiles();
        for (int i = 0; i < systems.length; i++) {
            if(systems[i].isDirectory()){
                File listFile = new File(systems[i],"list.xml");
                if(listFile.exists()){
                    Document listDOM = builder.parse(listFile);
                    Element datasourcesList = listDOM.getDocumentElement();
                    NodeList datasources = datasourcesList.getElementsByTagName("datasource");
                    for (int j = 0; j < datasources.getLength(); j++) {
                        int index = 0;
                        Element sourceDOM = (Element) datasources.item(j);
                        ManagerRow mr = new ManagerRow(columns);
                        DataSource ds = DataSource.buildFromXMLElement(sourceDOM);
                        mr.setValue(systems[i].getName(), index++);
                        mr.setValue(ds.getLabel(), index++);
                        mr.setValue(ds.getType(), index++);
                        mr.setValue(ds.getDataSource(), index++);
                        mr.setValue(ds.getAliasPath(), index++);
                        mr.setValue(ds.getSchemaRoot(), index++);
                        mr.setValue(ds.getDescription(), index++);
                        rows.add(mr);
                    }
                }
            }
        }
    }
}
