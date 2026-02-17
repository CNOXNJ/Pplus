/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.table.TableColumn;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.mdi.EntireTableFilter;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.rules.BaseRule;
import com.csc.fsg.life.pw.common.rules.RulesMgr;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.NVPair;
import com.csc.fsg.life.pw.common.util.Utils;

/* Modifications: ENH764, T0091, ENH961, T0114, WMABASEIXI-3501 */
// T0114 - keep avSourceName to indicate where av values came from
// ENH961 - added pointer table and variation

/**
 * Class CscColumn
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/** V-D937  Mixed Case in table cells */

public abstract class CscColumn extends TableColumn {

	public static final Object NO_RULE = new Object();
	
	protected static Hashtable<String, Hashtable<String, Object>> _rulesCache = new Hashtable<String, Hashtable<String, Object>>(89);

	protected int _attributes;

	protected int _type;

	protected int _scale;

	protected char _delim;

	protected short _dbLen;

	private static Log _log = PWClientLogManager.getLog();

	protected Class _class;

	protected String _name;

	protected String _displayName;

	protected int _displayIndex;
	
	protected String _pointerTable = null;
	
	protected String _pointerVariation = null;
	
	protected String avSourceName = null;

	protected String _filter;

	protected String _javaSqlType;

	protected String _helpURL;

	protected ArrayList<Object> _values;

	protected ArrayList<Object> _ranges;

	protected Hashtable<String, Integer> _sqlTypes;

	protected BaseRule _rule;

	protected ImageIcon _errorIcon;

	protected CscTable _table;

	/**
	 * Constructor CscColumn
	 * 
	 * @param modelIndex
	 * @param table
	 * @param line
	 * @param delim
	 * @param sqlTypes
	 * @param filter
	 * @param rulesMgr
	 * @param errorIcon
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 */

	public CscColumn(int modelIndex, CscTable table, String line, char delim,
	        Hashtable<String, Integer> sqlTypes, String filter, RulesMgr rulesMgr,
	        ImageIcon errorIcon) throws IllegalArgumentException,
	         DataException {

		super(modelIndex);
		_delim = delim;
		_sqlTypes = sqlTypes;
		_filter = filter;
		_errorIcon = errorIcon;
		_table = table;

		setPreferredWidth(150);
		parseDescriptor(line);

		setRule(rulesMgr);
	}

	/**
	 * Method getDBLen
	 * 
	 * @return
	 */

	public short getDBLen() {
		return _dbLen;
	}

	/**
	 * Method getType
	 * 
	 * @return
	 */

	public int getType() {
		return _type;
	}

	/**
	 * Method getScale
	 * 
	 * @return
	 */

	public int getScale() {
		return _scale;
	}

	/**
	 * Method getName
	 * 
	 * @return
	 */

	public String getName() {
		return _name;
	}

	/**
	 * Method getDisplayName
	 * 
	 * @return
	 */

	public String getDisplayName() {
		return _displayName;
	}

	/**
	 * Method getDisplayIndex
	 * 
	 * @return
	 */

	public int getDisplayIndex() {
		return _displayIndex;
	}

	public String getPointerTable() {
		return _pointerTable;
	}

	public String getPointerVariation() {
		return _pointerVariation;
	}
	
	/**
	 * Method getHelpUrl
	 * 
	 * @return
	 */

	public String getHelpUrl() {
		return _helpURL;
	}

	/**
	 * Method getNameValuePairs
	 * 
	 * @return
	 */

	public ArrayList<Object> getNameValuePairs() {
		return _values;
	}

	/**
	 * Method getBounds
	 * 
	 * @return
	 */

	public ArrayList<Object> getBounds() {
		return _ranges;
	}

	/**
	 * Method isReadOnly
	 * 
	 * @return
	 */

	public boolean isReadOnly() {
		return (_attributes & CscTableConstants.ATTR_READ_ONLY) != 0;
	}

	/**
	 * Method isRequired
	 * 
	 * @return
	 */

	public boolean isRequired() {
		return (_attributes & CscTableConstants.ATTR_REQUIRED) != 0;
	}

	/**
	 * Method isHidden
	 * 
	 * @return
	 */

	public boolean isHidden() {
		return (_attributes & CscTableConstants.ATTR_HIDDEN) != 0;
	}

	/**
	 * Method isKey
	 * 
	 * @return
	 */

	public boolean isKey() {
		return (_attributes & CscTableConstants.ATTR_KEY) != 0;
	}

	/**
	 * Method hasHelpUrl
	 * 
	 * @return
	 */

	public boolean hasHelpUrl() {
		return (_attributes & CscTableConstants.ATTR_HAS_HELP_URL) != 0;
	}

	/**
	 * Method isBounded
	 * 
	 * @return
	 */

	public boolean isBounded() {
		return (_attributes & CscTableConstants.ATTR_IS_BOUNDED) != 0;
	}

	/**
	 * Method hasValues
	 * 
	 * @return
	 */

	public boolean hasValues() {
		return (_attributes & CscTableConstants.ATTR_HAS_VALUES) != 0;
	}

	/**
	 * Method isNoAutoComplete
	 * 
	 * @return
	 */

	// WMABASEIXI-3501 - added isNoAutoComplete
	public boolean isNoAutoComplete() {
		return (_attributes & CscTableConstants.ATTR_NOAUTOCOMPLETE) != 0;
	}

	// ENH764
	public boolean isPointerColumn() {
		return (_attributes & CscTableConstants.ATTR_DO_POINTER_MAINTENANCE) != 0;
	}

	// WMA TT SPR# 536 - Allow mixed case for column values.
	/**
	 * Method isMixedCase
	 * 
	 * @return
	 */
	
	/** V-D937  Mixed Case in table cells */

	public boolean isMixedCase() {
		return SpecialHandling.getInstance().isMixedCase(_table.getName(), getName());
	}

	/**
	 * Method getclass
	 * 
	 * @return
	 */

	public Class getclass() {
		return _class;
	}

	/**
	 * Method isSubset
	 * 
	 * @return
	 */

	public boolean isSubset() {

		if (_name.equalsIgnoreCase(Constants.TABLE_SUBSET)) {
			return true;
		}

		return false;
	}

	/**
	 * Method isCompany
	 * 
	 * @return
	 */

	public boolean isCompany() {

		if (_name.equalsIgnoreCase(Constants.COMPANY_CODE)) {
			return true;
		}

		return false;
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

	public abstract Object createCellObject(String value)
	        throws ParseException, NumberFormatException,
	        IllegalArgumentException, DataException, AssertionException;

	/**
	 * Method addRange
	 * 
	 * @param min
	 * @param max
	 * @throws DataException
	 */

	public abstract void addRange(String min, String max) throws DataException;

	/**
	 * Method getTranslation
	 * 
	 * @param value
	 * @return
	 */

	protected String getTranslation(String value) {

		if ((_attributes & CscTableConstants.ATTR_HAS_VALUES) == 0) {
			return value;
		}

		Iterator<Object> it = _values.iterator();

		while (it.hasNext()) {
			NVPair nv = (NVPair) it.next();

			// rpy start 08/02/2002 10:21:17 AM spr 2436
			// if( nv.getValue().equals( value ) )
			if (Utils.safeTrim(nv.getValue()).equalsIgnoreCase(
			        Utils.safeTrim(value))) {
				// rpy end 08/02/2002 10:21:17 AM spr 2436
				return nv.getName();
			}
		}
		// cee - mony debug
		// Iterator it2 = _values.iterator();
		// while (it2.hasNext()) {
		// NVPair nv = (NVPair) it2.next();
		// }
		// cee - mony debug

		return null;
	}

	/**
	 * Method getValue
	 * 
	 * @param transValue
	 * @return
	 */

	protected String getValue(String transValue) {

		if ((_attributes & CscTableConstants.ATTR_HAS_VALUES) == 0) {
			return transValue;
		}

		Iterator<Object> it = _values.iterator();

		while (it.hasNext()) {
			NVPair nv = (NVPair) it.next();

			if (nv.getName().equals(transValue)) {
				return nv.getValue();
			}
		}

		return null;
	}

	/**
	 * Method getRule
	 * 
	 * @return
	 */

	BaseRule getRule() {
		return _rule;
	}

	private void parseDescriptor(String line) throws
	        DataException {

		int start, end;

		// if (_log != null) {
		// _log.write(LOG_INDEX,
		// "column descriptor: "
		// + CscTable.debugString(line, _delim, '#'));
		// }

		end = line.indexOf(_delim);
		_attributes = Integer.parseInt(line.substring(0, end));
		start = ++end;

		_log.debug("_attributes: " + CscTable.attrString(_attributes));

		end = line.indexOf(_delim, start);
		_name = line.substring(start, end);
		start = ++end;

		_log.debug("_name: " + _name);
		
		if (_filter != null && _filter.equals(EntireTableFilter.FILTER_TYPE)) {
			_attributes &= ~CscTableConstants.ATTR_HIDDEN;
			// V-D143
//			if (!_name.equalsIgnoreCase("COMPANY_CODE")){ //should be true only for subset?
//				_attributes &= ~CscTableConstants.ATTR_READ_ONLY;
//				_attributes &= ~CscTableConstants.ATTR_REQUIRED;
//			}
		}

		end = line.indexOf(_delim, start);
		_displayName = line.substring(start, end);
		start = ++end;
		_log.debug("_displayName: " + _displayName);

		end = line.indexOf(_delim, start);
		_displayIndex = Integer.parseInt(line.substring(start, end));
		start = ++end;
		_log.debug("_displayIndex: " + _displayIndex);

		end = line.indexOf(_delim, start);
		_pointerTable = line.substring(start, end);
		start = ++end;
		_log.debug("_pointerTable: " + _pointerTable);

		end = line.indexOf(_delim, start);
		_pointerVariation = line.substring(start, end);
		start = ++end;
		_log.debug("_pointerVariation: " + _pointerVariation);

		end = line.indexOf(_delim, start);
		_javaSqlType = line.substring(start, end);
		start = ++end;

		_type = (_sqlTypes.get(_javaSqlType)).intValue();

		_log.debug("_javaSqlType: " + _javaSqlType);

		end = line.indexOf(_delim, start);

		if (end != -1) {
			_dbLen = Short.parseShort(line.substring(start, end));
			start = ++end;
		} else {
			_dbLen = Short.parseShort(line.substring(start));
		}

		_log.debug("_dbLen: " + _dbLen);

		if (end == -1) {
			return;
		}

		if (_type == java.sql.Types.DOUBLE) {
			end = line.indexOf(_delim, start);

			if (end != -1) {
				_scale = Integer.parseInt(line.substring(start, end));
				start = ++end;
			} else {
				_scale = Integer.parseInt(line.substring(start));
			}

			_log.debug("_scale: " + _scale);

			if (end == -1) {
				return;
			}
		}

		if ((_attributes & CscTableConstants.ATTR_HAS_HELP_URL) != 0) {
			end = line.indexOf(_delim, start);

			if (end != -1) {
				_helpURL = line.substring(start, end);
				start = ++end;
			} else {
				_helpURL = line.substring(start);
			}

			_log.debug("_helpURL: " + _helpURL);

			if (end == -1) {
				return;
			}
		}
		if ((_attributes & CscTableConstants.ATTR_IS_BOUNDED) != 0) {
			if (canBeBounded()) {
				String min = null;
				String max = null;

				_ranges = new ArrayList<Object>(4);

				end = line.indexOf(_delim, start);
				int j = Integer.parseInt(line.substring(start, end));

				start = ++end;

				_log.debug("has " + j + " range(s)");

				for (; j > 0; j--) {
					end = line.indexOf(_delim, start);
					min = line.substring(start, end);
					start = ++end;

					if (j > 1) {
						end = line.indexOf(_delim, start);
						max = line.substring(start, end);
						start = ++end;

					} else {
						max = line.substring(start);
					}

					_log.debug("min: " + min + " max: " + max);

					try {
						addRange(min, max);
					} catch (DataException de) {
						de.setColName(_name);
						de.setColType(CscTableModel.sqlTypeAsString(_type));
						throw de;
					}
				}

				_log.debug("bounded min max: " + min + " " + max);
			} else {
				String type = CscTableModel.sqlTypeAsString(_type);
				CscModalDialog.showWarning( "The column " + _name + " is of type " + type
				                        + " yet has an allowable range.\n\nThe allowable range should be removed.",
				                "Allowable Range Error");
				_attributes &= ~CscTableConstants.ATTR_IS_BOUNDED;
			}

		} else if ((_attributes & CscTableConstants.ATTR_HAS_VALUES) != 0) {
			if (canHaveValues()) {
				String name, value;

				_values = new ArrayList<Object>(32);

				end = line.indexOf(_delim, start);
				avSourceName = line.substring(start, end);
				start = ++end;

				end = line.indexOf(_delim, start);
				int j = Integer.parseInt(line.substring(start, end));

				start = ++end;

				_log.debug("has " + j + " name/value pair(s)");

				for (; j > 0; j--) {
					end = line.indexOf(_delim, start);

					if (end == -1) {
						String type = CscTableModel.sqlTypeAsString(_type);
						DataException de = new DataException(
						        "invalid name/value pair '"
						                + line.substring(start) + "'");

						de.setColName(_name);
						de.setColType(type);
						throw de;
					}

					name = line.substring(start, end);
					start = ++end;

					if (j > 1) {
						end = line.indexOf(_delim, start);
						value = line.substring(start, end);
						start = ++end;

					} else {
						value = line.substring(start);
					}

					_log.debug("name: " + name + " value: " + value);

					_values.add(new NVPair(name, value));
				}
			} else {
				String type = CscTableModel.sqlTypeAsString(_type);
				CscModalDialog.showWarning("The column " + _name + " is of type " + type
				                        + " yet has allowable values.\n\nThe allowable values should be removed.",
				                "Allowable Values Error");
				_attributes &= ~CscTableConstants.ATTR_HAS_VALUES;
			}
		}
	}

	/**
	 * Method createComboBox
	 * 
	 * @return
	 */

	protected JComboBox createComboBox() {

		Iterator<Object> it = _values.iterator();
		JComboBox combo = new JComboBox();
		NVPair nvp = new NVPair("junk", "junk");

		combo.addItem(nvp);

		while (it.hasNext()) {
			NVPair nv = (NVPair) it.next();

			combo.addItem(nv);
		}

		return combo;
	}

	/**
	 * Method getTooltip
	 * 
	 * @return
	 */

	protected String getTooltip() {

		if (isReadOnly() || hasValues()) {
			return null;
		}

		String s = null;
		StringBuffer sb = new StringBuffer();

		
		sb.append("max size: ");
		sb.append(_dbLen);

		if (_ranges != null) {
			sb.append(", valid range(s): ");

			int size = _ranges.size();

			for (int i = 0; i < size; i++) {
				Object obj = _ranges.get(i);

				sb.append(obj.toString());

				if (i < size - 1) {
					sb.append(", ");
				}
			}
		}

		return sb.toString();
	
	}

	private boolean canBeBounded() {

		boolean fOk;

		switch (_type) {

			case java.sql.Types.DOUBLE:
			case java.sql.Types.INTEGER:
			case java.sql.Types.BIGINT:
				fOk = true;
				break;
			default:
				fOk = false;
				break;
		}

		return fOk;
	}
	
	// ENH961 - check for numeric SQL type
	public boolean isNumeric() {
		switch (_type) {
		case java.sql.Types.BIGINT:
		case java.sql.Types.INTEGER:
		case java.sql.Types.SMALLINT:
		case java.sql.Types.DOUBLE:
		case java.sql.Types.DECIMAL:
			return true;
		}
		return false;
	}
	
	private boolean canHaveValues() {
	    return true;
		//return (_type == java.sql.Types.CHAR) ? true : false;
	}

	private void setRule(RulesMgr rulesMgr) {

		String tablename = _table.getName();

		synchronized (_rulesCache) {
			Hashtable<String, Object> tableRuleCache = _rulesCache.get(tablename);

			if (tableRuleCache == null) {
				tableRuleCache = new Hashtable<String, Object>(89);
				_rulesCache.put(tablename, tableRuleCache);
			}

			Object obj = tableRuleCache.get(_name);

			if (obj == null) {
				try {
					_rule = rulesMgr.getRules(_name);
					tableRuleCache.put(_name, _rule);
				} catch (Throwable e) { // SRAMAM 10/2003 WAS5 changed expection
					// to Throwable class to support error
					// and exception
					_log.debug("no rules for col: " + _name);
					tableRuleCache.put(_name, NO_RULE);
				}
			} else {
				if (!obj.equals(NO_RULE)) {
					_rule = (BaseRule) obj;
				}
			}
		}
	}
	
	public void setReadOnly(){
		if (!isReadOnly())
			_attributes |= CscTableConstants.ATTR_READ_ONLY;
	}
	
	public void resetReadOnly(){
		_attributes &= ~CscTableConstants.ATTR_READ_ONLY;
	}
	
	public String getAvSourceName() {
		return avSourceName;
	}
}
