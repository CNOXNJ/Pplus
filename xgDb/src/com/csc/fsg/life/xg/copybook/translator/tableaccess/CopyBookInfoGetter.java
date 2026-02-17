package com.csc.fsg.life.xg.copybook.translator.tableaccess;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.tools.copybook.model.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.translator.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;

/**
 **/
public class CopyBookInfoGetter {

    private Map<String, Map<String, CopyBook>> systems = new Hashtable<String, Map<String, CopyBook>>();
    private Map<String, List<FieldDefinitionEntry>> cpyRecords = new Hashtable<String, List<FieldDefinitionEntry>>();
    private static Map<String, CopyBookInfoGetter> cbigs = new HashMap<String, CopyBookInfoGetter>();
    private String envKey;

    // Logger
    protected final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

    private CopyBookInfoGetter(String envKey) {
        this.envKey = envKey;
    }

    public static CopyBookInfoGetter getInstance(String envKey) {

        CopyBookInfoGetter cbig = cbigs.get(envKey);
        if (cbig == null) {
            // This condition should never be executed if properly configured.
            cbig = new CopyBookInfoGetter(envKey);
            cbigs.put(envKey, cbig);
        }
        return cbig;
    }

    public synchronized List<FieldDefinitionEntry> getCopyBookDataFromXML(CopyBook copybook) throws Exception {
        List<FieldDefinitionEntry> aryList = cpyRecords.get(copybook.getIdentifier());
        if (aryList != null && !aryList.isEmpty()) {
            return aryList;
        }

        aryList = new ArrayList<FieldDefinitionEntry>();
        try {
            EnvironmentInitializer envInstance = EnvironmentInitializer.getInstance(envKey);
            String location = envInstance.getCopybookMetaDir();
            File copybookMetaDir = new File(location + copybook.getSystem().trim());
            File copybookFile = new File(copybookMetaDir, copybook.getName() + ".xml");
            if (!copybookFile.exists())
                throw new Exception(copybook.getName() + " Copybook XML with id " + copybook.getIdentifier() + " doesnot exist");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document copybookDOM = builder.parse(copybookFile);
            Element root = copybookDOM.getDocumentElement();

            NodeList childTags = root.getChildNodes();
            FieldDefinitionEntry fdeObject = null;
            for (int i = 0; i < childTags.getLength(); i++) {
                if (!(childTags.item(i) instanceof Element))
                    continue;
                Element childNode = (Element) childTags.item(i);
                if (childNode.getTagName().equals("FDE")) {
                    fdeObject = buildFDEXMLElement(copybook.getName(), childNode);
                    aryList.add(fdeObject);
                }
            }
            if (aryList.isEmpty())
                throw new Exception("Unable to build objects for copybook(id) :" + copybook.getIdentifier());
            cpyRecords.put(copybook.getIdentifier(), aryList);
        } catch (Exception e) {
            log.error("getCopyBookData", e);
            throw new TranslatorException(e);
        }
        return aryList;
    }

    public static String safeTrim(String string) {
        if (string == null)
            return ("");
        else if (string.equals(" "))
            return (string);
        else
            return (string.trim());
    }

    private FieldDefinitionEntry buildFDEXMLElement(String copybookName, Element childNode) {
        FieldDefinitionEntry tdElement;

        copybookName = safeTrim(copybookName);
        int fieldId = Integer.parseInt(safeTrim(childNode.getAttribute("fieldId")));
        String fieldName = safeTrim(childNode.getAttribute("fieldName"));
        int parentFieldId = Integer.parseInt(safeTrim(childNode.getAttribute("parentFieldId")));
        String fieldType = safeTrim(childNode.getAttribute("fieldType"));
        int fieldOffset = Integer.parseInt(safeTrim(childNode.getAttribute("offSet")));
        int dataLength = Integer.parseInt(safeTrim(childNode.getAttribute("dataLength")));
        String dataType = safeTrim(childNode.getAttribute("dataType"));
        int dataScale = Integer.parseInt(safeTrim(childNode.getAttribute("dataScale")));
        int numOfOccurs = Integer.parseInt(safeTrim(childNode.getAttribute("nbrOfOccurs")));
        int redefFieldId = Integer.parseInt(safeTrim(childNode.getAttribute("redefinesFieldId")));
        tdElement = new FieldDefinitionEntry(copybookName, dataLength, dataScale, dataType, null, null, fieldId, fieldName, fieldType, numOfOccurs,
                fieldOffset, parentFieldId, redefFieldId);

        return tdElement;
    }

    public synchronized CopyBook getCopyBook(String system, String copyBookName) throws Exception {
        Map<String, CopyBook> copyBooks = systems.get(system);
        if (copyBooks == null) {
            getUniqueCopyBookNames(system);
            copyBooks = systems.get(system);
        }
        CopyBook reqCopyBook = copyBooks.get(copyBookName);
        if (reqCopyBook == null) {
            getUniqueCopyBookNames(system);
            copyBooks = systems.get(system);
            reqCopyBook = copyBooks.get(copyBookName);
        }
        return reqCopyBook;
    }

    public synchronized List<CopyBook> getUniqueCopyBookNames(String system) throws ParserConfigurationException, SAXException, IOException {
        List<CopyBook> aryList = new ArrayList<CopyBook>();
        String copybookXMLsLoc = EnvironmentInitializer.getInstance(envKey).getCopybookDefDir()+system;
        File sourceRootFolder = new File(copybookXMLsLoc);
        if (sourceRootFolder.exists() && sourceRootFolder.isDirectory()) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            File listFile = new File(sourceRootFolder, "list.xml");
            if (listFile.exists()) {
                Document listDOM = builder.parse(listFile);
                Element datasourcesList = listDOM.getDocumentElement();
                NodeList datasources = datasourcesList.getElementsByTagName("datasource");
                Hashtable<String, CopyBook> copyBookNames = new Hashtable<String, CopyBook>();
                for (int j = 0; j < datasources.getLength(); j++) {
                    Element sourceDOM = (Element) datasources.item(j);
                    DataSource ds = DataSource.buildFromXMLElement(sourceDOM);
                    CopyBook cb = new CopyBook();
                    cb.setIdentifier(ds.getSystem() + "-" + ds.getDataSource());
                    cb.setSystem(ds.getSystem());
                    cb.setName(ds.getDataSource());
                    cb.setUserDefinedName(ds.getLabel());
                    cb.setDescription(ds.getDescription());
                    aryList.add(cb);
                    copyBookNames.put(cb.getName(), cb);
                }
                systems.put(system, copyBookNames);
            }
        }
        return aryList;
    }
}
