package com.csc.fsg.life.pw.web.actions.table;

import java.util.*;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: T0091, ENH961 */
// ENH961 - throw InfoException

public class ApplyRChangesOnly implements ITableManager {

	public ApplyRChangesOnly() {
	}

	/**
	 * Builds the filter to get WIP rows.
	 * 
	 * @param req
	 * @param user
	 * @return WIPTableFilter
	 * @throws Exception 
	 */
	private static WIPTableFilter getFilter(HashMap req) throws Exception {
		WIPTableFilter filter = new WIPTableFilter();

		String sourceSchema = BaseAction.getRequestParam(req, "environment");
		String targetSchema = BaseAction.getRequestParam(req, "TargetEnv");

		String viewType = BaseAction.getRequestParam(req, "changes");
		boolean isChangesOnly = (viewType != null && viewType
		        .equalsIgnoreCase("only"));

		String company = BaseAction.getRequestParam(req, "company_code");

		String table = BaseAction.getRequestParam(req, "table");
		String tableId = null;
		if (table != null)
			tableId = table.substring(table.length() - 4, table.length() - 1);

		String product = BaseAction.getRequestParam(req, "product_code");
		if (product != null) {
			product = product.substring(0, 1);
			if (!EnvironmentManager.getInstance().getEnvironment(sourceSchema).isCompDesigner() && product.equalsIgnoreCase("C"))
				product = "H";
		}else{
			/** SPR 4963- Locator in Changes Only view */
			product = BaseAction.getRequestParam(req, "product_prefix");
		}

		if ((table != null)
		        && SpecialHandling.getInstance().isCommonTable(table.trim()))
			product = "C";

		String project = BaseAction.getRequestParam(req, "project");
		String subset = BaseAction.getRequestParam(req, "subset");

		String pagingMode = BaseAction.getRequestParam(req, "PAGING_MODE");
		String pagingKey = BaseAction.getRequestParam(req, "PAGING_KEY");
		String ebcdicKey = BaseAction.getRequestParam(req, "EBCDIC_KEY");

		/** SPR 4963- Locator in Changes Only view */
		String locator = BaseAction.getRequestParam(req, "LOCATOR");
		String locatorColumns = null;
		if (locator != null && locator.equalsIgnoreCase("true")) {
			Row row = new RowManager(sourceSchema).getBlankRow(tableId);
			locatorColumns = pagingKey;
			pagingKey = row.getKeyFromRow(pagingKey, "|", "|");
		}
		/** End */
		
		String promotionSchema = (targetSchema != null) ? targetSchema
		        : sourceSchema;

		Environment environment = EnvironmentManager.getInstance().getEnvironment(promotionSchema);
		
		//V-E991
		if (ebcdicKey!=null && EnvironmentManager.getInstance().getEnvironment(promotionSchema).isNexEnv())
			ebcdicKey = HighValueHandler.convertAsteriskToHV(pagingKey, promotionSchema);
		
	    int pagingSize = environment.getProps().getPagingSize();

		filter.setEnvironment(promotionSchema);

		Vector<String> tableIdVector = new Vector<String>();
		tableIdVector.add(tableId);
		filter.setTableIds(tableIdVector);

		Vector projectVector = new Vector();
		projectVector.add(project);
		filter.setProjectNames(projectVector);

		if (product.equalsIgnoreCase("P"))
			filter.setProductPrefix("N");
		else
			filter.setProductPrefix(product);

		if (subset != null)
			filter.setSubsetName(subset.trim());

		filter.setCompanyCode(company);

		if (!isChangesOnly)
			filter.setLocked(true);
		else
			filter.setLocked(false);

		if (pagingMode != null)
			filter.setPagingMode(pagingMode);

		if (pagingKey != null)
			filter.setKeyForPaging(pagingKey);
		else
			filter.setInitTableOpen(true);

		if (ebcdicKey != null)
			filter.setEbcdicKey(ebcdicKey);

		/** SPR 4963- Locator in Changes Only view */
		filter.setLocator(locatorColumns);

		filter.setPagingSize(pagingSize);

		return filter;
	}

	/**
	 * Returns the data stream for apply changes view.
	 * 
	 * @param req
	 * @param user
	 *            Object
	 * @return Data Stream to be returned to client
	 */
	public final StringBuffer getData(HashMap req, int userAuth)
	        throws Exception {

		StringBuffer stream = new StringBuffer();

		WIPTableFilter filter = getFilter(req);
		// TT wmA SPR 6269: no order by. Common WIP row will use EBCDIC key to be consistent with paging/locate
		WIPRows wipRows = new WIPRows(filter, null, false);

		if (wipRows.isEmpty())
			throw new InfoException("No WIP Rows found");
		
		// TT wmA SPR 4329 - if locator, check for previous rows
		if ( filter.getLocator() != null ) {
			String pagingModeSave = filter.getPagingMode();
			filter.setPagingMode("previous");
			WIPRows previousRows = new WIPRows(filter, "", false);
			if ( !previousRows.isEmpty() )
				wipRows.setPrevInd(true);
			filter.setPagingMode(pagingModeSave);
		}

		String pp = filter.getProductPrefix();
		if (pp.equals("N") || pp.equals("C"))
			filter.setProductPrefix(null); // For Common tables the product
		// prefix should go as ALL(null)

		addPagingStream(stream, filter, wipRows);
		addDescStream(userAuth, stream, filter);
		addDataStream(stream, wipRows);

		return stream;
	}


	private static void addDataStream(StringBuffer stream, WIPRows wipRows) {
		for (int i = 0; i < wipRows.size(); i++) {
			WIPRow wipRow = wipRows.get(i);
			stream.append(wipRow.toString() + Constants.EOL);
		}
	}

	
	private static void addDescStream(int userAuthority, StringBuffer stream,
	        WIPTableFilter filter) {

		String tableId = filter.getTableIds().get(0);
		Environment environment = EnvironmentManager.getInstance().getEnvironment(filter.getEnvironment());
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);

		stream.append(userAuthority).append(Constants.STAB);
		td.toStream(stream);
		stream.append(Constants.EOL);

		ColumnDescriptor cd = null;
		for (int i = 0; i < td.getNumberOfColumns(); i++) {
			cd = td.getColumn(i + 1);
			cd.toStream(stream, filter.getProductPrefix(), filter
			        .getEnvironment());
			stream.append(Constants.EOL);
		}
	}

	/**
	 * Adds paging related inforamtion to client data stream.
	 * 
	 * @param stream
	 * @param filter
	 * @param wipRows
	 */
	private static void addPagingStream(StringBuffer stream,
	        WIPTableFilter filter, WIPRows wipRows) throws Exception {

		boolean nextInd = wipRows.isNextInd();
		boolean prevInd = wipRows.isPrevInd();

		String firstKey = null;
		String lastKey = null;

		WIPRow fRow = wipRows.get(0);
		if (fRow instanceof CommonWIPRow)
			firstKey = ((CommonWIPRow) fRow).getEbcdicKey(true);

		WIPRow lRow = wipRows.get(wipRows.size() - 1);
		if (lRow instanceof CommonWIPRow)
			lastKey = ((CommonWIPRow) lRow).getEbcdicKey(true);

		stream.append(filter.getPagingMode()).append(Constants.STAB);
		// TT wmA SPR 6162 - Send LOCATE if locator
		if (filter.getLocator() != null)
			stream.append(Constants.LOCATE).append(Constants.STAB);
		else
			stream.append(Constants.NO_LOCATE).append(Constants.STAB);
		stream.append(firstKey).append(Constants.STAB);
		stream.append(lastKey).append(Constants.STAB);

		String tableId = filter.getTableIds().get(0);
		boolean isTableXRXA = SpecialHandling.getInstance().isTableZeroOrXA(
		        tableId);

		if (nextInd && !isTableXRXA)
			stream.append(Constants.PAGING_NEXT);
		else
			stream.append(Constants.PAGING_NO_NEXT);

		stream.append(Constants.STAB);

		if (prevInd)
			stream.append(Constants.PAGING_PREV);
		else
			stream.append(Constants.PAGING_NO_PREV);

		stream.append(Constants.EOL);

	}
}
