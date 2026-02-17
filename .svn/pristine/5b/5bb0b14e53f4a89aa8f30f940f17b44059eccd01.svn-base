/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.xgtree;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;
import com.csc.fsg.life.xg.ui.actions.ActionProperties;
import com.csc.fsg.life.xg.ui.actions.ActionDeleteNode;
import com.csc.fsg.life.xg.ui.actions.ActionRemoveRemappings;
import com.csc.fsg.life.xg.ui.actions.ActionShowPath;
import com.csc.fsg.life.xg.ui.actions.ActionLocateTarget;
import com.csc.fsg.life.xg.ui.actions.ActionMarkRemoved;
import com.csc.fsg.life.common.Images;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

/**
 **/
public class XGRemapTreeMenuListener extends XGTreeMenuListener {

	public XGRemapTreeMenuListener(XGTree tree, DNDFrame parentFrame) {
		super(tree, parentFrame);
	}

	protected void showPopupMenuItems(PopupMenuEvent e, TreePath path) {
		JPopupMenu m = (JPopupMenu) e.getSource();
		XGTreeNode node = (XGTreeNode) path.getLastPathComponent();
//		XGTreeNode parentNode = (XGTreeNode) node.getParent();

		/*
		 * System.out.println("Node: " + node.toString()); System.out.println("
		 * dragged: " + node.isDragged()); System.out.println(" dropped: " +
		 * node.isDropped()); System.out.println(" dnd : " +
		 * node.isDraggedNDropped()); if (parentNode != null) {
		 * System.out.println("Parent: " + parentNode.toString());
		 * System.out.println(" dragged: " + parentNode.isDragged());
		 * System.out.println(" dropped: " + parentNode.isDropped());
		 * System.out.println(" dnd : " + parentNode.isDraggedNDropped()); }
		 * System.out.println("");
		 */

		// If the node was dropped on the target tree then add the delete item
		// for
		// removal of this remapping.
		if ((tree instanceof XGDropTree) && node.isDraggedNDropped()) {
			JMenuItem deleteMenu = new JMenuItem(XGMapTreeMenuListener.DELETE);
			deleteMenu.setAction(new ActionDeleteNode(
					XGMapTreeMenuListener.DELETE, node, tree, parentFrame));
			deleteMenu.setIcon(Images.getInstance().deleteMenuIcon);
			m.add(deleteMenu);
		}

		// If the node has not yet been dragged from the source tree
		// for a remapping, then add the "mark removed" menu item.
		if ((tree instanceof XGDragTree) && // If this is the source tree.
				!node.isDragged() && // And this node hasn't been dragged
										// yet.
				!node.isRoot() && // And this isn't the root.
				node.getUsedInMap() && // And this node is used in some map.
				(node.getConflict() == XGTreeNode.PATH_CONFLICT)) // And this
																	// node
																	// needs
																	// remapping.
		{
			String menuText;
			if (node.getRemoveRemapping())
				menuText = "Un-mark Removed";
			else
				menuText = "Mark Removed";
			JMenuItem markRemoved = new JMenuItem(menuText);
			markRemoved.setAction(new ActionMarkRemoved(menuText, node,
					parentFrame));
			markRemoved.setIcon(Images.getInstance().deleteMenuIcon);
			m.add(markRemoved);
		}

		// Add properties node for all non-root nodes.
		if (!node.isRoot()) {
			JMenuItem pathMenu = new JMenuItem("Show Path");
			pathMenu.setAction(new ActionShowPath("Show Path", node,
					parentFrame));
			pathMenu.setIcon(Images.getInstance().pathMenuIcon);
			m.add(pathMenu);

			JMenuItem propsMenu = new JMenuItem(
					XGMapTreeMenuListener.PROPERTIES);
			propsMenu.setAction(new ActionProperties(
					XGMapTreeMenuListener.PROPERTIES, node, parentFrame));
			propsMenu.setIcon(Images.getInstance().propsMenuIcon);
			m.add(propsMenu);

			// If this is the source tree then add the locate
			// menu item.
			if (tree instanceof XGDragTree) {
				JMenuItem locateMenu = new JMenuItem("Closest Match(es)");
				locateMenu.setAction(new ActionLocateTarget(
						"Closest Match(es)", node, parentFrame));
				locateMenu.setIcon(Images.getInstance().findIcon);
				m.add(locateMenu);
			}
			else {
				JMenuItem removeRemappingsMenuItem = new JMenuItem("Remove Remapping(s)");
				removeRemappingsMenuItem.setAction(new ActionRemoveRemappings("Remove Remapping(s)", node, parentFrame));
				removeRemappingsMenuItem.setIcon(Images.getInstance().deleteMenuIcon);
				m.add(removeRemappingsMenuItem);
			}

		}
		
        if (node instanceof ValueMutableTreeNode && (tree instanceof XGTrgTree))
        {
            showMoreItems(m, node, tree);
        }

        if (node instanceof CopyBookTreeNode && (tree instanceof XGTrgTree))
        {
            showMoreOccurs(m, node);
        }
	}

}
