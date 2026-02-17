package com.csc.fsg.life.pw.client.wizards;

import java.util.Map;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * @author CT07492 This class implements specific behavior for the Wizard Fund
 *         Table.
 */
/* Modifications: ENH629, WMABASEIXI-3501 */
// WMABASEIXI-3501 - use column display names for column header

public class FundTableManager extends WizTableManager {

	private Map<String, String> columnNames = null;
	
	/**
	 * Constructor for WizTableManager.
	 */
	public FundTableManager(ProductWizardApplet applet, Map<String, String> columnNames) {
		super(applet);
		this.columnNames = columnNames;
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

		buildNameValuePairs();

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_READ_ONLY;
		//attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		attrMask += Constants.TABLE_ATTR_KEY;
		buildDescriptorLine(sb, attrMask, getColumnName("COMPANY_CODE"), "CHAR", 3, "companyCode");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_NAME"), "CHAR", 80, "fundName");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_NAME_ABBRV"), "CHAR", 20, "fundNameAbbr");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_TYPE"), "CHAR", 1, "fundType");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		attrMask += Constants.TABLE_ATTR_KEY;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_NUMBER"), "CHAR", 8, "fundNumber");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_EFF_DT"), "DATE", 10,"fundEffDate");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, getColumnName("TAX_STATUS"), "CHAR", 1, "taxStatus");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_FAMILY"), "CHAR", 2, "fundFamily");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_STRATEGY"), "CHAR", 2, "fundStrategy");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_STATUS"), "CHAR", 1, "fundStatusList");
		
		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		buildDescriptorLine(sb, attrMask, getColumnName("FUND_TERM_DT"), "DATE", 10,  null);
		
		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_REQUIRED;
		buildDescriptorLine(sb, attrMask, getColumnName("NEW_BUS_TERM_DT"), "DATE", 10, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("REBALANCING_IND"), "BINARY", 1, null);
		
		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("RFEE_SUBSET_PTR"), "CHAR", 16, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("HARD_CLOSE_EFF_DATE"),"DATE", 10, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("HARD_CLOSE_ORIGINATOR_CODE"), "CHAR", 8, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("HARD_CLOSE_MEMO_CODE"), "CHAR", 2, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, getColumnName("HARD_CLOSE_SUCCESSOR_FUND"), "CHAR", 8, "fundsFundTypeVFM");

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("LIQUIDATION_EFF_DATE"), "DATE", 10, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("LIQUIDATION_ORIGINATOR_CODE"), "CHAR", 8, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		buildDescriptorLine(sb, attrMask, getColumnName("LIQUIDATION_MEMO_CODE"), "CHAR", 2, null);

		attrMask = Constants.TABLE_ATTR_HAS_HELP_URL;
		attrMask += Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, getColumnName("LIQUIDATION_SUCCESSOR_FUND"), "CHAR", 8, "fundsFundTypeVFM");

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

	private String getColumnName(String dbColumnName) {
		if ( columnNames.containsKey(dbColumnName) )
			return columnNames.get(dbColumnName);
		return dbColumnName;
	}
}
