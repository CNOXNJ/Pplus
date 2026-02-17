/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.common.rules.*;
import com.csc.fsg.life.common.util.*;
import java.util.*;
import java.text.*;
import javax.swing.*;

/* Modifications: T0091 */

/**
 * Class CscBooleanColumn
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscBooleanColumn extends CscColumn {

	private static CscBooleanRenderer _renderer = new CscBooleanRenderer();

	/**
	 * Constructor CscBooleanColumn
	 * 
	 * @param modelIndex
	 * @param table
	 * @param line
	 * @param delim
	 * @param log
	 * @param sqlTypes
	 * @param filter
	 * @param rulesMgr
	 * @param errorIcon
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 */

	public CscBooleanColumn(int modelIndex, CscTable table, String line,
	        char delim, Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
	        ImageIcon errorIcon) throws IllegalArgumentException,
	         DataException {

		super(modelIndex, table, line, delim, sqlTypes, filter, rulesMgr,
		        errorIcon);

		_renderer.setErrorIcon(_errorIcon);
		setCellRenderer(_renderer);
		setCellEditor(new CscBooleanEditor());
	}

	/**
	 * Method createCellObject
	 * 
	 * @param value
	 * @return
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */

	public Object createCellObject(String value) throws ParseException,
	        NumberFormatException, IllegalArgumentException, DataException,
	        AssertionException {
		return new CscBoolean(value);
	}

	/**
	 * Method addRange
	 * 
	 * @param min
	 * @param max
	 */

	public void addRange(String min, String max) {
	}
}
