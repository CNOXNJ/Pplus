package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;
import java.beans.PropertyVetoException;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JInternalFrame;

import com.csc.fsg.life.pw.client.ProductWizardApplet;

/**
 * ActionQuickBar: the action when an icon on the QuickBar is clicked.
 * De-iconifies the frame.
 */
public class ActionQuickBar extends AbstractAction {

	private ProductWizardApplet _applet;

	private JInternalFrame _frame;

	public ActionQuickBar(ProductWizardApplet applet, JInternalFrame frame,
	        String text, ImageIcon icon, String toolTip) {
		super(text, icon);
		_applet = applet;
		_frame = frame;
		putValue(SHORT_DESCRIPTION, toolTip);
	}

	public void actionPerformed(ActionEvent e) {
		// de-iconify the frame
		try {
			_frame.setIcon(false);
		} catch (PropertyVetoException e2) {
		}
		_applet.getDesktopPane().add(_frame);
		if (_frame.isSelected()) {
			_frame.moveToFront();
		} else {
			try {
				_frame.setSelected(true);
			} catch (PropertyVetoException e2) {
			}
		}
		// remove the icon from the quickbar
		_applet.getQuickBar().remove(_frame);
	}

}
