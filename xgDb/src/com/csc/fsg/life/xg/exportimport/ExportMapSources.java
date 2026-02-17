package com.csc.fsg.life.xg.exportimport;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.tools.xml.*;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.serverutils.*;

/**
 * The Class ExportMapSources.
 */
public class ExportMapSources {

    public static final String ATTR_SCHEMA_LOCATION = "schemaLocation";
	public static final String ELM_XSD_INCLUDE = "xsd:include";
	
	private Export export;

    /**
     * The Constructor.
     *
     * @param export
     *            the export
     *
     * @throws XGException
     *             the XG exception
     */
    public ExportMapSources(Export export) {

        this.export = export;
    }

    /**
     * Exports map sources information to XML document.
     *
     * @param outputDoc
     *            the output doc
     * @param root
     *            the root
     *
     * @throws XGException
     *             the XG exception
     * @throws IOException
     * @throws SAXException
     * @throws ParserConfigurationException
     */
    public void exportMapSources(Element root, Document outputDoc) throws XGException, ParserConfigurationException, SAXException, IOException {

        NodeList dataSources = root.getElementsByTagName(DataSource.ELM_DATASOURCE);
        int length = dataSources.getLength();
        String schemaDSDir = "Datasources" + File.separator + "Schemas" + File.separator + "Source"; 
        export.reportOut("***Following DATASOURCES have been added to export ZIP.***");
        for (int i = 0; i < length; i++) {
            Element mapSource = (Element) dataSources.item(i);
            //String mapSourceName = mapSource.getAttribute("label");
            String mapSourceType = mapSource.getAttribute(DataSource.ATTR_TYPE);
            String mapSourceFile = mapSource.getAttribute(DataSource.ATTR_FILE_PATH);
            String mapSourceSystem = mapSource.getAttribute(DataSource.ATTR_SYSTEM);
            
            String schemaSrcDir = schemaDSDir+File.separator+mapSourceSystem;
            // Schema source
            if ("X".equals(mapSourceType)) {
                String schemaFile = export.getEnv().getSchemasDir()+ mapSourceSystem+ File.separator + mapSourceFile;
                try {
                    export.addToZip(schemaFile,schemaSrcDir );
                    export.reportOut("Schema " + mapSourceFile);
                } catch (IOException ex) {
                    export.errorOut("Error exporting schema file " + mapSourceFile + ex, null);
                }
                exportSchemaDepd(schemaSrcDir, schemaFile,mapSourceSystem);
                // exportSelectors(mapSourceName, outputDoc, root);
            } else if ("C".equals(mapSourceType)) {
                exportCip(mapSourceFile, mapSourceSystem);
            } else {
                // This should never happen.
                export.errorOut("*** Unsupported map source type :[" + mapSourceType + "]", null);
            }
        }
        exportDefinitions(dataSources);
        export.reportOut("Map sources are successfully added");
        export.reportOut("");
    }

    /**
     * Exports source copybook and copybook meta data files.
     *
     * @param cbSystem
     *            the cb system
     * @param copybookName
     *            the copybook name
     * @throws ParserConfigurationException
     * @throws IOException
     * @throws SAXException
     * @throws IOException
     */
    private void exportCip(String copybookName, String cbSystem) {

        // copy the source copybooks
        String cpyDSDir = "Datasources" + File.separator + "Copybooks" + File.separator;
        String srcCopybookDir = export.getEnv().getSourceCopybooksDir() + cbSystem;
        RegExFilenameFilter filter = new RegExFilenameFilter(copybookName + "*",false,false);
        File dir = new File(srcCopybookDir);
        File[] copybooks = dir.listFiles(filter);
        if (copybooks != null) {
            for (int j = 0; j < copybooks.length; j++) {
                String srcCopybook = copybooks[j].toString();
                try {
                    String srcDir = cpyDSDir + "Source" + File.separator + cbSystem;
                    // String srcDir = "sourceCopybooks" + Constants.SLASH +
                    // cbSystem;
                    export.addToZip(srcCopybook, srcDir);
                    export.reportOut("Copybook Source " + copybookName);
                } catch (IOException ex) {
                    export.errorOut("Error exporting source copybook file " + srcCopybook + ex, null);
                }

            }
        }

        // copy the metadata files
        String cpMetadataDir = export.getEnv().getCopybookMetaDir() + cbSystem;
        dir = new File(cpMetadataDir);
        copybooks = dir.listFiles(filter);
        if (copybooks != null) {
            for (int j = 0; j < copybooks.length; j++) {
                String copybookMetadata = copybooks[j].toString();
                try {
                    String metaDir = cpyDSDir + "Meta-data" + File.separator + cbSystem;
                    // String metaDir = "sourceCopybooks" + Constants.SLASH +
                    // "Meta-data" + Constants.SLASH + cbSystem;
                    export.addToZip(copybookMetadata, metaDir);
                    export.reportOut("Copybook MetaData " + copybookName);
                } catch (IOException ex) {
                    export.errorOut("Error exporting copybook meta data file " + copybookMetadata + ex, null);
                }
            }
        }
    }

    private void exportDefinitions(NodeList dataSources)
			throws ParserConfigurationException, SAXException, IOException {

		int length = dataSources.getLength();
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		
		HashMap<String, Document> exportListDocs = new HashMap<String, Document>();
		export.reportOut("***Following DATASOURCES have been added to list.xml.***");
		
		for (int i = 0; i < length; i++) {
			Element mapSource = (Element) dataSources.item(i);
			//String mapSourceName = mapSource.getAttribute("label");
			String mapSourceType = mapSource.getAttribute(DataSource.ATTR_TYPE);
			String mapSourceFile = mapSource.getAttribute(DataSource.ATTR_FILE_PATH);
			String mapSourceSystem = mapSource.getAttribute(DataSource.ATTR_SYSTEM);

			// copy/update the definition files
			String type = "X".equals(mapSourceType) ? "Schemas" : "Copybooks";
			String defRootDir = "Datasources" + File.separator + type	+ File.separator;
			String listFileDir = export.getEnv().getSchemaDefDir() + mapSourceSystem;
			if (!"X".equals(mapSourceType))
				listFileDir = export.getEnv().getCopybookDefDir() + mapSourceSystem;

			File listFile = new File(listFileDir, "list.xml");
			String defDir = defRootDir + File.separator + "Definition" + File.separator + mapSourceSystem;
			
			Document expListDoc = exportListDocs.get(defDir);
			if(expListDoc == null){
				expListDoc = builder.newDocument();
				Element dsRoot = expListDoc.createElement(DataSource.ELM_DATASOURCELIST);
				expListDoc.appendChild(dsRoot);
				exportListDocs.put(defDir, expListDoc);
			}

			Document srcList = builder.parse(listFile);

			if (listFile.exists()) {
				Element datasourcesList = srcList.getDocumentElement();
				String ident = mapSourceSystem + "-" + mapSourceFile;
				NodeList datasources = datasourcesList
						.getElementsByTagName(DataSource.ELM_DATASOURCE);
				for (int j = 0; j < datasources.getLength(); j++) {
					Element sourceDOM = (Element) datasources.item(j);
					if (sourceDOM.getAttribute(DataSource.ATTR_IDENTIFIER).equals(ident)) {
						Node importedDS = expListDoc.importNode(sourceDOM, true);
						Element dsRoot = expListDoc.getDocumentElement();
						dsRoot.appendChild(importedDS);
						export.reportOut(mapSourceFile);
						break;
					}
				}
			}
		}
		
		for (String hashKey : exportListDocs.keySet()) {
			Document exportList = exportListDocs.get(hashKey);
			XmlWriter writer = new XmlWriter(exportList);
			String content = writer.outputString();
			try {
				export.getZipUtils().addEntry("list.xml", content, hashKey);
			} catch (IOException ex) {
				export.errorOut("Error exporting definition file (list.xml)"+ hashKey + ex, null);
			}
		}
	}

    /**
	 * Exports dependency schema files.
	 * 
	 * @param schemaFileName
	 *            schema file which has referenced other schemas
	 * @param system
	 * @param schemaDSDir
	 * 
	 * @throws XGException
	 *             the XG exception
	 */
    private void exportSchemaDepd(String schemaDSDir, String schemaFileName, String system) throws XGException {

        Element element = Export.parseInput(new File(schemaFileName));
        NodeList dataSources = element.getElementsByTagName(ELM_XSD_INCLUDE);
        int length = dataSources.getLength();
        for (int i = 0; i < length; i++) {
            Element e = (Element) dataSources.item(i);
            String depSchemaName = e.getAttribute(ATTR_SCHEMA_LOCATION);
            String depSchemaFile = export.getEnv().getSchemasDir() +system + File.separator + depSchemaName;
            try {
                export.addToZip(depSchemaFile, schemaDSDir);
                export.reportOut("Schema " + depSchemaName);
            } catch (IOException ex) {
                export.errorOut("Error exporting schema file " + depSchemaName + ex, null);
            }
            exportSchemaDepd(schemaDSDir,depSchemaFile,system);
        }
    }
}
