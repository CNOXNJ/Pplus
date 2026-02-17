package com.csc.fsg.life.xg.copybook.translator.tree.template;

import java.io.Serializable;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.xg.copybook.output.include.tree.IncludeNode;
import com.csc.fsg.life.xg.copybook.translator.TranslatorException;

public class TemplateNode implements Comparable<TemplateNode>, Serializable {

	private static final long serialVersionUID = -2766235776442520097L;
	private static final Log log = LogFactory.getLog(TemplateNode.class);
	// copybookname added to generate the error
	// REMOVE THIS VARIABLE FOR PERFORMANCE
	private String copybookName;
	private TreeSet<TemplateNode> children;
	private String convertedData;

	private IncludeNode includeNode;
	private TemplateNode parentTemplateNode;
	private transient Converter converter;

	public TemplateNode(IncludeNode node, String copybookName,
			Converter converter) {
		this.includeNode = node;
		this.copybookName = copybookName;
		this.children = new TreeSet<TemplateNode>();
		this.converter = converter;

		for (IncludeNode childNode : node.getChildren()) {
			if (childNode != null) {
				TemplateNode childTNN = new TemplateNode(childNode, copybookName, converter);
				children.add(childTNN);
				childTNN.setParent(this);
			}
		}
	}

	public void initialize(byte[] treeBuffer) {

		for (TemplateNode tNode : children) {
			tNode.initialize(treeBuffer);
		}
		String type = includeNode.getFieldType();

		if ((type != null) && (type.indexOf("E") >= 0)) {
			String dataType = includeNode.getDataType();
			int scale = includeNode.getDataScale();
			int offset = includeNode.getCalcOffset();
			int length = includeNode.getDataLength();
			int dataTypeInt = resolveDataType(dataType);

			String nodeData = " ";
			if (dataTypeInt != Converter.ALPHANUM)
				nodeData = "0";

			byte[] nodeBytes = converter.convertToHost(dataTypeInt, length, scale, nodeData);

			if (nodeBytes.length > 0) {
				for (int i = 0; i < nodeBytes.length; i++) {
					try {
						treeBuffer[offset + i] = nodeBytes[i];
					} catch (Throwable t) {
						log.error("Initialization error at offset "
								+ includeNode.getFieldName() + " "
								+ includeNode.getCalcOffset() + " "
								+ includeNode.getOccuranceNbr(), t);
					}
				}
			}
		}
	}

	public String getConvertedData() {
		return convertedData;
	}

	public void setConvertedData(byte[] mfVarChar) throws TranslatorException {
		String dataType = includeNode.getDataType();
		int scale = includeNode.getDataScale();
		int offset = includeNode.getCalcOffset();
		int length = includeNode.getDataLength();
		byte[] byteData = new byte[length];
		for (int i = 0; i < length; i++) {
			byteData[i] = mfVarChar[offset + i];
		}

		if (dataType != null) {
			try {
				if (!(this.includeNode.getFieldType().indexOf('G') != -1 || this.includeNode.getFieldType().indexOf('g') != -1)) {
					int dataTypeInt = resolveDataType(dataType);
					// log.info("TNT SET using "+converter.getClass());
					convertedData = converter.convertFromHost(dataTypeInt, length, scale, byteData);
				}
			} catch (Exception e) {
				log.error("CopybookName" + copybookName + " Field Name "
						+ includeNode.getFieldName(), e);
			}
		}

		for (TemplateNode tNode : children) {
			tNode.setConvertedData(mfVarChar);
		}
	}

	public int compareTo(TemplateNode tmplNode) {
		IncludeNode tInclNode = tmplNode.includeNode;
		if (this.includeNode.getAdjustedFieldId() == -2)
			return this.includeNode.getFieldId() - tInclNode.getFieldId();
		int iVal = this.includeNode.getAdjustedFieldId()
				- tInclNode.getAdjustedFieldId();
		if (iVal <= 0) {
			// non-positive difference may mean that a current occuring
			// group/fields'
			// adjusted ID might overlap with the one of the previous occuring
			// groups'
			// adjusted field ID. so, check if the comparison is happening
			// between the
			// same group occurences or not
			if (this.includeNode.getFieldId() != tInclNode.getFieldId()) {
				return 1;
			}
		}
		return iVal;

	}

	public IncludeNode getIncludeNode() {
		return includeNode;
	}

	public Set<TemplateNode> getChildren() {
		return children;
	}

	public void setValue(String value) {
		convertedData = value;
	}

	public void getValue(byte[] bb) {
		String type = includeNode.getFieldType();

		if ((type != null) && (type.indexOf("E") >= 0)) {
			String dataType = includeNode.getDataType();
			int scale = includeNode.getDataScale();
			int offset = includeNode.getCalcOffset();
			int length = includeNode.getDataLength();
			int dataTypeInt = resolveDataType(dataType);

			// log.info("TNT GET using "+converter.getClass());
			byte[] buffer = converter.convertToHost(dataTypeInt, length, scale, convertedData);

			if (buffer.length > 0) {
				for (int i = 0; i < buffer.length; i++) {
					try {
						bb[offset + i] = buffer[i];
					} catch (Throwable t) {
						log.error("error at offset "
								+ includeNode.getFieldName() + " "
								+ includeNode.getCalcOffset() + " "
								+ includeNode.getOccuranceNbr(), t);
					}
				}
			}
		}
	}

	public void setParent(TemplateNode parent) {
		parentTemplateNode = parent;
	}

	public TemplateNode getParent() {
		return parentTemplateNode;
	}

	public void getAsByteBuffer(byte[] bb) {
		for (TemplateNode tNode : children) {
			tNode.getAsByteBuffer(bb);
		}
		getValue(bb);
	}

	public void clearData() {
		for (TemplateNode tNode : children) {
			tNode.clearData();
		}
		convertedData = null;
	}

	public void getLength(int[] length) {
		int len = includeNode.getDataLength();

		if ((includeNode.getFieldType() != null)
				&& (includeNode.getFieldType().indexOf("E") >= 0)) {
			if (includeNode.getRedefinesFieldId() == -1)
				length[0] += len;
		}

		if (includeNode.getRedefinesFieldId() <= -1) {
			for (TemplateNode tNode : children) {
				tNode.getLength(length);
			}
		}
	}

	public void reset() {
		convertedData = null;

		for (TemplateNode tNode : children) {
			tNode.reset();
		}
	}

	public String toString() {
		StringBuffer toString = new StringBuffer(50);
		toString.append("Fieldname	:").append(includeNode.getFieldName()).append("\n");
		toString.append("OccrNumber	:").append(includeNode.getOccuranceNbr()).append("\n");
		toString.append("ConverData	:").append(getConvertedData()).append("\n");
		toString.append("Offset		:").append(includeNode.getCalcOffset()).append("\n");
		toString.append("DataLength	:").append(includeNode.getDataLength()).append("\n");
		return toString.toString();
	}

	public Converter getConverter() {
		return converter;
	}

	public void setConverter(Converter converter) {
		this.converter = converter;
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
			log.info("Unable to resolve dataType: " + dataType);
			return Converter.ALPHANUM;
		}
	}
}
