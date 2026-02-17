/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import javax.swing.*;

/**
 * Class CenteredImage
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CenteredImage extends JLabel {

	int _iconWidth;

	int _iconHeight;

	JToolBar _toolbar;

	JComponent _pane;

	/**
	 * Constructor CenteredImage
	 * 
	 * @param image
	 * @param pane
	 */

	public CenteredImage(Icon image, JComponent pane) {

		super(image);
		_pane = pane;

		_iconWidth = image.getIconWidth();
		_iconHeight = image.getIconHeight();
	}

	/**
	 * Method getX
	 * 
	 * @return
	 */

	public int getX() {
		return (int) ((_pane.getBounds().getWidth() - _iconWidth) / 2);
	}

	/**
	 * Method getY
	 * 
	 * @return
	 */

	public int getY() {
		return (int) ((_pane.getBounds().getHeight() - _iconHeight) / 2);
	}
}
