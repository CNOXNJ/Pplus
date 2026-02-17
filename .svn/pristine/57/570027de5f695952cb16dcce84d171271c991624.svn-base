package com.csc.fsg.life.pw.client.wizards;

import java.util.Hashtable;
import java.util.Vector;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0091 */

/**
 * @author CT07492 This class implements specific behavior for the Wizard Fund
 *         Table.
 */
public class FavTableManager extends WizTableManager {

	/**
	 * Constructor for WizTableManager.
	 */
	public FavTableManager(ProductWizardApplet applet) {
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

		buildNameValuePairs();

		attrMask = Constants.TABLE_ATTR_HAS_VALUES;
		attrMask = +Constants.TABLE_ATTR_READ_ONLY;
		attrMask += Constants.TABLE_ATTR_KEY;
		buildDescriptorLine(sb, attrMask, "FAV Code", "CHAR", 6, "favCode");

		attrMask = Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, "FAV Calc Indicator", "CHAR", 1,
		        "favCalcInd");

		attrMask = Constants.TABLE_ATTR_HAS_VALUES;
		buildDescriptorLine(sb, attrMask, "FAV Use Indicator", "CHAR", 1,"favUseInd");
		// DisplayField displayField = new DisplayField();
		// displayField.setDataType("DOUBLE");
		// displayField.setFieldPrecision(8);
		Hashtable<String, String> tempHash = new Hashtable<String, String>();
		// String[] tempStr = new String[2];
		// tempStr[0] = "0";
		// tempStr[1] = "123.12345678";
		// if ((tempStr[0] != null) && (tempStr[1] != null)) {
		// tempHash.put("minvalue", tempStr[0]);
		// tempHash.put("maxvalue", tempStr[1]);
		// }
		tempHash.put("minvalue", (String)((Vector) metaData.get("favFactor")).get(0));
		tempHash.put("maxvalue", (String)((Vector) metaData.get("favFactor")).get(1));
		// displayField.setDisplayHash(tempHash);
		attrMask = Constants.TABLE_ATTR_IS_BOUNDED;
		buildDescriptorLine(sb, attrMask, "FAV Factor", "DOUBLE", 11, null,
		        "DOUBLE", "8", writeBounds(tempHash));

		attrMask = 0;
		buildDescriptorLine(sb, attrMask, "FAV Description", "CHAR", 50, null);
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
