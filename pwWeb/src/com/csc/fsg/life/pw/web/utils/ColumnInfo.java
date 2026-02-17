package com.csc.fsg.life.pw.web.utils;

public class ColumnInfo {

	private String columnName;

	private short dataType;

	private String typeName;

	private int columnSize;

	private short decimalDigits;

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public int getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}

	public short getDataType() {
		return dataType;
	}

	public void setDataType(short dataType) {
		this.dataType = dataType;
	}

	public short getDecimalDigits() {
		return decimalDigits;
	}

	public void setDecimalDigits(short decimalDigits) {
		this.decimalDigits = decimalDigits;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
}
