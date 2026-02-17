package com.csc.fsg.life.pw.client.wizards;

import java.awt.datatransfer.Clipboard;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Vector;

import javax.swing.Action;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.table.ICscTable;
import com.csc.fsg.life.pw.client.table.WizTable;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.WaitCursor;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;

/* Modifications: T0091, T0114 */

/**
 * @author CT07492 WizTableManager is a superclass for any kind of CscTable
 *         needed within a Wizard frame. The buildTable() and saveTable()
 *         methods should be overridden in subtypes to provide specific handling
 *         of input and output data. As this class conforms to the interface
 *         ICscTable, it provides minimal implementation of many methods which
 *         are not applicable to the Wizard context.
 */
public abstract class WizTableManager implements ICscTable {

	protected WizTable table = null;

	protected ProductWizardApplet applet = null;

	protected HashMap<Object, Serializable> metaData = null;

	protected Vector tableData = null;

	private BooleanChangeSupport _bcs;

	private static Log _log = PWClientLogManager.getLog();

	private boolean _sortNVPairs = true;

	/**
	 * Default Constructor
	 */
	public WizTableManager() {
		super();
	}

	/**
	 * Constructor for WizTableManager.
	 */
	public WizTableManager(ProductWizardApplet applet) {
		super();
		this.applet = applet;
		initialize();
	}

	private void initialize() {
		_bcs = applet.getBooleanChangeSupport();

		getAction(AppletConstants.BPC_COPY_TABLE).setEnabled(false);
		getAction(AppletConstants.BPC_CUT_TABLE).setEnabled(false);
		getAction(AppletConstants.BPC_INSERT_ROW_AT_END).setEnabled(false);
		getAction(AppletConstants.BPC_DELETE_ROW).setEnabled(false);

	}

	/**
	 * Method buildTable creates and returns an instance of CscTable based on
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
			table = new WizTable(stream, Constants.HTAB, this);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return table;
	}

	protected void buildDataRows(StringBuffer sb) {
		int attrib = 0;
		Vector row;
		if (tableData != null) {
			for (int i = 0; i < tableData.size(); i++) {
				row = (Vector) tableData.get(i);
				sb.append(attrib).append(Constants.STAB);
				for (int j = 0; j < row.size(); j++) {
					sb.append(row.get(j)).append(Constants.STAB);
				}
				// final tab from for loop is for Old Concat Key
				sb.append(Constants.STAB); // for Old Data
				sb.append(Constants.SEOL);
			}
		}
	}

	/**
	 * Method saveTable extracts and returns the data from the CscTable to be
	 * saved. Each subclass must provide it's own implementation.
	 */
	public abstract Object saveTable() throws Exception;

	/**
	 * Method buildColumnDescriptors builds the column descriptor part of the
	 * stream. Since this must be customized for each table, each subclass must
	 * provide it's own implementation.
	 */
	protected abstract void buildColumnDescriptors(StringBuffer sb);

	/**
	 * Method buildTableDescriptor builds the table descriptor portion of the
	 * table stream.
	 */
	protected void buildTableDescriptor(StringBuffer stream, int nbrOfCols,
	        String ddlName, String tableId) {
		stream.append("0" + Constants.STAB); // attrib
		stream.append(nbrOfCols + Constants.STAB);
		stream.append(ddlName + Constants.STAB);
		stream.append(tableId + Constants.SEOL);
	}

	protected void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	public void sortNVPairs(boolean doSort) {
		_sortNVPairs = doSort;
	}

	/**
	 * Method setApplet
	 * 
	 * @param ProductWizardApplet
	 * @return void
	 */
	public void setApplet(ProductWizardApplet applet) {
		this.applet = applet;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getEnvFrame()
	 */
	public EnvironmentFrame getEnvFrame() {
		return applet.getCurrentFrame();
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#enableSaveButton(boolean)
	 */
	public void enableSaveButton(boolean b) {
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getFilterType()
	 */
	public String getFilterType() {
		return "";
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getSchema()
	 */
	public String getSchema() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getPromotionTarget()
	 */
	public String getPromotionTarget() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getClipboard()
	 */
	public Clipboard getClipboard() {
		return applet.getClipboard();
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getTree()
	 */
	public CscTree getTree() {
		return applet.getCurrentFrame().getTree();
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getTableScrollPane()
	 */
	public JScrollPane getTableScrollPane() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getApplet()
	 */
	public ProductWizardApplet getApplet() {
		return applet;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getWaitCursor()
	 */
	public WaitCursor getWaitCursor() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getHttpComm()
	 */
	public HttpComm getHttpComm() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getEnvironmentElement()
	 */
	public EnvironmentElement getEnvironmentElement() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getProject()
	 */
	public String getProject() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getServerUrl()
	 */
	public String getServerUrl() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getLog(int, int)
	 */
	public Log getLog(int key1, int key2) {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getStatusBar()
	 */
	public JLabel getStatusBar() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getViewMode()
	 */
	public String getViewMode() {
		return null;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getBooleanChangeSupport()
	 */
	public BooleanChangeSupport getBooleanChangeSupport() {
		return _bcs;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getAction(int)
	 */
	public Action getAction(int id) {
		return applet.getAction(id);
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#setIsPlanAlreadyExists(boolean)
	 */
	public void setIsPlanAlreadyExists(boolean b) {
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getIsPlanAlreadyExists()
	 */
	public boolean getIsPlanAlreadyExists() {
		return false;
	}

	/**
	 * @see com.csc.fsg.life.pw.client.table.ICscTable#getName()
	 */
	public String getName() {
		return null;
	}

	protected void buildDescriptorLine(StringBuffer sb, int attrMask,
	        String colName, String javaSQLType, int maxColSize, String column) {
		buildDescriptorLine(sb, attrMask, colName, javaSQLType, maxColSize,
		        column, null, null, null);
	}

	protected void buildDescriptorLine(StringBuffer sb, int attrMask,
	        String colName, String javaSQLType, int maxColSize, String column,
	        String dataType, String precision, String bounds) {
		// DisplayField displayField) {

		sb.append(attrMask).append(Constants.STAB);
		sb.append(colName.trim()).append(Constants.STAB);
		sb.append(colName.trim()).append(Constants.STAB); // display name
		sb.append("0").append(Constants.STAB); // display index
		sb.append(" ").append(Constants.STAB);	//pointer table
		sb.append(" ").append(Constants.STAB);	//variation
		sb.append(javaSQLType).append(Constants.STAB);
		sb.append(maxColSize);
		// cluge because not consistantly using DisplayField
		// if (displayField != null) {
		// if (displayField.getDataType().equals("DOUBLE")) {
		// sb.append(Constants.STAB).append(
		// displayField.getFieldPrecision());
		// }
		// }
		if (dataType != null && dataType.equals("DOUBLE"))
			sb.append(Constants.STAB).append(precision);
		if ((attrMask & Constants.TABLE_ATTR_HAS_HELP_URL) != 0) {
			sb.append(Constants.STAB).append(
			        ((String) metaData.get("helpURL")).trim());
		}
		if ((attrMask & Constants.TABLE_ATTR_HAS_VALUES) != 0
		        && (attrMask & Constants.TABLE_ATTR_IS_BOUNDED) == 0) {
			sb.append(Constants.STAB).append(writeList(column));
		}
		if ((attrMask & Constants.TABLE_ATTR_IS_BOUNDED) != 0
		        && (attrMask & Constants.TABLE_ATTR_HAS_VALUES) == 0) {
			// sb.append(Constants.STAB).append(writeBounds(displayField).trim());
			sb.append(Constants.STAB).append(bounds.trim());
		}

		sb.append(Constants.SEOL);
	}

	/**
	 * Method writeBounds adapted from ColumnDescriptor.java
	 * 
	 * @param displayField
	 * @return
	 */

	// protected String writeBounds(DisplayField displayField) {
	protected String writeBounds(Hashtable<String, String> map) {

		String data = null;
		StringBuffer sb = new StringBuffer();

		try {
			StringTokenizer strMinTok = new StringTokenizer(map
			        .get("minvalue"), "|");
			StringTokenizer strMaxTok = new StringTokenizer(map
			        .get("maxvalue"), "|");

			sb.append("\t");
			sb.append(strMinTok.countTokens());

			while (strMinTok.hasMoreElements()) {
				sb.append("\t");
				sb.append(((String) strMinTok.nextElement()).trim());
				sb.append("\t");
				sb.append(((String) strMaxTok.nextElement()).trim());

			}

			data = sb.toString();
		} finally {
			sb = null;
		}

		return data;
	}

	/**
	 * Method writeList adapted from ColumnDescriptor.java
	 * 
	 * @param String
	 *            column
	 * @return String
	 */

	protected String writeList(String column) {

		String data = null;
		StringBuffer sb = new StringBuffer();

		// T0114 - put in fake AV source
		sb.append("WIZARD").append("\t");	// AV source
		if (metaData.get(column) instanceof Vector) {
			// cluge for numeric lists
			Vector list = (Vector) metaData.get(column);
			sb.append(list.size());
			for (int i = 0; i < list.size(); i++) {
				sb.append("\t");
				sb.append(list.get(i)); // display value
				sb.append("\t");
				sb.append(list.get(i)); // actual cell value
			}

		} else {
			TreeMap displayTreeMap = (TreeMap) metaData.get(column);
			int occurences = displayTreeMap.size();

			if (occurences != 0) {
				Iterator keys = displayTreeMap.keySet().iterator();

				sb.append(occurences);
				String key, value;

				for (; keys.hasNext();) {
					key = (String) keys.next();
					sb.append("\t");
					// sb.append(Utils.translateHighValues(key));
					sb.append(key);
					value = Utils.safeTrim((String) displayTreeMap.get(key));
					if (value.length() > 0) {
						sb.append("-").append(value);
					}
					sb.append("\t");
					sb.append(key);
				}
			}
		}
		data = sb.toString();

		return data;
	}

	/**
	 * Method buildNameValuePairs() transforms Vectors contained in HashMap
	 * metaData to TreeMaps containing ordered name-value pairs, and replaces
	 * the content of metaData. Note that Vectors must contain lists of Strings.
	 */
	protected void buildNameValuePairs() {

		Object[] keys = new Object[metaData.size()];
		keys = metaData.keySet().toArray();

		Vector items = new Vector();
		TreeMap<String, String> valueTranslations = null;
		boolean noSort = false; // preserve original sorting, use Vector to
		// store
		for (Object key : keys) {
			noSort = false;
			if (metaData.get(key) instanceof Vector) {
				items = (Vector) metaData.get(key);
				valueTranslations = new TreeMap<String, String>();
				for (int j = 0; j < items.size(); j++) {
					String entry = (String) items.get(j);
					if (entry.indexOf("\t") == -1 && entry.indexOf("\n") == -1) { // filter
						// out
						// special
						// characters
						if ((entry).indexOf("-") != -1) {
							String s = entry;
							valueTranslations.put(s
							        .substring(0, s.indexOf("-")), s
							        .substring(s.indexOf("-") + 1));
						} else {
							// assume numeric list, preserve sort order
							noSort = true;
							break;
						}
					}
				}
				if (noSort || !_sortNVPairs) {
					metaData.put(key, items);
				} else {
					metaData.put(key, valueTranslations);
				}
			}
		}

	}

	public void restoreStatus() {
		// WMA TT SPR# 534 - Stub method.
	}

}
