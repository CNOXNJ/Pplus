/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.*;
import javax.swing.plaf.metal.*;

/**
 * @version 1.0 01/12/99
 */

public class CscTextIcons extends MetalIconFactory.TreeLeafIcon {

	protected String label;

	/**
	 * Constructor CscTextIcons
	 * 
	 * @param lbl
	 */

	public CscTextIcons(String lbl) {

		label = lbl;
	}

	/**
	 * Method paintIcon
	 * 
	 * @param c
	 * @param g
	 * @param x
	 * @param y
	 */

	public void paintIcon(Component c, Graphics g, int x, int y) {

		super.paintIcon(c, g, x, y);
		if (label != null) {
			FontMetrics fm = g.getFontMetrics();

			int offsetX = (getIconWidth() - fm.stringWidth(label)) / 2;
			int offsetY = (getIconHeight() - fm.getHeight()) / 2 - 2;

			g.drawString(label, x + offsetX, y + offsetY + fm.getHeight());
		}
	}

}
