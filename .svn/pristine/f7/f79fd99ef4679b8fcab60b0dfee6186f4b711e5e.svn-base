/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.Serializable;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.FlyweightNode;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.Utils;

/**
 * FlyweightObject.java - the purpose of this class is use to sharing to support
 * large numbers of fine-grained objects efficiently
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public abstract class FlyweightObject implements Serializable {

	private static final long serialVersionUID = 499241183042772933L;
	public static final String FDE_LIST = "fdeAL";
	public static final String REDEFINES_FIELD_ID = "redefines_field_id";
	public static final String DATA_SCALE = "data_scale";
	public static final String DATA_TYPE = "data_type";
	public static final String PARENT_FIELD_ID = "parent_field_id";
	public static final String FIELD_TYPE = "field_type";
	public static final String NBR_OF_OCCURS = "nbr_of_occurs";
	public static final String OFF_SET = "off_set";
	public static final String DATA_LENGTH = "data_length";
	public static final String FIELD_ID = "field_id";
	public static final String FIELD_NAME = "field_name";

	// Intrinsic State:
	int dataLength;
	int dataScale;
	String dataType = "";
	int fieldId = -1;
	String fieldName = "";
	String fieldType = "";
	int parentFieldId = -1;
	int redefinesFieldId = -1;
	// offset returned as is incase of Unshared
	// offset calculated in case of Shared
	int offset = -1;
	int nbrOfOccurs = -1;

	public FlyweightObject() {
	}

	public FlyweightObject(Map key) {
		fieldName = (String) key.get(FIELD_NAME);
		fieldId = ((Integer) key.get(FIELD_ID)).intValue();
		dataLength = ((Integer) key.get(DATA_LENGTH)).intValue();
		offset = ((Integer) key.get(OFF_SET)).intValue();
		nbrOfOccurs = ((Integer) key.get(NBR_OF_OCCURS)).intValue();
		fieldType = (String) key.get(FIELD_TYPE);
		parentFieldId = ((Integer) key.get(PARENT_FIELD_ID)).intValue();
		dataType = (String) key.get(DATA_TYPE);
		dataScale = ((Integer) key.get(DATA_SCALE)).intValue();
		redefinesFieldId = ((Integer) key.get(REDEFINES_FIELD_ID)).intValue();

		absorb((List<FieldDefinitionEntry>) key.get(FDE_LIST));
	}

	public static String validString(String s) {
		String str = s;
		if (str != null) {
			str = str.trim();
			if (str.length() != 0) {
				return str;
			}
		}
		return null;
	}

	public void absorb(List<FieldDefinitionEntry> fdeAL) {
		FieldDefinitionEntry fde = null;
		// do not change fdeAL.size()
		for (int i = 0; i < fdeAL.size(); i++) {
			fde = fdeAL.get(i);
			if (fieldId == fde.getFieldId()) {
				fdeAL.remove(i);
				break;
			}
		}

	}

	public void addChildren(Map h) {
		// OVERRIDDEN IN ELEMENT AND FILLERELEMENT SUBCLASSES
		// WARNING : h contains FDE info from the parent
		ArrayList<?> fdeAL = (ArrayList<?>) h.get(FDE_LIST);
		TreeSet<FlyweightNode> children = (TreeSet<FlyweightNode>) h.get("children");
		FlyweightFactory fwFactory = (FlyweightFactory) h.get("fwFactory");
		FieldDefinitionEntry fde = null;
		HashMap<String, Object> toChild = new HashMap<String, Object>();
		// do not change fdeAL.size()
		for (int i = 0; i < fdeAL.size(); i++) {
			fde = (FieldDefinitionEntry) fdeAL.get(i);

			if (this.fieldId == fde.getParentFieldId()) {
				i = 0;

				FlyweightNode fwNode = null;
				Utils.fillKey(toChild, fde);
				toChild.put(FDE_LIST, fdeAL);
				toChild.put("fwFactory", fwFactory);
				fwNode = new FlyweightNode(toChild);
				toChild.clear();
				FlyweightNode occursNode = null;

				for (int j = 1; j <= fde.getNbrOfOccurs(); j++) {

					occursNode = fwNode.copyNode();
					occursNode.setOccuranceNbr(j);
					if (j > 1) {
						occursNode.setAdjustedFieldId(occursNode.getFieldId()
								+ j);
					}
					children.add(occursNode);

				}

				// FlyweightObject child = fwFactory.getFlyweight(toChild);
				// toChild.clear();
				// children.add(new FlyweightNode(child));
			}

		}
	}

	public void toString(StringBuffer sb) {
		sb.append("fieldName:" + fieldName).append("\t");

	}

	public void dump() {
		final Log log = LogFactory.getLog(FlyweightObject.class);
		StringBuilder sb = new StringBuilder();
		sb.append(fieldName + Constants.TAB);
		sb.append(fieldType + Constants.TAB);
		sb.append(fieldId + Constants.TAB);
		sb.append(parentFieldId + Constants.TAB);
		sb.append(dataType + Constants.TAB);
		sb.append(dataLength + Constants.TAB);
		sb.append(dataScale + Constants.TAB);
		sb.append(redefinesFieldId);
		log.info(sb);

	}

	public String getTagName() {
		return fieldName;
	}

	public int getDataLength() {
		return dataLength;
	}

	public void setDataLength(int dataLength) {
		this.dataLength = dataLength;
	}

	public int getDataScale() {
		return dataScale;
	}

	public void setDataScale(int dataScale) {
		this.dataScale = dataScale;
	}

	public String getDataType() {
		return dataType;
	}

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public int getFieldId() {
		return fieldId;
	}

	public void setFieldId(int fieldId) {
		this.fieldId = fieldId;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldType() {
		return fieldType;
	}

	public void setFieldType(String fieldType) {
		this.fieldType = fieldType;
	}

	public int getParentFieldId() {
		return parentFieldId;
	}

	public void setParentFieldId(int parentFieldId) {
		this.parentFieldId = parentFieldId;
	}

	public int getRedefinesFieldId() {
		return redefinesFieldId;
	}

	public void setRedefinesFieldId(int redefinesFieldId) {
		this.redefinesFieldId = redefinesFieldId;
	}

	public int getOffset() {
		return offset;
	}

	public void setOffset(int offset) {
		this.offset = offset;
	}

	public int getNbrOfOccurs() {
		return nbrOfOccurs;
	}

	public void setNbrOfOccurs(int nbrOfOccurs) {
		this.nbrOfOccurs = nbrOfOccurs;
	}

	public boolean isOccurs() {
		return false;
	}

	public boolean isFiller() {
		return false;
	}

	public String getElementType() {
		return null;
	}

	public boolean isFillerElement() {
		return false;
	}
}