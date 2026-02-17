/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import java.awt.KeyboardFocusManager;
import java.awt.Toolkit;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

import javax.swing.AbstractCellEditor;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.event.UndoableEditListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.undo.CannotUndoException;
import javax.swing.undo.UndoManager;
import javax.swing.undo.UndoableEditSupport;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.mdi.EntireTableFilter;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;

/* Modifications: CCCV-D987, ENH885, ENH961 */

/**
 * Class VerticalTable - A table, tightly coupled with another "main" table,
 * which is used to display one row of the main table at a time in vertical
 * orientation. Changes to the vertical table are made directly upon the main
 * table model.
 */

public class VerticalTable extends JTable implements PropertyChangeListener,
		VetoableChangeListener, PopupMenuListener, TableModelListener {

	private static SpecialHandling _sh = SpecialHandling.getInstance();

	private CscTable _mainTable;

	private CscTableModel _mainModel;

	private int _mainRow;

	protected short _columns;

	protected int _attributes;

	protected volatile boolean _validProject;

	protected boolean _initDone;

	protected String _project;

	protected String _filter;

	private static Log _log = PWClientLogManager.getLog();

	// protected CscColumn _cols[];
	protected CscColumn _displayCols[];

	private TableColumn _col = null;

	protected UndoableEditSupport _undoSupport;

	protected UndoManager _undoMgr;

	protected BooleanChangeSupport _bcs;

	protected CscTree _tree;

	protected VerticalTableModel _model;

	protected ICscTable _itable;

	protected JPopupMenu _tablePopupMenu;

	protected VerticalTablePopupTrigger _tableMouseListener;

	protected TableHeaderMouseListener _tableHeaderMouseListener;

	protected boolean _isEntireTableFilter;

	protected boolean _isPromotionFilter;

	protected boolean _isApplyChangesFilter;

	protected boolean _isSelfContained = false;
	
	private JPopupMenu m;

	/**
	 * Constructor VerticalTable
	 * 
	 * @param input
	 * @param delim
	 * @param itable
	 * @throws Exception
	 */

	public VerticalTable(CscTable mainTable, int mainRow, ICscTable itable)
			throws Exception {

		super();

		_mainTable = mainTable;
		_mainModel = _mainTable.getCscModel();
		_mainRow = mainRow;
		_itable = itable;
		_bcs = _itable.getBooleanChangeSupport();
		_filter = _itable.getFilterType();
		_tree = _itable.getTree();
		_isEntireTableFilter = _filter.equals(EntireTableFilter.FILTER_TYPE);
		_isPromotionFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.PROMOTION);
		_isApplyChangesFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES);

		setRowHeight(20);

		init();
	}

	private void init() throws Exception {

		try {
			setProjectFlag();

			setAutoCreateColumnsFromModel(false);
			setModel(new VerticalTableModel(this, _mainTable, _mainRow));

			setColumnModel(buildColumnModel());
			_model = (VerticalTableModel) getModel();

			setRowSelectionAllowed(true);

			setColumnSelectionAllowed(false);
			getTableHeader().setReorderingAllowed(false);
			setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

			_tablePopupMenu = buildTablePopupMenu();

			/*
			 * _tableHeaderMouseListener = new TableHeaderMouseListener(this);
			 * getTableHeader().addMouseListener(_tableHeaderMouseListener);
			 */
			add(_tablePopupMenu);
			_tableMouseListener = new VerticalTablePopupTrigger(this);
			addMouseListener(_tableMouseListener);
			addMouseMotionListener(_tableMouseListener);
			addScrollPaneMouseListener();

			// get notified when main model changes
			_mainModel.addTableModelListener(this);

			_initDone = true;

			this.updateUI();

		} catch (DataException e) {
			e.setTableName(getName());
			throw e;
		}
	}
	
	public void refreshMenus(){
		_tablePopupMenu = buildTablePopupMenu();
		getMainTable().refreshMenus();
	}

	public void addScrollPaneMouseListener() {
		_itable.getTableScrollPane().addMouseListener(_tableMouseListener);
	}

	public void removeScrollPaneMouseListener() {
		_itable.getTableScrollPane().removeMouseListener(_tableMouseListener);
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
		getTableHeader().removeMouseListener(_tableHeaderMouseListener);
		removeMouseMotionListener(_tableMouseListener);
		removeMouseListener(_tableMouseListener);
		remove(_tablePopupMenu);
		_mainModel.removeTableModelListener(this);
		_tree = null;
		_model = null;
		_bcs = null;
		_displayCols = null;
		_itable = null;
	}

	/**
	 * Method getName
	 * 
	 * @return
	 */

	public String getName() {
		if (_mainTable != null)
			return _mainTable.getName();
		return "";
	}

	/**
	 * Method isCellEditable
	 * 
	 * @param row
	 * @param col
	 * @return
	 */

	public boolean isCellEditable(int row, int col) {
		if (_mainTable != null) {
			// my row is main model's column
			return _mainTable.isCellEditable(_mainRow, row);
		}
		return false;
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

		_log.debug("table selection changed");

	}

	protected void setProjectFlag() {

		String s = _itable.getProject();

		if ((s != null) && !s.equals("")) {
			_validProject = true;
		}
	}

	public boolean isReadOnly() {
		if (_mainTable != null)
			return _mainTable.isReadOnly();
		return true;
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

		if (!isReadOnly() && !_sh.isSystemMaintained(getName())) {
			if (_initDone) {
				if (!_sh.isProhibitDeleteTable(getName())) {
					_bcs.fireBooleanChange(this,
							AppletConstants.BPC_DELETE_ROW, true);
				}
				_bcs.fireBooleanChange(this,
						AppletConstants.BPC_INSERT_ROW_AT_END, true);
			}
		}
	}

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

		// super.removeEditor();
		if (forceTableFocus)
			requestFocus();
	}

	protected DefaultTableColumnModel buildColumnModel() throws Exception {

		DefaultTableColumnModel model = null;

		try {
			// column model is simply a single column with our own header
			// renderer
			model = new DefaultTableColumnModel();
			_col = new TableColumn(0, 200);
			_col.setHeaderRenderer(new VerticalTableHeaderRenderer());
			model.addColumn(_col);
			setColumnHeader();
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}

		return model;
	}

	/*
	 * Create column header text. Includes a prepended "change indicator" used
	 * by the renderer to color the header.
	 */
	private void setColumnHeader() {

		Row row = _mainModel.getRow(_mainRow);

		// add change indicator for renderer
		if (_mainTable.isSelfContained()) {
			// special case the locator vertical table
			_col.setHeaderValue("Values");
		} else {
			_col.setHeaderValue(row);
		}

		getTableHeader().repaint();
	}

	private JPopupMenu buildTablePopupMenu() {

		m = new JPopupMenu();
		JMenuItem menuItem;

		if (!(_isApplyChangesFilter || _isPromotionFilter)) {
			m.add(_itable.getAction(AppletConstants.BPC_INSERT_ROW_AT_END));
			m.add(_itable.getAction(AppletConstants.BPC_DELETE_ROW));
			m.addSeparator();
		}
		// TT wmA SPR 6162 - Always add locator 
		menuItem = m.add(_itable.getAction(AppletConstants.BPC_LOCATOR));
		
		JMenuItem item = new JCheckBoxMenuItem("Show DB2 Column Names",
				useDBColNames());
		item.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				setUseDBColNames((e.getStateChange() == ItemEvent.SELECTED));
				refreshMenus();
			}
		});
		m.add(item);

		item = new JCheckBoxMenuItem("Vertical View", true);
		item.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (_itable instanceof EnvironmentFrame){
					((EnvironmentFrame) _itable).swapToHorizontalView();
					_mainTable.refreshMenus();
				}
			}
		});
		m.add(item);

		// ENH885 - add popup listener to show where used menu item
		m.addPopupMenuListener(new TablePopupMenuListener(this,m));

		return m;
	}
	
	public JPopupMenu getTablePopupMenu(){
		return m;
	}

	public boolean useDBColNames() {
		// keep at the frame level
		if (_itable instanceof EnvironmentFrame)
			return ((EnvironmentFrame) _itable).useDBColNames();
		return false;
	}

	public void setUseDBColNames(boolean use) {
		_mainTable.setUseDBColNames(use);
		refreshMenus();
		if (_itable instanceof EnvironmentFrame)
			((EnvironmentFrame) _itable).rebuildVertRowHeader();
	}

	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

		if (isReadOnly()) {
			enableEditing();
		} else {
			disableEditing();
		}
	}

	public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
	}

	public void popupMenuCanceled(PopupMenuEvent e) {
	}

	// steal our renderers and editors from the main table
	public TableCellRenderer getCellRenderer(int row, int column) {
		if (_mainTable != null)
			return _mainTable.getCellRenderer(_mainRow, row);
		return null;
	}

	public TableCellEditor getCellEditor(int row, int column) {
		if (_mainTable != null)
			return _mainTable.getCellEditor(_mainRow, row);
		return null;
	}

	public CscTable getMainTable() {
		return _mainTable;
	}

	public int getMainRow() {
		return _mainRow;
	}

	public void setMainRow(int row) {
		_mainRow = row;
		_model.setMainRow(row);
		setColumnHeader();
	}

	public void tableChanged(TableModelEvent e) {
		if (e.getSource() == _mainModel) {
			// main model changed
			setColumnHeader();
		} else {
			super.tableChanged(e);
		}
	}
}
