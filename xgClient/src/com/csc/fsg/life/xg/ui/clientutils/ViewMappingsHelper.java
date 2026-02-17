package com.csc.fsg.life.xg.ui.clientutils;

import java.util.*;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.mapper.*;

public class ViewMappingsHelper {

	DNDFrame frame;

	public ViewMappingsHelper(DNDFrame frame) {
		super();
		this.frame = frame;
	}

	public void setMappingPaths() {
		XGSrcTree srcTree = frame.getSourceTree();
		XGTreeModel srcModel = (XGTreeModel) srcTree.getModel();
		srcModel.setMappedSourcePaths(getAllDraggedNodePaths());

		XGTrgTree trgTree = frame.getTargetTree();
		XGTreeModel trgModel = (XGTreeModel) trgTree.getModel();
		trgModel.setMappedPaths(getAllDroppedNodePaths());
	}

	private List<TreePath> getAllDraggedNodePaths() {

		List<TreePath> list = new ArrayList<TreePath>();

		XGTreeModel model = (XGTreeModel) frame.getSourceTree().getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();
		Enumeration enumeration = root.breadthFirstEnumeration();

		XGTreeNode node = null;

		while (enumeration.hasMoreElements()) {
			node = (XGTreeNode) enumeration.nextElement();
			if (node.isDragged())
				list.add(new TreePath(node.getPath()));
		}
		return list;
	}

	private List<TreePath> getAllDroppedNodePaths() {

		List<TreePath> list = new ArrayList<TreePath>();
		XGTreeModel model = (XGTreeModel) frame.getTargetTree().getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();
		Enumeration enumeration = root.breadthFirstEnumeration();

		XGTreeNode node = null;

		while (enumeration.hasMoreElements()) {
			node = (XGTreeNode) enumeration.nextElement();
			if (node.isDropped())
				list.add(new TreePath(node.getPath()));
		}
		return list;
	}
	
    public void showOnlyMappedElements(boolean b)
    {
        XGSrcTree srcTree = frame.getSourceTree();
        XGTreeModel srcModel = (XGTreeModel) srcTree.getModel();
        srcModel.activateFilter(b);
        srcModel.reload();

        XGTrgTree trgTree = frame.getTargetTree();
        XGTreeModel trgModel = (XGTreeModel) trgTree.getModel();
        trgModel.activateFilter(b);
        trgModel.reload();

        if (b)
        {
            srcTree.expandTree();
            trgTree.expandTree();
        }
        else
        {
            frame.expandSrcNTrgMappedNodes(srcModel, trgModel);
        }
    }
}
