package com.csc.fsg.life.pw.client.plaf;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.io.Serializable;

import javax.swing.Icon;
import javax.swing.UIDefaults;
import javax.swing.border.LineBorder;
import javax.swing.plaf.BorderUIResource;

import com.jgoodies.looks.plastic.PlasticXPLookAndFeel;

/* Modifications: T0111 */

public class CscPlasticXPLookAndFeel extends PlasticXPLookAndFeel {

	protected void initClassDefaults(UIDefaults table) {
		super.initClassDefaults(table);

		final String UI_CLASSNAME_PREFIX = "com.jgoodies.looks.plastic.PlasticXP";
		Object[] uiDefaults = {
				// Uses a smooth icon
		        "CheckBoxUI", UI_CLASSNAME_PREFIX + "CheckBoxUI",

				// T0111: no longer applicable
		        // Renders a circle, not the star ("*") character
		        //"PasswordFieldUI", UI_CLASSNAME_PREFIX + "PasswordFieldUI",

		        // Uses a smooth icon
		        "RadioButtonUI", UI_CLASSNAME_PREFIX + "RadioButtonUI",

		        // Changed buttons
		        "SpinnerUI", UI_CLASSNAME_PREFIX + "SpinnerUI",

				// TODO: Create CscLabelPane by extending JTextPane - Install UI here
				// "LabelPaneUI", CUSTOM_UI_CLASSNAME_PREFIX + "LabelPaneUI",
		};

		table.putDefaults(uiDefaults);
	}

	/**
	 * Initializes the PlasticXP component defaults.
	 * 
	 * @param table
	 *            the UIDefaults table to work with
	 */
	protected void initComponentDefaults(UIDefaults table) {
		super.initComponentDefaults(table);

		// T0111 - set frame border and tree icons
		Object[] defaults = {
				"TextPane.background", table.get("control"),
		 		"InternalFrame.border", new BorderUIResource(
				        new LineBorder(new Color(102, 102, 102))),
				        
	            "Tree.expandedIcon",     new ExpandedTreeIcon(),
	            "Tree.collapsedIcon",    new CollapsedTreeIcon()
				};
		table.putDefaults(defaults);
	}

	// T0111 - set tree icons
    /**
     * Paints a minus sign button icon used in trees.
     * Uses a white background, gray border, and black foreground.
     */
    private class ExpandedTreeIcon implements Icon, Serializable {

		protected static final int SIZE      = 9;
		protected static final int HALF_SIZE = 4;

		public void paintIcon(Component c, Graphics g, int x, int y) {
            g.setColor(Color.WHITE);
			g.fillRect(x, y, SIZE - 1, SIZE - 1);
			g.setColor(Color.GRAY);
			g.drawRect(x, y, SIZE - 1, SIZE - 1);
			g.setColor(Color.BLACK);
			g.drawLine(x + 2, y + HALF_SIZE, x + (SIZE - 3), y + HALF_SIZE);
		}

		public int getIconWidth()  { return SIZE; }
		public int getIconHeight() { return SIZE; }
    }


	// T0111 - set tree icons
    /**
     * The plus sign button icon used in trees.
     */
    private class CollapsedTreeIcon extends ExpandedTreeIcon {
		public void paintIcon(Component c, Graphics g, int x, int y) {
			super.paintIcon(c, g, x, y);
			g.drawLine(x + HALF_SIZE, y + 2, x + HALF_SIZE, y + (SIZE - 3));
		}
    }
}
