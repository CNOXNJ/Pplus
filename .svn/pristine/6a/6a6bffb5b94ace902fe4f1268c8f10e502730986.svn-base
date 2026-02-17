package com.csc.fsg.life.xg.ui.actions;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

import javax.swing.AbstractAction;
import javax.swing.AbstractListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListModel;
import javax.swing.WindowConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.MapperHelper;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;

public class ActionViewMappings extends AbstractAction {

	private static final long serialVersionUID = -4429216730661919448L;

	// Node selected by context menu in source tree.
	private XGTreeNode node;
	private DNDFrame parentFrame;

	// List of mappings for the selected source node.
	private JList pathList;
	private NodeListModel model;

	// Dialog to select mapping from.
	private JDialog dialog;

	/**
	 * Constructor for ActionViewMappings
	 */
	public ActionViewMappings(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	/**
	 **/
	public void actionPerformed(ActionEvent ae) {
		String value = ae.getActionCommand();
		// System.out.println("Action: " + value);

		// If the user selected OK on the dialog.
		if (value.equals("OK")) {
			int idx = pathList.getSelectedIndex();
			if (idx < 0) {
				JOptionPane.showMessageDialog(parentFrame, "Select the desired mapping from the list");
			} else {
				selectMapping(idx);
			}
		}

		// If the user selected Cancel on the dialog
		else if (value.equalsIgnoreCase("Cancel")) {
			dialog.dispose();
		}

		// Else, the view mappings menu was selected.
		else {
			// Get the full path to the selected node.
			TreePath path = new TreePath(node.getPath());
			XGTreeNode sourceNode = (XGTreeNode) path.getLastPathComponent();
			String sourceNodePath = MapperHelper.fixupPath(sourceNode);
			// System.out.println("\nViewing source path: " + sourceNodePath);

			Vector<XGTreeNode> matchList = getMatchList(sourceNodePath);
			model = new NodeListModel(matchList);
			if (matchList.size() == 1) {
				selectMapping(0);
			} else {
				showDialog(model);
			}
		}
	}

	/**
	 * Gets the list of matching nodes in the target tree for the selected
	 * source path.
	 */
	public Vector<XGTreeNode> getMatchList(String sourceNodePath) {
		// Get the root of the target tree.
		XGTrgTree targetTree = parentFrame.getTargetTree();
		XGTreeModel model = (XGTreeModel) targetTree.getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();

		// Iterate over all nodes in the tree.
		Vector<XGTreeNode> matchList = new Vector<XGTreeNode>();
		for (Enumeration<XGTreeNode> enumeration = root.breadthFirstEnumeration(); enumeration.hasMoreElements();) {
			XGTreeNode nextTargetNode = enumeration.nextElement();
			XGTreeNode parentNode = (XGTreeNode) nextTargetNode.getParent();

			// System.out.println("next target: " + nextTargetNode);

			if (parentNode != null && nextTargetNode.isDraggedNDropped()) {
				// Will be null when this node is a constant.
				TreePath tp = nextTargetNode.getOldParentPath();
				if (tp == null) {
					continue;
				}

				// Get the full path of this mapped source node.
				XGTreeNode nextSourceNode = (XGTreeNode) tp.getLastPathComponent();
				String nextSourceNodePath = MapperHelper.fixupPath(nextSourceNode);
				// System.out.println("next source path: " + nextSourceNodePath);

				if (nextSourceNodePath.equals(sourceNodePath)) {
					// System.out.println("found target match: " +
					matchList.add(parentNode);
				}
			}
			// else System.out.println(" ... skipping.");
		}

		return matchList;
	}

	public Vector<XGTreeNode> getMatchingNodes(String sourceNodePath) {
		// Get the root of the target tree.
		XGTrgTree targetTree = parentFrame.getTargetTree();
		XGTreeModel model = (XGTreeModel) targetTree.getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();

		// Iterate over all nodes in the tree.
		Vector<XGTreeNode> matchList = new Vector<XGTreeNode>();
		for (Enumeration<XGTreeNode> enumeration = root.breadthFirstEnumeration(); enumeration.hasMoreElements();) {
			XGTreeNode nextTargetNode = enumeration.nextElement();

//			String pathFromRoot = nextTargetNode.getCompletePath(Constants.TREE_PATH_DELIMTER);
			TreePath path = new TreePath(nextTargetNode.getPath());
			String pathFromRoot = MapElement.parseTreePath(path.toString());
			pathFromRoot = Constants.TARGET_TREE_ROOT + pathFromRoot;

			if( pathFromRoot == null ) continue;
			if( !pathFromRoot.equals(sourceNodePath) )
				continue;
			matchList.add(nextTargetNode);
		}

		return matchList;
	}

	private void selectMapping(int idx) {
		// Scroll to and select the mapping.
		XGTreeNode targetNode = model.getNode(idx);
		TreePath treePath = new TreePath(targetNode.getPath());

		parentFrame.getTargetTree().scrollPathToVisible(treePath);
		parentFrame.getTargetTree().setSelectionPath(treePath);

		if (dialog != null) {
			dialog.dispose();
		}
	}

	public static class NodeListModel extends AbstractListModel {

		private static final long serialVersionUID = -4869038458777918161L;
		private List<XGTreeNode> nodes;

		public NodeListModel(List<XGTreeNode> nodes) {
			this.nodes = nodes;
		}

		public int getSize() {
			return nodes.size();
		}

		public Object getElementAt(int index) {
			XGTreeNode thisNode = getNode(index);
			if (thisNode instanceof ValueMutableTreeNode) {
				String path = ((ValueMutableTreeNode)thisNode).getCompletePath(true);
				return MapElement.fixupPath(path, false);
			}
			return MapperHelper.fixupPath(thisNode, false);
		}

		public XGTreeNode getNode(int index) {
			return nodes.get(index);
		}
	}

	private void showDialog(ListModel model) {
		pathList = new JList(model);

		MouseListener mouseListener = new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int index = pathList.locationToIndex(e.getPoint());
					selectMapping(index);
				}
			}
		};
		pathList.addMouseListener(mouseListener);

		dialog = new JOptionPane().createDialog(parentFrame, "Select the desierd mapping to scroll to:");
		initComponents();
		dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
	}

	private void initComponents() {
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(getPanel(pathList), BorderLayout.CENTER);

		JPanel buttonsPanel = getButtonsPanel();

		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout());
		contentPane.add(mainPanel, BorderLayout.CENTER);
		contentPane.add(buttonsPanel, BorderLayout.SOUTH);
		dialog.setContentPane(contentPane);

		Utils.setRelativeSize(dialog, parentFrame, 2, 1.5);
		dialog.setResizable(true);
		// dialog.show();
		dialog.setVisible(true);
	}

	private JPanel getButtonsPanel() {
		JPanel buttonsPanel = new JPanel();

		JButton okButton = new JButton("OK");
		buttonsPanel.add(okButton);
		okButton.addActionListener(this);

		JButton cancelButton = new JButton("Cancel");
		buttonsPanel.add(cancelButton);
		cancelButton.addActionListener(this);

		return buttonsPanel;
	}

	private JPanel getPanel(JList list) {
		JPanel panel = new JPanel();
		JScrollPane scroll = new JScrollPane(list);
		panel.setLayout(new BorderLayout());
		panel.setBorder(new EtchedBorder());
		panel.add(scroll, BorderLayout.CENTER);
		return panel;
	}
}
