package com.csc.fsg.life.xg.controller;

import java.io.File;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.copybook.translator.tableaccess.CopyBookInfoGetter;
import com.csc.fsg.life.xg.copybook.translator.tree.template.CopyBookDataModel;
import com.csc.fsg.life.xg.copybook.translator.tree.template.CopyBookDataNode;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;

public class CopyBookController {

	private static final Log log = LogFactory.getLog(CopyBookController.class);
	private static Map<String, CopyBookController> cbControllers = new HashMap<String, CopyBookController>();
	private String envKey;
	
	private String copybookMetaPath = null;

	private HashMap<String, Hashtable<String, FieldDefinitionEntry>> fdeCache = null;

	private CopyBookController(String envKey) {
		this.envKey = envKey;
		this.copybookMetaPath = EnvironmentInitializer.getInstance(envKey).getCopybookMetaDir();
		this.fdeCache = new HashMap<String, Hashtable<String,FieldDefinitionEntry>>();
	}

	public static CopyBookController getInstance(String envKey) {
		CopyBookController cbc = cbControllers.get(envKey);
		if (cbc == null) {
			cbc = new CopyBookController(envKey);
			cbControllers.put(envKey, cbc);
		}
		return cbc;
	}

	public List<CopyBook> getDistinctCopyBookNames(String system) throws Exception {
		return CopyBookInfoGetter.getInstance(envKey).getUniqueCopyBookNames( system );
	}

	public synchronized Hashtable<String, FieldDefinitionEntry> getFieldDefEntries(
			CopyBook copybook, boolean fromCache) throws XGException {
		
		String key = copybook.getSystem()+"-"+copybook.getName();
		if( fromCache && fdeCache.containsKey(key) )
			return fdeCache.get(key);
		Hashtable<String, FieldDefinitionEntry> fdeHash = new Hashtable<String, FieldDefinitionEntry>();
		try {
			File copybookMetaDir = new File(copybookMetaPath,copybook.getSystem());
			File copybookFile = new File(copybookMetaDir, copybook.getName() + ".xml");
			if (!copybookFile.exists())
				throw new Exception(copybook.getName() + " Copybook XML doesnot exist");

			DocumentBuilderFactory factory = DocumentBuilderFactory
					.newInstance();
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
					fdeHash.put(String.valueOf(fdeObject.getFieldId()),	fdeObject);
				}
			}
			if (fdeHash.isEmpty())
				throw new XGException("Unable to build objects for copybook :"+ copybook.getName());
			if(fromCache) fdeCache.put(key, fdeHash);
		} catch (Exception e) {
			throw new XGException(e);
		}
		return fdeHash;
	}
	private FieldDefinitionEntry buildFDEXMLElement(String copybookName,
			Element childNode) {
		FieldDefinitionEntry tdElement;

		copybookName = safeTrim(copybookName);
		int fieldId = Integer.parseInt(safeTrim(childNode
				.getAttribute("fieldId")));
		String fieldName = safeTrim(childNode.getAttribute("fieldName"));
		int parentFieldId = Integer.parseInt(safeTrim(childNode
				.getAttribute("parentFieldId")));
		String fieldType = safeTrim(childNode.getAttribute("fieldType"));
		int fieldOffset = Integer.parseInt(safeTrim(childNode
				.getAttribute("offSet")));
		int dataLength = Integer.parseInt(safeTrim(childNode
				.getAttribute("dataLength")));
		String dataType = safeTrim(childNode.getAttribute("dataType"));
		int dataScale = Integer.parseInt(safeTrim(childNode
				.getAttribute("dataScale")));
		int numOfOccurs = Integer.parseInt(safeTrim(childNode
				.getAttribute("nbrOfOccurs")));
		int redefFieldId = Integer.parseInt(safeTrim(childNode
				.getAttribute("redefinesFieldId")));
		tdElement = new FieldDefinitionEntry(copybookName, dataLength,
				dataScale, dataType, null, null, fieldId, fieldName, fieldType,
				numOfOccurs, fieldOffset, parentFieldId, redefFieldId);

		return tdElement;
	}

	public static String safeTrim(String string) {
		if (string == null)
			return ("");
		else if (string.equals(" "))
			return (string);
		else
			return (string.trim());
	}

	private int getCopybookLength(Hashtable<String, FieldDefinitionEntry> fdeHash) {

		int fdeCount = fdeHash.size();
		int length = 0;
		for (int i = 0; i < fdeCount; i++) {
			FieldDefinitionEntry fdeObj = fdeHash.get(String.valueOf(i));
			FieldDefinitionEntry parentFDE = fdeHash.get(String.valueOf(fdeObj
					.getParentFieldId()));
			if (fdeObj.getFieldId() == parentFDE.getFieldId()) {
				if (fdeObj.getRedefinesFieldId() == -1) {
					if (!isParentARedefines(fdeHash, fdeObj))
						length += (fdeObj.getNbrOfOccurs() * fdeObj.getDataLength());
				}
			}
		}
		return length;
	}
	private boolean isParentARedefines(Hashtable<String, FieldDefinitionEntry> fdeHash, FieldDefinitionEntry fdeObj) {
		FieldDefinitionEntry parentFDE = fdeHash.get(String.valueOf(fdeObj.getParentFieldId()));
		if( fdeObj.getFieldId() == parentFDE.getFieldId() )
			return false;
		if( parentFDE.getFieldId() == 0 && parentFDE.getParentFieldId() == 0 )
			return false;
		if( parentFDE.getRedefinesFieldId() == -1 )
			return isParentARedefines(fdeHash, parentFDE);
		return true;
	}

	public CopyBookDataModel getTreeWithData(CopyBook copyBook, byte[] mfVarChar) throws XGException {
		
		CopyBookDataModel dataModel = buildDataModel(copyBook);
		CopyBookDataNode rootNode = (CopyBookDataNode) dataModel.getRoot();

		rootNode.setConverter(copyBook.getConverter());

		if( mfVarChar == null ) {
			mfVarChar = new byte[dataModel.getCopybookLength()];
			rootNode.setCopybookBytes(mfVarChar);
			rootNode.initialize();
		}
		else{
			dataModel.expandAllOccurs();
			rootNode.setCopybookBytes(mfVarChar);
		}

		dataModel.setUserObject(copyBook);
		return dataModel;
	}
	private CopyBookDataModel buildDataModel(CopyBook copyBook) throws XGException {
		Hashtable<String, FieldDefinitionEntry> fdeHash = getFieldDefEntries(copyBook,true);
		int copybookLength = getCopybookLength(fdeHash);

		FieldDefinitionEntry dummyRootFDE = new FieldDefinitionEntry(copyBook.getName(),
				copybookLength, -1, null, null, null, -1, copyBook.getName(), null, -1, 0, -1, -1);
		
		
		CopyBookDataNode rootNode = new CopyBookDataNode(dummyRootFDE);		

		int fdeCount = fdeHash.size();
		Hashtable<String, CopyBookDataNode> nodeHash = new Hashtable<String, CopyBookDataNode>();
		for (int i = 0; i < fdeCount; i++) {
			FieldDefinitionEntry fde = fdeHash.get(String.valueOf(i));
			CopyBookDataNode tNode = null;
			if (fde.getFieldId() == fde.getParentFieldId()){
				tNode = new CopyBookDataNode(fde,rootNode);
				rootNode.add(tNode);
			}
			else{				
				CopyBookDataNode parentNode = nodeHash.get(String.valueOf(fde.getParentFieldId()));
				tNode = new CopyBookDataNode(fde,parentNode);
				parentNode.add(tNode);
			}
			nodeHash.put(String.valueOf(fde.getFieldId()), tNode);
		}

		CopyBookDataModel treeModel = new CopyBookDataModel(rootNode);
		rootNode.setModel(treeModel);
		treeModel.setCopybookLength(copybookLength);
		return treeModel;
	}

	public XGTreeModel getCopyBookTreeModel(CopyBook copyBook) throws XGException {
		Hashtable<String, FieldDefinitionEntry> fdeHash = getFieldDefEntries(copyBook,false);
		int copybookLength = getCopybookLength(fdeHash);

		FieldDefinitionEntry dummyRootFDE = new FieldDefinitionEntry(copyBook.getName(),
				copybookLength, -1, null, null, null, -1, copyBook.getName(), null, -1, 0, -1, -1);
		
		CopyBookTreeNode rootNode = new CopyBookTreeNode(dummyRootFDE);

		int fdeCount = fdeHash.size();
		Hashtable<String, CopyBookTreeNode> nodeHash = new Hashtable<String, CopyBookTreeNode>();
		for (int i = 0; i < fdeCount; i++) {
			FieldDefinitionEntry fde = fdeHash.get(String.valueOf(i));
			CopyBookTreeNode tNode = null;
			tNode = new CopyBookTreeNode(fde);
			if (fde.getFieldId() == fde.getParentFieldId())
				rootNode.add(tNode);
			else {				
				CopyBookTreeNode parentNode = nodeHash.get(String.valueOf(fde.getParentFieldId()));
				parentNode.add(tNode);
			}
			nodeHash.put(String.valueOf(fde.getFieldId()), tNode);
		}

		CopyBookTreeNode.setOccursDisplayLimit(EnvironmentInitializer.getOccursDisplayLimit());
		CopyBookTreeModel treeModel = new CopyBookTreeModel(rootNode);
		rootNode.setModel(treeModel);
		rootNode.expandOccurs();
		treeModel.setUserObject(copyBook);
		return treeModel;	
	}
}