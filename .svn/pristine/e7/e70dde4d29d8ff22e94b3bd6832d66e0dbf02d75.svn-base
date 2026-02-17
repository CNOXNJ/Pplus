/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.Enumeration;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.utils.IndexHelper;

public class ActionRemoveRemappings extends AbstractAction {

	private static final long serialVersionUID = -5822854263229879192L;
	private XGTreeNode node;
	private DNDFrame parentFrame;

	public ActionRemoveRemappings() {
		super();
	}

	public ActionRemoveRemappings(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	public void actionPerformed(ActionEvent arg0) {
		processAction();
	}
	

	public void processAction() {
		if (((XGTreeNode) node.getParent()).isRoot()) {
			int flag = JOptionPane.showInternalConfirmDialog(parentFrame, "Are you sure, you want to remove all the Re-Mappings ?");
			if (flag != JOptionPane.YES_OPTION) {
				return;
			}
		}
		deleteRemappingsInThread(node);		
	}

	private void removeNode(XGTreeNode draggedNdroppedNode) {
		XGTreeModel trgModel = (XGTreeModel) parentFrame.getSourceTree().getModel();
		XGTreeModel srcModel = (XGTreeModel) parentFrame.getSourceTree().getModel();
		XGTreeNode targetNode = (XGTreeNode) draggedNdroppedNode.getParent();
		trgModel.removeNodeFromParent(draggedNdroppedNode);

		// Get the source node in the source tree.
		XGTreeNode srcNode = IndexHelper.getNode(srcModel, draggedNdroppedNode.getOldParentPath(), parentFrame.isOpenMap());
		// If a source node was found, then ...
		if (srcNode != null) {
			// Decrement the drag count.
			srcNode.decrementDragCount();
			if (srcNode.getDragCount() == 0)
				srcNode.setDragged(false);

			targetNode.setDropped(false);
		}
	}
	private void deleteRemappingsInThread(final XGTreeNode node) {
		Thread backgroundThread = new Thread() {
			public void run() {
				ProgressBarFrame progressBarFrame = new ProgressBarFrame(parentFrame,"Removing Remapping(s)");
				progressBarFrame.showProgress(true);
				try {
					deleteRemappings(node);
					parentFrame.updateRemappingCount();
					parentFrame.getSourceTree().updateUI();
					parentFrame.getTargetTree().updateUI();					
				} finally {
					progressBarFrame.dispose();
				}
			}
		};
		backgroundThread.start();
	}
	public void deleteRemappings(XGTreeNode node) {
		if (node.isDraggedNDropped()) {
			removeNode(node);
			return;
		}
		Enumeration subTree = node.breadthFirstEnumeration();
		while (subTree.hasMoreElements()) {
			XGTreeNode nextNode = (XGTreeNode) subTree.nextElement();
			if( nextNode.equals(node) )
				continue;
			deleteRemappings(nextNode);
		}
	}
}
