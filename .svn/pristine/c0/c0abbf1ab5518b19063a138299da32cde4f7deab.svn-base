/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0091 */

/**
 * @author Carl Ericksen Date 10th July 2001
 */

public class ParentTableSubsets {

	private static Log _log = PWServerLogManager
	        .getLog(ParentTableSubsets.class.getName());

	private boolean debug = false;

	private String _tableId;

	private ArrayList<String> _tableSubsets;

	// constructor

	/**
	 * Constructor ParentTableSubsets
	 * 
	 * @param newTableId
	 * @param newTableSubsets
	 */

	public ParentTableSubsets(String newTableId, ArrayList<String> newTableSubsets) {

		super();
		debug = _log.isDebugEnabled();

		_tableId = newTableId;
		_tableSubsets = newTableSubsets;
	}

	// public methods

	/**
	 * Method getTableId
	 * 
	 * @return
	 */

	public String getTableId() {
		return _tableId;
	}

	/**
	 * Method getSubsetVector
	 * 
	 * @return
	 */

	public ArrayList<String> getSubsetVector() {
		return _tableSubsets;
	}

	/**
	 * Method addSubset
	 * 
	 * @param newTableSubset
	 */

	public void addSubset(String newTableSubset) {

		if (debug) {
			_log.debug("Table" + _tableId + "Subsets - BEFORE:"
			        + _tableSubsets.toString());
		}
		if (!_tableSubsets.contains(newTableSubset)) {
			_tableSubsets.add(newTableSubset);
		}
		if (debug) {
			_log.debug("Table" + _tableId + "Subsets - AFTER:"
			        + _tableSubsets.toString());
		}
	}
}
