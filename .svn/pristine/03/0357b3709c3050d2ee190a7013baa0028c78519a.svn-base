/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.sql.Types;
import java.text.ParseException;
import java.util.ArrayList;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: CCCV-D993, CCCV-D941, T0091, ENH961 */

/**
 * Class Row
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class Row extends BaseObject {

	public static final int AUDIT_NAME = 0;

	public static final int AUDIT_DATE = 1;

	public static final int AUDIT_PROJECT = 2;

	public static final String IMPORT_INSERT = "INSERT";

	public static final String IMPORT_UPDATE = "UPDATE";

	public static final String IMPORT_DELETE = "DELETE";

	private int _columns;

	private int _attributes;

	private String _auditName;

	private String _auditDate;

	private String _auditProject;

	private String _oldConcatKey;

	private String _oldData;

	protected ICscCloneable[] _data;

	// ENH961 - hold old row values for WIP rows
	protected ICscCloneable[] _oldRow;

	private static Log _log = PWClientLogManager.getLog();

	protected CscColumn _cols[];

	protected CscTable _iTable;

	private boolean importedRow = false;

	private String action = null;

	// used in deep copy

	/**
	 * Constructor Row
	 * 
	 * @param iTable
	 * @param line
	 * @param delim
	 * @param columns
	 * @param cols
	 * @throws AssertionException
	 * @throws DataException
	 * @throws ParseException
	 */

	public Row(CscTable iTable, String line, char delim, int columns,
	        CscColumn cols[], String action) throws ParseException,
	        DataException, AssertionException {

		try {
			_iTable = iTable;
			init(columns, cols);

			setImportedRow(true);
			setAction(action);

			parseImportedRowData(line, delim);

			markRow();

		} catch (DataException e) {
			e.setRow(strip(line, delim));
			throw e;
		}
	}

	private void markRow() {

		if (getAction().equals(IMPORT_UPDATE)) {
			markUpdated();
			setTargetOperation(CscTableConstants.ATTR_TARGET_UPDATE);
		} else if (getAction().equals(IMPORT_INSERT)) {
			markInserted();
			setTargetOperation(CscTableConstants.ATTR_TARGET_INSERT);
		} else {
			markDeleted();
			setTargetOperation(CscTableConstants.ATTR_TARGET_DELETE);
		}
	}

	/**
	 * Method setTable
	 * 
	 * @param cTable
	 */

	public void setTable(CscTable cTable) {
		_iTable = cTable;
	}

	/**
	 * Constructor Row
	 * 
	 * @param iTable
	 * @param columns
	 * @param cols
	 * @param subset
	 * @throws AssertionException
	 * @throws DataException
	 * @throws ParseException
	 */

	public Row(CscTable iTable, int columns, CscColumn cols[], String subset)
	        throws ParseException, DataException, AssertionException {

		ArrayList<Object> al;

		_iTable = iTable;
		init(columns, cols);

		for (int i = 0; i < _columns; i++) {
			switch (_cols[i].getType()) {

				case java.sql.Types.BINARY:
					_data[i] = (ICscCloneable) _cols[i]
					        .createCellObject("false");
					break;
				case java.sql.Types.CHAR:
				case java.sql.Types.LONGVARCHAR:
					if (_cols[i].isSubset()) {
						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject(subset);
					} else if (_cols[i].hasValues()) {
						al = _cols[i].getNameValuePairs();
						NVPair nvp = (NVPair) al.get(0);

						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject(nvp.getValue());
					} else {
						if (_cols[i].isRequired()) {
							_data[i] = (ICscCloneable) _cols[i]
							        .createCellObject(" ");
						} else {
							_data[i] = (ICscCloneable) _cols[i]
							        .createCellObject("");
						}
					}
					break;
				case java.sql.Types.DATE:
					_data[i] = (ICscCloneable) _cols[i]
					        .createCellObject("1900-01-01");
					break;
				case java.sql.Types.DOUBLE:
					al = ((CscDoubleColumn) _cols[i]).getBounds();

					if (al != null) {
						DoubleRange dr = (DoubleRange) al.get(0);

						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject(String.valueOf(dr._min));
					} else if (_cols[i].hasValues()) {
						al = _cols[i].getNameValuePairs();
						NVPair nvp = (NVPair) al.get(0);

						_data[i] = (ICscCloneable) _cols[i].createCellObject(nvp.getValue());
					}else {
						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject("0.0");
					}
					break;
				case java.sql.Types.INTEGER:
					al = ((CscIntegerColumn) _cols[i]).getBounds();

					if (al != null) {
						IntegerRange ir = (IntegerRange) al.get(0);

						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject(String.valueOf(ir._min));
					}  else if (_cols[i].hasValues()) {
						al = _cols[i].getNameValuePairs();
						NVPair nvp = (NVPair) al.get(0);

						_data[i] = (ICscCloneable) _cols[i].createCellObject(nvp.getValue());
					}else {
						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject("0");
					}
					break;
				case java.sql.Types.BIGINT:
					al = ((CscLongColumn) _cols[i]).getBounds();

					if (al != null) {
						LongRange lr = (LongRange) al.get(0);

						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject(String.valueOf(lr._min));
					}else if (_cols[i].hasValues()) {
						al = _cols[i].getNameValuePairs();
						NVPair nvp = (NVPair) al.get(0);

						_data[i] = (ICscCloneable) _cols[i].createCellObject(nvp.getValue());
					} else {
						_data[i] = (ICscCloneable) _cols[i]
						        .createCellObject("0");
					}
					break;

				case java.sql.Types.DECIMAL:
					throw new AssertionException(
					        "DECIMAL type not supported in DATANAME table.");

				default:
					throw new AssertionException("Datatype not supported: "
					        + _cols[i].getType());
			}
		}
	}

	/**
	 * Constructor Row
	 * 
	 * @param iTable
	 * @param columns
	 * @param cols
	 * @param line
	 * @param delim
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */

	public Row(CscTable iTable, int columns, CscColumn cols[], String line,
	        char delim) throws ParseException, NumberFormatException,
	        IllegalArgumentException, DataException, AssertionException {

		try {
			_iTable = iTable;
			init(columns, cols);
			parseRowData(line, delim);
		} catch (DataException e) {
			e.setRow(strip(line, delim));
			throw e;
		}
	}

	/**
	 * Method getColumnCount
	 * 
	 * @return
	 */

	public int getColumnCount() {
		return _columns;
	}

	/**
	 * Method getColumnAsObject
	 * 
	 * @param i
	 * @return
	 */

	public Object getColumnAsObject(int i) {
		return _data[i];
	}

	/**
	 * Method getColumn
	 * 
	 * @param i
	 * @return
	 */

	public ICscCloneable getColumn(int i) {
		return _data[i];
	}

	// ENH961 - get old row values for WIP rows
	public ICscCloneable getOldColumn(int i) {
		return _oldRow[i];
	}
	
	// ENH961 - set old row values for WIP rows
	public void setOldRow() throws ParseException, NumberFormatException,
		IllegalArgumentException, DataException, AssertionException
    {
		String keyAndData = _oldConcatKey + _oldData;
		int first = 0, last = 0;
		for (int i = 0; i < _columns; i++) {
			last = first + _cols[i].getDBLen();
			String value = keyAndData.substring(first, last);
			if ( _cols[i].isNumeric() ) {
				if ( (value.indexOf("+") == 0) || (value.indexOf("-") == 0) ) {
					first++;
					last++;
					value = keyAndData.substring(first, last);
				}
				if ( (value.indexOf(".") != -1) ) {
					last++;
					value = keyAndData.substring(first, last);
				}
				while (value.length() > (_cols[i].getScale()+1) && value.charAt(0) == '0'){
					value = value.substring(1);
				}
				
				if (_cols[i].getType() == Types.DECIMAL || _cols[i].getType() == Types.DOUBLE) 
				{
					int decimalDigits = _cols[i].getScale();
				
					if ((value.indexOf('.') == -1)){
						if (decimalDigits > 0)
						{
							int lengthTkn = value.length();
							value = value.substring(0, lengthTkn - decimalDigits) + "." 
									 + value.substring(lengthTkn - decimalDigits);
						} 
					}
				}
			}
			_oldRow[i] = (ICscCloneable) _cols[i].createCellObject(value);
			first = last;
		}
	}

	/**
	 * Method getAuditProject
	 * 
	 * @return
	 */

	public String getAuditProject() {
		return _auditProject.trim();
	}

	/**
	 * Method getOldConcatKey
	 * 
	 * @return
	 */

	public String getOldConcatKey() {

		if (isInserted()) {
			return null;
		}

		return _oldConcatKey;
	}

	/**
	 * Method setColumn
	 * 
	 * @param i
	 * @param value
	 * @return
	 */

	public boolean setColumn(int i, String value) {

		boolean update = true;

		switch (_cols[i].getType()) {

			case java.sql.Types.CHAR:
			case java.sql.Types.LONGVARCHAR:
				CscString o1 = (CscString) _data[i];

				o1.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.DATE:
				CscDate o2 = (CscDate) _data[i];

				o2.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.DOUBLE:
				CscDouble o3 = (CscDouble) _data[i];

				o3.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.INTEGER:
				CscInteger o4 = (CscInteger) _data[i];

				o4.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.BIGINT:
				CscLong o5 = (CscLong) _data[i];

				o5.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.BINARY:
				boolean flag;

				if (value.equalsIgnoreCase("true")
				        || value.equalsIgnoreCase("y")
				        || value.equalsIgnoreCase("yes")
				        || value.equalsIgnoreCase("1")
				        || value.equalsIgnoreCase("on")) {
					flag = true;
				} else {
					flag = false;
				}

				CscBoolean o6 = (CscBoolean) _data[i];

				o6.setValue(flag);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			case java.sql.Types.DECIMAL:
				CscDouble o7 = (CscDouble) _data[i];

				o7.setValue(value);
				_attributes |= CscTableConstants.ATTR_UPDATE;
				break;
			default:
				update = false;
				break;
		}

		return update;
	}

	/**
	 * Method setColumn
	 * 
	 * @param i
	 * @param value
	 * @return
	 */

	public boolean setColumn(int i, Object value) {

		boolean update = false;

		switch (_cols[i].getType()) {

			case java.sql.Types.DATE:
				CscDate date = (CscDate) value;

				update = date.isDirty();
				break;
			default:
				BaseObject obj = (BaseObject) value;

				update = obj.isDirty();
				break;
		}

		if (update) {
			_data[i] = (ICscCloneable) value;
			_attributes |= CscTableConstants.ATTR_UPDATE;
		}

		return update;
	}

	/**
	 * Method getWipAction
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public int getWipAction()  {

		int i = -1;

		if (fromWip()) {
			if (isDeleted()) {
				i = Constants.TABLE_ATTR_DELETE
				        | Constants.TABLE_ATTR_HAS_AUDIT_INFO;
			} else if (isUpdated()) {
				i = Constants.TABLE_ATTR_UPDATE | Constants.TABLE_ATTR_ORIGINFO
				        | Constants.TABLE_ATTR_HAS_AUDIT_INFO;
			} else if (isExcluded()) {
				i = Constants.TABLE_ATTR_UNLOCK
				        | Constants.TABLE_ATTR_HAS_AUDIT_INFO;
			}
		} else {
			if (isDeleted() || isInserted()) {
				i = Constants.TABLE_ATTR_INSERT;
			} else if (isUpdated()) {
				i = Constants.TABLE_ATTR_INSERT | Constants.TABLE_ATTR_ORIGINFO;
			}
		}
		return i;
	}

	/**
	 * Method getTargetOperation
	 * 
	 * @return
	 */

	public String getTargetOperation() {

		String s = null;

		if (fromWip()) {
			if (isDeleted() || isExcluded()) {
				s = "";
			} else if (isUpdated()) {
				s = getExistingTargetOperation();
			}
		} else {
			if (isDeleted() && isInserted()) {
				return null;
			} else if (isDeleted()) {
				s = Constants.DELETE_OPERATION;
			} else if (isInserted()) {
				s = Constants.INSERT_OPERATION;
			} else if (isUpdated()) {
				s = Constants.UPDATE_OPERATION;
			} else if (isExcluded()) {
				s = "";
			}
		}

		return s;
	}

	/**
	 * Method makeTargetOperation
	 * 
	 * @return
	 */

	public int makeTargetOperation() {

		int i = 0;
		String s = getTargetOperation();

		if ((s != null) && (s.length() > 0)) {
			if (s.equals(Constants.DELETE_OPERATION)) {
				i = CscTableConstants.ATTR_TARGET_DELETE;
			} else if (s.equals(Constants.INSERT_OPERATION)) {
				i = CscTableConstants.ATTR_TARGET_INSERT;
			} else if (s.equals(Constants.UPDATE_OPERATION)) {
				i = CscTableConstants.ATTR_TARGET_UPDATE;
			}
		}

		return i;
	}

	/**
	 * Method clearAuditInfo
	 */

	public void clearAuditInfo() {

		_auditName = null;
		_auditDate = null;
		_auditProject = null;
		_attributes &= ~CscTableConstants.ATTR_HAS_AUDIT_INFO;
	}

	/**
	 * Method setAuditInfo
	 * 
	 * @param auditName
	 * @param auditDate
	 * @param auditProject
	 */

	public void setAuditInfo(String auditName, String auditDate,
	        String auditProject) {

		_auditName = auditName;
		_auditDate = auditDate;
		_auditProject = auditProject;
		_attributes |= CscTableConstants.ATTR_HAS_AUDIT_INFO;
	}

	/**
	 * Method setOldConcatKey
	 * 
	 * @param s
	 */

	public void setOldConcatKey(String s) {
		_oldConcatKey = s;
	}

	/**
	 * Method setTargetOperation
	 * 
	 * @param i
	 */

	void setTargetOperation(int i) {
		_attributes |= i;
	}

	/**
	 * Method hasAuditInfo
	 * 
	 * @return
	 */

	public boolean hasAuditInfo() {
		return ((_attributes & CscTableConstants.ATTR_HAS_AUDIT_INFO) != 0);
	}

	/**
	 * Method fromWip
	 * 
	 * @return
	 */

	public boolean fromWip() {
		return ((_attributes & CscTableConstants.ATTR_HAS_AUDIT_INFO) != 0);
	}

	/**
	 * Method isUpdated
	 * 
	 * @return
	 */

	public boolean isUpdated() {
		return ((_attributes & CscTableConstants.ATTR_UPDATE) != 0);
	}

	/**
	 * Method isInserted
	 * 
	 * @return
	 */

	public boolean isInserted() {
		return ((_attributes & CscTableConstants.ATTR_INSERT) != 0);
	}

	/**
	 * Method isDeleted
	 * 
	 * @return
	 */

	public boolean isDeleted() {
		return ((_attributes & CscTableConstants.ATTR_DELETE) != 0);
	}

	/**
	 * Method isExcluded
	 * 
	 * @return
	 */

	public boolean isExcluded() {
		return ((_attributes & CscTableConstants.ATTR_EXCLUDE) != 0);
	}

	/**
	 * Method isTargetOpInsert
	 * 
	 * @return
	 */

	public boolean isTargetOpInsert() {
		return ((_attributes & CscTableConstants.ATTR_TARGET_INSERT) != 0);
	}

	/**
	 * Method isTargetOpUpdate
	 * 
	 * @return
	 */

	public boolean isTargetOpUpdate() {
		return ((_attributes & CscTableConstants.ATTR_TARGET_UPDATE) != 0);
	}

	/**
	 * Method isTargetOpDelete
	 * 
	 * @return
	 */

	public boolean isTargetOpDelete() {
		return ((_attributes & CscTableConstants.ATTR_TARGET_DELETE) != 0);
	}

	/**
	 * Method isDirty
	 * 
	 * @return
	 */

	public boolean isDirty() {

		boolean deleted = isDeleted();
		boolean inserted = isInserted();
		// CCCV-D993 - Don't call it updated unless != original values
		boolean updated = isUpdated();
		try {
			updated = updated && !toString().equals(getInitialValues());
		} catch (AssertionException e) {
			e.printStackTrace();
		}

		if (deleted && inserted) {
			return false;
		}

		if (deleted || inserted || updated) {
			return true;
		}

		return false;
	}

	/**
	 * Method clearDirtyBits
	 */

	public void clearDirtyBits() {

		_attributes &= ~CscTableConstants.ATTR_UPDATE;
		_attributes &= ~CscTableConstants.ATTR_INSERT;
	}

	// BEGIN Siva 04-22-2002 SPR#2321

	/**
	 * Method clearTargetOperations
	 */

	public void clearTargetOperations() {

		_attributes &= ~CscTableConstants.ATTR_TARGET_UPDATE;
		_attributes &= ~CscTableConstants.ATTR_TARGET_INSERT;
		_attributes &= ~CscTableConstants.ATTR_TARGET_DELETE;
	}

	// END Siva 04-22-2002 SPR#2321

	/**
	 * Method getAuditInfo
	 * 
	 * @return
	 */

	public String[] getAuditInfo() {

		String info[] = null;

		if ((_attributes & CscTableConstants.ATTR_HAS_AUDIT_INFO) != 0) {
			info = new String[3];

			info[0] = _auditName;
			info[1] = _auditDate;
			info[2] = _auditProject;
		}

		return info;
	}

	/**
	 * Method setColumnValue
	 * 
	 * @param col
	 * @param value
	 */

	public void setColumnValue(int col, String value) {

		CscString obj = (CscString) _data[col];

		obj.setValue(value);
	}

	/**
	 * Method setColumnValue
	 * 
	 * @param col
	 * @param value
	 * @param trans
	 */

	public void setColumnValue(int col, String value, String trans) {

		CscString obj = (CscString) _data[col];

		obj.setValue(value);
		obj.setInitialValue(value);
		obj.setTranslatedValue(trans);
	}

	/**
	 * Method toDBString
	 * 
	 * @param initial
	 * @return
	 */

	public String toDBString(boolean initial) {
		return null;
	} // not used, but polymorphism requires this be here

	/**
	 * Method resetInitialValue
	 */

	public void resetInitialValue() {
	} // not used, but polymorphism requires this be here

	public String toString() {
		return toString(false);
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString(boolean keyOnly) {

		StringBuffer sb = new StringBuffer(512);
		boolean useInitialValue = isDeleted();

		for (int i = 0; i < _data.length; i++) {
			CscColumn tCol = _cols[i];
			if (keyOnly) {
				if (!tCol.isKey())
					continue;
			}
			switch (tCol.getType()) {

				case java.sql.Types.CHAR:
				case java.sql.Types.LONGVARCHAR:
					try {
						CscString o1 = (CscString) _data[i];

						sb.append(o1.toDBString(useInitialValue));
					} catch (AssertionException e) {
						_log.error(e.getMessage(), e);
					}
					break;
				case java.sql.Types.DATE:
					CscDate o2 = (CscDate) _data[i];

					sb
					        .append(o2.toDBString(useInitialValue, _iTable
					                .getName()));
					break;
				case java.sql.Types.DOUBLE:
					CscDouble o3 = (CscDouble) _data[i];

					sb.append(o3.toDBString(useInitialValue));
					break;
				case java.sql.Types.INTEGER:
					CscInteger o4 = (CscInteger) _data[i];

					sb.append(o4.toDBString(useInitialValue));
					break;
				case java.sql.Types.BIGINT:
					CscLong o5 = (CscLong) _data[i];

					sb.append(o5.toDBString(useInitialValue));
					break;
				case java.sql.Types.BINARY:
					CscBoolean o6 = (CscBoolean) _data[i];

					sb.append(o6.toDBString(useInitialValue));
					break;
				case java.sql.Types.DECIMAL:
					CscDouble o7 = (CscDouble) _data[i];

					sb.append(o7.toDBString(useInitialValue));
					break;

				default:
					_log.debug("invalid column type: "
					        + CscTableModel.sqlTypeAsString(tCol.getType()));
					break;
			}

			if (i < (_data.length - 1)) {
				sb.append(Constants.HTAB);
			}
		}

		return sb.toString();
	}

	/**
	 * Method getInitialValues
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public String getInitialValues() throws AssertionException {

		StringBuffer sb = new StringBuffer(512);

		for (int i = 0; i < _data.length; i++) {
			switch (_cols[i].getType()) {

				case java.sql.Types.DATE:
					CscDate date = (CscDate) _data[i];

					sb.append(date.getInitialValue());
					break;
				default:
					BaseObject obj = (BaseObject) _data[i];

					sb.append(obj.toDBString(true));
					break;
			}

			if (i < (_data.length - 1)) {
				sb.append(Constants.HTAB);
			}
		}

		return sb.toString();
	}

	/**
	 * Method getChangesMask
	 * 
	 * @return
	 */

	public String getChangesMask() {
		return getChangesMask(false);
	}

	/**
	 * Method getChangesMask
	 * 
	 * @param force
	 * @return
	 */

	public String getChangesMask(boolean force) {

		StringBuffer sb = new StringBuffer(_data.length);

		for (int i = 0; i < _columns; i++) {
			if (force || isInserted() || isDeleted()) {
				sb.append("1");
			} else {
				switch (_cols[i].getType()) {

					case java.sql.Types.DATE:
						CscDate date = (CscDate) _data[i];

						sb.append(date.isDirty() ? "1" : "0");
						break;
					default:
						BaseObject obj = (BaseObject) _data[i];

						sb.append(obj.isDirty() ? "1" : "0");
						break;
				}
			}
		}

		return sb.toString();
	}

	/**
	 * Method getChangedColumns
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public String getChangedColumns() throws AssertionException {

		boolean tab;
		StringBuffer sb = new StringBuffer(_data.length);

		for (int i = 0; i < _columns; i++) {
			tab = false;

			switch (_cols[i].getType()) {

				case java.sql.Types.DATE:
					CscDate date = (CscDate) _data[i];

					if (date.isDirty()) {
						sb.append(date.getInitialValue());
						tab = true;
					}
					break;
				default:
					BaseObject obj = (BaseObject) _data[i];

					if (obj.isDirty()) {
						sb.append(obj.toDBString(true));
						tab = true;
					}
					break;
			}

			if (tab && (i < (_data.length - 1))) {
				sb.append(Constants.HTAB);
			}
		}

		return sb.toString();
	}

	/**
	 * Method resetChangedColumns
	 * 
	 * @throws AssertionException
	 */

	public void resetChangedColumns() throws AssertionException {

		for (int i = 0; i < _columns; i++) {
			switch (_cols[i].getType()) {

				case java.sql.Types.DATE:
					CscDate date = (CscDate) _data[i];

					if (date.isDirty()) {
						date.setDirty(false);
						date.resetInitialValue();
					}
					break;
				default:
					BaseObject obj = (BaseObject) _data[i];

					if (obj.isDirty()) {
						obj.setDirty(false);
						obj.resetInitialValue();
					}
					break;
			}
		}
	}

	/**
	 * Method copy
	 * 
	 * @return
	 * @throws CloneNotSupportedException
	 */

	public Row copy() throws CloneNotSupportedException {
		return deepCopy(false, false);
	}

	/**
	 * Method markDeleted
	 */

	void markDeleted() {
		_attributes |= CscTableConstants.ATTR_DELETE;
	}

	/**
	 * Method markInserted
	 */

	void markInserted() {
		_attributes |= CscTableConstants.ATTR_INSERT;
	}

	void markUpdated() {
		_attributes |= CscTableConstants.ATTR_UPDATE;
	}

	/**
	 * Method markExcluded
	 */

	void markExcluded() {
		_attributes |= CscTableConstants.ATTR_EXCLUDE;
	}

	/**
	 * Method markUnDeleted
	 */

	void markUnDeleted() {
		_attributes ^= CscTableConstants.ATTR_DELETE;
	}

	/**
	 * Method markTargetOpInsert
	 */

	void markTargetOpInsert() {
		_attributes |= CscTableConstants.ATTR_TARGET_INSERT;
	} // spr 2378

	/**
	 * Method getExistingTargetOperation
	 * 
	 * @return
	 */

	String getExistingTargetOperation() {

		String s = null;

		if (fromWip() && isUpdated()) {
			if (isTargetOpInsert()) {
				s = Constants.INSERT_OPERATION;
			} else if (isTargetOpUpdate()) {
				s = Constants.UPDATE_OPERATION;
			} else if (isTargetOpDelete()) {
				s = Constants.DELETE_OPERATION;
			}
		}

		return s;
	}

	/**
	 * Method copyFieldsFromTemplate
	 * 
	 * @param template
	 * @param columns
	 * @param cols
	 * @throws CloneNotSupportedException
	 */

	void copyFieldsFromTemplate(Row template, int columns, CscColumn cols[])
	        throws CloneNotSupportedException {

		if (template == null) {
			return;
		}

		for (int i = 0; i < columns; i++) {
			if (_cols[i].isHidden() || _cols[i].isReadOnly()
			        || _cols[i].isRequired()) {
				_data[i] = (ICscCloneable) template.getColumn(i).clone();
			}
		}
	}

	private void parseRowData(String line, char delim) throws ParseException,
	        NumberFormatException, IllegalArgumentException, DataException,
	        AssertionException {

		int start, end;
		String s;

		if (line.length() == 0)
			_log.debug("empty line and end param is " + line.indexOf(delim));

		end = line.indexOf(delim);

		_attributes = Integer.parseInt(line.substring(0, end));
		start = ++end;

		_log.debug(CscTable.attrString(_attributes));

		for (int i = 0; i < _columns; i++) {
			end = line.indexOf(delim, start);

			_log.debug("start: " + start + " end: " + end);

			s = line.substring(start, end);
			start = ++end;

			_log.debug("col " + i + ": '" + s + "'");

			_log.debug("col class: " + _cols[i].getClass().getName());

			_data[i] = (ICscCloneable) _cols[i].createCellObject(s);
		}

		if ((_attributes & CscTableConstants.ATTR_HAS_AUDIT_INFO) != 0) {
			// SPR 2291 - Fiona - 16th April -begin
			// start = ++end; //removed SPR2291 (was truncating leading
			// character of oldConcatKey)

			end = line.indexOf(delim, start);
			_oldConcatKey = line.substring(start, end);
			start = ++end;

			_log.debug("oldConcatKey: " + _oldConcatKey);

			end = line.indexOf(delim, start);
			_oldData = line.substring(start, end);
			start = ++end;
			_log.debug("oldData: " + _oldData);
			end = line.indexOf(delim, start);
			_auditName = line.substring(start, end);
			start = ++end;

			_log.debug("audit name: " + _auditName);

			end = line.indexOf(delim, start);
			_auditDate = line.substring(start, end);
			start = ++end;

			_log.debug("audit date: " + _auditDate);

			_auditProject = line.substring(start);

			_log.debug("audit project: " + _auditProject);
			
			// ENH961 - set old row values for WIP rows
			setOldRow();
		} else {
			_log.debug("oldConcatKey start: " + start + " end: " + end);

			// _oldConcatKey = line.substring(start);
			end = line.indexOf(delim, start);
			_oldConcatKey = line.substring(start, end);
			start = ++end;

			_log.debug("oldConcatKey: " + _oldConcatKey);

			_oldData = line.substring(start);

			_log.debug("oldData: " + _oldData);

		}

		_log.debug("row size: " + _data.length);

	}

	private void parseImportedRowData(String line, char delim)
	        throws ParseException, NumberFormatException,
	        IllegalArgumentException, DataException, AssertionException {

		int start = 0;
		int end;
		String s;

		StringBuffer oldConcatKey = new StringBuffer();
		StringBuffer oldData = new StringBuffer();
		boolean isInsert = getAction().equals(IMPORT_INSERT);

		for (int i = 0; i < _columns; i++) {
			if (i < _columns - 1) {
				end = line.indexOf(delim, start);
				s = line.substring(start, end);
				start = ++end;
			} else {
				s = (line.substring(start)).trim();
			}
			s = s.replace('~', ' ');

			_log.debug("col " + i + ": " + s);

			_log.debug("col class: " + _cols[i].getClass().getName());

			_data[i] = (ICscCloneable) _cols[i].createCellObject(s);

			if (!isInsert) {
				if (_cols[i].isKey()) {
					oldConcatKey.append(s);
					if (i != (_columns - 1))
						oldConcatKey.append(Constants.PIPE);
				} else {
					oldData.append(s);
					if (i != (_columns - 1))
						oldData.append(Constants.PIPE);
				}
			}

		}

		_log.debug("row size: " + _data.length);

		if (!isInsert) {
			_oldConcatKey = oldConcatKey.toString();
			_oldData = oldData.toString();
		}

	}

	private void init(int columns, CscColumn cols[]) {

		_columns = columns;
		_cols = cols;
		_data = new ICscCloneable[_columns];
		// ENH961 - initialize old row values for WIP rows
		_oldRow = new ICscCloneable[_columns];
	}
	
	/**
	 * set column array
	 */
	// CCCV-D941
	public void setColumns(CscColumn[] cols) {
		_cols = cols;
	}
	
	private Object[] cloneArray(ICscCloneable[] src)
	        throws CloneNotSupportedException {

		ICscCloneable[] dest = new ICscCloneable[src.length];

		for (int i = 0; i < src.length; i++) {
			dest[i] = (ICscCloneable) src[i].clone();
		}

		return dest;
	}

	private Row deepCopy(boolean includeAuditInfo, boolean includeOldConcatKey)
	        throws CloneNotSupportedException {

		if (_log != null) {
			StringBuffer sb = new StringBuffer(256);

			sb.append("deepCopy: ");

			for (ICscCloneable element : _data) {
				sb.append(((Object) element).toString() + Constants.HTAB);
			}

			_log.debug(sb.toString());
		}

		Row row = new Row(_columns, _cols, _data);

		if (includeAuditInfo && hasAuditInfo()) {
			row.setAuditInfo(_auditName, _auditDate, _auditProject);
		} else {
			row.clearAuditInfo();
		}

		if (includeOldConcatKey) {
			row.setOldConcatKey(_oldConcatKey);
		} else {
			row.setOldConcatKey(null);
		}

		return row;
	}

	private Row(int columns, CscColumn cols[], ICscCloneable[] data)
	        throws CloneNotSupportedException {

		init(columns, cols);

		_data = (ICscCloneable[]) cloneArray(data);
	}

	private String strip(String s, char delim) {

		int start, end;

		start = s.indexOf(delim) + 1;

		if (hasAuditInfo()) {
			end = s.lastIndexOf(delim);
			end = s.lastIndexOf(delim, end - 1);
			end = s.lastIndexOf(delim, end - 1);
			end = s.lastIndexOf(delim, end - 1);
		} else {
			end = s.lastIndexOf(delim);
		}

		return s.substring(start, end);
	}

	public CscColumn[] getColumns() {
		return _cols;
	}

	public String toKeyString(String delim) {

		StringBuffer sb = new StringBuffer(512);
		boolean useInitialValue = isDeleted();

		for (int i = 0; i < _data.length; i++) {

			if (_cols[i].isKey()) {

				switch (_cols[i].getType()) {

					case java.sql.Types.CHAR:
					case java.sql.Types.LONGVARCHAR:
						try {
							CscString o1 = (CscString) _data[i];

							sb.append(o1.toDBString(useInitialValue));
						} catch (AssertionException e) {
							_log.error(e.getMessage(), e);
						}
						break;
					case java.sql.Types.DATE:
						CscDate o2 = (CscDate) _data[i];

						sb.append(o2.toDBString(useInitialValue));
						break;
					case java.sql.Types.DOUBLE:
						CscDouble o3 = (CscDouble) _data[i];

						sb.append(o3.toDBString(useInitialValue));
						break;
					case java.sql.Types.INTEGER:
						CscInteger o4 = (CscInteger) _data[i];

						sb.append(o4.toDBString(useInitialValue));
						break;
					case java.sql.Types.BIGINT:
						CscLong o5 = (CscLong) _data[i];

						sb.append(o5.toDBString(useInitialValue));
						break;
					case java.sql.Types.BINARY:
						CscBoolean o6 = (CscBoolean) _data[i];

						sb.append(o6.toDBString(useInitialValue));
						break;
					default:
						_log.debug("invalid column type: "
						        + CscTableModel.sqlTypeAsString(_cols[i]
						                .getType()));

						break;
				}

				if (i < (_data.length - 1)) {
					// sb.append(Constants.HTAB);
					sb.append(delim);
				}

			}
		}

		return sb.toString();
	}

	/**
	 * @return
	 */
	public boolean isImportedRow() {
		return importedRow;
	}

	/**
	 * @param b
	 */
	public void setImportedRow(boolean b) {
		importedRow = b;
	}

	/**
	 * @return
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param string
	 */
	public void setAction(String string) {
		action = string;
	}

	public void markFromWIP() {
		_attributes |= Constants.TABLE_ATTR_HAS_AUDIT_INFO;
	}

	/**
	 * @return
	 */
	public ICscCloneable[] get_data() {
		return _data;
	}

	/**
	 * @param cloneables
	 */
	public void set_data(ICscCloneable[] changedColumns) {

		for (int i = 0; i < _data.length; i++) {
			switch (_cols[i].getType()) {
				case java.sql.Types.CHAR:
				case java.sql.Types.LONGVARCHAR:
					CscString o1 = (CscString) _data[i];
					o1.setValue(((CscString) changedColumns[i]).getValue());
					break;
				case java.sql.Types.DATE:
					CscDate o2 = (CscDate) _data[i];
					o2.setValue(((CscDate) changedColumns[i]).getValue());
					break;
				case java.sql.Types.DOUBLE:
					CscDouble o3 = (CscDouble) _data[i];
					o3.setValue(((CscDouble) changedColumns[i]).getValue());
					break;
				case java.sql.Types.INTEGER:
					CscInteger o4 = (CscInteger) _data[i];
					o4.setValue(((CscInteger) changedColumns[i]).getValue());
					break;
				case java.sql.Types.BIGINT:
					CscLong o5 = (CscLong) _data[i];
					o5.setValue(((CscLong) changedColumns[i]).getValue());
					break;
				case java.sql.Types.BINARY:
					CscBoolean o6 = (CscBoolean) _data[i];
					o6.setValue(((CscBoolean) changedColumns[i]).getValue());
					break;
				default:
					break;
			}

		}

	}

	public String getOldData() {
		if (isInserted()) {
			return null;
		}
		return _oldData;
	}

	public void setOldData(String string) {
		_oldData = string;
	}

	private boolean hasAVError = false;

	public boolean hasAVError() {
		return hasAVError;
	}

	public void setHasAVError(boolean b) {
		hasAVError = b;
	}

	// ENH961 - cross-edit error indicator
	private boolean hasCrossEditError = false;

	public boolean hasCrossEditError() {
		return hasCrossEditError;
	}

	public void setHasCrossEditError(boolean b) {
		hasCrossEditError = b;
	}
	
	public void performValueEdits(String columnName, String value){
		if ( ((CscString)getColumn(_iTable.getColumn(columnName))).getValue().equals(value))
			this.markExcluded();
	}

}
