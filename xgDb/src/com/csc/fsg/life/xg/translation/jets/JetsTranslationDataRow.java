package com.csc.fsg.life.xg.translation.jets;

import java.util.*;

import com.csc.fsg.life.xg.api.*;

/**
 * @author manand
 *
 * It represents a single row of data in a translation. 
 * 
 */
public class JetsTranslationDataRow implements ITranslationDataRow {

	private String rowId;
	private int colCount;
	private List<String> colValues = null;
	private int modelState;
	private String functionName;
	
	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationDataRow#getRowId()
	 */
	public JetsTranslationDataRow(){
		super();
	}
	
	public String getRowId() {
		return rowId;
	}
	
	public void setRowId(String rowId) {
		this.rowId = rowId;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationDataRow#getColumnCount()
	 */
	public int getColumnCount() {
		return colCount;
	}
	
	public void setColumnCount(int aInteger) {
		this.colCount = aInteger;
	}
	
	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationDataRow#getValueAt(int)
	 */
	public String getValueAt(int col) {		
		return this.colValues.get(col);
	}

	public void setValue(List<String> colValues) {
		this.colValues = colValues;
	}

	public String getFunctionName() {
		return this.functionName;
	}
	public void setFunctionName(String aString) {
		this.functionName = aString;
	}

	public int getModelState() {
		return modelState;
	}

	public void setModelState(int modelState) {
		this.modelState = modelState;
	}
}
