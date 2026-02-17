
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.*;
import java.awt.event.*;
import java.util.StringTokenizer;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.XGApplet;

/**
 * This class can be used to display a large amount of data in
 * the form of a pop-up dialog with a TextArea, for a Component
 * such as JApplet,JFrame etc...Inorder to display the information,
 * the pop-up dialog might show the scrollbars.
 *
 * @author Muralidhar R Gandham
 * @date 11-15-2001
 */

public final class XGDialog implements ActionListener {

	private Component parent = null;
	private String title = null;

	private JTextArea textArea = null;
	private JTextArea printArea = null;
	private JInternalFrame dialog = null;
	private boolean printOption = false;

	/**
	 * This constructor gives the default title "CscDialog"
	 * to the pop-up dialog
	 * @param parent
	 */

	public XGDialog(Component parent) {
		this("CscDialog", parent);
	}

	/**
	 * Constructor CscDialog
	 * @param title
	 * @param parent
	 */

	public XGDialog(String title, Component parent) {

		this.parent = parent;
		this.title = title;
		initialize();
	}

	/**
	 * Constructor CscDialog
	 * @param title
	 * @param parent
	 * @param printOption
	 */

	public XGDialog(String title, Component parent, boolean printOption) {

		this.parent = parent;
		this.title = title;
		this.printOption = printOption;
		initialize();
	}

	private void initialize() {

		JOptionPane optionPane = new JOptionPane();

		dialog = optionPane.createInternalFrame(parent, title);
		dialog.setSize(400, 300);
		dialog.setMaximizable(true);
		dialog.setIconifiable(true);
		dialog.setClosable(true);
		JPanel container = new JPanel();

		container.setLayout(new BorderLayout());

		textArea = new JTextArea();
		printArea = new JTextArea();
		textArea.setEditable(false);

		JPanel buttonsPanel = new JPanel();
		RoundedButton okButton = new RoundedButton("OK");

		okButton.addActionListener(this);
		buttonsPanel.add(okButton);

		if (printOption) {
			RoundedButton printButton = new RoundedButton("Print");

			printButton.addActionListener(this);
			buttonsPanel.add(printButton);
		}

		container.add(buttonsPanel, BorderLayout.SOUTH);

		// area.setPreferredSize(new Dimension(400,300));

		JScrollPane scrollPane =
			new JScrollPane(
				textArea,
				JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		container.add(scrollPane);
		dialog.setContentPane(container);
		dialog.setResizable(true);
	}

	/**
	 * This method 'has to' be invoked inorder to show the
	 * pop-up dialog
	 */

	public void show() {

		if (parent instanceof XGApplet) {
			dialog.setFrameIcon(((XGApplet) parent).getCscIcon());
			((XGApplet) parent).getDesktopPane().add(dialog, Integer.valueOf(2));
		}
		dialog.setVisible(true);
	}

	/**
	 * This method should be used to add all the display
	 * information to the textarea contained in the dialog
	 * @param information
	 */

	public void addInformation(String information) {

		if (information == null) {
			return;
		}
		textArea.append(information);
		addPrintInformation(information);
	}

	/**
	 * Method addPrintInformation
	 * @param information
	 */

	public void addPrintInformation(String information) {

		if (information == null) {
			return;
		}
		StringTokenizer tokenizer = new StringTokenizer(information, "\n");

		while (tokenizer.hasMoreTokens()) {
			printArea.append(processInfo(tokenizer.nextToken()) + "\n");
		}
	}

	private String processInfo(String information) {

		information = information.trim();
		if (information.length() <= 70) {
			return information;
		}
		StringBuffer retInfo = new StringBuffer();

		while (information.length() > 70) {
			retInfo.append(information.substring(0, 70));
			retInfo.append("\n");
			information = information.substring(70);
		}
		retInfo.append(information);
		return retInfo.toString();
	}

	/**
	 * Method actionPerformed
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		if (ae.getActionCommand().equals("Print")) {
			String text = textArea.getText();

			textArea.setText(printArea.getText());
			//		PrintUtilities.printComponent(textArea);
			textArea.setText(text);
		} else if (ae.getActionCommand().equals("OK")) {
			dialog.dispose();
		}
	}

}
