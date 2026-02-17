/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.Icon;
import javax.swing.JOptionPane;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.translation.TranslationFrame;

public class ChangeViewAction extends TranslationAction {

	private static final long serialVersionUID = 144616725080723324L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private TranslationFrame frame = null;

	public ChangeViewAction(TranslationFrame frame, String name, Icon icon) {
		super(frame.getApplet(), name, icon);
		this.frame = frame;
	}

	public ChangeViewAction(String name, Icon icon) {
		super(name, icon);
	}

	public void actionPerformed(ActionEvent ae) {
		try {
			frame.changeFunction();
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
		}
	}
}
