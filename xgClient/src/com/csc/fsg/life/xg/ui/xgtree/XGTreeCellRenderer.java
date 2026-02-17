/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.xgtree;

import java.awt.*;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;

public class XGTreeCellRenderer extends DefaultTreeCellRenderer {

	private static final long serialVersionUID = 2891204249617767927L;

	public XGTreeCellRenderer() {
		super();
	}

	public Component getTreeCellRendererComponent(JTree tree, Object value,
			boolean sel, boolean expanded, boolean leaf, int row,
			boolean hasFocus) {

		super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);

		if (!sel)
			setForeground(Color.black);
		else {
			setForeground(Color.blue);
			setBackground(Color.gray);
		}

		XGTreeNode node = (XGTreeNode) value;

		ImageIcon icon = null;

		if (node.isDraggedNDropped())
			icon = node.getDraggedNDroppedIcon();
		else if (node.isDropped())
			icon = node.getDroppedIcon();
		else if (node.isDragged())
			icon = node.getDraggedIcon();

		else if (!node.isRoot() && node.isEligibleForPrimary()
				&& tree instanceof XGTrgTree) {
			boolean hasPrimary = (node.getPrimaryPath() != null)
					&& (node.getPrimaryPath().trim().length() != 0);
			if (hasPrimary && node.isRuleApplied())
				icon = Images.getInstance().getDfltFilterNPrimaryApplied();
			else if (hasPrimary)
				icon = Images.getInstance().getDfltPrimaryApplied();
			else if (node.isRuleApplied())
				icon = Images.getInstance().getDfltFilterRuleApplied();
			else
				icon = node.getInitialIcon();
		} else if (!node.isRoot() && node instanceof CopyBookTreeNode
				&& ((XGTreeNode) node.getParent()).isRoot()
				&& tree instanceof XGTrgTree && node.isRuleApplied())
			icon = Images.getInstance().getDfltTargetNodeRule();
		else
			icon = node.getInitialIcon();

		if (node.getUsedInMap() && node.getConflict() == XGTreeNode.PATH_CONFLICT && 
				!node.isDragged() && !node.getRemoveRemapping() )
			setForeground(Color.red);
		else
			setForeground(Color.black);

		if (icon != null)
			setIcon(icon);

		setToolTipText(node.getTooltipText());

		return this;
	}
}