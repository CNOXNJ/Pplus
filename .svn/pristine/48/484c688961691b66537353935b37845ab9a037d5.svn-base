package com.csc.fsg.life.tools.database;

import java.util.*;

import com.csc.fsg.life.tools.database.model.ColumnDescriptor;


public class ColumnData {
	
	private String columnName;
	private String columnType;
	private int precision = 0;
	private int scale = 0;
	private boolean isPrimaryKey = false;
	private boolean isNullable = true;
	private boolean isAutoIncremented = false;
	private String modelColumnName;
	private String modelColumnType;
	private int modelColumnSize = 0;

	// index to be used for the order by clause (-1 = do not include)
	private int sortIndex = -1;

	// stored procedure support
	public int inputOutputType;

	// Meta Data added by user.
	private ColumnDescriptor cd = null;

	// Meta Data from meta data file.
	private boolean required = false;
	private String  avRef = "";
	
	/**
	 * Is this column a 8-character string that realy holds a date value -
	 * mostly legacy Vantage/RPS tables that have this type of column.
	 */
	private boolean vantageDate = false;

	
	public ColumnData(String columnName,
					  String columnType,
					  ColumnDescriptor cd, 
					  DataModelSqlMapGeneratorProp props)
		throws Exception
	{
		this.columnName = columnName;
		this.columnType = columnType;
		this.cd = cd;
		populateVariables(props);
	}

	private void populateVariables(DataModelSqlMapGeneratorProp props)
		throws Exception
	{
		// get the sql and java datatype map from the prop
		Map map = props.getSqlToJavaDataType();
		this.modelColumnType = (String)map.get(columnType);
		if (this.modelColumnType == null)
			throw new Exception("Missing ColumnType in Property File (" + columnType + ") for column: " + columnName);

		// If there is a column descriptor check for a type override.
		if (cd != null)
		{
			if (cd.hasTypeOverride())
				this.modelColumnType = cd.getTypeOverride();
		}
		
		String columnLower = this.columnName.toLowerCase();
		StringBuffer buf = new StringBuffer("");
		StringTokenizer st = new StringTokenizer(columnLower, "_");
		while (st.hasMoreTokens()) {
			if (buf.toString().equals(""))
				buf.append(st.nextToken());
			else {
				String s = st.nextToken();
				char c = s.charAt(0);
				c = Character.toUpperCase(c);
				buf.append(c);
				buf.append(s.substring(1));
			}
		}

        // ensure that second character is lowercase to keep the JSF gods happy
        char secondChar = buf.charAt(1);
        if (Character.isUpperCase(secondChar))
        	buf.setCharAt(1, Character.toLowerCase(secondChar));

		this.modelColumnName = buf.toString();
	}

	public boolean isVantageDate() {
		return vantageDate;
	}

	public void setVantageDate(boolean val) {
		vantageDate = val;
	}

	public String getStringVarName() {
		if (isVantageDate())
			return modelColumnName + "AsString";
		else
			return modelColumnName;
	}

	public boolean isPrimaryKey() {
		return isPrimaryKey;
	}

	public void setPrimaryKey(boolean column_isPrimaryKey) {
		this.isPrimaryKey = column_isPrimaryKey;
	}

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String column_name) {
		this.columnName = column_name;
	}

	public String getColumnType() {
		return columnType;
	}

	public boolean isDate() 
	{
		String t = columnType;
		if (t == null) return false;
		return t.equalsIgnoreCase("DATE");
	}

	public boolean isInt()
	{
		String t = modelColumnType;
		if (t == null) return false;
		return t.equalsIgnoreCase("INTEGER");
	}

	public boolean isDouble()
	{
		String t = modelColumnType;
		if (t == null) return false;
		return t.equalsIgnoreCase("DOUBLE");
	}

	public void setColumnType(String column_type) {
		this.columnType = column_type;
	}

	public int getInputOutputType() {
		return inputOutputType;
	}

	public void setInputOutputType(int inputOutputType) {
		this.inputOutputType = inputOutputType;
	}

	public boolean isAutoIncremented() {
		return isAutoIncremented;
	}

	public void setAutoIncremented(boolean isAutoIncremented) {
		this.isAutoIncremented = isAutoIncremented;
	}

	public boolean isNullable() {
		return isNullable;
	}

	public void setNullable(boolean isNullable) {
		this.isNullable = isNullable;
	}

	public String getModelColumnName() {
		return modelColumnName;
	}

	public void setModelColumnName(String modelColumnName) {
		this.modelColumnName = modelColumnName;
	}

	public int getModelColumnSize() {
		return modelColumnSize;
	}

	public void setModelColumnSize(int modelColumnSize) {
		this.modelColumnSize = modelColumnSize;
	}

	public String getModelColumnType() {
		return modelColumnType;
	}

	public void setModelColumnType(String modelColumnType) {
		this.modelColumnType = modelColumnType;
	}

	public int getPrecision() {
		return precision;
	}

	public void setPrecision(int precision) {
		this.precision = precision;
	}

	public int getScale() {
		return scale;
	}

	public void setScale(int scale) {
		this.scale = scale;
	}

	public int getSortIndex() {
		return sortIndex;
	}

	public void setSortIndex(int sortIndex) {
		this.sortIndex = sortIndex;
	}
	
	public String getUpperCaseFieldName(String varName) 
    {
        return Character.toUpperCase(varName.charAt(0)) + varName.substring(1);
    }


	public boolean isRequired() { return required; }
	public void setRequired(boolean val) { required = val; }

	public String getAvRef() { return avRef; }
	public void setAvRef(String val) { avRef = val; }


	public boolean hasColumnDescriptor() { return (cd != null); }
	public ColumnDescriptor getColumnDescriptor() { return cd; }
	public void setColumnDescriptor(ColumnDescriptor d) { cd = d; }
	
	public boolean isTrimColumn()
	{
		// If this column has type string and the size is greater than 1.
		// The thought on the size is that if this is a core value then it's size will be 1
		// Maybe necessary for 2 and 3?  If so customize sqlmap maybe?
		return (modelColumnType.equals("String") && (modelColumnSize > 1));
	}
	
	public String toString()
	{
		StringBuffer buf = new StringBuffer();

		buf.append("pcolumnName: ");
		buf.append(columnName);
		buf.append(" columnType: ");
		buf.append(columnType);
		buf.append(" precision: ");
		buf.append(precision);
		buf.append(" scale: ");
		buf.append(scale);
		buf.append(" isPrimaryKey: ");
		buf.append(isPrimaryKey);
		buf.append(" isNullable: ");
		buf.append(isNullable);
		buf.append(" isAutoIncremented: ");
		buf.append(isAutoIncremented);
		buf.append("\nmodelColumnName: ");
		buf.append(modelColumnName);
		buf.append(" modelColumnType: ");
		buf.append(modelColumnType);
		buf.append(" modelColumnSize: ");
		buf.append(modelColumnSize);
		buf.append(" sortIndex: ");
		buf.append(sortIndex);
		buf.append(" inputOutputType: ");
		buf.append(inputOutputType);
	
		return buf.toString();
	}
}
