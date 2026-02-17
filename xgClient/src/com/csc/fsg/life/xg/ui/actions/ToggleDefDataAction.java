/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.translation.TranslationFrame;

public class ToggleDefDataAction extends TranslationAction {

	private static final long serialVersionUID = -6695869997398559344L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private TranslationFrame frame;

	public ToggleDefDataAction(String name, Icon icon) {
		super(name, icon);
	}

	public ToggleDefDataAction(XGApplet applet, String name, Icon icon) {
		super(applet, name, icon);
	}

	public ToggleDefDataAction(TranslationFrame frame, String name, Icon icon) {
		super(frame.getApplet(), name, icon);
		this.frame = frame;
	}

	public void actionPerformed(ActionEvent e) {
		WaitCursor waitCursor = null;
		try {
			waitCursor = applet.getWaitCursor();
			waitCursor.on();

			String command = e.getActionCommand();
			if (command.equalsIgnoreCase("Back to Definition")) {
				frame.showDefinition();
				((RoundedButton) e.getSource()).setText("Data/Variations");
			} else if (command.equalsIgnoreCase("Data/Variations")) {
				frame.showDataVar();
				((RoundedButton) e.getSource()).setText("Back to Definition");
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(frame, ex.getMessage());
			log.error("", ex);
		} finally {
			if (waitCursor != null) {
				waitCursor.off();
			}
		}
	}
}
