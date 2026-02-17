package com.csc.fsg.life.xg.ui.functiontree;

import java.awt.*;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;

public class ParamTreeRenderer extends DefaultTreeCellRenderer {

	private static final long serialVersionUID = 8531790096144686304L;

	public ParamTreeRenderer() {
		super();
	}

	public Component getTreeCellRendererComponent(JTree tree, Object value,
			boolean sel, boolean expanded, boolean leaf, int row,
			boolean hasFocus) {

		super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);

		if (!sel)
			setForeground(Color.black);
		else
			setForeground(Color.blue);

		ParamNode node = (ParamNode) value;
		ImageIcon icon = null;

		if (node.isSelected())
			setForeground(Color.red);

		setIcon(icon);

		return this;
	}
}
