package com.csc.fsg.life.pw.client.mdi;

import java.awt.Container;
import java.beans.PropertyVetoException;

import javax.swing.DefaultDesktopManager;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import com.csc.fsg.life.pw.client.table.CscTable;

/**
 * DefaultDesktopManager subclass which iconifies frames to a QuickBar.
 */
public class PWDesktopManager extends DefaultDesktopManager {

	private QuickBar _quickBar;

	/**
	 * PWDesktopManager constructor
	 * 
	 * @param quickBar
	 */
	public PWDesktopManager(QuickBar quickBar) {
		_quickBar = quickBar;
	}

	/**
	 * Removes the frame from its parent and adds its icon to the quick bar.
	 * Original code taken from DefaultDesktopManager. Note de-iconify is out of
	 * scope of this desktop and takes place in ActionQuickBar.
	 * 
	 * @param f
	 *            the <code>JInternalFrame</code> to be iconified
	 */
	public void iconifyFrame(JInternalFrame f) {
		// JInternalFrame.JDesktopIcon desktopIcon;
		Container c;
		boolean findNext = f.isSelected();

		/*
		 * desktopIcon = f.getDesktopIcon(); if(!wasIcon(f)) { Rectangle r =
		 * getBoundsForIconOf(f); desktopIcon.setBounds(r.x, r.y, r.width,
		 * r.height); setWasIcon(f, Boolean.TRUE); }
		 */
		c = f.getParent();

		if (c == null)
			return;

		/*
		 * if (c instanceof JLayeredPane) { int layer =
		 * JLayeredPane.getLayer(f); JLayeredPane.putLayer(desktopIcon, layer); }
		 */

		// if (f.isMaximum()) {
		// try { f.setMaximum(false); } catch (PropertyVetoException e2) { }
		// }
		c.remove(f);
		// c.add(desktopIcon);
		c.repaint(f.getX(), f.getY(), f.getWidth(), f.getHeight());
		try {
			f.setSelected(false);
		} catch (PropertyVetoException e2) {
		}

		_quickBar.add(f);

		/* get topmost of the remaining frames */
		if (findNext) {
			activateNextFrame(c);
		}

	}

	private void activateNextFrame(Container c) {
		int i;
		JInternalFrame nextFrame = null;
		if (c == null)
			return;

		for (i = 0; i < c.getComponentCount(); i++) {
			if (c.getComponent(i) instanceof JInternalFrame) {
				nextFrame = (JInternalFrame) c.getComponent(i);
				break;
			}
		}

		if (nextFrame != null) {
			try {
				nextFrame.setSelected(true);
			} catch (PropertyVetoException e2) {
			}
			nextFrame.moveToFront();
		}

	}
	
	public void deactivateFrame(JInternalFrame f) {
		super.deactivateFrame(f);
	}
	
	public void activateFrame(JInternalFrame f) {
		super.activateFrame(f);
	}

}
