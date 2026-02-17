package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class DataSourceUtil {

    private String envKey = null;
    private static Map<String, DataSourceUtil> utilsHash = new Hashtable<String, DataSourceUtil>();
    private Map<String, DataSource> dsCache = new Hashtable<String, DataSource>();

    private DataSourceUtil(String envKey) {
        this.envKey = envKey;
    }

    public static DataSourceUtil getInstance(String envKey) {
        DataSourceUtil dataSourceUtil = utilsHash.get(envKey);
        if (dataSourceUtil == null) {
            dataSourceUtil = new DataSourceUtil(envKey);
            utilsHash.put(envKey, dataSourceUtil);
        }
        return dataSourceUtil;
    }

    // USED BY RUNTIME ONLY
    public DataSource getDatasourceFromCache(DataSource mapDS) throws ParserConfigurationException, SAXException, IOException {
        String key = getKey(mapDS);
        DataSource dataSource = dsCache.get(key);
        if (dataSource == null) {
            getSchemaDataSource();
            getCopybookDataSource();
            dataSource = dsCache.get(key);
        }
        return dataSource;
    }

    public List<DataSource> getCopybookDataSource() throws ParserConfigurationException, SAXException, IOException {

        List<DataSource> srcs = new ArrayList<DataSource>();
        String copybookXMLsLoc = EnvironmentInitializer.getInstance(envKey).getCopybookDefDir();
        File sourceRootFolder = new File(copybookXMLsLoc);
        if (sourceRootFolder.exists() && sourceRootFolder.isDirectory()) {
            addDataSources(sourceRootFolder, srcs);
        }
        return srcs;
    }

    public List<DataSource> getSchemaDataSource() throws ParserConfigurationException, SAXException, IOException {

        List<DataSource> srcs = new ArrayList<DataSource>();
        String schemaXMLsLoc = EnvironmentInitializer.getInstance(envKey).getSchemaDefDir();
        File sourceRootFolder = new File(schemaXMLsLoc);
        if (sourceRootFolder.exists() && sourceRootFolder.isDirectory()) {
            addDataSources(sourceRootFolder, srcs);
        }
        return srcs;
    }

    private void addDataSources(File sourceRootFolder, List<DataSource> dsList) throws ParserConfigurationException, SAXException, IOException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        File[] systems = sourceRootFolder.listFiles();
        for (File file : systems) {
            if (file.isDirectory()) {
                File listFile = new File(file, "list.xml");
                if (listFile.exists()) {
                    Document listDOM = builder.parse(listFile);
                    Element datasourcesList = listDOM.getDocumentElement();
                    NodeList datasources = datasourcesList.getElementsByTagName("datasource");
                    for (int j = 0, len = datasources.getLength(); j < len; j++) {
                        Element sourceDOM = (Element) datasources.item(j);
                        DataSource ds = DataSource.buildFromXMLElement(sourceDOM);
                        dsList.add(ds);

                        dsCache.put(getKey(ds), ds);
                    }
                }
            }
        }
    }

    private String getKey(DataSource ds) {
        return ds.getIdentifier() + "-" + ds.getType();
    }

    public void updateDatasourceXML(DataSource datasource, boolean isAdd) throws IOException, SAXException,
            ParserConfigurationException,DuplicateDSException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        // to XML
        String copybookXMLsLoc = EnvironmentInitializer.getInstance(envKey).getCopybookDefDir();
        String schemaXMLsLoc = EnvironmentInitializer.getInstance(envKey).getSchemaDefDir();

        String xmlsDir = schemaXMLsLoc;
        if (datasource.getType().equalsIgnoreCase(DataSource.COPYBOOK))
            xmlsDir = copybookXMLsLoc;

        xmlsDir = xmlsDir + File.separator + datasource.getSystem();
        File xmlsDirObj = new File(xmlsDir);
        if (!xmlsDirObj.exists())
            xmlsDirObj.mkdirs();

        File listFile = new File(xmlsDirObj, "list.xml");

        Document tDom = null;
        Element datasourceList = null;
        if (listFile.exists()) {
            tDom = builder.parse(listFile);
            datasourceList = tDom.getDocumentElement();
        } else {
            tDom = builder.newDocument();
            datasourceList = tDom.createElement("datasourcelist");
            tDom.appendChild(datasourceList);
        }

        NodeList dSources = datasourceList.getElementsByTagName("datasource");
        if (isAdd) {
        	// CHECK DUPLICATE FOR ADD
        	for (int j = 0, len = dSources.getLength(); j < len; j++) {
        		Element dataSrcElem = (Element) dSources.item(j);
        		if (datasource.getIdentifier().equals(dataSrcElem.getAttribute("identifier"))) {
        			throw new DuplicateDSException("Datasource "+datasource.getDataSource()+" already exists under "+datasource.getSystem());
        		}
        	}
            Element dsElement = datasource.toXMLElement(tDom);
            datasourceList.appendChild(dsElement);
        } else {
            for (int j = 0, len = dSources.getLength(); j < len; j++) {
                Element dataSrcElem = (Element) dSources.item(j);
                if (datasource.getIdentifier().equals(dataSrcElem.getAttribute("identifier"))) {
                    dataSrcElem.setAttribute("filePath", datasource.getDataSource());
                    dataSrcElem.setAttribute("type", datasource.getType());
                    dataSrcElem.setAttribute("aliasPath", datasource.getAliasPath());
                    dataSrcElem.setAttribute("schemaRoot", datasource.getSchemaRoot());
                    dataSrcElem.setAttribute("system", datasource.getSystem());
                    dataSrcElem.setAttribute("description", datasource.getDescription());
                    List<Selector> selectorList = datasource.getSelectorList();
                    if( selectorList != null && !selectorList.isEmpty()){
                    	for (Selector selector : selectorList) {
                            Element selectorElem = selector.toXMLElement(tDom);
                            NodeList existingSelectors = dataSrcElem.getElementsByTagName("selector");
                            boolean selUdpated = false;
                            for (int k = 0; k < existingSelectors.getLength(); k++) {
                                Element exSelectElem = (Element) existingSelectors.item(k);
                                if(exSelectElem.getAttribute("sourcePath").equals(selector.getSourcePath())){
                                    exSelectElem.setAttribute("targetPath", selector.getTargetPath());
                                    exSelectElem.setAttribute("selectorFunctn", selector.getSelectorFunctn());
                                    selUdpated = true;
                                }
                            }
                            if( !selUdpated ){
                                Node impNode = tDom.importNode(selectorElem, true);
                                dataSrcElem.appendChild(impNode);
                            }
                        }
                    }
                    break;
                }
            }
        }
        XmlWriter writer = new XmlWriter(tDom);
        String content = writer.outputString();
        FileUtil.writeFile(listFile,content,false);
    }

    public Set<String> getSystems(){
    	Set<String> systems = getXmlSystems();
    	systems.addAll(getCopybookSystems());
    	return systems;
    }
    public Set<String> getXmlSystems(){
    	Set<String> systems = new TreeSet<String>();
        String copybookDefDir = EnvironmentInitializer.getInstance(envKey).getSchemaDefDir();
        File sourceRootFolder = new File(copybookDefDir);
        if (sourceRootFolder.exists() && sourceRootFolder.isDirectory()){
        	File[] listFiles = sourceRootFolder.listFiles();
        	for (File file : listFiles) {
				if( file.isDirectory() ){
					systems.add(file.getName());
				}
			}
        }    	
    	return systems;
    }
    public Set<String> getCopybookSystems(){
    	Set<String> systems = new TreeSet<String>();
        String copybookDefDir = EnvironmentInitializer.getInstance(envKey).getCopybookDefDir();
        File sourceRootFolder = new File(copybookDefDir);
        if (sourceRootFolder.exists() && sourceRootFolder.isDirectory()){
        	File[] listFiles = sourceRootFolder.listFiles();
        	for (File file : listFiles) {
				if( file.isDirectory() ){
					systems.add(file.getName());
				}
			}
        }    	
    	return systems;
    }
    /**
     * getDataSourcesByType returns a HashMap of lists,which contain the
     * available DataSources for each source type (IE. Copybook, Schema)
     *
     * @return HashMap
     */
    public Map<String, List<DataSource>> getDataSourcesByType() throws Exception {
        Map<String, List<DataSource>> allSrcs = new HashMap<String, List<DataSource>>();
        allSrcs.put(DataSource.COPYBOOK, getCopybookDataSource());
        allSrcs.put(DataSource.XML_DOC, getSchemaDataSource());
        return allSrcs;
    }    
}
