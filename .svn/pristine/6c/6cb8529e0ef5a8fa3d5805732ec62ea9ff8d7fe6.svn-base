/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import java.awt.KeyboardFocusManager;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.AbstractCellEditor;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.TableModelEvent;
import javax.swing.event.UndoableEditListener;
import javax.swing.plaf.metal.MetalIconFactory;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableCellEditor;
import javax.swing.undo.CannotUndoException;
import javax.swing.undo.UndoManager;
import javax.swing.undo.UndoableEditSupport;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EntireTableFilter;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.action.ActionWhereUsed;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.rules.RulesMgr;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;

/* Modifications: ENH761, ENH764, CCCV-D644, CCCV-D987, CCCV-D993, CCCV-D941, T0103, ENH885,
   T0091, ENH961, T0114, T0120 */   

/**
 * Class CscTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CscTable extends JTable implements ClipboardOwner,
		PropertyChangeListener, VetoableChangeListener, IHttpCommReader {

	private static SpecialHandling _sh = SpecialHandling.getInstance();
	
	/**
	 * Method debugString
	 * 
	 * @param s
	 * @param match
	 * @param replace
	 * @return
	 */

	public static String debugString(String s, char match, char replace) {

		StringBuffer sb = new StringBuffer(160);

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			if (c == match) {
				c = replace;
			}

			sb.append(c);
		}

		return sb.toString();
	}

	/**
	 * Method attrString
	 * 
	 * @param attr
	 * @return
	 */

	public static String attrString(int attr) {

		StringBuffer sb = new StringBuffer(64);

		if ((attr & CscTableConstants.ATTR_INSERT) != 0) {
			sb.append("insert row, ");
		}

		if ((attr & CscTableConstants.ATTR_UPDATE) != 0) {
			sb.append("update row, ");
		}

		if ((attr & CscTableConstants.ATTR_DELETE) != 0) {
			sb.append("delete row, ");
		}

		if ((attr & CscTableConstants.ATTR_READ_ONLY) != 0) {
			sb.append("read only, ");
		}

		if ((attr & CscTableConstants.ATTR_IS_BOUNDED) != 0) {
			sb.append("has min/max values, ");
		}

		if ((attr & CscTableConstants.ATTR_HAS_VALUES) != 0) {
			sb.append("has name/value pairs, ");
		}

		if ((attr & CscTableConstants.ATTR_HAS_AUDIT_INFO) != 0) {
			sb.append("has audit info, ");
		}

		if ((attr & CscTableConstants.ATTR_HAS_HELP_URL) != 0) {
			sb.append("has help url, ");
		}

		if ((attr & CscTableConstants.ATTR_HIDDEN) != 0) {
			sb.append("is hidden, ");
		}

		if ((attr & CscTableConstants.ATTR_ERROR) != 0) {
			sb.append("has errors, ");
		}

		if ((attr & CscTableConstants.ATTR_EXCLUDE) != 0) {
			sb.append("is excluded, ");
		}

		if ((attr & CscTableConstants.ATTR_REQUIRED) == 0) {
			sb.append("is NOT required");
		} else {
			sb.append("is required");
		}

		return sb.toString();
	}

	protected static Hashtable<String, Integer> _sqlTypes;

	static {
		createSqlTypeMap();
	}

	protected short _columns;

	protected int _lines;

	protected int _behavior = Integer.MIN_VALUE;

	protected int _attributes;

	protected volatile boolean _validProject;

	protected boolean _initDone;

	protected String _id;

	protected String _name;

	protected char _delim;

	protected String _project;

	protected String _filter;

	protected String _companyCode;

	protected String _productPrefix;

	protected String _subset;

	protected String _promotionProject;

	protected RulesMgr _rulesMgr;

	private static Log _log = PWClientLogManager.getLog();

	protected Clipboard _clipboard;

	protected DataFlavor _flavor;

	protected CscColumn _cols[];

	protected CscColumn _displayCols[];

	protected UndoableEditSupport _undoSupport;

	protected UndoManager _undoMgr;

	protected BooleanChangeSupport _bcs;

	protected CscTree _tree;

	protected CscTableModel _model;

	protected ICscTable _itable;

	protected JPopupMenu _tablePopupMenu  = new JPopupMenu();

	protected TablePopupTrigger _tableMouseListener;

	protected JPopupMenu _tableHeaderPopupMenu;

	protected TableHeaderMouseListener _tableHeaderMouseListener;

	protected ItemListener _showDBColsItemListener = null;

	protected ItemListener _verticalViewItemListener = null;

	protected boolean _isEntireTableFilter;

	protected boolean _isPromotionFilter;

	protected boolean _isApplyChangesFilter;

	protected boolean _isSelfContained = false;

	protected StringBuffer _descriptors;

	private String pagingMode;

	private String firstKey;

	private String lastKey;

	private boolean previousButtonInitiallyEnabled;

	private String firstPagingKey;

	private String lastPagingKey;

	private boolean _multilineHeader = true;

	private boolean _keyColumnsOnly = false;
	
	public final static String SHOW_DB2_COL_STRING = "Show DB2 Column Names";
	
	public final static String VERTICAL_VIEW_STRING = "Vertical View";
	
	private TablePopupMenuListener tablePopupMenuListener = null;
	private TablePopupMenuListener tablePopupEditMenuListener = null;

	/**
	 * Constructor CscTable
	 * 
	 * @param input
	 * @param delim
	 * @param itable
	 * @throws Exception
	 */

	public CscTable(StringBuffer input, char delim, ICscTable itable, boolean selfContained)
			throws Exception {

		super();

		_delim = delim;
		_itable = itable;
		// must set self-contained before column init (for cascadeChanges to work properly)
		_isSelfContained = selfContained;
		_bcs = _itable.getBooleanChangeSupport();
		_clipboard = _itable.getClipboard();
		_filter = _itable.getFilterType();
		_tree = _itable.getTree();
		_isEntireTableFilter = _filter.equals(EntireTableFilter.FILTER_TYPE);
		_isPromotionFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.PROMOTION);
		_isApplyChangesFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES);

		init(input);

		// _undoSupport = new UndoableEditSupport( this );
		// _undoMgr = new UndoManager();
		// addUndoableEditListener ( _undoMgr );

		setRowHeight(20);
	}

	/**
	 * Constructor CscTable
	 * 
	 * @throws Exception
	 */

	public CscTable() throws Exception {
		super();
	}

	/**
	 * Constructor CscTable
	 * 
	 * @param delim
	 * @param itable
	 * @throws Exception
	 */

	public CscTable(char delim, ICscTable itable) throws Exception {

		super();

		_delim = delim;
		_itable = itable;
		_bcs = _itable.getBooleanChangeSupport();
		_clipboard = _itable.getClipboard();
		_filter = _itable.getFilterType();
		_tree = _itable.getTree();
		_isEntireTableFilter = _filter.equals(EntireTableFilter.FILTER_TYPE);
		_isPromotionFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.PROMOTION);
		_isApplyChangesFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES);
		setRowHeight(20);
		this.setCellSelectionEnabled(true);
	}

	/**
	 * Method read
	 * 
	 * @param br
	 * @return
	 * @throws Exception
	 */

	public int read(BufferedReader br) throws Exception {

		init(br);
		return _lines;
	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		if (_itable instanceof EnvironmentFrame) {
			JDesktopPane desktop = ((EnvironmentFrame) _itable).getApplet()
					.getDesktopPane();
			JInternalFrame[] iFrame = desktop
					.getAllFramesInLayer(LocatorDialog.LOCATOR_DESKTOP_LAYER
							.intValue());

			/* CCCV-D987 - locator is now modal dialog
			LocatorDialog locator;
			int frameCount = iFrame.length;

			for (int i = 0; i < frameCount; i++) {
				JInternalFrame frame = iFrame[i];
				if (frame instanceof LocatorDialog) {
					locator = (LocatorDialog) frame;
					if (locator.getSourceGridId() == hashCode())
						locator.close();
				}
			}
			*/
		}

		removeScrollPaneMouseListener();
		_isPromotionFilter = false;
		_isApplyChangesFilter = false;
		//refreshMenus();
		_tablePopupMenu.removePopupMenuListener(tablePopupMenuListener);
		_itable.getApplet().getMenuEditTable().getPopupMenu().removePopupMenuListener(tablePopupEditMenuListener);		
		getTableHeader().removeMouseListener(_tableHeaderMouseListener);
		// T0114 - remove mouse motion listener
		getTableHeader().removeMouseMotionListener(_tableHeaderMouseListener);
		removeMouseMotionListener(_tableMouseListener);
		removeMouseListener(_tableMouseListener);
		remove(_tablePopupMenu);
		remove(_tableHeaderPopupMenu);
		_model.cleanup();
		_tree = null;
		_model = null;
		_bcs = null;
		_cols = null;
		_itable = null;
		_clipboard = null;
		_flavor = null;
		_rulesMgr = null;
		// removeUndoableEditListener( _undoMgr );
	}
	
	public JPopupMenu getPopupMenu(){
		return _tablePopupMenu;
	}

	/**
	 * Method getUserId
	 * 
	 * @return
	 */

	public String getUserId() {
		return _itable.getApplet().getUserId();
	}

	public boolean isVerticalViewSelected(){
		return ((EnvironmentFrame) _itable).isVerticalView();
	}
	
	/**
	 * Method getProject
	 * 
	 * @return
	 */

	public String getProject() {
		return _itable.getProject();
	}

	/**
	 * Method getStatusBar
	 * 
	 * @return
	 */

	public JLabel getStatusBar() {
		return _itable.getStatusBar();
	}

	/**
	 * Method getId
	 * 
	 * @return
	 */

	public String getId() {
		return _id;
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
	 * Method getColumnName
	 * 
	 * @param index
	 * @return
	 */

	public String getColumnName(int index) {
		if (useDBColNames())
			return _displayCols[index].getName();
		return _displayCols[index].getDisplayName();
	}

	/**
	 * Method getDBColumnName
	 * 
	 * @param index
	 * @return
	 */

	public String getDBColumnName(int index) {
		return _cols[index].getName();
	}

	/**
	 * Method isDirty
	 * 
	 * @return
	 */

	public boolean isDirty() {
		return ((CscTableModel) dataModel).isDirty();
	}

	/**
	 * Method isEmpty
	 * 
	 * @return
	 */

	public boolean isEmpty() {
		// added null check for model
		return (_model != null && _model.getRowCount() == 0);
	}

	/**
	 * Method setBehavior
	 * 
	 * @param i
	 */

	public void setBehavior(int i) {
		_behavior = i;
	}

	/**
	 * Method getBehavior
	 * 
	 * @return
	 */

	public int getBehavior() {
		return _behavior;
	}

	/**
	 * Method getClipBoardContents
	 * 
	 * @return
	 */

	public Transferable getClipBoardContents() {

		Transferable t = _clipboard.getContents(this);

		if (t!=null && t instanceof StringSelection){
			return t;
		}else if ((t != null) && t.isDataFlavorSupported(_flavor)) {
			return t;
		}

		return null;
	}

	/**
	 * Method isClipBoardDataOk
	 * 
	 * @return
	 */

	public boolean isClipBoardDataOk() {

		Transferable t = _clipboard.getContents(this);

		if (t == null) {
			return false;
		}

		return t.isDataFlavorSupported(_flavor);
	}

	/**
	 * Method unlock
	 */

	public void unlock() {
		_model.unlock();
	}

	/**
	 * Method save
	 */

	public void save() {

		SpecialHandling sh = SpecialHandling.getInstance();

		if (sh.cascadeChanges(_name, null) && _tree.isLockSetOnNode()) {
//			_itable.getEnvFrame().treeClonePlanSave(_tree,
//					_tree.getSelectedNode());
//
//			try {
//				_model.clean();
//			} catch (AssertionException e) {
//				_log.error(e.getMessage(), e);
//			}
		} else {
			_model.save(true);
			checkForDeletedNode();
		}
	}

	/**
	 * Method hasSelection
	 * 
	 * @return
	 */

	public boolean hasSelection() {

		int rows[] = getSelectedRows();

		if ((rows != null) && (rows.length > 0)) {
			for (int row2 : rows) {
				Row row = _model.getRow(row2);

				if (!row.isDeleted()) {
					return (true);
				}
			}
		}

		return false;
	}

	/**
	 * Method isCellEditable
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public boolean isCellEditable(int row, int col) {

		if (isReadOnly()) {
			return false;
		}

		if (((CscColumn) columnModel.getColumn(col)).isReadOnly()) {
			return false;
		}

		return getModel().isCellEditable(row, convertColumnIndexToModel(col));
	}

	/**
	 * Method propertyChange
	 * 
	 * @param evt
	 */

	public void propertyChange(PropertyChangeEvent evt) {

		String name = evt.getPropertyName();

		if ((name != null) && name.equals(EnvironmentFrame.CSCPROP_PROJECT)) {
			String newValue = (String) evt.getNewValue();

			if ((newValue != null) && (newValue.length() > 0)) {
				_validProject = true;
				enableEditing();
			} else {
				_validProject = false;
				disableEditing();
			}

			clearSelection();

			stopCellEditing();

			setRowSelectionAllowed(!isReadOnly());
		}
	}

	public void stopCellEditing() {
		if (this.getEditingRow() != -1) {
			((AbstractCellEditor) this.getCellEditor(this.getEditingRow(), this
					.getEditingColumn())).stopCellEditing();

		}
	}

	/**
	 * Method vetoableChange
	 * 
	 * @param evt
	 * @throws PropertyVetoException
	 */

	public void vetoableChange(PropertyChangeEvent evt)
			throws PropertyVetoException {
	}

	/**
	 * Method addUndoableEditListener
	 * 
	 * @param obj
	 */

	public void addUndoableEditListener(UndoableEditListener obj) {
		_undoSupport.addUndoableEditListener(obj);
	}

	/**
	 * Method removeUndoableEditListener
	 * 
	 * @param obj
	 */

	public void removeUndoableEditListener(UndoableEditListener obj) {
		_undoSupport.removeUndoableEditListener(obj);
	}

	/**
	 * Method undo
	 */

	// workaround for JDK1.4 bug #4684090 SPR-PH1-531
	public void removeEditor(JComboBox comboBox, Object selectedItem) {
		boolean forceTableFocus = false;

		TableCellEditor editor = getCellEditor();
		if (editor instanceof CscAutoComboBoxEditor) {
			Component focusOwner = KeyboardFocusManager
					.getCurrentKeyboardFocusManager().getPermanentFocusOwner();

			if (focusOwner != null) {
				if (comboBox.isEditable()) {
					comboBox.setSelectedItem(selectedItem);
					forceTableFocus = SwingUtilities.isDescendingFrom(
							focusOwner, comboBox);

				}
			}
		}
		// }

		// super.removeEditor();

		if (forceTableFocus)
			requestFocus();
	}

	public void undo() {

		try {
			_undoMgr.undo();
		} catch (CannotUndoException e) {
			Toolkit.getDefaultToolkit().beep();
		}
	}

	/**
	 * Method redo
	 */

	public void redo() {

		try {
			_undoMgr.redo();
		} catch (CannotUndoException e) {
			Toolkit.getDefaultToolkit().beep();
		}
	}

	/**
	 * Method copy
	 * 
	 * @param clipboard
	 */

	public void copy(Clipboard clipboard) {

		try {
			int rows[] = getSelectedRows();

			if ((rows != null) && (rows.length > 0)) {
				ArrayList<Row> list = new ArrayList<Row>(rows.length);

				for (int row2 : rows) {
					Row row = _model.getRow(row2);
					Row newRow = null;

					if (!row.isDeleted()) {
						newRow = row.copy();
						newRow.setTable(this);
						list.add(newRow);
					}
				}

				if (list.size() > 0) {
					TableData data = new TableData(_name, _productPrefix, list);

					_clipboard.setContents(data, this);
					_bcs.fireBooleanChange(this,
							AppletConstants.BPC_PASTE_TABLE, true);
				}
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error copying row(s)", "Error");
		}
	}

	/**
	 * Method cut
	 * 
	 * @param clipboard
	 */

	public void cut(Clipboard clipboard) {

		try {
			int rows[] = getSelectedRows();

			if ((rows != null) && (rows.length > 0)) {
				ArrayList<Row> list = new ArrayList<Row>(rows.length);

				for (int row2 : rows) {
					Row row = _model.getRow(row2);

					Row newRow = null;

					if (!row.isDeleted()) {
						newRow = row.copy();
						newRow.setTable(this);
						list.add(newRow);
						row.markDeleted();
					}

				}

				if (list.size() > 0) {
					TableData data = new TableData(_name, _productPrefix, list);

					_clipboard.setContents(data, this);
					_bcs.fireBooleanChange(this,
							AppletConstants.BPC_PASTE_TABLE, true);
					// _itable.enableSaveButton(true);
					_itable.enableSaveButton(!_isSelfContained);

					_model.fireTableDataChanged();
				}
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error cutting row(s)", "Error");
		}
	}

	/**
	 * Method processKeyBinding
	 * 
	 * @param ks
	 * @param e
	 * @param condition
	 * @param pressed
	 * @return
	 */

	protected boolean processKeyBinding(KeyStroke ks, KeyEvent e,
			int condition, boolean pressed) {

		boolean retValue = super.processKeyBinding(ks, e, condition, pressed);

		// make sure editor gets focus lost event
		// except JComboBox: focus request messes up AutoComplete combo boxes
		if ((getEditorComponent() != null) && ks.isOnKeyRelease()
				&& !(getEditorComponent() instanceof JComboBox)) {
			getEditorComponent().requestFocus();
		}
		return retValue;
	}

	/**
	 * Method paste
	 * 
	 * @param clipboard
	 */

	public void paste(Clipboard clipboard) {

		int index;

		try {
			stopCellEditing();

			Transferable transfer = clipboard.getContents(this);
			ArrayList<Row> rows = (ArrayList<Row>) transfer.getTransferData(_flavor);
			int subsetCol = getColumn(Constants.TABLE_SUBSET);
			int companyCodeCol = getColumn(Constants.COMPANY_CODE);
			String subset = getSubset();
			String companyCode = getCompanyCode();
			String translation = getColumnTranslatedValueFromFirstRow(Constants.COMPANY_CODE);

			if (getSelectedRowCount() == 1) {
				index = getSelectedRow();
			} else {
				index = _model.getRowCount();
			}

			for (int i = 0; i < rows.size(); i++) {
				Row row = rows.get(i);
				Row newRow = row.copy();

				newRow.setTable(this);
				// CCCV-D941 - set columns from this table
				newRow.setColumns(_cols);

				if (!_isEntireTableFilter) {
					if (subset != null) {
						newRow.setColumnValue(subsetCol, subset);
					}

					newRow.setColumnValue(companyCodeCol, companyCode,
							translation);
				}

				_model.insertRow(index, newRow);
			}
			clearSelection();
			setRowSelectionInterval(index, index);
		} catch (UnsupportedFlavorException e) {
			CscModalDialog.showError("Incompatible table data for paste", "Paste Error");
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error pasting table data", "Error");
		}
	}

	/**
	 * Method exclude
	 */

	public void exclude() {

		int rows[] = getSelectedRows();

		for (int row : rows) {
			_model.markRowExcluded(row);
		}
	}

	/**
	 * Method deleteRows
	 */

	// CCCV-D993 - remove deleted rows if they were just inserted (and not saved)
	public void deleteRows() {
		StringBuffer duplicates = new StringBuffer();
		int rows[] = getSelectedRows();
		Set<Integer> rowsToRemove = new TreeSet<Integer>();

		deleteLoop: for (int i = 0; i < rows.length; i++) {
			Row row = _model.getRow(rows[i]);
			if (!row.isDirty() && !row.fromWip()) {
				if (_model.hasDuplicateDeletedRows(duplicates, row)) {
					CscDialog dialogBox = new CscDialog(
							"Delete failed(duplicate records)", _itable
									.getApplet());

					dialogBox.addInformation(duplicates.toString());
					dialogBox.show();
					break deleteLoop;
				} else {
					_model.markRowDeleted(rows[i]);
				}
			} else {
				if (row.getAuditInfo() != null) {
					if (row.getAuditProject().equals(_itable.getProject())) {
						_model.markRowDeleted(rows[i]);
					} else {
						CscModalDialog.showError("Row canot be deleted, this row belongs to project "
										+ row.getAuditProject(), "Error");
					}
				} else {
					if ( row.isInserted() ) {
						rowsToRemove.add(new Integer(rows[i]));
					} else {
						_model.markRowDeleted(rows[i]);
					}
				}
			}
		}
		
		if ( rowsToRemove.size() > 0 )
			_model.removeRows(rowsToRemove);
	}

	/**
	 * Method insertAfter
	 */

	public void insertAfter() {

		try {
			if (getSelectedRowCount() == 1) {
				Row r = new Row(this, _columns, _cols, getSubset());

				if (_isEntireTableFilter) {

					r.copyFieldsFromTemplate(_model.getRow(getSelectedRow()),
							_columns, _cols);

				} else {
					r.copyFieldsFromTemplate(getFirstRow(), _columns, _cols);
				}

				_model.insertRow(getSelectedRow() + 1, r);
				setRowSelectionInterval(getSelectedRow() + 1,
						getSelectedRow() + 1);
			} else {
				insertAtEnd();
			}
		} catch (DataException dx) {
			dx.setTableName(_name);
			CscModalDialog.showError(dx.getDetails(),dx.getTitle());
		} catch (Exception e) {
			CscModalDialog.showError("Error inserting row", "Error");
		}
	}

	/**
	 * Method insertBefore
	 */

	public void insertBefore() {

		try {
			if (getSelectedRowCount() == 1) {
				Row r = new Row(this, _columns, _cols, getSubset());

				if (_isEntireTableFilter) {

					r.copyFieldsFromTemplate(_model.getRow(getSelectedRow()),
							_columns, _cols);

				} else {
					r.copyFieldsFromTemplate(getFirstRow(), _columns, _cols);
				}

				_model.insertRow(getSelectedRow(), r);
			} else {
				insertAtEnd();
			}
		} catch (DataException dx) {
			dx.setTableName(_name);
			CscModalDialog.showError(dx.getDetails(),dx.getTitle());
		} catch (Exception e) {
			CscModalDialog.showError("Error inserting row", "Error");
		}
	}

	/**
	 * Method insertAtEnd
	 */

	public void insertAtEnd() {

		try {
			String subset = getSubset();
			if ( subset == null )
				subset = "";
			Row r = new Row(this, _columns, _cols, subset);

			if ( getFirstRow() != null ) {
				r.copyFieldsFromTemplate(getFirstRow(), _columns, _cols);
			} else {
				// starting from scratch.  Populate company, etc.
				for (short i=0; i < _columns; i++) {
					if ( _cols[i].getName().equals("COMPANY_CODE") ) {
						String company = _itable.getTree().getSelectedTableCompanyCode();
						r.setColumnValue(i, company, _cols[i].getTranslation(company));
					} else if ( _cols[i].getName().equals("PRODUCT_PREFIX") ) {
						// TT wmA SPR 6329 - check for null product prefix
						String productPrefix = _itable.getTree().getSelectedTableProductPrefix();
						if ( productPrefix != null )
							r.setColumnValue(i, productPrefix, _cols[i].getTranslation(productPrefix));
					} else if ( _cols[i].getName().equals("TABLE_SUBSET") ) {
						String tableSubset = _itable.getTree().getSelectedTableSubset();
						if ( tableSubset != null )
							r.setColumnValue(i, tableSubset, _cols[i].getTranslation(tableSubset));
					}
				}
			}

			int index = getSelectedRow();

			if (index != -1) {
				_model.insertRow(index + 1, r);
			} else {
				index = getRowCount() - 1;
				_model.addRow(r);
			}
			setRowSelectionInterval(index + 1, index + 1);
		} catch (DataException dx) {
			dx.setTableName(_name);
			CscModalDialog.showError(dx.getDetails(),dx.getTitle());
		} catch (Exception e) {
			CscModalDialog.showError("Error inserting row", "Error");
		}
	}

	/**
	 * Method valueChanged
	 * 
	 * @param e
	 */

	public void valueChanged(ListSelectionEvent e) {

		super.valueChanged(e);

		if (e.getValueIsAdjusting()) {
			return;
		}

		enableEditing();

		if ((_isPromotionFilter || _isApplyChangesFilter)
				&& (!_itable.getViewMode().equals("only"))) {
			if(!isVerticalViewSelected()){
				boolean enable = hasSelection() && !_tree.hasInquiryNode();
				_itable.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_TABLEROWS, enable);
			}
		}
		
		_log.debug("table selection changed");

	}

	/**
	 * Method tableChanged
	 * 
	 * @param e
	 */

	public void tableChanged(TableModelEvent e) {

		super.tableChanged(e);

		// CCCV-D993 - Don't enable save unless actually dirty
		switch (e.getType()) {

			case TableModelEvent.INSERT:
				if (_initDone) {
					// _itable.enableSaveButton(true);
					_itable.enableSaveButton(!_isSelfContained && isDirty());

				}

				_log.debug("table model changed: INSERT");

				break;
			case TableModelEvent.UPDATE:
				if (_initDone) {
					// _itable.enableSaveButton(true);
					_itable.enableSaveButton(!_isSelfContained && isDirty());
				}

				_log.debug("table model changed: UPDATE");

				break;
			case TableModelEvent.DELETE:
				if (_initDone) {
					// _itable.enableSaveButton(true);
					_itable.enableSaveButton(!_isSelfContained && isDirty());
				}

				_log.debug("table model changed: DELETE");

				break;
		}
	}

	/**
	 * Method lostOwnership
	 * 
	 * @param clipboard
	 * @param contents
	 */

	public void lostOwnership(Clipboard clipboard, Transferable contents) {

		if (_bcs != null) {
			_bcs
					.fireBooleanChange(this, AppletConstants.BPC_PASTE_TABLE,
							false);
		}
	}

	/**
	 * Method getColumn
	 * 
	 * @param name
	 * @return
	 */

	public int getColumn(String name) {

		for (int i = 0; i < _columns; i++) {
			if (_cols[i].getName().equalsIgnoreCase(name)) {
				return i;
			}
		}

		return -1;
	}

	/**
	 * Method getTree
	 * 
	 * @return
	 */

	CscTree getTree() {
		return _tree;
	}

	/**
	 * Method getLastRow
	 * 
	 * @return
	 */

	Row getLastRow() {

		int last = _model.getRowCount();

		if (last == 0) {
			return null;
		}

		return _model.getRow(last - 1);
	}

	/**
	 * Method clonePlanPreSave
	 * 
	 * @param row
	 */

	public boolean clonePlanPreSave(int row) {

		String companyCode = null;
		String productPrefix = null;
		String productSuffix = null;
		String planCode = null;
		String issueState = null;
		String lob = null;
		String effDate = null;
		String planType = null;
		
		CscTree tree = _itable.getTree();
		CscTreeNode node = tree.getSelectedNode();
		Row r = _model.getRow(row);
		
		boolean planKeyExists = false;
		
		// refactor plan key.
		PlanRowTO planRow = node.getPlanRow();
		PlanRowTO planRowTmp = null;
		String planKey = null;

		try {
			
			companyCode = ((CscString) r.getColumn(getColumn(PlanRowTO.COMPANY_CODE_NAME)))
			.toDBString(false);
			productPrefix = ((CscString) r
					.getColumn(getColumn(PlanRowTO.PRODUCT_PREFIX_NAME))).toDBString(false);
			productSuffix = ((CscString) r
					.getColumn(getColumn(PlanRowTO.PRODUCT_SUFFIX_NAME))).toDBString(false);
			planCode = ((CscString) r.getColumn(getColumn(PlanRowTO.PLAN_CODE_NAME)))
			.toDBString(false);
			issueState = ((CscString) r.getColumn(getColumn(PlanRowTO.ISSUE_STATE_NAME)))
			.toDBString(false);
			lob = ((CscString) r.getColumn(getColumn(PlanRowTO.LINE_OF_BUSINESS_NAME)))
			.toDBString(false);
			effDate = ((CscDate) r.getColumn(getColumn(PlanRowTO.EFFECTIVE_DATE_NAME)))
			.toDBString(false, Constants.TABLE_ZERO_NAME);
			planType = ((CscString) r.getColumn(getColumn(PlanRowTO.PLAN_TYPE_NAME)))
			.toDBString(false);
			
			// refactor plan key.
			planRowTmp = new PlanRowTO(planRow);
			planRowTmp.setCompanyCode(companyCode);
			planRowTmp.setProductPrefix(productPrefix);
			planRowTmp.setProductSuffix(productSuffix);
			planRowTmp.setPlanCode(planCode);
			planRowTmp.setIssueState(issueState);
			planRowTmp.setLineOfBusiness(lob);
			planRowTmp.setEffectiveDate(effDate);
			planRowTmp.setPlanType(planType);

			
			HttpComm httpComm = _itable.getHttpComm();
			// refactor plan key
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(planRowTmp);
			httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			/*
			httpComm.addFormParameter("environment", _tree.getSchema());
			httpComm.addFormParameter("company", companyCode);
			httpComm.addFormParameter("product_prefix", productPrefix);
			httpComm.addFormParameter("product_suffix", productSuffix);
			httpComm.addFormParameter("plan_code", planCode);
			httpComm.addFormParameter("issue_state", issueState);
			httpComm.addFormParameter("line_of_business", lob);
			httpComm.addFormParameter("effective_date", effDate);
			httpComm.addFormParameter("plan_type", planType);
			*/
			
			StringBuffer results = new StringBuffer();
			httpComm.addFormParameter(Actions.ACTION, Actions.DuplicatePlanCheckAction);
			int rc = httpComm.postForm(results, false);

			if (rc == 200 && results.length() != 0) {
				if (results.toString().trim().equalsIgnoreCase("YES"))
					planKeyExists = true;
			} else{
				CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
			}
		} catch (Exception ex) {
			CscModalDialog.showError(ex.getMessage(), "Error");
		}
	
//		boolean planKeyExists = DndDropTargetRules.isThePlanKeyExists(planKey
//				.toString(), (CscTreeNode) tree.getSelectedNode().getParent());

		if (planKeyExists) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_SAVE, false);
			CscModalDialog.showError("Plan key already exists", "Error");
			_itable.setIsPlanAlreadyExists(true);
		} else {
			// refactor plan key.
			node.setPlanRow(planRowTmp);
			// SPR 6564
			Enumeration eNum = node.preorderEnumeration();			
			while (eNum.hasMoreElements()) {
				CscTreeNode traversedNode = (CscTreeNode) eNum.nextElement();
				traversedNode.setPlanKey(new PlanTO(node.getPlanRow()));
			}
			/*
			node.setCompanyCode(companyCode);
			node.setProductPrefix(productPrefix.charAt(0));
			node.setProductSuffix(productSuffix.charAt(0));
			node.setPlanCode(planCode);
			node.setIssueState(issueState);
			node.setLOB(lob);
			node.setEffectiveDate(effDate);
			node.setPlanType(planType.charAt(0));
			*/
			_itable.setIsPlanAlreadyExists(false);
			_bcs.fireBooleanChange(this, AppletConstants.BPC_SAVE, true);
		}
		return !planKeyExists;
	}
	
	public boolean isSamePlanExists(String planKey,
	        CscTreeNode destNode) {

		int childCount = destNode.getChildCount();
		CscTreeNode childNode = null;

		for (int lc = 0; lc < childCount; lc++) {
			childNode = (CscTreeNode) destNode.getChildAt(lc);
			if (planKey.trim().equals(childNode.getPlanKeyInfo().trim())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Method getFirstRow
	 * 
	 * @return
	 */

	Row getFirstRow() {

		if (_model.getRowCount() == 0) {
			return null;
		}

		return _model.getRow(0);
	}

	/**
	 * Method getSubset
	 * 
	 * @return
	 */

	String getSubset() {
		return getColumnValueFromFirstRow(Constants.TABLE_SUBSET);
	}

	/**
	 * Method getCompanyCode
	 * 
	 * @return
	 */

	String getCompanyCode() {
		return getColumnValueFromFirstRow(Constants.COMPANY_CODE);
	}

	/**
	 * Method cascadeChanges
	 * 
	 * @param column
	 * @return
	 */

	boolean cascadeChanges(String column) {
		// no cascade in ET
		if ( isSelfContained() || _isEntireTableFilter )
			return false;

		SpecialHandling sh = SpecialHandling.getInstance();

		return sh.cascadeChanges(_name, column);
	}

	private String getColumnValueFromFirstRow(String column) {

		int col;
		String s = null;

		if ((col = getColumn(column)) != -1) {
			Row row = getFirstRow();

			if (row != null) {
				s = ((CscString) row.getColumn(col)).getValue();
			}
		}

		return s;
	}

	public String getColumnTranslatedValueFromFirstRow(String column) {

		int col;
		String s = null;

		if ((col = getColumn(column)) != -1) {
			Row row = getFirstRow();

			if (row != null) {
				s = ((CscString) row.getColumn(col)).getTranslatedValue();
			}
		}

		return s;
	}

	private void checkForDeletedNode() {
		// added null check for model
		if (_model != null && isEmpty()) {
			disableEditing();
			_itable.getEnvFrame().enableNextButton(false);
			_itable.getEnvFrame().enablePreviousButton(false);
			CscModalDialog.showInfo("All rows are deleted from the view. To refresh the view, click on the tree node",
							"Message");
		}

	}

	protected void setProjectFlag() {

		String s = _itable.getProject();

		if ((s != null) && !s.equals("")) {
			_validProject = true;
		}
	}

	public boolean isReadOnly() {

		if (_tree == null)
			return !_validProject;

		// CCCV-D644 - enable update in self-contained tables even if inquiry-only user
		if ( isSelfContained() )
			return false;
		
		boolean updatePermitted = _tree.getSelectedNode().hasUpdateAuthority();
//		boolean updatePermitted = _tree.getAppletParent().getUser()
//				.isPermitted(_tree.getEnvironment().getSchema(), _companyCode,
//						_id, PolicyConstants.UPDATE);

		if ((_attributes & CscTableConstants.ATTR_READ_ONLY) != 0) {
			return true;
		}

		if (updatePermitted)
			return !_validProject;

		return true;
	}

	public boolean isClipBoardEmpty() {
		return (_clipboard.getContents(this) == null);
	}

	protected void disableEditing() {

		_bcs.fireBooleanChange(this, AppletConstants.BPC_COPY_TABLE, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TABLE, false);
		// _bcs.fireBooleanChange( this,
		// ProductWizardApplet.BPC_INSERT_ROW_BEFORE, false );
		// _bcs.fireBooleanChange( this,
		// ProductWizardApplet.BPC_INSERT_ROW_AFTER, false );
		_bcs.fireBooleanChange(this, AppletConstants.BPC_INSERT_ROW_AT_END,
				false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_DELETE_ROW, false);
	}

	protected void enableEditing() {

		// TT wmA SPR 6327 - don't mess with editing if self contained
		if (!isSelfContained() && !isReadOnly() && !_sh.isSystemMaintained(_name)) {
			if (_initDone) {
				if ( !isEmpty() ) {
					boolean b = hasSelection();
	
					_bcs.fireBooleanChange(this, AppletConstants.BPC_COPY_TABLE, b);
	
					_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TABLE,
							isClipBoardDataOk());
	
					if (!_sh.isProhibitDeleteTable(getName())) {
						_bcs.fireBooleanChange(this,
								AppletConstants.BPC_DELETE_ROW, b);
					}
				}
				
				_bcs.fireBooleanChange(this,
						AppletConstants.BPC_INSERT_ROW_AT_END, true);
			}
		}
	}

	private void init(StringBuffer input) throws Exception {

		BufferedReader br = null;

		try {
			br = new BufferedReader(new StringReader(input.toString()));
			init(br);
		} catch (DataException e) {
			e.setTableName(_name);
			throw e;
		} finally {
			if (br != null) {
				br.close();
			}

			br = null;
		}
	}

	private void init(BufferedReader br) throws Exception {

		try {
			setProjectFlag();

			// need to read some more parameters here for paging purpose
			_descriptors = new StringBuffer();

			// if (!_itable.getViewMode().equals("only") &&
			// !_tree.is_isApplyChangesFilter() &&
			// !_tree.is_isPromotionFilter())
			parsePagingInfo(br);
			// paging end here

			parseTableDesriptor(br);
			parseColumnDesriptors(br);

			if ( _isEntireTableFilter) {
				int companyCodeCol = getColumn(Constants.COMPANY_CODE);
				if ( companyCodeCol != -1 )
					_cols[companyCodeCol].setReadOnly();
			}
			// T0093 - prevent TABLE_SUBSET edit in ET
			if ( _isEntireTableFilter && _sh.isPlanRelatedSubsetTable(getName()) ) {
				int subsetCol = getColumn(Constants.TABLE_SUBSET);
				if ( subsetCol != -1 )
					_cols[subsetCol].setReadOnly();
			}

			setAutoCreateColumnsFromModel(false);
			setModel(new CscTableModel(this, _cols, br, _delim, _bcs));

			setColumnModel(buildColumnModel());
			_model = (CscTableModel) getModel();
			_lines += _model.getRowCount();

			// SPR 161, SPR 195
			if (_isApplyChangesFilter || _isPromotionFilter) {
				setRowSelectionAllowed(true);
			} else {
				setRowSelectionAllowed(!isReadOnly());
			}

			setColumnSelectionAllowed(false);
			// getTableHeader().setReorderingAllowed(false);
			getTableHeader().setReorderingAllowed(true);
			getSelectionModel().setSelectionMode(
					ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
			setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

			_showDBColsItemListener = new ItemListener() {
				public void itemStateChanged(ItemEvent e) {
					if(isVerticalViewSelected()){
							((EnvironmentFrame) _itable).getVerticalTable().setUseDBColNames((e.getStateChange() == ItemEvent.SELECTED));
							refreshMenus();
					} else {
						setUseDBColNames((e.getStateChange() == ItemEvent.SELECTED));
						refreshMenus();
					}	
				}
			};

			_verticalViewItemListener = new ItemListener() {
				public void itemStateChanged(ItemEvent e) {
					if (_itable instanceof EnvironmentFrame){
						EnvironmentFrame ef = (EnvironmentFrame) _itable;
						if ( ef.isVerticalView() )
							ef.swapToHorizontalView();
						else
							ef.swapToVerticalView();
						refreshMenus();
					}
				}
			};
			
			tablePopupMenuListener = new TablePopupMenuListener(this, _tablePopupMenu);
			JMenu m = _itable.getApplet().getMenuEditTable();
			tablePopupEditMenuListener = new TablePopupMenuListener(this, m.getPopupMenu());
			if ((_isPromotionFilter || _isApplyChangesFilter)
					&& (!_itable.getViewMode().equals("only"))) {
				_promotionProject = _itable.getTree().getPromotionTableProject();
			}
			buildTablePopupMenu();
			_tableHeaderPopupMenu = buildTableHeaderPopupMenu();
			buildMenuEditTable();

			_tableHeaderMouseListener = new TableHeaderMouseListener(this);
			getTableHeader().addMouseListener(_tableHeaderMouseListener);
			// T0114 - add mouse motion listener
			getTableHeader().addMouseMotionListener(_tableHeaderMouseListener);
			add(_tablePopupMenu);
			add(_tableHeaderPopupMenu);
			_tableMouseListener = new TablePopupTrigger(this);
			addMouseListener(_tableMouseListener);
			addMouseMotionListener(_tableMouseListener);
			addScrollPaneMouseListener();

			_subset = _itable.getTree().getSelectedTableSubset();
			_companyCode = _itable.getTree().getSelectedTableCompanyCode();
			_productPrefix = _itable.getTree().getSelectedTableProductPrefix();

			_flavor = new DataFlavor(TableData.createMimeType(_name,
					_productPrefix), TableData
					.createHumanPresentableName(_name));
			_initDone = true;

			// TableColumnModel _colModel = getColumnModel();
			// TableColumn c = _colModel.getColumn(_colModel.getColumnCount() -
			// 1);
			
			if ( _validProject )
				enableEditing();

			this.updateUI();

		} catch (DataException e) {
			e.setTableName(_name);
			throw e;
		}
	}

	public void addScrollPaneMouseListener() {
		_itable.getTableScrollPane().addMouseListener(_tableMouseListener);
	}

	public void removeScrollPaneMouseListener() {
		_itable.getTableScrollPane().removeMouseListener(_tableMouseListener);
	}

	protected void parseTableDesriptor(BufferedReader br) throws Exception {

		int start, end;
		String line;

		try {
			line = br.readLine();
			// WARNING - never use CR/LF streams with this method
			_descriptors.append(line + "\n");

			_lines++;

			// if (_log != null) {
			// _log.write(
			// CscTableConstants.LOG_INDEX,
			// "table descriptor: " + debugString(line, _delim, '#'));
			// }

			end = line.indexOf(_delim);
			_attributes = Integer.parseInt(line.substring(0, end));
			start = ++end;

			end = line.indexOf(_delim, start);
			_columns = Short.parseShort(line.substring(start, end));

			start = ++end;

			end = line.indexOf(_delim, start);
			_name = line.substring(start, end);
			start = ++end;

			_id = line.substring(start);

			_log.debug("table: " + _name + " (id = " + _id + ", " + _columns
					+ " cols) attributes(" + attrString(_attributes) + ")");

		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}
	}

	// paging ,yet to decide the parameters to be passed
	// probably next previous
	// eg: 0 0 - 0 for we have some more rows before and after
	private void parsePagingInfo(BufferedReader br) throws Exception {

		int start, end;
		String line;

		try {
			line = br.readLine();
			// WARNING - never use CR/LF streams with this method
			_descriptors.append(line + "\n");
			_lines++;

			// if (_log != null) {
			// _log.write(
			// CscTableConstants.LOG_INDEX,
			// "Paging: " + debugString(line, _delim, '#'));
			// }

			end = line.indexOf(_delim);

			pagingMode = line.substring(0, end);

			String locator = null;

			start = ++end;
			end = line.indexOf(_delim, start);
			locator = line.substring(start, end);

			start = ++end;
			end = line.indexOf(_delim, start);
			firstKey = line.substring(start, end);

			start = ++end;
			end = line.indexOf(_delim, start);
			lastKey = line.substring(start, end);

			start = ++end;
			end = line.indexOf(_delim, start);
			String pagingNext = line.substring(start, end);

			if (pagingMode.equalsIgnoreCase("next")
					|| pagingMode.equals("null")) {
				if (pagingNext.equals(Constants.PAGING_NEXT)) {
					_itable.enableNextButton(true);
				} else {
					_itable.enableNextButton(false);
				}
			}
			
			// TT wmA SPR 4329 - look for previous in locator case
			if (pagingMode.equalsIgnoreCase("previous")
					|| locator.equals(Constants.LOCATE) ) {
				String pagingPrev = line.substring(end + 1);

				if (pagingPrev.equals(Constants.PAGING_PREV)) {
					_itable.enablePreviousButton(true);
				} else {
					_itable.enablePreviousButton(false);
				}
			}

			if (_itable.getEnvFrame().isPreviousButtonEnabled())
				previousButtonInitiallyEnabled = true;
			else
				previousButtonInitiallyEnabled = false;
			// TT wmA SPR 4329 - don't auto-enable previous in locator case
			//if (locator.equals(Constants.LOCATE))
			//	_itable.enablePreviousButton(true);

		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}
	}

	// ///////////

	protected void parseColumnDesriptors(BufferedReader br) throws Exception {

		try {
			SpecialHandling sh = SpecialHandling.getInstance();

			_rulesMgr = new RulesMgr(_name);
			ImageIcon errorIcon = ImageLoader.ERROR_ICON;

			_cols = new CscColumn[_columns];

			for (int i = 0; i < _columns; i++) {
				String line = br.readLine();
				// WARNING - never use CR/LF streams with this method
				_descriptors.append(line + "\n");
				switch (getColumnDescriptorType(line)) {

					case java.sql.Types.CHAR:
					case java.sql.Types.LONGVARCHAR:
						CscStringColumn scol = new CscStringColumn(i, this,
								line, _delim, _sqlTypes, _filter, _rulesMgr,
								errorIcon);

						_cols[i] = scol;

						// boolean convertAsterisksToHighValues = sh
						// .convertAsterisksToHighValues(_name,
						// getColumnDescriptorName(line));

						// scol
						// .setConvertAsterisksToHighValues(convertAsterisksToHighValues);
						break;
					case java.sql.Types.DATE:
						CscDateColumn dcol = new CscDateColumn(i, this, line,
								_delim, _sqlTypes, _filter, _rulesMgr,
								errorIcon);

						_cols[i] = dcol;

						boolean useYYYY_MM_DD = sh.useYYYY_MM_DD(ClientConfig.getInstance().isCompDesigner(),_name,
								getColumnDescriptorName(line));

						dcol.setUseYYYY_MM_DD(useYYYY_MM_DD);
						break;
					case java.sql.Types.DECIMAL:
						_cols[i] = new CscDoubleColumn(i, this, line, _delim,
								_sqlTypes, _filter, _rulesMgr, errorIcon);
						break;
					case java.sql.Types.DOUBLE:
						_cols[i] = new CscDoubleColumn(i, this, line, _delim,
								_sqlTypes, _filter, _rulesMgr, errorIcon);
						break;
					case java.sql.Types.INTEGER:
						_cols[i] = new CscIntegerColumn(i, this, line, _delim,
								_sqlTypes, _filter, _rulesMgr, errorIcon);
						break;
					case java.sql.Types.BIGINT:
						_cols[i] = new CscLongColumn(i, this, line, _delim,
								_sqlTypes, _filter, _rulesMgr, errorIcon);
						break;
					case java.sql.Types.BINARY:
						_cols[i] = new CscBooleanColumn(i, this, line, _delim,
								_sqlTypes, _filter, _rulesMgr, errorIcon);
						break;
				}
			}

			// _displayCols holds columns in the order we want them displayed.
			// If display indicees in _cols completely specify an order of
			// 1->N, then use that display order. Else, use DB order.
			_displayCols = new CscColumn[_columns];
			int d, c;
			// for all column indicees (1->N)
			for (d = 0; d < _columns; d++) {
				// see if any column has this display index
				for (c = 0; c < _columns; c++) {
					if (_cols[c].getDisplayIndex() == (d + 1)) {
						_displayCols[d] = _cols[c];
						break;
					}
				}
				if (c >= _columns)
					break; // no match
			}
			if (d < _columns) {
				// bad display indexes, use DB order
				for (d = 0; d < _columns; d++) {
					_displayCols[d] = _cols[d];
				}
			}

		} catch (Exception e) {

			_log.error(e.getMessage(), e);

			throw e;
		}
	}

	private String getColumnDescriptorName(String line) {

		int start, end;
		String name;

		// bypass attributes
		end = line.indexOf(_delim);
		start = ++end;

		// bypass ddl name
		end = line.indexOf(_delim, start);
		name = line.substring(start, end);

		_log.debug("getColumnDescriptorName: " + name);

		return name;
	}

	private short getColumnDescriptorType(String line) {

		int start, end;
		String type;

		// bypass attributes
		end = line.indexOf(_delim);
		start = ++end;

		// bypass ddl name
		end = line.indexOf(_delim, start);
		start = ++end;

		// bypass display name
		end = line.indexOf(_delim, start);
		start = ++end;

		// bypass display index
		end = line.indexOf(_delim, start);
		start = ++end;

		// ENH961 - bypass pointer table and variation
		// bypass pointer table name
		end = line.indexOf(_delim, start);
		start = ++end;

		// bypass pointer variation
		end = line.indexOf(_delim, start);
		start = ++end;

		// now get java sql type
		end = line.indexOf(_delim, start);
		type = line.substring(start, end);

		_log.debug("getColumnDescriptorType: '" + type + "'");

		return _sqlTypes.get(type.toUpperCase()).shortValue();
	}

	protected DefaultTableColumnModel buildColumnModel() throws Exception {

		DefaultTableColumnModel model = null;
		CscTableHeaderRenderer cscTblHdrRndr = null;

		try {
			model = new DefaultTableColumnModel();
			cscTblHdrRndr = new CscTableHeaderRenderer();
			cscTblHdrRndr.setMultilineHeader(_multilineHeader);
			for (int i = 0; i < _columns; i++) {
				// CscColumn col = _cols[i];
				CscColumn col = _displayCols[i];
				// add the column if it's not hidden
				// also, if we just want keys, then only add key columns
				if (!col.isHidden() && (!_keyColumnsOnly || col.isKey())) {
					model.addColumn(col);
					col.setHeaderRenderer(cscTblHdrRndr);
					if (col.isKey()) {
						col.setHeaderValue(new TextAndIcon(getColumnName(i),
								MetalIconFactory.getTreeControlIcon(false)));
					} else {
						col.setHeaderValue(getColumnName(i));
					}
				}
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}

		return model;
	}

	public void buildTablePopupMenu() {
		_tablePopupMenu.removeAll();
		_tablePopupMenu.removePopupMenuListener(tablePopupMenuListener);		
		buildTableMenu(_tablePopupMenu);
		_tablePopupMenu.addPopupMenuListener(tablePopupMenuListener);		
	}

	private JPopupMenu buildTableHeaderPopupMenu() {
		JPopupMenu m = new JPopupMenu();
		m.add(_itable.getAction(AppletConstants.BPC_REPLACE));
		// ENH885 - popup listener not required for header.
		// 		Should not be the same listener as normal table anyway.
		//m.addPopupMenuListener(new TablePopupMenuListener(this));

		return m;
	}

	private static void createSqlTypeMap() {

		_sqlTypes = new Hashtable<String, Integer>(7);
		_sqlTypes.put("BINARY", new Integer(java.sql.Types.BINARY));
		_sqlTypes.put("CHAR", new Integer(java.sql.Types.CHAR));
		_sqlTypes.put("LONGVARCHAR", new Integer(java.sql.Types.LONGVARCHAR));
		_sqlTypes.put("DATE", new Integer(java.sql.Types.DATE));
		_sqlTypes.put("DOUBLE", new Integer(java.sql.Types.DOUBLE));
		_sqlTypes.put("INTEGER", new Integer(java.sql.Types.INTEGER));
		_sqlTypes.put("BIGINT", new Integer(java.sql.Types.BIGINT));
		_sqlTypes.put("DECIMAL", new Integer(java.sql.Types.DECIMAL));
	}

	// start rpy 04/12/2002 9:55:49 AM spr 2270

	/**
	 * Method getCscModel
	 * 
	 * @return
	 */

	public CscTableModel getCscModel() {
		return _model;
	}

	public String getRowData(int rowIdx) throws Exception {
		
		if (!_initDone)
			return null;

		StringBuffer rowData = new StringBuffer();
		
		String[] desc = _descriptors.toString().split("\n");
		rowData.append(desc[0]).append("\n").append(desc[1]).append("\n");
		for (int i=2;i<desc.length;i++)
			parseLocateDescriptors(desc[i],rowData);
		
			
		rowData.append("0");
		rowData.append(_delim);

		ICscCloneable cellContents;
		String dbString;

		Row row = _model.getRow(rowIdx);
		int colCount = row.getColumnCount();
		for (int i = 0; i < colCount; i++) {
			cellContents = row.getColumn(i);
			if (cellContents instanceof CscDate)
				dbString = ((CscDate) cellContents)
						.toDBString(false, getName());
			else
				dbString = ((BaseObject) cellContents).toDBString(false);

			rowData.append(dbString);
			rowData.append(_delim);
		}

		rowData.append(row.getOldConcatKey());
		rowData.append(_delim);
		rowData.append(row.getOldData());
		rowData.append("\n");
		return rowData.toString();
	}

	/**
	 * Self-contained mode may be enabled in order for this object to be used in
	 * isolation from other components, i.e. if changes typed by user are not to
	 * result in actions taken by other components. One application of
	 * self-contained mode is the Locator dialog, where an instance of CscTable
	 * is used to identify key information, but data changes in that instance
	 * are not to be translated into changes in the corresponding database
	 * table.
	 */
	public void enableSelfContainedMode() {
		_isSelfContained = true;
		_attributes &= ~CscTableConstants.ATTR_READ_ONLY;
		_validProject = true;
		// TT wmA SPR 6327 - don't enable copy/paste/insert/delete
		//enableEditing();
		//if (_isEntireTableFilter) {
			for (int i = 0; i < _cols.length; i++) {
				if (!_cols[i]._name.equals("COMPANY_CODE")) {
					_cols[i]._attributes &= ~CscTableConstants.ATTR_READ_ONLY;
				}
			}
		//}
	}

	public boolean isSelfContained() {
		return _isSelfContained;
	}

	public String getPagingMode() {
		return pagingMode;
	}

	public String getFirstKey() {
		return firstKey;
	}

	public String getLastKey() {
		return lastKey;
	}

	public boolean isPreviousButtonInitiallyEnabled() {
		return previousButtonInitiallyEnabled;
	}

	public ICscTable getItable() {
		return _itable;
	}

	/**
	 * @return
	 */
	public String getFirstPagingKey() {
		return firstPagingKey;
	}

	/**
	 * @return
	 */
	public String getLastPagingKey() {
		return lastPagingKey;
	}

	/**
	 * @param string
	 */
	public void setFirstPagingKey(String string) {
		firstPagingKey = string;
	}

	/**
	 * @param string
	 */
	public void setLastPagingKey(String string) {
		lastPagingKey = string;
	}

	public boolean useDBColNames() {
		// keep at the frame level
		if (_itable instanceof EnvironmentFrame)
			return ((EnvironmentFrame) _itable).useDBColNames();
		return false;
	}

	public void setUseDBColNames(boolean use) {
		// keep at the frame level
		if (_itable instanceof EnvironmentFrame)
			((EnvironmentFrame) _itable).setUseDBColNames(use);

		refreshMenus();
		
		try {
			setColumnModel(buildColumnModel());
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	public boolean getMultilineHeader() {
		return _multilineHeader;
	}

	public void setMultilineHeader(boolean multi) {
		_multilineHeader = multi;
	}

	public boolean getKeyColumnsOnly() {
		return _keyColumnsOnly;
	}

	public void setKeyColumnsOnly(boolean b) {
		_keyColumnsOnly = b;

		try {
			setColumnModel(buildColumnModel());
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	public void buildMenuEditTable() {
		if ( isSelfContained() )
			return;
		JMenu m = _itable.getApplet().getMenuEditTable();
		m.removeAll();
		JPopupMenu editMenu = m.getPopupMenu();
		editMenu.removePopupMenuListener(tablePopupEditMenuListener);		
		buildTableMenu(m.getPopupMenu());
		editMenu.addPopupMenuListener(tablePopupEditMenuListener);		
	}

	public void cleanupMenuEditTable() {
		JMenu m = _itable.getApplet().getMenuEditTable();
		m.removeAll();
		JPopupMenu editMenu = m.getPopupMenu();
		editMenu.removePopupMenuListener(tablePopupEditMenuListener);		
	}

	// WMA TT SPR# 283 - Enable/Disable locator action correctly.
	public void buildTableMenu(JPopupMenu m) {
		if ((_isPromotionFilter || _isApplyChangesFilter)
				&& (!_itable.getViewMode().equals("only"))) {
			if(!isVerticalViewSelected()){
				// enable exclude rows conditionally
				boolean enable = hasSelection() && !_tree.hasInquiryNode();
				_itable.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_TABLEROWS, enable);
				m.add(_itable.getAction(AppletConstants.BPC_EXCLUDE_TABLEROWS));
				m.addSeparator();
			}
		}
		else{
			if(!isVerticalViewSelected()){
				m.add(_itable.getAction(AppletConstants.BPC_COPY_TABLE));
				m.add(_itable.getAction(AppletConstants.BPC_PASTE_TABLE));
				m.addSeparator();
			}		
			m.add(_itable.getAction(AppletConstants.BPC_INSERT_ROW_AT_END));
			m.add(_itable.getAction(AppletConstants.BPC_DELETE_ROW));
			m.addSeparator();
		}
		
		m.add(_itable.getAction(AppletConstants.BPC_LOCATOR));
		
		JMenuItem item = new JCheckBoxMenuItem(SHOW_DB2_COL_STRING, useDBColNames());
		item.addItemListener(_showDBColsItemListener);
		m.add(item);
		
		item = new JCheckBoxMenuItem(VERTICAL_VIEW_STRING, isVerticalViewSelected());
		item.addItemListener(_verticalViewItemListener);
		m.add(item);
	}
	
	public void refreshMenus(){
		buildTablePopupMenu();
		buildMenuEditTable();
	}
	
	private void parseLocateDescriptors(String line,StringBuffer sb) throws Exception {

		int start, end;
		
		end = line.indexOf(_delim);
		int lattributes = Integer.parseInt(line.substring(0, end));
		start = ++end;
		
		lattributes &= ~CscTableConstants.ATTR_HAS_VALUES;
		lattributes &= ~CscTableConstants.ATTR_IS_BOUNDED;
		lattributes &= ~CscTableConstants.ATTR_REQUIRED;
				
		sb.append(lattributes).append(_delim);
		
		end = line.indexOf(_delim, start);
		String lname = line.substring(start, end);
		sb.append(lname).append(_delim);
		start = ++end;
		
//		if (lname.equalsIgnoreCase("COMPANY_CODE")){
//			if ((lattributes & CscTableConstants.ATTR_READ_ONLY) == 0)
//				lattributes =+ CscTableConstants.ATTR_READ_ONLY;
//		}
//		else{
//			if ((lattributes & CscTableConstants.ATTR_READ_ONLY) != 0)
//				lattributes &= ~CscTableConstants.ATTR_READ_ONLY;
//		}
			
				
		end = line.indexOf(_delim, start);
		sb.append(line.substring(start, end)).append(_delim);
		start = ++end;
		
		
		end = line.indexOf(_delim, start);
		sb.append(line.substring(start, end)).append(_delim);
		start = ++end;
		
		end = line.indexOf(_delim, start);
		sb.append(line.substring(start, end)).append(_delim);
		start = ++end;
		
		end = line.indexOf(_delim, start);
		sb.append(line.substring(start, end)).append(_delim);
		start = ++end;
						
		end = line.indexOf(_delim, start);
		String ljavaSqlType = line.substring(start, end);
		start = ++end;
		
		sb.append(ljavaSqlType).append(_delim);
		
		int ltype = _sqlTypes.get(ljavaSqlType).intValue();
					
		end = line.indexOf(_delim, start);
		
		if (end != -1) {
			sb.append(line.substring(start, end)).append(_delim);
			start = ++end;
		} else {
			sb.append(line.substring(start)).append(_delim);
		}
		

		if (end == -1) {
			return;
		}
		
		if (ltype == java.sql.Types.DOUBLE) {
			end = line.indexOf(_delim, start);
		
			if (end != -1) {
				sb.append(line.substring(start, end)).append(_delim);
				start = ++end;
			} else {
				sb.append(line.substring(start)).append(_delim);
			}
		
			if (end == -1) {
				return;
			}
		}
		
		if ((lattributes & CscTableConstants.ATTR_HAS_HELP_URL) != 0) {
			end = line.indexOf(_delim, start);
		
			if (end != -1) {
				sb.append(line.substring(start, end));
				
				start = ++end;
			} else {
				sb.append(line.substring(start));
				
			}
		}
		
		sb.append("\n");
		
	}
	
	/** used to build grid to take plan key values */
	public DefaultTableColumnModel buildColumnModelForPlanKey() throws Exception {

		DefaultTableColumnModel model = null;
		CscTableHeaderRenderer cscTblHdrRndr = null;

		try {
			model = new DefaultTableColumnModel();
			cscTblHdrRndr = new CscTableHeaderRenderer();
			cscTblHdrRndr.setMultilineHeader(_multilineHeader);
			for (int i = 0; i < _columns; i++) {
				CscColumn col = _displayCols[i];
	
				if (!col.getName().startsWith("TABLE_PTR_")){
					model.addColumn(col);
					col.setHeaderRenderer(cscTblHdrRndr);
					if (col.isKey()) {
						col.setHeaderValue(new TextAndIcon(getColumnName(i),
								MetalIconFactory.getTreeControlIcon(false)));
					} else {
						col.setHeaderValue(getColumnName(i));
					}
				}
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}

		return model;
	}

}
