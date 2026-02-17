/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.dnd.*;
import java.awt.event.*;
import java.beans.*;
import java.io.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.*;
import javax.swing.undo.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.*;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.tree.dnd.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.*;
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * Class CscTree
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH761, T0103, ENH961, WMABASEIXI-2189, WMABASEIXI-160, WMABASEIXI-3671 */
// ENH961 - replace _parent.getCurrentFrame() with _itree.getEnvFrame()

public final class CscTree extends JTree implements ClipboardOwner,
		PropertyChangeListener, VetoableChangeListener, TreeSelectionListener,
		Autoscroll, TreeWillExpandListener, IHttpCommReader, MouseListener,
		KeyListener {

	public static final String TABLE25 = "025";

	public static final String TABLE26 = "026";

	public static final String TABLE60 = "060";

	private static Insets _defaultScrollInsets = new Insets(8, 8, 8, 8);

	private volatile boolean _validProject;

	private boolean _dndEnabled;

	private int _lines;

	private char _delim;

	private String _filter;

	private EnvironmentElement _env;

	private ICscTree _itree;

	private Clipboard _clipboard;

	private BufferedReader _br;

	private static Log _log = PWClientLogManager.getLog();

	private UndoManager _undoMgr;

	private UndoableEditSupport _undoSupport;

	private TreePopupTrigger _treeMouseListener;

	private TreePopupMenuListener _popupMenuListener;

	private JPopupMenu _treePopupMenu;

	private ProductWizardApplet _parent;

	private HttpComm _httpComm;

	private CscTreeNode _rootNode;

	private CscTreeNode _pushback;

	private BooleanChangeSupport _bcs;

	private CscTreeDropTarget _dropTarget;

	private CscTreeDragSource _dragSource;

	private JScrollPane _scrollPane;

	private Insets _scrollInsets = _defaultScrollInsets;

	private WaitCursor _waitCursor;

	private boolean _enableImport;

	private boolean _enableExport;

	private boolean _enableT025XImport;

	private boolean _enableT026XImport;

	private boolean _enableT060XImport;

	private int _behavior = Integer.MIN_VALUE;

	private boolean _isEntireTableFilter;

	private boolean _isPromotionFilter;

	private boolean _isApplyChangesFilter;

	private boolean _isClipOk;

	private boolean _isCommonNodeFlag;

	private boolean isDnDenabled = true;

	private boolean isTreeDirty = false;

	private boolean isLockNode = false;

	private CscSwingWorker worker;

	private CscTable table = null;

	private boolean showTableidSubset = false;
	private boolean autoExpanding = false;

	/**
	 * Constructor CscTree
	 * 
	 * @param input
	 * @param delim
	 * @param itree
	 * @throws Exception
	 */

	public CscTree(StringBuffer input, char delim, ICscTree itree)
			throws Exception {

		super((TreeModel) null);

		try {
			_delim = delim;
			_itree = itree;
			_env = _itree.getEnvironmentElement();
			_parent = _itree.getApplet();
			_waitCursor = _itree.getWaitCursor();
			_httpComm = _itree.getHttpComm();
			_clipboard = _itree.getClipboard();
			_bcs = _itree.getBooleanChangeSupport();
			_scrollPane = _itree.getTreeScrollPane();

			_filter = _itree.getFilterType();
			_isEntireTableFilter = _filter
					.equals(EntireTableFilter.FILTER_TYPE);
			_isPromotionFilter = _filter
					.equalsIgnoreCase(EnvironmentFrame.PROMOTION);
			_isApplyChangesFilter = _filter
					.equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES);

			addMouseListener(this);
			addKeyListener(this);

			// _undoSupport = new UndoableEditSupport( this );
			// _undoMgr = new UndoManager();
			// addUndoableEditListener ( _undoMgr );

			setRootVisible(false);
			getSelectionModel().setSelectionMode(
					TreeSelectionModel.SINGLE_TREE_SELECTION);

			_br = new BufferedReader(new StringReader(input.toString()));

			_rootNode = getNextTreeNode();

			CscTreeModel treeModel = new CscTreeModel(_rootNode);

			processTreeNode(_rootNode);
			setModel(treeModel);

			setEditable(false);
			setCellRenderer(new CscTreeCellRenderer());

			if (!_isEntireTableFilter) {
				if (_isPromotionFilter || _isApplyChangesFilter) {
					_treePopupMenu = buildPromotionTreePopupMenu();
				} else {
					_treePopupMenu = buildTreePopupMenu();
				}

				add(_treePopupMenu);
				_treeMouseListener = new TreePopupTrigger(this);
				addMouseListener(_treeMouseListener);
			}

			addTreeSelectionListener(this);
			addTreeWillExpandListener(this);

			if (!_isEntireTableFilter) {
				_dndEnabled = true;
				_dropTarget = new CscTreeDropTarget(this,
						DnDConstants.ACTION_COPY_OR_MOVE
								| DnDConstants.ACTION_LINK, !hasValidProject());
				_dragSource = new CscTreeDragSource(this,
						DnDConstants.ACTION_COPY_OR_MOVE
								| DnDConstants.ACTION_LINK, isDnDenabled);
			}

			ToolTipManager.sharedInstance().registerComponent(this);
		} finally {
			if (_br != null) {
				_br.close();
			}
		}
	}

	/**
	 * Constructor CscTree
	 * 
	 * @param delim
	 * @param itree
	 * @throws Exception
	 */

	public CscTree(char delim, ICscTree itree) throws Exception {

		super((TreeModel) null);

		_delim = delim;
		_itree = itree;
		_env = _itree.getEnvironmentElement();
		_parent = _itree.getApplet();
		_waitCursor = _itree.getWaitCursor();
		_httpComm = _itree.getHttpComm();
		_clipboard = _itree.getClipboard();
		_bcs = _itree.getBooleanChangeSupport();
		_scrollPane = _itree.getTreeScrollPane();

		_filter = _itree.getFilterType();
		_isEntireTableFilter = _filter.equals(EntireTableFilter.FILTER_TYPE);
		_isPromotionFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.PROMOTION);
		_isApplyChangesFilter = _filter
				.equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES);

		addMouseListener(this);
		addKeyListener(this);

		// _undoSupport = new UndoableEditSupport( this );
		// _undoMgr = new UndoManager();
		// addUndoableEditListener ( _undoMgr );

		setRootVisible(false);
		getSelectionModel().setSelectionMode(
				TreeSelectionModel.SINGLE_TREE_SELECTION);
	}

	/**
	 * Method read
	 * 
	 * @param br
	 * @return
	 * @throws Exception
	 */

	public int read(BufferedReader br) throws Exception {

		try {
			_br = br;

			_rootNode = getNextTreeNode();

			CscTreeModel treeModel = new CscTreeModel(_rootNode);

			processTreeNode(_rootNode);
			setModel(treeModel);

			setEditable(false);
			setCellRenderer(new CscTreeCellRenderer());

			if (!_isEntireTableFilter) {
				if (_isPromotionFilter || _isApplyChangesFilter) {
					_treePopupMenu = buildPromotionTreePopupMenu();
				} else {
					_treePopupMenu = buildTreePopupMenu();
				}

				add(_treePopupMenu);
				_treeMouseListener = new TreePopupTrigger(this);
				addMouseListener(_treeMouseListener);
			}

			addTreeSelectionListener(this);
			addTreeWillExpandListener(this);

			if (!_isEntireTableFilter) {
				_dndEnabled = true;
				_dropTarget = new CscTreeDropTarget(this,
						DnDConstants.ACTION_COPY_OR_MOVE
								| DnDConstants.ACTION_LINK, !hasValidProject());
				_dragSource = new CscTreeDragSource(this,
						DnDConstants.ACTION_COPY_OR_MOVE
								| DnDConstants.ACTION_LINK, isDnDenabled);
			}

			ToolTipManager.sharedInstance().registerComponent(this);
		} finally {
			if (_br!=null)
				_br.close();
			_br = null;
		}

		return _lines;
	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		if (_treePopupMenu != null) {
			_treePopupMenu.removePopupMenuListener(_popupMenuListener);
			_popupMenuListener = null;
			remove(_treePopupMenu);
			_treePopupMenu = null;
		}

		if (_treeMouseListener != null) {
			removeMouseListener(_treeMouseListener);
			_treeMouseListener = null;
		}

		removeTreeSelectionListener(this);
		removeTreeWillExpandListener(this);

		if (_dropTarget != null) {
			_dropTarget.cleanup();
			_dropTarget = null;
		}

		if (_dragSource != null) {
			_dragSource.cleanup();
			_dragSource = null;
		}

		_env = null;
		_itree = null;
		_clipboard = null;
		_br = null;
		_parent = null;
		_httpComm = null;
		_rootNode = null;
		_pushback = null;
		_bcs = null;
		_scrollPane = null;
		_scrollInsets = null;
		_waitCursor = null;
		worker = null;

		ToolTipManager.sharedInstance().unregisterComponent(this);
		// removeUndoableEditListener( _undoMgr );
	}

	protected boolean isWithOutChanges() {

		boolean view = false;

		try {
			if (_itree.getViewMode().equals("without")) {
				view = true;
			}
		} catch (Exception ex) {
		}
		return view;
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
	 * Method getAppletParent
	 * 
	 * @return
	 */

	public ProductWizardApplet getAppletParent() {
		return _parent;
	}

	/**
	 * Method save
	 */

	public void save() {
	}

	/**
	 * Method getAutoscrollInsets
	 * 
	 * @return
	 */

	public Insets getAutoscrollInsets() {

		Rectangle r = getVisibleRect();
		Dimension size = getSize();

		Insets i = new Insets(r.y + _scrollInsets.top,
				r.x + _scrollInsets.left, size.height - r.y - r.height
						+ _scrollInsets.bottom, size.width - r.x - r.width
						+ _scrollInsets.right);

		return i;
	}

	/**
	 * Method setScrollInsets
	 * 
	 * @param i
	 */

	public void setScrollInsets(Insets i) {
		_scrollInsets = i;
	}

	/**
	 * Method getScrollInsets
	 * 
	 * @return
	 */

	public Insets getScrollInsets() {
		return _scrollInsets;
	}

	/**
	 * Method autoscroll
	 * 
	 * @param pt
	 */

	public void autoscroll(Point pt) {

		if (_scrollPane != null) {
			JScrollBar hBar = _scrollPane.getHorizontalScrollBar();
			JScrollBar vBar = _scrollPane.getVerticalScrollBar();
			Rectangle r = getVisibleRect();

			if (pt.x <= (r.x + _scrollInsets.left)) {
				// need to scroll left

				hBar.setValue(hBar.getValue() - hBar.getUnitIncrement(-1));
			}

			if (pt.y <= (r.y + _scrollInsets.top)) {
				// need to scroll up

				vBar.setValue(vBar.getValue() - vBar.getUnitIncrement(-1));
			}

			if (pt.x >= (r.x + r.width - _scrollInsets.right)) {
				// need to scroll right

				hBar.setValue(hBar.getValue() + hBar.getUnitIncrement(1));
			}

			if (pt.y >= (r.y + r.height - _scrollInsets.bottom)) {
				// need to scroll down

				vBar.setValue(vBar.getValue() + vBar.getUnitIncrement(1));
			}
		}
	}

	/**
	 * Method getClipBoardContents
	 * 
	 * @param flavor
	 * @return
	 */

	public Transferable getClipBoardContents(DataFlavor flavor) {

		Transferable t = _clipboard.getContents(this);

		if ((t != null) && t.isDataFlavorSupported(flavor)) {
			return t;
		}

		return null;
	}

	/**
	 * Method isDndEnabled
	 * 
	 * @return
	 */

	public boolean isDndEnabled() {
		return _dndEnabled;
	}

	/**
	 * Method isExportable
	 * 
	 * @return
	 */

	public boolean isExportable() {
		return _enableExport;
	}

	/**
	 * Method isImportable
	 * 
	 * @return
	 */

	public boolean isImportable() {
		return _enableImport;
	}

	/**
	 * Method isT025XImportable
	 * 
	 * @return
	 */

	public boolean isT025XImportable() {
		return _enableT025XImport;
	}

	/**
	 * Method isT026XImportable
	 * 
	 * @return
	 */

	public boolean isT026XImportable() {
		return _enableT026XImport;
	}

	/**
	 * Method isT060XImportable
	 * 
	 * @return
	 */

	public boolean isT060XImportable() {
		return _enableT060XImport;
	}

	/**
	 * Method isClipBoardDataOk
	 * 
	 * @return
	 */

	public boolean isClipBoardDataOk() {

		// Transferable t = _clipboard.getContents( this );
		// if( t == null )
		// return false;
		// 
		// DataFlavor flavors[] = DndRules.getAllDataFlavors();
		// 
		// for( int i=0; i < flavors.length ; i++ )
		// {
		// if( t.isDataFlavorSupported( flavors[i] ) ) // BUGBUG - need to see
		// if flavor on clipboard is ok for selected node
		// return true;
		// }

		return _isClipOk;
	}

	/**
	 * Method isReadOnly
	 * 
	 * @return
	 */

//	public boolean isReadOnly() {
//
//		boolean updatePermitted = _parent.getUser().isPermitted(
//				_env.getSchema(), getSelectedTableCompanyCode(),
//				PolicyConstants.UPDATE);
//
//		if (!updatePermitted || !_validProject) {
//			return true;
//		}
//
//		// if (_rootNode.isReadOnly() || !_validProject) {
//		// return true;
//		// }
//
//		return false;
//	}

	/**
	 * Method setDirtyTree
	 * 
	 * @param b
	 */

	public void setDirtyTree(boolean b) {
		isTreeDirty = b;
	}

	/**
	 * Method isDirty
	 * 
	 * @return
	 */

	public boolean isDirty() {
		return isTreeDirty;
	}

	/**
	 * Method hasSelection
	 * 
	 * @return
	 */

	public boolean hasSelection() {
		return getSelectionPath() != null;
	}

	/**
	 * Method getSelectedTableCompanyCode
	 * 
	 * @return
	 */

	public String getSelectedTableCompanyCode() {

		if (_isPromotionFilter || _isApplyChangesFilter) {
			return getPromotionTableCompanyCode();
		}

		String s = null;
		CscTreeNode node = getSelectedNode();

		if (node != null) {
			if (ClientConfig.getInstance().isCompDesigner())
				return node.getCompanyCode();

			if (node.isCompany()) {
				s = node.getCompanyCode();
			} else {
				CscTreeNode parent = node
						.getParentNode(CscTreeNode.NODE_COMPANY);

				if (parent != null)
					s = parent.getCompanyCode();
			}
		}

		return s;
	}

	/**
	 * Method getSelectedTableProductPrefix
	 * 
	 * @return
	 */

	public String getSelectedTableProductPrefix() {

		if (_isPromotionFilter || _isApplyChangesFilter) {
			return getPromotionTableProductPrefix();
		}

		String s = null;
		CscTreeNode node = getSelectedNode();

		if ((node != null) && (node.isTableSubset() || node.isOrphanTableSubset())) {
			CscTreeNode parent = (CscTreeNode) node.getParent();

			while (parent.getProductPrefix().trim().length() == 0) {
				parent = (CscTreeNode) parent.getParent();
			}
			s = parent.getProductPrefix();
		}

		return s;
	}

	/**
	 * Method getCscTreeDropTarget
	 * 
	 * @return
	 */

	public CscTreeDropTarget getCscTreeDropTarget() {
		return _dropTarget;
	}

	/**
	 * Method getSelectedTableSubset
	 * 
	 * @return
	 */

	public String getSelectedTableSubset() {

		String s = null;
		CscTreeNode node = getSelectedNode();

		if ((node != null) && (node.isTableSubset() || node.isOrphanTableSubset())) {
			s = node.getTableSubset();
		}

		return s;
	}

	/**
	 * Method getPromotionTableCompanyCode
	 * 
	 * @return
	 */

	public String getPromotionTableCompanyCode() {

		CscTreeNode companyNode = null;
		CscTreeNode node = getSelectedNode();

		if ((node != null) && (node.isTableSubset())) {
			CscTreeNode tableNode = (CscTreeNode) (node.getParent());
			CscTreeNode productNode = (CscTreeNode) (tableNode.getParent());

			companyNode = (CscTreeNode) (productNode.getParent());

		} else if ((node != null)) // && ( node.isAnyTable() ))
		{
			CscTreeNode productNode = (CscTreeNode) (node.getParent());

			companyNode = (CscTreeNode) (productNode.getParent());

		}
		return "" + companyNode;
	}

	/**
	 * Method getPromotionTableProductPrefix
	 * 
	 * @return
	 */

	public String getPromotionTableProductPrefix() {

		String s = null;
		CscTreeNode node = getSelectedNode();
		CscTreeNode productNode = null;

		if ((node != null) && (node.isTableSubset())) {
			CscTreeNode tableNode = (CscTreeNode) (node.getParent());

			productNode = (CscTreeNode) (tableNode.getParent());
		} else if ((node != null)) // && ( node.isAnyTable() ))
		{
			productNode = (CscTreeNode) (node.getParent());
		}
		// TT wmA SPR 6565 - use getProductPrefix()
		s = productNode.getProductPrefix();
		if (s.equalsIgnoreCase("P")) {
			return "N";
		}
		return s;
	}

	/**
	 * Method getPromotionTableProject
	 * 
	 * @return
	 */

	public String getPromotionTableProject() {

		CscTreeNode node = getSelectedNode();
		CscTreeNode projectNode = null;

		if ((node != null) && (node.isTableSubset())) {
			CscTreeNode tableNode = (CscTreeNode) (node.getParent());
			CscTreeNode productNode = (CscTreeNode) (tableNode.getParent());
			CscTreeNode companyNode = (CscTreeNode) (productNode.getParent());

			projectNode = (CscTreeNode) (companyNode.getParent());
		} else if ((node != null)) // && ( node.isAnyTable() ))
		{
			CscTreeNode productNode = (CscTreeNode) (node.getParent());
			CscTreeNode companyNode = (CscTreeNode) (productNode.getParent());

			projectNode = (CscTreeNode) (companyNode.getParent());
		}

		return "" + projectNode;
	}

	/**
	 * Method getSelectedNode
	 * 
	 * @return
	 */

	public CscTreeNode getSelectedNode() {

		TreePath path = getSelectionPath();

		if (path != null) {
			return (CscTreeNode) path.getLastPathComponent();
		}

		return null;
	}

	/**
	 * Method getNode
	 * 
	 * @param pt
	 * @return
	 */

	public CscTreeNode getNode(Point pt) {

		TreePath path = getPathForLocation(pt.x, pt.y);

		if (path != null) {
			return (CscTreeNode) path.getLastPathComponent();
		}

		return null;
	}

	/**
	 * Method getCscTreeInterface
	 * 
	 * @return
	 */

	public ICscTree getCscTreeInterface() {
		return _itree;
	}

	/**
	 * Method getPopupMenuListener
	 * 
	 * @return
	 */

	public TreePopupMenuListener getPopupMenuListener() {
		return _popupMenuListener;
	}

	/**
	 * Method buildMenuEditTree
	 * 
	 * @param node
	 * @throws Exception
	 */

	public void buildMenuEditTree(CscTreeNode node) throws Exception {
		if ( _popupMenuListener != null )
		_popupMenuListener.buildMenuEditTree(node);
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

				if (_dndEnabled) {
					_dropTarget.setActive(true);
				}

				CscTreeNode node = getSelectedNode();

				if ((node != null)
						&& (node.isAnyTable() || node.isTableSubset())) {
					if (node.hasUpdateAuthority() && hasValidProject()) {
						EnvironmentElement env = _itree.getEnvironmentElement();
						// boolean userAuthority = (env.getHighestAuthority() >
						// EnvironmentElement.VIEW) ? true
						// : false;

//						boolean userAuthority = _parent.getUser().isPermitted(
//								env.getSchema(), node.getCompanyCode(),
//								PolicyConstants.UPDATE);

						//SPR 98- Disable import in Changes only view 
						_enableImport =  !isChangesOnlyTree();

						if (_isEntireTableFilter ) {
							String tid = ("" + node.getTableId()).trim();

							if (tid.equalsIgnoreCase(TABLE25)) {
								_enableT025XImport = true;
							}
							if (tid.equalsIgnoreCase(TABLE26)) {
								_enableT026XImport = true;
							}
							if (tid.equalsIgnoreCase(TABLE60)) {
								_enableT060XImport = true;
							}
						}
					}
				}
			} else {
				_validProject = false;

				if (_dndEnabled) {
					_dropTarget.setActive(false);
				}
			}

			setEditing(haveValidSelection());

			// sramam 05/12 JTree is made non-editable
			// setEditable( !isReadOnly() );
			setEditable(false);

			// if( isEditable() )
			// {
			// setCellEditor( new CscTreeCellEditor() );
			// }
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

	// public void copy( Clipboard clipboard )
	// {
	// TreePath path = getSelectionPath();
	// 
	// if( path != null )
	// {
	// CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
	// 
	// if( node == null )
	// return;
	// 
	// _bcs.fireBooleanChange( this, ProductWizardApplet.BPC_PASTE_TREE, true );
	// }
	// }

	/**
	 * Method copy
	 * 
	 * @param clipboard
	 */

	public void copy(Clipboard clipboard) {

		_clipboard = clipboard;

		if (_dndEnabled) {
			_dragSource.copy(clipboard);
		}
	}

	/**
	 * Method cut
	 * 
	 * @param clipboard
	 */

	public void cut(Clipboard clipboard) {

		_clipboard = clipboard;

		if (_dndEnabled) {
			_dragSource.cut(clipboard);
		}
	}

	/**
	 * Method paste
	 * 
	 * @param clipboard
	 */

	public void paste(Clipboard clipboard) {

		if (_dndEnabled) {
			_dropTarget.paste(clipboard);
		}
	}
	

	public void disassociateSubset() {

		CscTreeNode nodeAbtToDelete = (CscTreeNode) getSelectionPath().getLastPathComponent();
		CscTreeNode parentNode = (CscTreeNode)nodeAbtToDelete.getParent();
		
		String tableName = nodeAbtToDelete.getName();
		String subset = nodeAbtToDelete.getTableSubset();
		String variation = nodeAbtToDelete.getTableVariance();
		
		StringBuffer msg = new StringBuffer();
		if (parentNode.isPlanNode()){
			msg.append("Do you want to disassociate '"+tableName+" ("+subset.trim()+")' from the plan?");
		}else{
			msg.append("Do you want to disassociate '"+tableName+" ("+subset.trim()+")' from the "+parentNode.getName()+" table?");
		}
		
		int userSelection = CscModalDialog.askYesNo(msg.toString(),"Disassociate Subset", CscModalDialog.QUESTION_MESSAGE);

		// V1 SPR 63 - handle dialog closed
		if (userSelection != CscModalDialog.OPTION_YES)
			return;
		
		if (parentNode.isPlanNode())
		{
			_itree.getEnvFrame().removeTable();
			disassociateFromPlan(nodeAbtToDelete, parentNode); 	  	     
		}else
		{
			getSelectionModel().setSelectionPath(new TreePath(parentNode.getPath()));
			//updateUI();
			explodeNode();

			String pkgName = "com.csc.fsg.life.pw.common.rules."+parentNode.getName();
			Package crossEditPkg = Package.getPackage(pkgName);
			if ( crossEditPkg != null ) {
				((DefaultTreeModel)this.getModel()).removeNodeFromParent(nodeAbtToDelete);
				CscModalDialog.showInfo("'"+tableName + " ("+ subset.trim()+ ")'"
						+" is disassociated successfully from the "+parentNode.getName()+" parent table.\n"
						+ "The " + parentNode.getName() + " parent table has cross edits and "
						+ "cannot be updated automatically.\n\nNOTE: Please update the "
						+ parentNode.getName() + " parent table pointers manually.","Disassociate Subset");
				return;
			}
			
			String updateParent = "N";
			Object[] options = {"Yes. Update Parent Rows", "No. I will Update Parent Rows", "Cancel"};
			userSelection = CscModalDialog.askYesNoCancel("Do you want the parent "+parentNode.getName()+" ("+
											parentNode.getTableSubset().trim()+") pointers to be updated with 'N/A'?\nPlease note that the parent subset may be shared.\n" +
											"The parent subset will not be updated if its changes are pending in the WIP.",
											"Parent Update Question", options, options[2], CscModalDialog.QUESTION_MESSAGE);

			if (userSelection == CscModalDialog.OPTION_CANCEL)
				return;
			
			if (userSelection== CscModalDialog.OPTION_NO ){
				((DefaultTreeModel)this.getModel()).removeNodeFromParent(nodeAbtToDelete);
				CscModalDialog.showInfo("'"+ nodeAbtToDelete.getName()+ " (" + nodeAbtToDelete.getTableSubset() + ")'"
						+" is disassociated successfully.\n\nNOTE: Please update the "
						+ parentNode.getName() + " parent table pointers manually.","Disassociate Subset");
				return;
			}
			
			if (userSelection== CscModalDialog.OPTION_YES)
				updateParent = "Y";
			
			_httpComm.addFormParameter(Actions.ACTION,Actions.DisassociateSubsetAction);
			_httpComm.addFormParameter("environment", _env.getSchema());
			_httpComm.addFormParameter("company", nodeAbtToDelete.getCompanyCode());
			_httpComm.addFormParameter("product_prefix", nodeAbtToDelete.getProductPrefix());
			_httpComm.addFormParameter("tableid", nodeAbtToDelete.getTableId());
			_httpComm.addFormParameter("subset", nodeAbtToDelete.getTableSubset());
			_httpComm.addFormParameter("variation", nodeAbtToDelete.getTableVariance());
			_httpComm.addFormParameter("parent_table_id", parentNode.getTableId());
			_httpComm.addFormParameter("parent_subset", parentNode.getTableSubset());
			_httpComm.addFormParameter("project", _itree.getEnvFrame().getProject());
			
			try 
			{
				StringBuffer results = new StringBuffer();
				
				int rc = -1;
				try {
					rc = _httpComm.postForm(results, false);
				}  catch (Exception e) {
					CscModalDialog.showError(e.getMessage(),"Communication Error");
				}
				
				if (rc == 200) {
					((DefaultTreeModel)this.getModel()).removeNodeFromParent(nodeAbtToDelete);
					if (results.toString().trim().length()==0){
						explodeNode();
						// V1 SPR 64 - spelling correction
						CscModalDialog.showInfo("The subset was disassociated successfully.","Subset Disassociation Successful");
							
					}else{
						String errorMsg = "The " + parentNode.getName() + " parent table is not updated for the following reason(s):\n"
							+ results.toString() + "\n"
							+ "NOTE: Please update the " + parentNode.getName() + " parent table pointers manually.";
						// WMABASEIXI-4581 - use showInfo
						CscModalDialog.showInfo(errorMsg,"Disassociate Subset");
					}
				} else{
					CscModalDialog.handleErrorResponse(rc, _httpComm, "Error saving the tree changes");
				}
			} catch (Exception e) 
			{
				_log.error(e.getMessage(), e);
				CscModalDialog.showError(_httpComm.getMessage(), "Error Disassociating subset");
			}
		
		}
 	}

	private void disassociateFromPlan(CscTreeNode nodeAbtToDelete,
			CscTreeNode parentNode) {
		StringBuffer sb = new StringBuffer();
		String planKeyInfo = nodeAbtToDelete.getPlanKeyInfo();
		String cmpyCode = parentNode.getCompanyCode();

		sb.append(Actions.SaveToWipAction).append(Constants.EOL);
		sb.append(Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE).append(Constants.HTAB);
		sb.append(PlanRowTO.PLAN_ROW_KEYS).append(Constants.HTAB);
		sb.append(Constants.TABLE_ZERO_NAME).append(Constants.HTAB);
		sb.append(Constants.TABLE_ZERO_ID).append(Constants.EOL);
		
		sb.append(_env.getSchema()).append(Constants.HTAB);
		sb.append(cmpyCode).append(Constants.HTAB);
		sb.append("").append(Constants.HTAB);
		sb.append(_itree.getEnvFrame().getProject()).append(Constants.HTAB);
		sb.append(_parent.getUserId()).append(Constants.EOL);
		
		if (nodeAbtToDelete.hasAuditInfo())
			sb.append(Constants.TABLE_ATTR_INSERT | Constants.TABLE_ATTR_HAS_AUDIT_INFO).append(Constants.HTAB);
		else 
			sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.HTAB);
		sb.append(Constants.DELETE_OPERATION).append(Constants.HTAB);
		sb.append("-1").append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getProductPrefix()).append(Constants.HTAB);
		// refactor plan key
		sb.append(nodeAbtToDelete.getPlanRow().getPlanRowKey("\t")).append(Constants.HTAB);
		/*
		sb.append(nodeAbtToDelete.getCompanyCode()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getProductPrefix()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getProductSuffix()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getPlanCode()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getIssueState()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getLineOfBusiness()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getEffectiveDate()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getPlanType()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getTableId()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getTableVariance()).append(Constants.HTAB);
		sb.append(nodeAbtToDelete.getTableSubset()).append(Constants.HTAB);
		*/
		sb.append(Constants.TREE_ALL_ONES).append(Constants.HTAB);
		sb.append(planKeyInfo).append(Constants.EOL);

		
		//System.out.println(sb.toString());
		
		try 
		{
			StringBuffer results = new StringBuffer();
			
			_httpComm.addStreamData(sb.toString(), false);
			int rc = _httpComm.postStream(results, true);

			if (rc == 200) {
					parseResults(results, nodeAbtToDelete);
			} else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Error saving the tree changes");
			}
		} catch (Exception e) 
		{
			_log.error(e.getMessage(), e);
			CscModalDialog.showError(_httpComm.getMessage(), "Error Disassociating subset");
		}
	}


	public void toggleShowTableidSubsetState(){	
		//toggle the state of showTableidSubset.
		showTableidSubset = !showTableidSubset;
		this.updateUI();
	}
	
	public boolean isShowTableidSubsetSelected(){
		return showTableidSubset;
	}
	
	// handle "more..." in error lines
	private void parseResults(StringBuffer results,CscTreeNode nodeAbtToDelete) throws IOException {

		BufferedReader br = new BufferedReader(new StringReader(results.toString()));
		String line = br.readLine();
		
		int end = line.indexOf(Constants.HTAB);
		int errorCount = Integer.parseInt(line.substring(0, end));
		
		int start = ++end;
		String errorMessage = line.substring(start);
		
		if (errorCount==0){
			// V1 SPR 64 - spelling correction
			CscModalDialog.showInfo("The subset was disassociated successfully.","Subset Disassociation Successful");
			((DefaultTreeModel)this.getModel()).removeNodeFromParent(nodeAbtToDelete);
			
		}else if (errorCount == -1) 
		{
			CscModalDialog.showError(errorMessage,"Disassociate Subset Error");
		}else{ 
		
			int count = 1;
			StringBuffer sb = new StringBuffer("Disassociate subset encountered the following error(s):"+ Constants.SEOL);
		
			while ((line = br.readLine()) != null){
				end = line.indexOf(Constants.HTAB);
				String errorInd = line.substring(0, end);

				start = ++end;
				end = line.indexOf(Constants.HTAB, start);
				//Integer.parseInt(line.substring(start, end));

				start = ++end;
				String result = line.substring(start);

				if (!errorInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE)) 
					sb.append("Row " + count + ": " + result + Constants.SEOL);
				
				count++;
			}
			
			CscModalDialog.showError(sb.toString(),"Disassociate Subset Error");
		}
		br.close();
	}

	/**
	 * Method insert
	 * 
	 * @param clipboard
	 */

	public void insert(Clipboard clipboard) {
	}

	/**
	 * Method lostOwnership
	 * 
	 * @param clipboard
	 * @param contents
	 */

	public void lostOwnership(Clipboard clipboard, Transferable contents) {

		if (_bcs != null) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE, false);
		}
	}

	/**
	 * Method valueChanged
	 * 
	 * @param e
	 */

	public void valueChanged(TreeSelectionEvent e) {

		try {
			applySecurity(e);
			final TreeSelectionEvent tSelEvt = e;

			if (isLockNode) {
				TreePath lockedPath = e.getOldLeadSelectionPath();

				if (lockedPath != null) {
					this.removeTreeSelectionListener(this);
					this.getSelectionModel().setSelectionPath(lockedPath);
					this.addTreeSelectionListener(this);
					this.scrollPathToVisible(lockedPath);
				}
			} else {

				onTreeNodeSelection(tSelEvt);
			}
		} catch (Exception exp) {
			_log.error(exp.getMessage(), exp);
		}

	}

	// public void inTerMediate(final TreeSelectionEvent tSelEvt)
	// {
	// Runnable doRunnable = new Runnable() {
	// public void run()
	// {
	// onTreeNodeSelection(tSelEvt);
	// }
	// };
	// SwingUtilities.invokeLater(doRunnable);
	// }

	/**
	 * Method onTreeNodeSelection
	 * 
	 * @param e
	 * @throws Exception
	 */

	public void onTreeNodeSelection(TreeSelectionEvent e) throws Exception {

		// if (!isChangesOnlyTree()
		// && !_isPromotionFilter
		// && !_isApplyChangesFilter) {
		// && !getSelectedNode().isCommonTable()) {
		_itree.getEnvFrame().enableNextButton(false);
		_itree.getEnvFrame().enablePreviousButton(false);
		// }

		CscTreeNode dropNode = null;

		TreePath clipTargetPath = getSelectionPath();

		if (clipTargetPath != null) {
			dropNode = (CscTreeNode) clipTargetPath.getLastPathComponent();
			_parent.setExportSQL(dropNode.getExportSQL());

			if (_itree.getEnvFrame().getTable() != null) {
				_itree.getEnvFrame().removeTable();
			}
			// WMABASEIXI-4578 - reset use DB col names
			_itree.getEnvFrame().setUseDBColNames(false);

			setClipboardOk(dropNode);

			_isCommonNodeFlag = false;
		}

		setEditing(true);
		// WMA TT SPR# 534
		_itree.getEnvFrame().getTableInterface().restoreStatus();
		// if (dropNode != null) {
		// // Update status bar
		// _parent.getCurrentFrame().setStatus("");
		// String tID = dropNode.getTableId();
		// String subset = dropNode.getTableSubset();
		//			
		// StringBuffer st = new StringBuffer("<HTML><B>");
		// // no hard-coded colors
		// // String fntSt = "<FONT COLOR=\"blue\">";
		// // String fntEnd = "</FONT>";
		// String fntSt = "";
		// String fntEnd = "";
		// if (tID != null && tID.trim().length() != 0)
		// st.append("Table: " + fntSt + tID + fntEnd);
		// if (subset != null && subset.trim().length() != 0)
		// st.append("&nbsp;&nbsp;Subset: " + fntSt + subset + fntEnd);
		// st.append("</HTML>");
		// _parent.getCurrentFrame().setStatus(st.toString());
		// }

		if ((dropNode != null) && (dropNode.isCommonTblFldr())) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE,
					isClipBoardDataOk());
		}

		if (_popupMenuListener != null) {
			_popupMenuListener.buildMenuEditTree(dropNode);
		}

	}

	// WMABASEIXI-160 - centralize setting of clipboard ok
	private void setClipboardOk(CscTreeNode dropNode) {
		try {
			String envSchema = (DndDropTargetRules.getEnvFrame(this)).getSchema();
			DataFlavor dataFlavor = new DataFlavor(TreeData
					.createMimeType(String.valueOf(dropNode.getTypeAsString()),
							dropNode.getDisplay(),
							dropNode.getTableVariance(), dropNode.getTableId(),
							String.valueOf(dropNode.getLevel()),
							dropNode.getNodeId(), envSchema), TreeData
					.createHumanPresentableName(String.valueOf(dropNode.getType())));
			Transferable tData = getClipBoardContents(dataFlavor);

			_isClipOk = false;

			if (tData != null) {
				Object retFromTransfer = tData.getTransferData(dataFlavor);

				if (retFromTransfer == null) {
					return;
				}

				if (retFromTransfer instanceof TreePath) {
					_isClipOk = true;
					// WMABASEIXI-160 - subset clipboard ok only if valid drop
					DataFlavor[] dataFlavors = tData.getTransferDataFlavors();
					String flavorPresent = dataFlavors[0].getParameter("node-type");
					String sourceTableID = dataFlavors[0].getParameter("tbl-id");
					boolean isSubsetDrop = flavorPresent.trim().equals("table-subset");	
					if ( isSubsetDrop ){
						Set<String> set = CscTreeDropTarget.getValidDrops(sourceTableID, dropNode.getProductPrefix(), dropNode.getPlanType());
						if ( !set.contains(dropNode.getNodeId().trim()) )
							_isClipOk = false;
					}

				}
			}
		} catch (Exception clipCopy) {
			_log.error(clipCopy.getMessage(), clipCopy);
		}
	}
	
	// WMABASEIXI-160 - provide access to reevaluate clip board menu items
	public void enableDropItems() {
		CscTreeNode dropNode = null;

		TreePath clipTargetPath = getSelectionPath();

		if (clipTargetPath != null) {
			dropNode = (CscTreeNode) clipTargetPath.getLastPathComponent();
			setClipboardOk(dropNode);

			if ((dropNode != null) && (dropNode.isCommonTblFldr())) {
				_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE,
						isClipBoardDataOk());
			}

			if (_popupMenuListener != null) {
				try {
					_popupMenuListener.buildMenuEditTree(dropNode);
				} catch (Exception e) {
					_log.error("", e);
				}
			}
		}
	}
	
	/**
	 * Method isCommonNode
	 * 
	 * @return
	 */

	public boolean isCommonNode() {
		return _isCommonNodeFlag;
	}

	private String buildExportSql(String schema, String table, String subset,
			String productPrefix, String nodeCompany) {

		StringBuffer sb = new StringBuffer(256);
		boolean appendWhereClause = true;
		String company = nodeCompany==null ? _parent.getCurrentCompanyCode(): nodeCompany;

		SpecialHandling sh = SpecialHandling.getInstance();

		if (!sh.isPlanRelatedCombinedTable(table)) {
			productPrefix = null;
		}

		sb.append("select * from ");
		sb.append(schema);
		sb.append(".");
		sb.append(table);

		if (company != null) {
			sb.append(" where company_code = '");
			sb.append(company);
			sb.append("'");
			appendWhereClause = false;
		}
		if (subset != null) {
			if (!appendWhereClause) {
				sb.append(" and table_subset = '");
			} else {
				sb.append(" where table_subset = '");
			}
			sb.append(subset);
			sb.append("'");
			appendWhereClause = false;
		}
		if (productPrefix != null) {
			if (!appendWhereClause) {
				sb.append(" and product_prefix = '");
			} else {
				sb.append(" where product_prefix = '");
			}
			sb.append(productPrefix);
			sb.append("'");
		}

		return sb.toString();
	}

	private boolean haveValidSelection() {

		TreePath path = getSelectionPath();

		if (path != null) {
			CscTreeNode node = (CscTreeNode) path.getLastPathComponent();

			if (node != null) {
				if (node.isAnyTable() || node.isTableSubset()) {
					return true;
				}
			}
		}

		return false;
	}

	private void setEditing(boolean selection) {

		// V1 SPR 96 - don't allow T000X export in BR view
		if ( isChangesOnlyTree() ) {
			// WMABASEIXI-4650 - changes only no longer uses BPC_EXPORT
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else if ( _isPromotionFilter || _isApplyChangesFilter ) {
			// WMABASEIXI-4651 - disable export in apply and promote
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else if ((_itree.getEnvFrame().getTable() != null)
				&& (_isEntireTableFilter || !_itree.getEnvFrame().getTable().getId().equals(Constants.TABLE_ZERO_ID))) {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, true);
		} else {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		}

		// WMABASEIXI-4652 - check for null node
		if ( (getSelectedNode() == null) || !getSelectedNode().hasUpdateAuthority() || !hasValidProject() || isCommonNode()) {
			disableEditing();
		} else {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT,
					_enableImport);
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_IMPORT_DECLARED_RATES,
					_enableT025XImport);
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_IMPORT_RESERVE_RATES,
					_enableT060XImport);
			_bcs.fireBooleanChange(this,
					AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES,
					_enableT026XImport);
			_bcs.fireBooleanChange(this, AppletConstants.BPC_PASTE_TREE,
					isClipBoardDataOk());

		}
	}

	public boolean isChangesOnlyTree() {

		boolean flag = false;

		try {
			flag = _itree.getViewMode().equals("only");
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
			flag = false;
		}
		return flag;
	}

	private void disableEditing() {

		if ( isChangesOnlyTree() ) {
			// WMABASEIXI-4650 - changes only no longer uses BPC_EXPORT
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else if ( _isPromotionFilter || _isApplyChangesFilter ) {
			// WMABASEIXI-4651 - disable export in apply and promote
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else {
			_bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, _enableExport);
		}
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT, false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_DECLARED_RATES,
				false);
		_bcs.fireBooleanChange(this, AppletConstants.BPC_IMPORT_RESERVE_RATES,
				false);
		_bcs.fireBooleanChange(this,
				AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES, false);

	}

	private CscTreeNode getNextTreeNode() throws IOException {

		CscTreeNode node = null;
		String s;

		if (_pushback != null) {
			node = _pushback;
			_pushback = null;

			return node;
		}

		while ((s = _br.readLine()) != null)
		// WARNING - never use CR/LF streams with this method
		{
			if (s.length() == 0) { // ignore blank lines returned by JSPs
				continue;
			} else {
				_lines++;
				node = new CscTreeNode(s, _delim, this);
				break;
			}
		}

		return node;
	}

	private void processTreeNode(CscTreeNode parentNode) throws IOException {

		int parentLevel = ((DefaultMutableTreeNode) parentNode).getLevel();
		CscTreeNode node = null;
		CscTreeNode prevNode = null;

		while ((node = getNextTreeNode()) != null) {

			if (node._level == (parentLevel + 1)) {
				prevNode = node;
				parentNode.add(node);
				continue;
			}

			_pushback = node;

			if (node._level <= parentLevel) {
				return;
			} else {
				processTreeNode(prevNode);
			}
		}
	}

	private JPopupMenu buildTreePopupMenu() {

		JPopupMenu m = new JPopupMenu();

		_popupMenuListener = new TreePopupMenuListener(this);
		m.addPopupMenuListener(_popupMenuListener);
		return m;
	}

	private JPopupMenu buildPromotionTreePopupMenu() throws Exception {

		JPopupMenu m = new JPopupMenu();

		_popupMenuListener = new TreePopupMenuListener(this, true);
		m.addPopupMenuListener(_popupMenuListener);
		return m;
	}

	/**
	 * Method setDnDenabled
	 * 
	 * @param dndFlag
	 */

	public void setDnDenabled(boolean dndFlag) {
		isDnDenabled = dndFlag;
	}

	/**
	 * Method treeWillExpand
	 * 
	 * @param e
	 * @throws ExpandVetoException
	 */

	public void treeWillExpand(TreeExpansionEvent e) throws ExpandVetoException {

		TreePath tPath = e.getPath();
		CscTreeNode expNode = (CscTreeNode) tPath.getLastPathComponent();

		if ((expNode.isPlan() || expNode.isRider() || expNode.isPayoutPlan()) // WMA
				// TT
				// SPR#2
				&& expNode.isClonedPlanOrRider()) {
			CscModalDialog.showInfo("Please change the plan key for the cloned plan", "Cloned Plan Key");
			throw new ExpandVetoException(e);
		}
		
		// WMABASEIXI-4515 - don't allow expanding of disabled nodes
		if ( expNode.isDisabled() ) {
			if ( !isAutoExpanding() )
				CscModalDialog.showInfo("You do not have permission to view '" + expNode.getDisplay() + "'", "Insufficient Permission");
			throw new ExpandVetoException(e);
		}
	}

	/**
	 * Method treeWillCollapse
	 * 
	 * @param e
	 */

	public void treeWillCollapse(TreeExpansionEvent e) {
	}

	/**
	 * Method setLockOnNode
	 * 
	 * @param setLock
	 */

	public void setLockOnNode(boolean setLock) {

		isLockNode = setLock;
		if (setLock) {
			_dragSource.setDnDToggle(false);
			_parent.getMenuEditTree().setEnabled(false); // V-D151
		} else {
			((CscTreeNode) getSelectionPath().getLastPathComponent())
					.setClonedPlanOrRider(false);
			_dragSource.setDnDToggle(true);
			this.updateUI();
		}
	}

	/**
	 * Method isLockSetOnNode
	 * 
	 * @return
	 */

	public boolean isLockSetOnNode() {
		return isLockNode;
	}

	/**
	 * Method renameSubset
	 * 
	 * @param treeNode
	 */

	public void renameSubset(CscTreeNode treeNode) {
	}

	/**
	 * Method renamePlan
	 * 
	 * @param treeNode
	 */

	public void renamePlan(CscTreeNode treeNode) {

		if (isLockSetOnNode()) {
			setLockOnNode(false);
		}
	}

	/**
	 * Method cloneSubset
	 * 
	 * @param treeNode
	 */

	public void cloneSubset(CscTreeNode treeNode) {
		CscTreeDropTarget.envSchema = (DndDropTargetRules.getEnvFrame(this)).getSchema();
		DndDropTargetRules.tableSubsetDrop(((CscTreeNode)treeNode.getParent()), treeNode, this,true);
	}

	/**
	 * Method deleteSubset
	 * 
	 * @param node
	 */

	public void deleteSubset(CscTreeNode node) {

		CscModalDialog.showInfo("Currently not supported", "Delete Subset");
		return;
	}

	/**
	 * Method getSchema
	 * 
	 * @return
	 */

	public String getSchema() {
		return _itree.getSchema();
	}

	/**
	 * Method explodeNode
	 */

	public void explodeNode() {

		CscTreeNode projectNode = null;

		if (_itree instanceof EnvironmentFrame) {
			((EnvironmentFrame) _itree).removeTable();
			((EnvironmentFrame) _itree).setUseDBColNames(false);
		}

		String filter = _itree.getFilterType();
		StringBuffer results = null;
		int rc;
		CscTreeNode node = null;

		table = null;
		TreePath path = getLeadSelectionPath();
		boolean selection = true;
		_itree.getEnvFrame().enableNextButton(false);
		_itree.getEnvFrame().enablePreviousButton(false);

		if (!isChangesOnlyTree() && !_isPromotionFilter
				&& !_isApplyChangesFilter) {
			_parent.setExportSQL("TABLE SHOULD BE OPEN IN THE RIGHTPANE");
			_parent.setImportProduct(null);
		}

		if (path != null) {
			node = (CscTreeNode) path.getLastPathComponent();
		}
		String nodeCompany = node.getCompanyCode();

		if (path != null) {
			if (node.isAnyTable() || node.isTableSubset() 
					|| node.isOrphanTableSubset() ){ //|| node.isPointedByOrphan()) {

				//if (!isChangesOnlyTree()) {
					_enableExport = true;
				//}

				//if (!isReadOnly()) {
				if (node.hasUpdateAuthority() && hasValidProject()){
					EnvironmentElement env = _itree.getEnvironmentElement();
					// boolean userAuthority = (env.getHighestAuthority() >
					// EnvironmentElement.VIEW) ? true
					// : false;

//					boolean userAuthority = _parent.getUser().isPermitted(
//							env.getSchema(), node.getCompanyCode(),
//							PolicyConstants.UPDATE);
							
					//SPR 98- Disable import in Changes only view		
					_enableImport =  !isChangesOnlyTree();

					if (_isEntireTableFilter ) {
						String tid = ("" + node.getTableId()).trim();

						if (tid.equalsIgnoreCase(TABLE25)) {
							_enableT025XImport = true;
						}
						if (tid.equalsIgnoreCase(TABLE26)) {
							_enableT026XImport = true;
						}
						if (tid.equalsIgnoreCase(TABLE60)) {
							_enableT060XImport = true;
						}
					}
				}

				_itree.setCurrentTablename(node.getName());

				if (node.isTableSubset()|| node.isOrphanTableSubset() ){ //|| node.isPointedByOrphan()) {
					try {
						_waitCursor.on();

						CscTreeNode cParent = node
								.getParentNode(CscTreeNode.NODE_COMPANY);
						CscTreeNode pParent = (CscTreeNode) node.getParent();

						// climb the tree to get valid product prefix and
						// company code
						while (pParent.getProductPrefix().trim().length() == 0) {
							pParent = (CscTreeNode) pParent.getParent();
						}

						if (!_isPromotionFilter && !_isApplyChangesFilter) {
							if (ClientConfig.getInstance().isCompDesigner())
								_itree.setCurrentCompanyCode(pParent
										.getCompanyCode());
							else
							        _itree.setCurrentCompanyCode(cParent
									.getCompanyCode());
						}

						_itree.setCurrentSubsetName(node.getTableSubset());

						_log.debug("environment: " + _env.getSchema());
						_log.debug("filter: " + filter);
						_log.debug("changes: " + _itree.getViewMode());

						if (!_isPromotionFilter && !_isApplyChangesFilter) {
							if (ClientConfig.getInstance().isCompDesigner())
								_log.debug("company code: "
										+ pParent.getCompanyCode());
							else
							        _log.debug("company code: "
									+ cParent.getCompanyCode());

							_log.debug("product prefix: "
									+ pParent.getProductPrefix());
						}

						_log.debug("table subset ddl name: " + node.getName());
						_log.debug("table id: " + node.getTableId());
						_log.debug("table subset: " + node.getTableSubset());

						// if (_itree.isStaticServerDataStream()) {
						// results = new StringBuffer(262144);
						// _httpComm.addFormParameter(
						// "file",
						// node.getName() + ".txt");
						// rc =
						// _httpComm.postForm(
						// "servlet/XmlServlet",
						// results,
						// true);
						// } else {
						if (_isPromotionFilter || _isApplyChangesFilter) {

							results = new StringBuffer(262144);
							EnvironmentFrame ef = _itree.getEnvFrame();
							String targetSchema = ef.getPromotionTarget();

							CscTreeNode tableNode = (CscTreeNode) (node
									.getParent());
							CscTreeNode productNode = (CscTreeNode) (tableNode
									.getParent());
							CscTreeNode companyNode = (CscTreeNode) (productNode
									.getParent());
							projectNode = (CscTreeNode) (companyNode
									.getParent());

							if (targetSchema != null) {
								_httpComm.addFormParameter("TargetEnv",
										targetSchema);
							}
							_httpComm.addFormParameter("company_code",
									companyNode.getCompanyCode());
							_httpComm.addFormParameter("product_code",
									productNode.getProduct());
							if (!isChangesOnlyTree())
								_httpComm.addFormParameter("project",
										projectNode.getProjectName());

						} else {
							if (!_isEntireTableFilter) {
								SpecialHandling sh = SpecialHandling
										.getInstance();

								if (sh.isPlanRelatedCombinedTable(node
										.getName())) {
									_httpComm.addFormParameter(
											"product_prefix", pParent
													.getProductPrefix());
								} else {
									String pprx = sh.getProductPrefix(node
											.getName());

									if (pprx != null) {
										_httpComm.addFormParameter(
												"product_prefix", pprx);
									} else {
										if (ClientConfig.getInstance().isCompDesigner())
											_httpComm.addFormParameter("product_prefix", "C");
										else
										_httpComm.addFormParameter(
												"product_prefix", "N");
									}
								}
							}

							if (ClientConfig.getInstance().isCompDesigner())
								_httpComm.addFormParameter("company_code",
										pParent.getCompanyCode());
							else
								_httpComm.addFormParameter("company_code",
										cParent.getCompanyCode());
						}

						_httpComm.addFormParameter("filter", filter);
						_httpComm.addFormParameter("changes", _itree
								.getViewMode());
						_httpComm.addFormParameter("environment", _env
								.getSchema());
						_httpComm.addFormParameter("table", node.getName());
						_httpComm.addFormParameter("table_id", node
								.getTableId());
						_httpComm.addFormParameter("subset", node
								.getTableSubset());
						_httpComm.addFormParameter("plan_key", node.getPlanRow().getPlanKey("|"));

						if (isRulesWithChangesOrChangesOnly()) {
							// SPR-Ph1-1505 changed signature of method to
							// accept project node
							setProjectsToStream(projectNode);
						}

						_httpComm.addFormParameter(Actions.ACTION,
								Actions.TableFilterAction);

						if (results != null) {
							rc = _httpComm.postForm(results, true);
						} else {
							table = new CscTable(Constants.HTAB, _itree
									.getTableInterface());
							rc = _httpComm.postForm(table, true);
						}

						// }

						if (rc == 200) {
							if (results != null) {
								_itree.buildTable(results, Constants.HTAB);
							} else {
								_itree.setTable(table);
							}

							String sql = buildExportSql(_env.getSchema(), node
									.getName(), node.getTableSubset(),
									getSelectedTableProductPrefix(), ClientConfig.getInstance().isCompDesigner()?pParent.getCompanyCode():cParent.getCompanyCode());

							_parent.setExportSQL(sql);
							node.setExportSQL(sql);
							_parent
									.setImportProduct(getSelectedTableProductPrefix());
						}
						// rpy
						else{
							CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
						}
					} catch (DataException dx) {
						_log.error(dx.getMessage(), dx);

						CscModalDialog.showError(dx.getDetails(), dx.getTitle());
					} catch (Exception x) {
						_log.error(x.getMessage(), x);

						CscModalDialog.showError("Error opening " + node.getName() + " table\n"
										+ x.getMessage(), "Communication Error");
					} finally {
						_waitCursor.off();
					}
				} else { // isAnyTable
					try {
						_waitCursor.on();
						CscTreeNode parent = node
								.getParentNode(CscTreeNode.NODE_COMPANY);

						String parentCompany = parent.getCompanyCode();
						if (!_isPromotionFilter && !_isApplyChangesFilter) {
							_itree.setCurrentCompanyCode(parentCompany);
						}

						_itree.setCurrentSubsetName(null);

						_log.debug("environment: " + _env.getSchema());

						if (!_isPromotionFilter && !_isApplyChangesFilter) {
							if (ClientConfig.getInstance().isCompDesigner())
								_log.debug("company code: " + nodeCompany==null ? parentCompany: nodeCompany);
							else
								_log.debug("company code: " + parentCompany);
						}

						_log.debug("filter: " + filter);
						_log.debug("changes: " + _itree.getViewMode());
						_log.debug("table ddl name: " + node.getName());
						_log.debug("table id: " + node.getTableId());

						// if (_itree.isStaticServerDataStream()) {
						// results = new StringBuffer(262144);
						// _httpComm.addFormParameter(
						// "file",
						// node.getName() + ".txt");
						// rc =
						// _httpComm.postForm(
						// "servlet/XmlServlet",
						// results,
						// true);
						// } else {
						CscTreeNode productNode = (CscTreeNode) (node
								.getParent());
						CscTreeNode companyNode = (CscTreeNode) (productNode
								.getParent());
						projectNode = (CscTreeNode) (companyNode.getParent());

						if (_isPromotionFilter || _isApplyChangesFilter) {
							results = new StringBuffer(262144);
							// Murali's code 06/12

							EnvironmentFrame ef = _itree.getEnvFrame();
							String targetSchema = ef.getPromotionTarget();

							if (targetSchema != null) {
								_httpComm.addFormParameter("TargetEnv",
										targetSchema);
							}

							// End 06/12

							_httpComm.addFormParameter("company_code",
									companyNode.getCompanyCode());
							_httpComm.addFormParameter("product_code",
									productNode.getProduct());
							// In case of changes only Project Paramter is set
							// from setProjectsToStream method
							if (!isChangesOnlyTree()) {
								_httpComm.addFormParameter("project",
										projectNode.getProjectName());
							}
						} else {
							if (!_isEntireTableFilter) {
								SpecialHandling sh = SpecialHandling
										.getInstance();

								if (node.isCommonTable()) {
									_httpComm.addFormParameter(
											"product_prefix", "C");
								} else if (sh.isPlanRelatedCombinedTable(node
										.getName())) {
									CscTreeNode p = node
											.getParentPlanOrRider();

									_httpComm.addFormParameter(
											"product_prefix", p
													.getProductPrefix());
								} else {
									String pprx = sh.getProductPrefix(node
											.getName());

									if (pprx != null) {
										_httpComm.addFormParameter(
												"product_prefix", pprx);
									} else {
										_httpComm.addFormParameter(
												"product_prefix", "N");
									}
								}
							}
							if (ClientConfig.getInstance().isCompDesigner())
								_httpComm.addFormParameter("company_code", nodeCompany==null ? parentCompany: nodeCompany);
							else
								_httpComm.addFormParameter("company_code",
										parentCompany);

						}
						_httpComm.addFormParameter("environment", _env
								.getSchema());
						_httpComm.addFormParameter("filter", filter);
						_httpComm.addFormParameter("changes", _itree
								.getViewMode());
						_httpComm.addFormParameter("table", node.getName());
						_httpComm.addFormParameter("table_id", node.getTableId());

						if (isRulesWithChangesOrChangesOnly()) {
							// SPR-Ph1-1505 changed signature of method to
							// accept project node
							setProjectsToStream(projectNode);
						}
						_httpComm.addFormParameter(Actions.ACTION,
								Actions.TableFilterAction);
						if (results != null) {
							rc = _httpComm.postForm(results, true);
						} else {
							table = new CscTable(Constants.HTAB, _itree
									.getTableInterface());
							rc = _httpComm.postForm(table, true);
						}
						// }

						if (rc == 200) {
							if (results != null) {
								_itree.buildTable(results, Constants.HTAB);
							} else {
								_itree.setTable(table);
							}

							String sql = buildExportSql(_env.getSchema(), node
									.getName(), null,
									getSelectedTableProductPrefix(), nodeCompany==null ? parentCompany: nodeCompany);

							_parent.setExportSQL(sql);
							node.setExportSQL(sql);
							_parent
									.setImportProduct(getSelectedTableProductPrefix());
						}
						// rpy
						else {
							CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
						}
					} catch (DataException dx) {
						_log.error(dx.getMessage(), dx);

						CscModalDialog.showError(dx.getDetails(), dx.getTitle());
					} catch (Exception x) {
						_log.error(x.getMessage(), x);

						CscModalDialog.showError("Error opening " + node.getName() + " table\n"
										+ x.getMessage(),"Communication Error");
					} finally {
						_waitCursor.off();
					}
				}
			} else { // neither isAnyTable() nor isTableSubset()
				if (node.isPlan() || node.isRider() || node.isPayoutPlan()) { // WMA
					// TT
					// SPR#2

					_waitCursor.on();
					results = new StringBuffer(262144);

					_httpComm.addFormParameter(Actions.ACTION,
							Actions.PlanInfoAction);
					try {
						// refactor plankey.
						PlanCriteriaTO planCriteria = new PlanCriteriaTO(node.getPlanRow());
						planCriteria.setEnvironment(_env.getSchema());
						String viewChanges = _itree.getViewMode();
						if (
								(viewChanges != null) && 
								(
										(viewChanges.trim().equals("with")) || 
										(viewChanges.trim().equals("only"))
								)
							) {
							planCriteria.setViewChanges(true);
						}

						if (isRulesWithChangesOrChangesOnly()) {
							setProjectsToPlanCriteria(projectNode, planCriteria);
						}

						_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());

						rc = _httpComm.postForm(results, true);

						if (rc == 200) {
							_itree.buildTable(results, Constants.HTAB);
							String sql = buildExportSql(_env.getSchema(), node.getName(), null,
									getSelectedTableProductPrefix(), nodeCompany);

							_parent.setExportSQL(sql);
							node.setExportSQL(sql);
							_parent.setImportProduct(getSelectedTableProductPrefix());

						}
						// rpy
						else{
							CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
						}
					} catch (java.net.MalformedURLException mExp) {
						_log.error(mExp.getMessage(), mExp);
						CscModalDialog.showError("Error opening " + node.getName() + " table",
								"Communication Error");
					} catch (java.io.IOException ioExp) {
						_log.error(ioExp.getMessage(), ioExp);
						CscModalDialog.showError("Error opening " + node.getName() + " table",
								"Communication Error");

					} catch (Exception e1) {
						_log.error(e1.getMessage(), e1);
					} finally {
						_waitCursor.off();
					}

				}
				_itree.setCurrentSubsetName(null);
				_itree.setCurrentCompanyCode(null);
				_itree.setCurrentTablename(null);
				_parent.setExportSQL(null);
				_parent.setImportProduct(null);
			}

			setEditing(true);

			

			_enableImport = false;
			_enableT025XImport = false;
			_enableT026XImport = false;
			_enableT060XImport = false;
			_enableExport = false;

			selection = true;
		}

	}

	private void applySecurity(TreeSelectionEvent e) {

		CscTreeNode node = null;
		// TreePath path = getLeadSelectionPath();
		// TreePath path1 = e.getOldLeadSelectionPath();
		TreePath path = e.getNewLeadSelectionPath();

		if (path != null) {
			node = (CscTreeNode) path.getLastPathComponent();
		}

		if (node == null) {
			return;
		}

		String stableId = null;
		String companyCode = null;
		EnvironmentFrame sef = _itree.getEnvFrame();

		// WMABASEIXI-2189 - disable projects combo in ETV for read-only tables
		if (_isEntireTableFilter) {
			if ( node.isAnyTable() ) {
				if ( SpecialHandling.getInstance().isReadOnlyInETV(node.getName()) ) {
					sef.setProjectsComboEnabled(false);
				} else {
					stableId = node.getTableId().trim();
					companyCode = getSelectedTableCompanyCode();
					if (node.hasUpdateAuthority()){
					//if (_parent.getUser().isPermitted(sef.getSchema(), companyCode,
						//	stableId, PolicyConstants.UPDATE)) {
						sef.setProjectsComboEnabled(true);
					} else {
						sef.setProjectsComboEnabled(false);
					}
				}
			// WMABASEIXI-3671 - check company permissions on other nodes
			} else {
				
//				boolean updatePermitted = _parent.getUser().isPermitted(
//						sef.getSchema(), getSelectedTableCompanyCode(),
//						PolicyConstants.UPDATE);
				sef.setProjectsComboEnabled(node.hasUpdateAuthority());
			}
			return;
		}

		if (node.isAnyTable() || node.isTableSubset()) {
			stableId = node.getTableId().trim();
			if (stableId.length() > 3) {
				stableId = stableId.substring(1);
			}
			companyCode = getSelectedTableCompanyCode();
		} else if (node.isPlan() || node.isRider() || node.isPayoutPlan()) { // WMA
			// TT
			// SPR#2
			stableId = "000";
			companyCode = node.getCompanyCode();
		} else {
			// other nodes
			// WMABASEIXI-3671 - check company permissions on other nodes
//			boolean updatePermitted = _parent.getUser().isPermitted(
//					sef.getSchema(), getSelectedTableCompanyCode(),
//					PolicyConstants.UPDATE);
			sef.setProjectsComboEnabled(node.hasUpdateAuthority());
			return;
		}
		// int tableAuth = _parent.getUser().getAuthority(sef.getSchema(),
		// companyCode, stableId);
		//		
		// if ((tableAuth == 0) || (tableAuth == 1)) {
		// sef.setProjectsComboEnabled(false);
		// } else {
		// sef.setProjectsComboEnabled(true);
		// }
		if (node.hasUpdateAuthority()){
		//if (_parent.getUser().isPermitted(sef.getSchema(), companyCode,
			//	stableId, PolicyConstants.UPDATE)) {
			sef.setProjectsComboEnabled(true);
		} else {
			sef.setProjectsComboEnabled(false);
		}

	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
		
		// applySecurity();
		if (e.getClickCount() == 2) {
			// WMABASEIXI-2189
			if ( _isEntireTableFilter && (e.getModifiers() & KeyEvent.ALT_MASK) > 0 
					&& (e.getModifiers() & KeyEvent.SHIFT_MASK) > 0 ) {
				EnvironmentFrame ef = _itree.getEnvFrame();
				ef.setProjectsComboEnabled(true);
				ef.enableEditing();
			}
			onMouseDblClk();
		}else if(e.getClickCount() == 1){
			if(_isApplyChangesFilter){
				EnvironmentFrame ef = _itree.getEnvFrame();
				ef.get_exportButton().setEnabled(!hasDisabledNode());
				ef.enableEditing();
			}
		}
	}

	/**
	 * Method onMouseDblClk
	 */

	public void onMouseDblClk() {

		if (worker != null) {
			worker.interrupt();
		} else {
		}
		worker = new CscSwingWorker() {

			public Object construct() {

				explodeNode();
				return "DONE";
			}

			public void finished() {
			}
		};
		worker.start();
	}

	/**
	 * Method mouseEntered
	 * 
	 * @param e
	 */

	public void mouseEntered(MouseEvent e) {
	}

	/**
	 * Method mouseExited
	 * 
	 * @param e
	 */

	public void mouseExited(MouseEvent e) {
	}

	/**
	 * Method mousePressed
	 * 
	 * @param e
	 */

	public void mousePressed(MouseEvent e) {
	}

	/**
	 * Method mouseReleased
	 * 
	 * @param e
	 */

	public void mouseReleased(MouseEvent e) {
	}

	/**
	 * Method keyPressed
	 * 
	 * @param e
	 */

	public void keyPressed(java.awt.event.KeyEvent e) {

		if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			if (worker != null) {
				worker.interrupt();
			} else {
			}
			worker = new CscSwingWorker() {

				public Object construct() {

					explodeNode();
					return "DONE";
				}

				public void finished() {
				}
			};
			worker.start();
		}
	}

	/**
	 * Method keyReleased
	 * 
	 * @param e
	 */

	public void keyReleased(java.awt.event.KeyEvent e) {
	}

	/**
	 * Method keyTyped
	 * 
	 * @param e
	 */

	public void keyTyped(java.awt.event.KeyEvent e) {
	}

	/**
	 * Method isRulesWithChangesOrChangesOnly
	 * 
	 * @return
	 */

	public boolean isRulesWithChangesOrChangesOnly() {

		String mode = null;

		try {
			mode = _itree.getViewMode();
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}

		if (mode.equalsIgnoreCase("only")) {
			return true;
		}
		if (_isEntireTableFilter || _isPromotionFilter || _isApplyChangesFilter) {
			return false;
		} else {
			return true;
		}
	}

	// SPR-Ph1-1505 changed signature of method to accept project node
	private void setProjectsToStream(CscTreeNode projectNode) {

		String sProjects = _itree.getEnvFrame().getProjects();

		if (sProjects != null) {
			_httpComm.addFormParameter("projects", sProjects);
		}
		String eProject = _itree.getEnvFrame().getProject();
		// In case of changes only Project Paramter is set from
		// setProjectsToStream method
		if (eProject != null && eProject.length() > 0 && !isChangesOnlyTree()) {
			_httpComm.addFormParameter("project", eProject);
			_itree.getEnvFrame().setnewProjInCriteriaList(eProject);
		} else {
			if (projectNode != null && projectNode.getProjectName() != null) {
				_httpComm.addFormParameter("project", projectNode
						.getProjectName());
			}
		}
	}
	
	private void setProjectsToPlanCriteria(CscTreeNode projectNode, PlanCriteriaTO planCriteria) {

		String sProjects = _itree.getEnvFrame().getProjects();
		if (sProjects != null)
			planCriteria.setProjects(sProjects);

		String eProject = _itree.getEnvFrame().getProject();
		// In case of changes only Project Paramter is set from
		// setProjectsToStream method
		if (eProject != null && eProject.length() > 0 && !isChangesOnlyTree()) {
			planCriteria.setProjectName(eProject);
			_itree.getEnvFrame().setnewProjInCriteriaList(eProject);
		} else {
			if (projectNode != null && projectNode.getProjectName() != null)
				planCriteria.setProjectName(projectNode.getProjectName());
		}
	}

	/**
	 * Returns the _isApplyChangesFilter.
	 * 
	 * @return boolean
	 */
	public boolean is_isApplyChangesFilter() {
		return _isApplyChangesFilter;
	}

	/**
	 * Returns the _isEntireTableFilter.
	 * 
	 * @return boolean
	 */
	public boolean is_isEntireTableFilter() {
		return _isEntireTableFilter;
	}

	/**
	 * Returns the _isPromotionFilter.
	 * 
	 * @return boolean
	 */
	public boolean is_isPromotionFilter() {
		return _isPromotionFilter;
	}

	public JPopupMenu get_treePopupMenu() {
		return _treePopupMenu;
	}

	public void removeSelectedNode() {
		EnvironmentFrame ef = _itree.getEnvFrame();
		ef.cleanupTable();
		CscTreeNode nod = getSelectedNode();
		CscTreeNode parnt = (CscTreeNode) nod.getParent();
		parnt.remove(nod);
		updateUI();
	}

	public EnvironmentElement getEnvironment() {
		return _env;
	}
	
	public boolean hasValidProject() {
		return _validProject;
	}
	
	public boolean hasInquiryNode(){
		CscTreeNode root = (CscTreeNode)((CscTreeModel)getModel()).getRoot();
		return hasInquiryNode(root);
	}
	
	private boolean hasInquiryNode(CscTreeNode node) {
   
		if (!node.hasUpdateAuthority())
    	   return true;
		
        if (node.getChildCount() >= 0) {
            for (Enumeration<CscTreeNode> e=node.children(); e.hasMoreElements(); ) {
               	if ( hasInquiryNode((CscTreeNode)e.nextElement()) )
               		return true;
            }
        }
        return false;
    }
	
	// WMABASEIXI-4515
	public void setAutoExpanding(boolean autoExpanding) {
		this.autoExpanding = autoExpanding;
	}
	
	public boolean isAutoExpanding() {
		return autoExpanding;
	}
	
	public boolean hasDisabledNode(){
		CscTreeNode root = (CscTreeNode)((CscTreeModel)getModel()).getRoot();
		return hasDisabledNode(root);
	}
	
	private boolean hasDisabledNode(CscTreeNode node) {
   
		if ( node.isDisabled() )
    	   return true;
		
        if (node.getChildCount() >= 0) {
            for (Enumeration<CscTreeNode> e=node.children(); e.hasMoreElements(); ) {
               	if ( hasDisabledNode((CscTreeNode)e.nextElement()) )
               		return true;
            }
        }
        return false;
    }
	// end WMABASEIXI-4515
}
