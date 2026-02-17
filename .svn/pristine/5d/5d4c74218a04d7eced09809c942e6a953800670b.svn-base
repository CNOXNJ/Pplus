package com.csc.fsg.life.xg.dbtable;

import java.util.*;

import org.w3c.dom.*;

public class TLColumn extends BaseTableObject {

	private static final long serialVersionUID = 7912430107332118281L;
	private static final String ELM_COLUMN = "column";
	private static final String ATTR_DISPLAY_NAME = "displayName";
	private static final String ATTR_DATA_TYPE = "dataType";
	private static final String ATTR_MAX_LENGTH = "maxLength";

	public static final String INPUT_COLUMN = "I";
	public static final String OUTPUT_COLUMN = "O";
	
	private Integer id;
	private Integer tableNameId;
	private String columnName;
	private String type;
	private String displayName;
	private Integer colType;
	private Integer colSize;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getTableNameId() {
		return tableNameId;
	}

	public void setTableNameId(Integer tableNameId) {
		this.tableNameId = tableNameId;
	}

	/**
	 * Method that gets the column name for the specified column.
	 */
	private static final String PREFIX = "PARM_FIELD_";

	public static String getColumnName(int i) {
		if (i < 9) {
			return PREFIX + "0" + i;
		}
		return PREFIX + i;
	}

	/**
	 * Gets the column number from the name.
	 */
	public static int getColumnNumber(String name) {
		String numStr = name.substring(PREFIX.length());
		return Integer.parseInt(numStr);
	}

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public Integer getColType() {
		return colType;
	}

	public Integer getColSize() {
		return colSize;
	}

	public void setColType(Integer colType) {
		this.colType = colType;
	}

	public void setColSize(Integer colSize) {
		this.colSize = colSize;
	}

	public String dump(String indent) {
		StringBuffer buf = new StringBuffer();

		buf.append(indent + "id: " + id + "\n");
		buf.append(indent + "tableNameId: " + tableNameId + "\n");
		buf.append(indent + "columnName: " + columnName + "\n");
		buf.append(indent + "type: " + type + "\n");
		buf.append(indent + "displayName: " + displayName + "\n");
		buf.append(indent + "colType: " + colType + "\n");
		buf.append(indent + "colSize: " + colSize + "\n");

		return buf.toString();
	}
	public Element toXMLElement(Document exprDOM) {
		Element colElement = exprDOM.createElement(ELM_COLUMN);
		colElement.setAttribute(ATTR_NAME, getColumnName());
		colElement.setAttribute(ATTR_DISPLAY_NAME, getDisplayName());
		colElement.setAttribute(ATTR_MAX_LENGTH, "" + getColSize());
		colElement.setAttribute(ATTR_DATA_TYPE, "" + getColType());
		return colElement;
	}
	public static TLColumn buildFromXMLElement(Element colElement) {
		TLColumn tlcolModel = null;
		List<TLColumn> colModels = new ArrayList<TLColumn>();

		tlcolModel = new TLColumn();
		tlcolModel.setColumnName(colElement.getAttribute(ATTR_NAME));
		tlcolModel.setDisplayName(colElement.getAttribute(ATTR_DISPLAY_NAME));
		tlcolModel.setColSize(Integer.valueOf(colElement.getAttribute(ATTR_MAX_LENGTH)));
		tlcolModel.setColType(Integer.valueOf(colElement.getAttribute(ATTR_DATA_TYPE)));
		colModels.add(tlcolModel);
		return tlcolModel;
	}
}
