/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.FontChooser;

public class ActionFontChooser extends AbstractAction {

	private static final long serialVersionUID = 4590401046532169561L;
	private XGApplet applet;

	public ActionFontChooser(XGApplet applet) {
		super();
		this.applet = applet;
	}

	public void actionPerformed(ActionEvent event) {

		JOptionPane.showMessageDialog(applet, "These color changes are only applicable to Metal Look and Feel");
		FontChooser fontchooser = new FontChooser(applet);
		fontchooser.setVisible(true);
		applet.getDesktopPane().add(fontchooser, Integer.valueOf(2));
		try {
			fontchooser.setSelected(true);
		} catch (Exception e) {
		}
		fontchooser.toFront();
	}
}
