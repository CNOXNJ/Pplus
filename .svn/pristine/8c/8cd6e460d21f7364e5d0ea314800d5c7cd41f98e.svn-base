package com.csc.fsg.life.pw.client.mdi;

import java.util.HashMap;

import javax.swing.*;

import com.csc.fsg.life.pw.client.action.ActionQuickBar;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/* Modifications: T0091 */

/**
 * QuickBar: A toolbar that holds iconified frames
 */
public class QuickBar extends JToolBar {
	private ProductWizardApplet _applet;

	private HashMap<JInternalFrame, JButton> _quickBarMap = new HashMap<JInternalFrame, JButton>();

	public QuickBar(ProductWizardApplet applet) {
		super(SwingConstants.VERTICAL);
		_applet = applet;
	}

	/**
	 * Add a frame to the quickbar
	 * 
	 * @param frame
	 */
	public void add(JInternalFrame frame) {
		if (!_quickBarMap.containsKey(frame)) {
			ImageIcon icon = null;
			if (frame instanceof AuditLog)
				icon = ImageLoader.AUDIT_FRAME_ICON;
			else if (frame instanceof ErrorLog)
				icon = ImageLoader.ERROR_FRAME_ICON;
			else if (frame instanceof EnvironmentFrame) {
				EnvironmentFrame ef = (EnvironmentFrame) frame;
				if (ef.isEntireTableView())
					icon = ImageLoader.TABLE_FRAME_ICON;
				else if (ef.isApplyChangesView())
					icon = ImageLoader.CHANGES_FRAME_ICON;
				else
					icon = ImageLoader.TREE_FRAME_ICON;
			} else {
				icon = ImageLoader.WIZARD_FRAME_ICON;
			}
			// add a new button to the toolbar
			JButton button = add(new ActionQuickBar(_applet, frame, "", icon,
			        frame.getTitle()));
			// maintain frame/button relationship in a map
			_quickBarMap.put(frame, button);
			repaint();
		}
	}

	public void remove(JInternalFrame frame) {
		// remove frame from the toolbar and from our map
		if (_quickBarMap.containsKey(frame)) {
			JButton button = _quickBarMap.get(frame);
			remove(button);
			_quickBarMap.remove(frame);
			repaint();
		}
	}

}
