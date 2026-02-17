/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import javax.swing.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.common.util.Constants;

import java.awt.*;
import java.awt.event.*;

/* Modifications: ENH961, CCCV-E501 */
//ENH961 - use ModalInternalFrame 
// CCCV-E501 - remove checking of productSystem

/**
 * This class is used to collect input of varying types. The parent container,
 * title and message are supplied by the caller. If requested, a custom document
 * will be applied, restricting input to alphanumeric of maxLength. Initial
 * input value may optionally be supplied. All input will be uppercased.
 * 
 * @author Carl E Ericksen
 * @since 03/25/2002
 */

public final class CscInputDialog {

	private ProductWizardApplet parent = null;

	private String message = null;

	private String title = null;

	private boolean alphanum = false;

	private int minSize = 0;

	private int maxSize = 0;

	private int viewLength = 0;

	private String initInput = null;

	private JTextField inputEF = null;

	private ModalInternalFrame modalFrame = null;

	private JButton okButton = null;

	private JButton cancelButton = null;

	private String retvalue = null;
	
	private boolean ifSubset;  //to Check for invalid values as subset name

	/**
	 * This constructor creates the pop-up dialog. All parameters are required
	 * except initial input.
	 * 
	 * @param parent
	 * @param message
	 * @param title
	 * @param alphanum
	 * @param minSize
	 * @param maxSize
	 * @param initInput
	 * @param ifSubset
	 */

	public CscInputDialog(ProductWizardApplet parent, Object message, String title,
			boolean alphanum, int minSize, int maxSize, int viewLength,
			String initInput, boolean ifSubset) {

		this.parent = parent;
		this.message = message.toString();
		this.title = title;
		this.alphanum = alphanum;
		this.maxSize = maxSize;
		this.initInput = initInput;
		this.minSize = minSize;
		this.viewLength = viewLength;
		this.ifSubset=ifSubset;
		initialize();
	}

	private void initialize() {

		JPanel container = new JPanel();

		container.setLayout(new BorderLayout());
		Component north = Box.createVerticalStrut(10);

		container.add(north, BorderLayout.NORTH);
		Component east = Box.createHorizontalStrut(10);

		container.add(east, BorderLayout.EAST);
		Component west = Box.createHorizontalStrut(10);

		container.add(west, BorderLayout.WEST);

		JPanel textArea = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JLabel label = new JLabel(message);

		label.setForeground(Color.black);
		textArea.add(label);

		WizardCustomDocument doc = null;

		if (alphanum && (maxSize != 0)) {
			doc = new WizardCustomDocument(
					WizardCustomDocument.ALPHANUMERIC_NO_SPACE, maxSize);
		} else if (!alphanum && maxSize != 0) {
			doc = new WizardCustomDocument(
					WizardCustomDocument.ALPHANUMERIC_DATA, maxSize);
		}
		inputEF = new JTextField(doc, initInput, viewLength);
		textArea.add(inputEF);
		container.add(textArea, BorderLayout.CENTER);

		JPanel buttonsPanel = new JPanel();

		okButton = new JButton("OK");
		cancelButton = new JButton("Cancel");
		buttonsPanel.add(okButton);
		buttonsPanel.add(cancelButton);
		container.add(buttonsPanel, BorderLayout.SOUTH);
	       
		okButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent ae) {

				if (inputEF != null) {
					
					String chars = " character";
					if (minSize>1)
						chars = " characters";
					
					if (inputEF.getText().length() == 0) {
						CscModalDialog.showError("Please enter at least " + minSize +chars +".",
								"Invalid Value");
						inputEF.grabFocus();
					} else {
						retvalue = inputEF.getText();
						close();
					}
				}
			}
		});

		cancelButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent ae) {
				close();
			}
		});

		inputEF.addKeyListener(new KeyListener() {

			public void keyPressed(KeyEvent ke) {

				if ((ke.getKeyCode() == KeyEvent.VK_ENTER)
						&& (inputEF != null)) {
					if (inputEF.getText().length() == 0) {
						CscModalDialog.showError("At least " + minSize + " character(s) must be input",
								"Invalid Value");
						inputEF.grabFocus();
					} else {
						retvalue = inputEF.getText();
						close();
					}
				} else if ((ke.getKeyCode() == KeyEvent.VK_ESCAPE)) {
					close();
				}
			}

			public void keyReleased(KeyEvent ke) {
			}

			public void keyTyped(KeyEvent ke) {
			}
		});

		modalFrame = new ModalInternalFrame(title, 
                parent.getRootPane(),
                parent.getDesktopPane(), container, inputEF,
                okButton);
	}
	
	public void setVisible(boolean visible) {
		modalFrame.setVisible(visible);
	}
	
	/**
	 * Close this dialog.
	 */
	void close() {
		setVisible(false);
	}

	/**
	 * This method 'has to' be invoked inorder to show the pop-up dialog
	 * 
	 * @return
	 */

	public String show() {
		modalFrame.setVisible(true);
		if (retvalue != null) {
			// return retvalue.toUpperCase(); //WizardCustomDocument now does
			// this
			return retvalue;
		} else {
			return null;
		}
	}

}
