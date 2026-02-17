/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import javax.swing.*;

/**
 * Class ErrorFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ErrorFrame extends JInternalFrame {

	/**
	 * Constructor ErrorFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param txt
	 */

	public ErrorFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, String txt) {

		super(title, resizable, closable, maximizable, iconifiable);
		JTextPane textPane = new JTextPane();

		textPane.setFont(new java.awt.Font("dialog", 0, 11));
		textPane.setText("\n" + txt);
		textPane.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(textPane);

		setContentPane(scrollPane);
		setVisible(true);
	}
}
