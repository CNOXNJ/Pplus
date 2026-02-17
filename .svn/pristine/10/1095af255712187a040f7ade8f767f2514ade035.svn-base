/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;
import com.csc.fsg.life.xg.utils.*;

public class ActionDeleteNode extends AbstractAction {

	private static final long serialVersionUID = 7898964484619527066L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private XGTreeNode node;
	private DNDFrame parentFrame;
	private XGTree tree;

	public ActionDeleteNode() {
		super();
	}

	public ActionDeleteNode(String s, XGTreeNode node, XGTree tree,
			DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.tree = tree;
		this.parentFrame = parentFrame;
	}

	public void actionPerformed(ActionEvent arg0) {

		if (((XGTreeNode) node.getParent()).isRoot()) {
			int flag = JOptionPane.showInternalConfirmDialog(parentFrame, "About to delete..."
					+ node.toString() + " Are you sure ?");
			if (flag == JOptionPane.YES_OPTION) {
				deleteModelFromTree(tree, node);
			} else {
				log.info("Not Accepted");
			}
		} else {
			deleteNode(node, tree);
		}
	}

	public void deleteNode(XGTreeNode node, XGTree tree) {
		try {
			XGTreeModel model = (XGTreeModel) tree.getModel();
			if (!node.isAssignedValue()) {
				updateSrcNodeProperties(node);
			}
			IndexHelper.deleteSrcMapElement(parentFrame.getMap(), model, node);
		} catch (Exception e) {
			log.error("", e);
		}
		tree.revalidate();
	}

	private void updateSrcNodeProperties(XGTreeNode node) {
		// Get the source tree.
		XGTreeModel model = (XGTreeModel) parentFrame.getSourceTree().getModel();

		// Get the source node in the source tree.
		XGTreeNode srcNode = IndexHelper.getNode(model, node.getOldParentPath(), parentFrame.isOpenMap());

		// If a source node was found, then ...
		if (srcNode != null) {
			// Decrement the drag count.
			srcNode.decrementDragCount();
			if (srcNode.getDragCount() == 0) {
				srcNode.setDragged(false);

				// For remapping, update the ocunt after a successful drag n
				// drop.
				parentFrame.updateRemappingCount();
			}
			model.reload(srcNode);
			parentFrame.getSourceTree().revalidate();
			parentFrame.getTargetTree().revalidate();
		}
	}

	public void deleteModelFromTree(XGTree tree, XGTreeNode node) {

		boolean srcSideDelete = false;
		if (tree instanceof XGSrcTree) {
			srcSideDelete = true;
		}

		XGTreeModel model = (XGTreeModel) tree.getModel();
		XGTreeNode rootNode = (XGTreeNode) model.getRoot();

		int index = rootNode.getIndex(node);

		model.removeNodeFromParent(node);

		if (srcSideDelete) {
			parentFrame.getSelectionPanel().getSrcDataList().remove(index);
			XGTreeModel trgModel = (XGTreeModel) parentFrame.getTargetTree().getModel();
			IndexHelper.removeSrcMappings(trgModel, node.toString(), parentFrame.getMap());

		} else {
			parentFrame.getSelectionPanel().getTrgDataList().remove(index);
			XGTreeModel srcModel = (XGTreeModel) parentFrame.getSourceTree().getModel();
			IndexHelper.updateSrcNodes(parentFrame.getMap(), srcModel, node, parentFrame.isOpenMap());
		}

		if (rootNode.getChildCount() < 1) {
			if (srcSideDelete) {
				parentFrame.getSelectionPanel().resetSrcSelection();
			} else {
				parentFrame.getSelectionPanel().resetTrgSelection();
			}
			return;
		}

		String indNlabel = IndexHelper.getIndexNLabel(node.toString());
		Tokenizer tokenizer = new Tokenizer(indNlabel, "\t");
		int ind = Integer.parseInt(tokenizer.nextToken());
		if (ind == -1) {
			return;
		}

		IndexHelper.updateIndexes(node, rootNode);
		// Update paths, if TargetNode is deleted Update TargetPaths else
		// SrcPatsh
		IndexHelper.updatePaths(parentFrame.getMap(), node.toString(), srcSideDelete);
	}
}
