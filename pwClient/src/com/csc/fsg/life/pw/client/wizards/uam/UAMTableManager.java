package com.csc.fsg.life.pw.client.wizards.uam;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.WizTable;
import com.csc.fsg.life.pw.client.wizards.WizTableManager;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0091, WMABASEIXI-3501 */
// WMABASEIXI-3501 - remove WIZAUTOCOMPLETE attribute

/**
 * This class implements specific behavior for the UAM Wizard Table.
 */
public class UAMTableManager extends WizTableManager {

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor for UAMTableManager.
	 */
	public UAMTableManager(ProductWizardApplet applet) {
		super(applet);
	}

	/**
	 * @see com.csc.fsg.life.pw.client.wizards.WizTableManager#saveTable()
	 */
	public Object saveTable() throws Exception {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.wizards.WizTableManager#buildColumnDescriptors(StringBuffer)
	 */
	protected void buildColumnDescriptors(StringBuffer sb) {
		int attrMask;

		sortNVPairs(false);
		buildNameValuePairs();

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, "Fund Number", "CHAR", 100,
		        "fundNumbers");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, "Payment %", "DOUBLE", 4, null,
		        "DOUBLE", "1", null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, "Asset Rebalance %", "DOUBLE", 4,
		        null, "DOUBLE", "1", null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, "Dollar Cost Averaging %", "DOUBLE",
		        4, null, "DOUBLE", "1", null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, "DCA Allocation Type", "CHAR", 80,
		        "dcaAllocTypes");
	}

	/**
	 * Method enableNextButton
	 * 
	 * @return
	 */
	public void enableNextButton(boolean b) {
		// do nothing
	}

	/**
	 * Method enablePreviousButton
	 * 
	 * @return
	 */
	public void enablePreviousButton(boolean b) {
		// do nothing
	}

	/**
	 * Method buildTable creates and returns an instance of UamTable based on
	 * the input provided.
	 */
	public WizTable buildTable(Object[] input, int numColumns, String ddlName,
	        String tableId) throws Exception {
		metaData = (HashMap<Object, Serializable>) input[0];
		tableData = (Vector) input[1];
		StringBuffer stream = new StringBuffer();
		try {
			buildTableDescriptor(stream, numColumns, ddlName, tableId);
			buildColumnDescriptors(stream);
			buildDataRows(stream);
			table = new UamTable(stream, Constants.HTAB, this);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return table;
	}

}
