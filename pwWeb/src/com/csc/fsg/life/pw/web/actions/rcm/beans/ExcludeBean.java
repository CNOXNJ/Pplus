/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.util.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0091, ENH961, WMABASEIXI-4684, WMABASEIXI-4738 */
// ENH961 - use InfoException

/**
 * Class ExcludeBean
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ExcludeBean extends RCMObject {

	private String requester = null;

	private String operation = null;

	private int[] selectedRows = null;

	private boolean _isChangesOnly = false;

	/**
	 * Constructor ExcludeBean
	 * 
	 * @param srcEnv
	 * @param targetEnv
	 * @param filter
	 */

	public ExcludeBean(Environment srcEnv, Environment targetEnv, WIPTableFilter filter) {
		super(srcEnv, targetEnv, filter);
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(String[] args) {
	}

	/**
	 * Method setRequester
	 * 
	 * @param requester
	 */

	public void setRequester(String requester) {
		this.requester = requester;
	}

	/**
	 * Method setOperationOnWIP
	 * 
	 * @param operation
	 */

	public void setOperationOnWIP(String operation) {
		this.operation = operation;
	}

	/**
	 * Method isTableRequest
	 * 
	 * @return
	 */

	public boolean isTableRequest() {
		return ((requester != null) && (requester.equalsIgnoreCase("TABLE")));
	}

	/**
	 * Method isTreeRequest
	 * 
	 * @return
	 */

	public boolean isTreeRequest() {
		return ((requester != null) && (requester.equalsIgnoreCase("TREE")));
	}

	/**
	 * Method setSelectedRowIndices
	 * 
	 * @param indicesString
	 */

	public void setSelectedRowIndices(String indicesString) {

		if (isTableRequest()) {
			StringTokenizer tokenizer = new StringTokenizer(indicesString, "\t");

			selectedRows = new int[tokenizer.countTokens()];
			for (int i = 0; tokenizer.hasMoreTokens(); i++) {
				selectedRows[i] = Integer.parseInt(tokenizer.nextToken());
			}
		} else if (isTreeRequest()) {
			StringTokenizer tokenizer = new StringTokenizer(indicesString, "\t");

			if (tokenizer.hasMoreTokens()) {
				tokenizer.nextToken(); // skip 'root' node
			}
			if (tokenizer.hasMoreTokens()) {
				tokenizer.nextToken(); // skip 'Package Id' node
			}
			if (tokenizer.hasMoreTokens()) {
				getWIPFilter()
				        .setProjectNames(getVector(tokenizer.nextToken()));
			}
			if (tokenizer.hasMoreTokens()) {
				getWIPFilter().setCompanyCode(tokenizer.nextToken());
			}
			// if(tokenizer.hasMoreTokens())
			// getWIPFilter().setProductPrefix(tokenizer.nextToken());

			if (tokenizer.hasMoreTokens()) {
				String pprefix = "", product = tokenizer.nextToken();

				if (product.length() > 1) {
					pprefix = product.substring(0, 1);

					if (pprefix.equalsIgnoreCase("P")) {
						getWIPFilter().setProductPrefix("N");
					} else {
						getWIPFilter().setProductPrefix(pprefix);
					}
				}
			}

		}
	}

	/**
	 * Method exclude
	 * 
	 * @return
	 */

	public String exclude() throws Exception {

		if (!allowExclude())
			throw new InfoException(
			        "Exclude is not allowed due to direct/indirect pointer conflicts");

		StringBuffer response = new StringBuffer(100);

		if (isTableRequest()) {
			excludeRowsFromWIP(response);
		} else if (isTreeRequest()) {
			excludeSubtreeFromPromotion(response);
		} else if (operation.equalsIgnoreCase("BULK_EXCLUDE")) {
			if (unlockRowsForDeferredPromotion()) {
				response.append("Successfully stored Audit Rows in the WIP");
			}
		}
		return (response.toString());
	}

	/**
	 * Method setChangesOnly
	 * 
	 * @param changesOnly
	 */

	public void setChangesOnly(boolean changesOnly) {
		_isChangesOnly = changesOnly;
	}

	private boolean allowExclude() {

		boolean allow = true;

		try {

			if (_isChangesOnly || getPromotionEnvironment().isCompDesigner()) {
				return true;
			}

			// size of tableids = 0 implies that exclude was requested from the
			// node above table node
			// in this case we should allow exclude, 'coz it is is effectively
			// excluding from product level
			if ((getWIPFilter().getTableIds() == null)
			        || (getWIPFilter().getTableIds().size() == 0)) {
				return true;
			}

			if (!_isChangesOnly) {
				getWIPFilter().setLocked(true);
			}

			// modify the filter to find pointer conflicts
			Vector<String> ptrTables = new Vector<String>();

			ptrTables.addElement("00X");
			ptrTables.addElement("000");
			String tableId = getWIPFilter().getTableIds().elementAt(0);

			getWIPFilter().setTableIds(ptrTables);
			getWIPFilter().setParentTableId(tableId);
			getWIPFilter().setTablePtrId(tableId);

			String subsetName = getWIPFilter().getSubsetName();

			if (subsetName != null) {
				getWIPFilter().setParentTableSubset(subsetName);
				getWIPFilter().setTablePtrSubset(subsetName);
			}

			WIPRows wipRows = new WIPRows(getWIPFilter(), null, false);

			ptrTables = null;
			for (int i = 0; i < wipRows.size(); i++) {
				if ((wipRows.get(i) instanceof PlanWIPRow)
				        || (wipRows.get(i) instanceof IndexWIPRow)) {
					allow = false;
				}
				if (!allow) {
					break;
				}
			}
			wipRows = null;
			resetFilter(tableId);
			if (allow) {
				ptrTables = new Vector<String>();
				ptrTables.addElement("00X");
				getWIPFilter().setTableIds(ptrTables);
				getWIPFilter().setChildTableId(tableId);

				if (subsetName != null) {
					getWIPFilter().setChildTableSubset(subsetName);
				}

				wipRows = new WIPRows(getWIPFilter(), null, false);
				for (int i = 0; i < wipRows.size(); i++) {
					if ((wipRows.get(i) instanceof PlanWIPRow)
					        || (wipRows.get(i) instanceof IndexWIPRow)) {
						allow = false;
					}
					if (!allow) {
						break;
					}
				}
				resetFilter(tableId);
			}
		} catch (Exception ex) {
			// IGNORE ..Make allow = false
			writeToErrorLog("Exception in excludeSubtreeFromPromotion ()", ex);
			allow = false;
		}
		return allow;
	}

	private void resetFilter(String tableId) {

		Vector<String> actualTables = new Vector<String>();

		actualTables.addElement(tableId);
		getWIPFilter().setTableIds(actualTables);

		getWIPFilter().setChildTableId(null);
		getWIPFilter().setParentTableId(null);
		getWIPFilter().setTablePtrId(null);
		getWIPFilter().setChildTableSubset(null);
		getWIPFilter().setParentTableSubset(null);
		getWIPFilter().setTablePtrSubset(null);
	}

	private void excludeSubtreeFromPromotion(StringBuffer response)
	        throws Exception {

		operation = (isPromotion()) ? "DELETE" : operation;

		// WMABASEIXI-4738 display "deleted" for changes only, else "excluded"
		String msg;
		if ( _isChangesOnly ) {
			msg = "deleted";
		} else {
			msg = "excluded";
			getWIPFilter().setLocked(true);
		}

		if (operation.equals("EXCLUDE"))
			WIPRows.unlockRows(getWIPFilter());
		else if (operation.equals("DELETE"))
			WIPRows.deleteRows(getWIPFilter());

		response.append("The selected node was "+msg+" successfully.");

	}

	private void excludeRowsFromWIP(StringBuffer response) throws Exception {

		WIPRows wipRows = null;
		ArrayList<WIPRow> exRows = new ArrayList<WIPRow>();

		try {
			operation = (isPromotion()) ? "DELETE" : operation;
			getWIPFilter().setLocked(true);
			wipRows = new WIPRows(getWIPFilter(), getOrderByTimeStampClause(),
			        false);
			WIPRow row = null;

			for (int selectedRow : selectedRows) {
				exRows.add(wipRows.get(selectedRow));
			}

			wipRows.retainAll(exRows);
			if ( operation.equals("EXCLUDE")) {
				for (int i = 0; i < wipRows.size(); i++) {
					row = wipRows.get(i);
					row.setPromotionLock("");
					row.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
				}
				wipRows.saveToWIPAsBatch();
			} else if (operation.equals("DELETE")) {
				for (int i = 0; i < wipRows.size(); i++) {
					row = wipRows.get(i);
					row.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				}
				wipRows.saveToWIPAsBatch();
			}
			response.append("Successfully excluded the selected row(s).");
		} finally {
			WIPRows.destroy(wipRows);
		}
	}

	/**
	 * Method unlockRowsForDeferredPromotion
	 * 
	 * @return
	 */

	public boolean unlockRowsForDeferredPromotion() throws Exception {

		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(getPromotionEnvironment().getId());
		filter.setLocked(true);
		
		// WMABASEIXI-4684 - check for empty defer
		WIPRows lockedRows = new WIPRows(filter, null, false);
		if ( lockedRows.size() == 0 ) {
			throw new InfoException("No records exist to Defer Promote.");
		}
		
		WIPRows.unlockRows(filter);
		
		return true;
	}

}
