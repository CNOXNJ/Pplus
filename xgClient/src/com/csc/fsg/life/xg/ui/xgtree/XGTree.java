package com.csc.fsg.life.xg.ui.xgtree;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

import javax.swing.JTree;
import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeModelEvent;
import javax.swing.event.TreeModelListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.event.TreeWillExpandListener;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class XGTree extends JTree implements TreeModelListener,
		TreeSelectionListener, MouseListener {

	private static final long serialVersionUID = 6712689350092120704L;
	protected DNDFrame parentFrame = null;

	/**
	 * Constructor for XGTree
	 */
	public XGTree() {
		super();
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(Object[] arg0) {
		super(arg0);
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(Vector<?> arg0) {
		super(arg0);
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(Hashtable<?, ?> arg0) {
		super(arg0);
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(TreeNode arg0) {
		super(arg0);
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(TreeNode arg0, boolean arg1) {
		super(arg0, arg1);
		init();
	}

	/**
	 * Constructor for XGTree
	 */
	public XGTree(TreeModel arg0) {
		super(arg0);
		init();

	}

	public void init() {
		getSelectionModel().setSelectionMode(TreeSelectionModel.DISCONTIGUOUS_TREE_SELECTION);
		// getSelectionModel().setSelectionMode(TreeSelectionModel.CONTIGUOUS_TREE_SELECTION);
		addTreeSelectionListener(this);
		addMouseListener(this);
		addTreeWillExpandListener(new MyTreeWillExpandListener());
	}

	/**
	 * @see TreeModelListener#treeNodesChanged(TreeModelEvent)
	 */
	public void treeNodesChanged(TreeModelEvent arg0) {
	}

	/**
	 * @see TreeModelListener#treeNodesInserted(TreeModelEvent)
	 */
	public void treeNodesInserted(TreeModelEvent arg0) {
	}

	/**
	 * @see TreeModelListener#treeNodesRemoved(TreeModelEvent)
	 */
	public void treeNodesRemoved(TreeModelEvent arg0) {
	}

	/**
	 * @see TreeModelListener#treeStructureChanged(TreeModelEvent)
	 */
	public void treeStructureChanged(TreeModelEvent arg0) {
	}

	/**
	 * @see TreeSelectionListener#valueChanged(TreeSelectionEvent)
	 */
	public void valueChanged(TreeSelectionEvent arg0) {
		if(parentFrame != null ){
	    	TreePath selectionPath = getSelectionPath();
	    	if( selectionPath != null ) {
				XGTreeNode treeNode = (XGTreeNode) selectionPath.getLastPathComponent();
				if(!treeNode.isAssignedValue())
					parentFrame.setStatusText(treeNode.getCompletePath(" > "));
				else parentFrame.setStatusText("Constant Value : "+treeNode);
			}
		}
	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {

	}

	public void mouseExited(MouseEvent me) {

	}

	public void mousePressed(MouseEvent me) {
		int selRow = getRowForLocation(me.getX(), me.getY());
		TreePath selPath = getPathForLocation(me.getX(), me.getY());
		if (selRow != -1) {
			setSelectionPath(selPath);
		}

	}

	public void mouseReleased(MouseEvent me) {

	}

	public static void main(String[] args) {
	}

	public void expandTree() {

		XGTreeModel model = (XGTreeModel) getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();
		Enumeration enumeration = root.breadthFirstEnumeration();
		XGTreeNode node = null;
		while (enumeration.hasMoreElements()) {
			node = (XGTreeNode) enumeration.nextElement();
			if (!node.isVisible())
				continue;
			XGTreeNode parentNode = (XGTreeNode) node.getParent();

			if (parentNode != null)
				expandPath(new TreePath(parentNode.getPath()));
		}
		updateUI();
	}

	public void collapseAll() {
		int row = getRowCount() - 1;
		while (row >= 0) {
			collapseRow(row);
			row--;
		}
	}

	public class MyTreeWillExpandListener implements TreeWillExpandListener {

		public void treeWillExpand(TreeExpansionEvent evt) {
			// Get the path that will be expanded
			TreePath path = evt.getPath();
			Object xgTreeNode = path.getLastPathComponent();
			if (xgTreeNode instanceof XGTreeNode) {
				XGTreeNode expandingNode = (XGTreeNode) xgTreeNode;
				expandingNode.setExpanded(true);
			}
		}

		public void treeWillCollapse(TreeExpansionEvent evt) {
			TreePath path = evt.getPath();
			Object xgTreeNode = path.getLastPathComponent();
			if (xgTreeNode instanceof XGTreeNode) {
				XGTreeNode collapsingNode = (XGTreeNode) xgTreeNode;
				collapsingNode.setExpanded(false);
			}
		}
	}
}
