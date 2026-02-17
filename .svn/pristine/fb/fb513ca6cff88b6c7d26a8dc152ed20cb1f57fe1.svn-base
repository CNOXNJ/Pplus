/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.ColorChooser;

public class ActionColorChooser extends AbstractAction {

	private static final long serialVersionUID = -3490874164697986873L;
	private XGApplet applet;

	public ActionColorChooser(XGApplet applet) {
		super();
		this.applet = applet;
	}

	public void actionPerformed(ActionEvent event) {

		JOptionPane.showMessageDialog(applet, "These color changes are only applicable to Metal Look and Feel");
		ColorChooser colorchooser = new ColorChooser(applet);
		colorchooser.setVisible(true);
		applet.getDesktopPane().add(colorchooser, Integer.valueOf(2));
		try {
			colorchooser.setSelected(true);
		} catch (Exception e) {
		}
		colorchooser.toFront();
	}
}
