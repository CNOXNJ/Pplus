package com.csc.fsg.life.xg.ui.clientutils;

import javax.swing.Icon;
import javax.swing.JComponent;
import javax.swing.JLabel;

/**
 * Class CenteredImage
 */

public class CenteredImage extends JLabel {

	private static final long serialVersionUID = -1928850181008278081L;
	private int iconWidth;
	private int iconHeight;
	private JComponent pane;

	/**
	 * Constructor CenteredImage
	 * 
	 * @param image
	 * @param pane
	 */

	public CenteredImage(Icon image, JComponent pane) {

		super(image);
		this.pane = pane;

		iconWidth = image.getIconWidth();
		iconHeight = image.getIconHeight();
	}

	/**
	 * Method getX
	 * 
	 * @return
	 */

	public int getX() {
		return (int) ((pane.getBounds().getWidth() - iconWidth) / 2);
	}

	/**
	 * Method getY
	 * 
	 * @return
	 */

	public int getY() {
		return (int) ((pane.getBounds().getHeight() - iconHeight) / 2);
	}
}
