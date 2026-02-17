/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.Component;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.*;


import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.util.*;

/* Modifications: T0091, ENH961 */
// ENH961 - use ModalInternalFrame 

/**
 * This class implements the dialog box used to support the 
 * set subset name/prefix functionality.
 */
// V1 SPR 46 - Dialog to control subset name/prefix chars and len
public class SubsetPrefixDialog {
	private boolean bPrefix = false;
	private String userResponse = null;
		
	private JLabel label1 = null;
	private JLabel label2 = null;
	private JLabel label3 = null;
	private JTextField subsetPrefix = null;
	private JButton okButton = null;
	private JButton cancelButton = null;
	private EnvironmentFrame ef = null;
	private ModalInternalFrame modalFrame = null;

	private WizardCustomDocument doc;

	//private static Log _log = PWClientLogManager.getLog();

	public SubsetPrefixDialog(EnvironmentFrame ef, boolean bPrefix) {
		this.ef = ef;
		this.bPrefix = bPrefix;

		buildComponents();

	}
	
	public String getUserResponse() {
		return userResponse;
	}
	
	/**
	 * Construct GUI components
	 */
	private void buildComponents()
	{
		int fieldLength;
		if ( bPrefix ) {
			label1 = new JLabel("If desired, enter a prefix for the new subsets.");
			label2 = new JLabel("If none entered, a default name will be generated");
			label3 = new JLabel("for each subset.");
			fieldLength = 13;
		} else {
			label1 = new JLabel("If desired, enter a name for the new subset.");
			label2 = new JLabel("If none entered, a default name will be generated.");
			label3 = new JLabel("");
			fieldLength = 16;
		}
		
		subsetPrefix = new JTextField();		
		doc = new WizardCustomDocument(WizardCustomDocument.ALPHANUMERIC_NO_SPACE, fieldLength, true);
		subsetPrefix.setDocument(doc);
		subsetPrefix.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					okButton.doClick();
				}
			}
		});

		okButton = new JButton(new OkAction());
		okButton.setMnemonic('O');
		okButton.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					cancelButton.doClick();
				}
			}
		});

		cancelButton = new JButton(new CancelAction());
		cancelButton.setMnemonic('C');
		cancelButton.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					cancelButton.doClick();
				}
			}
		});

		// use PanelBuilderFactory to construct panel
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("label1", label1);
		compMap.put("label2", label2);
		compMap.put("label3", label3);
		compMap.put("subsetPrefix", subsetPrefix);
		compMap.put("okButton", okButton);
		compMap.put("cancelButton", cancelButton);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("SubsetPrefixDialog.pls.txt"), compMap);
       
		modalFrame = new ModalInternalFrame( (bPrefix) ? "Subset Prefix" : "Subset Name", 
                ef.getApplet().getRootPane(),
                ef.getApplet().getDesktopPane(), panel, subsetPrefix,
                okButton);
		   
		// Associate the Cancel button with pressing of the Escape key
		ActionMap aMap = panel.getActionMap();
		aMap.put("Cancel", new CancelAction());
		InputMap iMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		iMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "Cancel");				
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
	 * This class encapsulates logic used to perform action in response to click
	 * on the OK button.
	 */
	private class OkAction extends AbstractAction {
		/**
		 * Constructor.
		 */
		public OkAction() {
			super("OK");
		}

		/**
		 * Respond to the event e.
		 * 
		 * @param e
		 */
		public void actionPerformed(ActionEvent e) {
			userResponse = subsetPrefix.getText();
			close();
		}
	}

	/**
	 * This class encapsulates logic used to perform action in response to click
	 * on the Cancel button.
	 */
	private class CancelAction extends AbstractAction {
		/**
		 * Constructor.
		 */
		public CancelAction() {
			super("Cancel");
		}

		/**
		 * Respond to the event e.
		 * 
		 * @param e.
		 */
		public void actionPerformed(ActionEvent e) {
			close();
		}
	}
}