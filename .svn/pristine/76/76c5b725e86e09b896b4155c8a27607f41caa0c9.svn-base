package com.csc.fsg.life.pw.client.wizards.uaf;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.wizards.WizTableManager;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: WMABASEIXI-3501 */

/**
 * This class implements specific behavior for the UAM Wizard Table.
 */
public class UAFTableManager extends WizTableManager {

	/**
	 * Constructor for UAFTableManager.
	 */
	public UAFTableManager(ProductWizardApplet applet) {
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
		// WMABASEIXI-3501 - add NOAUTOCOMPLETE for fund table
		attrMask += Constants.TABLE_ATTR_NOAUTOCOMPLETE;
		buildDescriptorLine(sb, attrMask, "Fund Number", "CHAR", 100,
		        "fundNumbers");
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

}
