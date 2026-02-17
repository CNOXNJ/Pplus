/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;

/* Modifications: T0091, ENH961 */
//ENH961 - use ModalInternalFrame 

/**
 * This class implements the dialog box used to support the 
 * selection of one item from a list.
 */
// V1 SPR 58 - Dialog to control selection of one item from a list
public class SelectOneDialog {
	private String userResponse = null;
		
	private JLabel label = null;
	private JList listbox = null;
	JScrollPane listScroll = null;
	private JButton okButton = null;
	private JButton cancelButton = null;

	private Object[] choices = null;
	private String prompt = null;
	private String title = null;
	
	private ProductWizardApplet parent = null;
	private ModalInternalFrame modalFrame = null;

	//private static Log _log = PWClientLogManager.getLog();

	public SelectOneDialog(ProductWizardApplet parent, String title, String prompt, Object[] choices) {
		this.parent = parent;
		this.choices = choices;
		this.prompt = prompt;
		this.title = title;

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
		label = new JLabel(prompt);
		
		listbox = new JList(choices);
		listbox.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listScroll = new JScrollPane(listbox);
		
		listbox.addListSelectionListener(new ListSelectionListener() {
	        public void valueChanged(ListSelectionEvent le) {
				okButton.setEnabled(listbox.getSelectedIndex() != -1);
			}
		});

		okButton = new JButton(new OkAction());
		okButton.setMnemonic('O');
		okButton.setEnabled(false);
		okButton.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					okButton.doClick();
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
		compMap.put("label", label);
		compMap.put("listbox", listScroll);
		compMap.put("okButton", okButton);
		compMap.put("cancelButton", cancelButton);

		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource("SelectOneDialog.pls.txt"), compMap);

        modalFrame = new ModalInternalFrame(title, 
                parent.getRootPane(), parent.getDesktopPane(), panel);
		
		//getRootPane().setDefaultButton(okButton);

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
			if ( listbox.getSelectedIndex() != -1 )
				userResponse = (String) listbox.getSelectedValue();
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