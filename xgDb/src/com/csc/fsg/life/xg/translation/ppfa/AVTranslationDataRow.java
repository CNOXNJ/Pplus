package com.csc.fsg.life.xg.translation.ppfa;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.*;

/**
 * @author manand
 *
 * It represents a single row of data in a translation. 
 */
public class AVTranslationDataRow implements ITranslationDataRow {

	private final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private String rowId;
	private List<String> colValues = null;
	private static final int COLCOUNT = 3;
	
	/**
	 * Constructor for AVTranslationDataRow.
	 */
	public AVTranslationDataRow() {
		super();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationDataRow#getRowId()
	 */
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
		return COLCOUNT;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationDataRow#getValueAt(int)
	 */
	public String getValueAt(int col) {
		try { 
			if(col >= COLCOUNT)
				throw new XGException ("No. of columns can not be more than 3");
		} catch (XGException e) {
			log.error("", e);
		}
		return this.colValues.get(col);
	}
	
	public void setValue(List<String> colValues) {
		this.colValues = colValues;
	}

}
