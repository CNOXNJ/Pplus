package com.csc.fsg.life.xg.copybook.translator.tree.template;

import java.util.Enumeration;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CBTreeNode;

public class CopyBookDataNode extends CBTreeNode implements ITreeNode{

	private static final long serialVersionUID = -6092909605685806020L;
	private static final Log log = LogFactory.getLog(CopyBookDataNode.class);
	private int internalOffset = 0;
	private int parentOffset = 0;

	private transient byte[] copybookBytes = null;
	private transient String nodeData = null;
	private transient byte[] nodeBytes = null;
	private transient Converter converter = null;
	
	private CopyBookDataModel model = null;

	public CopyBookDataNode(Object userObject) {
		super(userObject);
		this.parentOffset = 0;
		this.internalOffset = 0;
		if (log.isDebugEnabled())
			log.debug("Copybook Length : " + fdeObj.getDataLength());
	}

	public CopyBookDataNode(Object userObject, CopyBookDataNode parentNode) {
		super(userObject);
		this.parentOffset = ((FieldDefinitionEntry)parentNode.getUserObject()).getOffset();
		this.internalOffset = fdeObj.getOffset() - this.parentOffset;
	}
	
	private CopyBookDataNode(Object userObject,int parentOffset) {
		super(userObject);
		this.parentOffset = parentOffset;
	}
	
	public int getOffset(){
		return this.parentOffset + this.internalOffset;
	}
	
	@SuppressWarnings("unchecked")
	public void initialize(){
		if( getChildCount() > 0 ){
			Enumeration<CopyBookDataNode> nodeChildren = children();
			while (nodeChildren.hasMoreElements()) {
				CopyBookDataNode childNode = (CopyBookDataNode) nodeChildren.nextElement();
				childNode.initialize();
			}
		}
		else{
			int dataTypeInt = resolveDataType(((FieldDefinitionEntry)getUserObject()).getDataType());
			nodeData = " ";
			if (dataTypeInt != Converter.ALPHANUM)
				nodeData = "0";
			setFieldValue();
		}
	}
	
	public void setModel(CopyBookDataModel model) {
		this.model = model;
	}

	public ITreeModel getModel() {
		if (model != null)
			return model;

		CopyBookDataNode root = (CopyBookDataNode) getRoot();
		return root.getModel();
	}

	public String getCompletePath(String delimter) {
		StringBuffer out = new StringBuffer();
		XGTreeNode parent = (XGTreeNode) getParent();
		if (parent != null) {
			String fullPath = parent.getCompletePath(delimter);
			if (fullPath != null)
				out.append(fullPath);
			out.append(delimter);
		}
		out.append(toString(false));
		return out.toString();
	}

	public String getElementName() {
		FieldDefinitionEntry userObject = (FieldDefinitionEntry) getUserObject();
		return userObject.getFieldName();
	}

	public String toString() {
		return toString(true);
	}

	public String toString(boolean includeData) {

		String fieldName = getElementName();
		StringBuffer fieldDesc = new StringBuffer();
		if ( isRootNode() || ( !includeData )) {
			fieldDesc.append(fieldName);
		}
		else if( !fdeObj.getFieldType().equals("E") ) fieldDesc.append(fieldName);
		else {
			fieldDesc.append(fieldName);
			String nodeStr = getNodeData(); 
			if ( nodeStr != null ){
				fieldDesc.append("\t{");
				fieldDesc.append(nodeStr);
				fieldDesc.append("} [");
				fieldDesc.append(getOffset());
				fieldDesc.append("]");
			}
		}
		return fieldDesc.toString();
	}

	public byte[] getCopybookBytes() {
		return ((CopyBookDataNode)getRoot()).copybookBytes;
	}
	
	private Converter getConverter() {
		return ((CopyBookDataNode)getRoot()).converter;
	}

	public XGTreeNode getRoot() {
		TreeNode[] pathNodes = getPath();
		if( pathNodes.length <= 1) return (XGTreeNode) super.getRoot();
		if( !(pathNodes[0] instanceof CopyBookDataNode )){
			return (XGTreeNode) pathNodes[1];
		}else return (XGTreeNode) pathNodes[0];
	}

	private void setFieldValue() {
		String dataType = fdeObj.getDataType();
		int scale = fdeObj.getDataScale();
		int offset = getOffset();
		int length = fdeObj.getDataLength();
		int dataTypeInt = resolveDataType(dataType);

		this.converter = getConverter();
		this.nodeBytes = converter.convertToHost(dataTypeInt, length, scale,	this.nodeData);
		this.copybookBytes = getCopybookBytes();
		
		if (nodeBytes.length > 0) {
			for (int i = 0; i < nodeBytes.length; i++) {
				try {
					copybookBytes[offset + i] = nodeBytes[i];
				} catch (Throwable t) {
					log.error("Error at offset " + fdeObj.getFieldName() + " "
							+ offset + " " + occrIndex, t);
				}
			}
		}
	}
	private String getFieldValue(){
		String dataType = fdeObj.getDataType();
		int scale = fdeObj.getDataScale();
		int offset = getOffset();
		int length = fdeObj.getDataLength();

		this.copybookBytes = getCopybookBytes();
		this.converter = getConverter();
		byte[] byteData = new byte[length];
		for (int i = 0; i < length; i++) {
			byteData[i] = copybookBytes[offset + i];
		}

		if (dataType != null) {
			try {
				int dataTypeInt = resolveDataType(dataType);
				nodeData = converter.convertFromHost(dataTypeInt, length, scale, byteData);
			} catch (Exception e) {
				log.error("Copybook Field Name " + fdeObj.getFieldName(), e);
			}
		}
		return nodeData;
	}

	public void expandAndAddOccurs(){
		for (int j = 0; j < getChildCount(); j++) {
			CopyBookDataNode childNode = (CopyBookDataNode) getChildAt(j);
			if( childNode.occrIndex == 0 )
				childNode.expandAndAddOccurs();
		}
		expand();
	}

	private void expand(){
		int noOfOccurs = getNbrOfOccurs();
		if( noOfOccurs <= 1 ) return;

		for (int i = 1; i < noOfOccurs; i++) {
			CopyBookDataNode occuringNode = new CopyBookDataNode(userObject,parentOffset);
			occuringNode.internalOffset = this.internalOffset + i * getNodeLength();
			occuringNode.occrIndex = i;

			CBTreeNode parentNode = (CBTreeNode)getParent();
			int insertLoc = ((CopyBookDataModel)getModel()).getIndexOfChild(parentNode, this);
			insertLoc = insertLoc + i ;
			parentNode.insert(occuringNode,insertLoc);
			
			addChildren(occuringNode);
		}
	}

	private void addChildren(CopyBookDataNode occuringNode) {
		int childCount = getChildCount();
		if( childCount == 0 ) return;
		for (int j = 0; j < childCount; j++) {
			CopyBookDataNode childNode = (CopyBookDataNode) getChildAt(j);

			CopyBookDataNode newChildNode = new CopyBookDataNode(childNode.userObject,occuringNode.getOffset());
			newChildNode.internalOffset = childNode.internalOffset;
			newChildNode.occrIndex = childNode.occrIndex;
			
			childNode.addChildren(newChildNode);
			occuringNode.add(newChildNode);
		}
	}

	public int resolveDataType(String dataType) {
		if (dataType == null || dataType.trim().length() == 0)
			return Converter.ALPHANUM;
		dataType = dataType.trim().toUpperCase();
		if ("ALPHANUM".equals(dataType))
			return Converter.ALPHANUM;
		else if ("NUMERIC".equals(dataType))
			return Converter.NUMERIC;
		else if ("SNUMERIC".equals(dataType))
			return Converter.SNUMERIC;
		else if ("BINARY".equals(dataType))
			return Converter.BINARY;
		else if ("SBINARY".equals(dataType))
			return Converter.SBINARY;
		else if ("PACKED".equals(dataType))
			return Converter.PACKED;
		else if ("SPACKED".equals(dataType))
			return Converter.SPACKED;
		else {
			return Converter.ALPHANUM;
		}
	}	

	public String getNodeData() {
		getFieldValue();
		return this.nodeData;
	}	
	public byte[] getNodeBytes() {
		return this.nodeBytes;
	}

	public String toAsciiString() {

		if (nodeData != null)
			return nodeData;
		return "";
	}

	public XGObject getNodeValue() {
		getFieldValue();
		if (nodeData != null)
			nodeData = nodeData.trim();
		return new XGString(nodeData);
	}

	public void setNodeValue(XGObject value) throws XGException {
		setValueApplied(true);

		value = new XGObject(value.toString().toUpperCase());
		String strValue = value.toString();
		if (strValue == null || strValue.length() == 0) {
			// when the input is empty
			strValue = " ";
		}
		
		nodeData = strValue;
		// Set the value in the byte buffer.
		setFieldValue();
	}

	public void setConverter(Converter converter) {
		this.converter = converter;		
	}

	public void setCopybookBytes(byte[] mfVarChar) {
		this.copybookBytes = mfVarChar;
	}
}
