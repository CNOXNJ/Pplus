/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.tablemodels.translation;

import java.io.IOException;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.tablemodels.XGRow;

/**
 * @author mchintal
 */
public class DataRow extends XGRow {
	
	private static final long serialVersionUID = -9117883820380517270L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	// column name is the key to get Column Value
	private Hashtable<String, Object> columnValues = null;
	private Hashtable<String, Object> oldColumnValues = null;
	// column index is the key to get Column Name	
	private String[] columnNames = null;
	
	private boolean insert = false;
	private boolean update = false;
	private boolean delete = false;
	
	public DataRow(String[] columnNames){
		log.info("Intializing DataRow.");
		this.columnNames = columnNames;
		initialize();
	}
	private void initialize(){

		if (columnValues == null) {
			columnValues = new Hashtable<String, Object>(columnNames.length);
			oldColumnValues = new Hashtable<String, Object>(columnNames.length);
		}
	}

	public String getColumnName(int col) {
		return columnNames[col];
	}

	public Object getValue(int col) {
		if(columnValues != null)
			return columnValues.get(columnNames[col]);
		return null;
	}
	// old values are being checked here, do not use this after updating the row
	public boolean isBlankRow() {
		
		for (int i = 0; i < columnValues.size(); i++) {

			if( oldColumnValues.get(columnNames[i]) != null ){
				return false;
			}
		}
		return true;
	}
	// new values are being checked
	public boolean isCompleteRow() {
		
		for (int i = 0; i < columnValues.size(); i++) {

			if( columnValues.get(columnNames[i]) != null ){
				return true;
			}
		}
		return false;
	}
	public void setInitialValue(Object obj, int col){
		columnValues.put(columnNames[col],obj);
		oldColumnValues.put(columnNames[col],obj);
	}
	public void setValue(Object obj, int col) {
		Object previousValue = columnValues.put(columnNames[col],obj);
		
		if(log.isDebugEnabled()) {
			log.debug("New Value : "+obj);
			log.debug("Old Value : "+previousValue);
		}
		if(previousValue != null){
			log.info("A value is already mapped to this key :" + col
					+ "- value :" + previousValue);
		}
	}
	public static DataRow getEmptyRow( String[] colNames){
		return new DataRow(colNames);
	}
	public boolean isDirty(){
		Object oldValue = null;
		Object newValue = null;
		for (int i = 0; i < columnValues.size(); i++) {
			oldValue = oldColumnValues.get(columnNames[i]);
			newValue = columnValues.get(columnNames[i]);
			if(newValue != null && ! newValue.equals(oldValue)){
				return true;
			}
		}
		return false;
	}
	
	public String toString(){
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < columnNames.length; i++) {
			sb.append(columnValues.get(columnNames[i])).append("|");
		}
		return sb.toString();
	}
	
	public String getOldValues(){
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < columnNames.length; i++) {
			sb.append(oldColumnValues.get(columnNames[i])).append("|");
		}
		return sb.toString();	
	}
	// all columns names are seperated by comma
	public String getCommaSeperatedColumns(){
		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columnNames.length; j++) {
			
			sb.append(columnNames[j]);
			if(j < (columnNames.length-1))
				sb.append(",");
		}
		return sb.toString();
	}
	public String getCommaSeperatedValues(){
		StringBuffer sb = new StringBuffer();
		for (int j = 0; j < columnNames.length; j++) {
			
			sb.append(columnValues.get(columnNames[j]));
			if(j < (columnNames.length-1))
				sb.append(",");
		}
		return sb.toString();
	}

	public boolean isDelete() {
		return delete;
	}

	public boolean isInsert() {
		return insert;
	}

	public boolean isUpdate() {
		return update;
	}

	public void setDelete(boolean delete) {
		this.delete = delete;
	}

	public void setInsert(boolean insert) {
		this.insert = insert;
	}

	public void setUpdate(boolean update) {
		this.update = update;
	}

	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
