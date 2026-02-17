
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client;

/*
 * LoginDialog.java
 */

import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

import javax.swing.*;
import javax.swing.text.*;

import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Sample login dialog
 */

/* Modifications: T0091, ENH961 */

public class LoginDialog
	extends JDialog {

	private ProductWizardApplet productWizardApplet = null;

	private boolean _loginStatus = false;
	private JTextField userNameTextField = null;
	private JPasswordField passwordField = null;
	
	private JTextField hostTextField = null;
	private JTextField portTextField = null;
	
	private String CMD_CANCEL = "cmd.cancel";
	private String CMD_LOGIN = "cmd.login";

	private JButton loginButton = null;
	//UpperCaseDocument ucd = new UpperCaseDocument();

	/**
	 * Create a new LoginDialog
	 * @param parent
	 * @param modal
	 * @param aProductWizardApplet
	 */

	public LoginDialog(Frame parent, boolean modal,
					   ProductWizardApplet aProductWizardApplet) {

		super(parent, modal);
		productWizardApplet = aProductWizardApplet;
		initComponents();
		setSize(new Dimension(380, 200));
		setLocationRelativeTo(this);
		// pack();
	}

	private void initComponents() {

		GridBagConstraints gbc;

		Container contents = getContentPane();

		contents.setLayout(new GridBagLayout());
		setTitle("Product Wizard - Login");
		addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent event) {

				// user hit window manager close button
				windowAction(CMD_CANCEL);
			}
		});

	
		userNameTextField = new JTextField();    // needed below
		JLabel userNameLabel = new JLabel();
		userNameLabel.setDisplayedMnemonic('L');
		userNameLabel.setLabelFor(userNameTextField);
		userNameLabel.setText("Login Name");
		userNameTextField.setToolTipText("Enter login name");
		// WMABASEIXI-4584 - ensure login name is upper case
		userNameTextField.addFocusListener(new FocusListener() {
			public void focusGained(FocusEvent e) {				
			}
			public void focusLost(FocusEvent e) {
				userNameTextField.setText(userNameTextField.getText().toUpperCase());
			}
		});
		
		gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = new Insets(12, 12, 0, 0);
		contents.add(userNameLabel, gbc);
		
		gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.weightx = 1.0;
		gbc.insets = new Insets(12, 7, 0, 11);
		contents.add(userNameTextField, gbc);


		passwordField = new JPasswordField();   
		JLabel passwordLabel = new JLabel();
		passwordLabel.setDisplayedMnemonic('P');
		passwordLabel.setText("Password");
		passwordLabel.setLabelFor(passwordField);
		passwordField.setToolTipText("Enter password");
		passwordField.setEchoChar('*');
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = new Insets(12, 12, 0, 0);
		contents.add(passwordLabel, gbc);

		gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 1.0;
		gbc.insets = new Insets(12, 7, 0, 11);
		contents.add(passwordField, gbc);
		
		
		hostTextField = new JTextField("localhost");
		JLabel hostLabel = new JLabel();
		hostLabel.setDisplayedMnemonic('H');
		hostLabel.setLabelFor(hostTextField);
		hostLabel.setText("Host");
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = new Insets(12, 12, 0, 0);
		contents.add(hostLabel, gbc);
				
		gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.weightx = 1.0;
		gbc.insets = new Insets(12, 7, 0, 11);
		contents.add(hostTextField, gbc);
		
		
		portTextField = new JTextField("8080");
		JLabel portLabel = new JLabel();
		portLabel.setDisplayedMnemonic('O');
		portLabel.setLabelFor(portTextField);
		portLabel.setText("Port");
		
		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = new Insets(12, 12, 0, 0);
		contents.add(portLabel, gbc);
				
		gbc = new GridBagConstraints();
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 1;
		gbc.gridy = 3;
		gbc.weightx = 1.0;
		gbc.insets = new Insets(12, 7, 0, 11);
		contents.add(portTextField, gbc);
		
		
		JPanel buttonPanel = createButtonPanel();    // sets global loginButton

		gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.gridwidth = 2;
		gbc.anchor = GridBagConstraints.EAST;
		gbc.insets = new Insets(17, 12, 11, 11);
		contents.add(buttonPanel, gbc);

		getRootPane().setDefaultButton(loginButton);

	}    // initComponents()

	/**
	 * Creates the panel of buttons that goes along the bottom
	 * of the dialog
	 *
	 * Sets the global variable loginButton
	 *
	 */

	private JPanel createButtonPanel() {

		JPanel panel = new JPanel();

		panel.setLayout(new BoxLayout(panel, 0));

		// login button (global variable)
		loginButton = new JButton();
		loginButton.setText("Log In");
		loginButton.setToolTipText("Enter login info and click to login");
		loginButton.setActionCommand(CMD_LOGIN);
		loginButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent event) {
				windowAction(event);
			}
		});
		panel.add(loginButton);

		// space
		panel.add(Box.createRigidArea(new Dimension(5, 0)));

		// cancel button
		JButton cancelButton = new JButton();

		cancelButton.setText("Cancel");
		cancelButton.setActionCommand(CMD_CANCEL);
		cancelButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent event) {
				windowAction(event);
			}
		});
		panel.add(cancelButton);

		Vector<JButton> buttons = new Vector<JButton>(2);

		buttons.add(cancelButton);
		// buttons.add(helpButton);
		buttons.add(loginButton);
		equalizeComponentSizes(buttons);
		buttons.removeAllElements();    // simplify gc

		return panel;
	}    // createButtonPanel()

	/**
	 *
	 * Sets the JComponents in the list to be the same size.
	 * This is done dynamically by setting each button's
	 * preferred and maximum sizes after the components have
	 * been created. This way, the layout automatically adjusts
	 * to the locale-specific strings and customized fonts.
	 *
	 *
	 * The sizes of the JComponents are NOT modified here. That is
	 * done later by the layout manager.
	 *
	 * @param components must contain only instances of JComponent
	 */

	private void equalizeComponentSizes(java.util.List<JButton> components) {

		// Get the largest width and height
		int i = 0;
		Dimension maxPreferred = new Dimension(0, 0);
		JComponent oneComponent = null;
		Dimension thisPreferred = null;

		for (i = 0; i < components.size(); ++i) {
			oneComponent = components.get(i);
			thisPreferred = oneComponent.getPreferredSize();
			maxPreferred.width = Math.max(maxPreferred.width,
										  (int) thisPreferred.getWidth());
			maxPreferred.height = Math.max(maxPreferred.height,
										   (int) thisPreferred.getHeight());
		}

		// reset preferred and maximum size since BoxLayout takes both
		// into account
		for (i = 0; i < components.size(); ++i) {
			oneComponent = components.get(i);
			oneComponent.setPreferredSize((Dimension) maxPreferred.clone());
			oneComponent.setMaximumSize((Dimension) maxPreferred.clone());
		}
	}    // equalizeComponentSizes()

	/**
	 * The user has selected an option. Here we close and dispose the dialog.
	 * If actionCommand is an ActionEvent, getCommandString() is called,
	 * otherwise toString() is used to get the action command.
	 *
	 * @param actionCommand may be null
	 */

	private void windowAction(Object actionCommand) {

		String cmd = null;

		if (actionCommand != null) {
			if (actionCommand instanceof ActionEvent) {
				cmd = ((ActionEvent) actionCommand).getActionCommand();
			} else {
				cmd = actionCommand.toString();
			}
		}
		if (cmd == null) {
			// do nothing
		} else if (cmd.equals(CMD_CANCEL)) {
			setVisible(false);
		} else if (cmd.equals(CMD_LOGIN)) {
			
			String userName = userNameTextField.getText();
			String password = new String(passwordField.getPassword());
			String host = hostTextField.getText();
			String port = portTextField.getText();
			
			String docbaseUrl = "http://"+host+":"+port;

			if ((userName.trim().length() != 0)
				&& (password.trim().length() != 0)
				&& docbaseUrl.trim().length()!=0) {
				
				StringBuffer errMsg = new StringBuffer();
				
				productWizardApplet.setDocumentBase(docbaseUrl);
				productWizardApplet.setServerUrl(docbaseUrl+"/pw/");
				
				_loginStatus = productWizardApplet.login(userName, password,errMsg);
				if (!_loginStatus) {
					// Login failed
					showError(errMsg.toString());
				} else {
					// Login successful
					productWizardApplet.setUserId(userName);
					setVisible(false);
				}
			} else {
				if (userName.trim().length() == 0) {
					showError("Enter a login name");
					userNameTextField.requestFocus();
				} else if (password.trim().length() == 0) {
					showError("Enter a password");
					passwordField.requestFocus();
				}else if (host.trim().length() == 0) {
					showError("Enter Host");
					hostTextField.requestFocus();
				}else{
					showError("Enter Port");
					portTextField.requestFocus();
				}
			}
		}
	}    // windowAction()

	private void showError(String message) {
		JOptionPane.showMessageDialog(null, message, "Login Failed",
				JOptionPane.ERROR_MESSAGE);
	}
	
	/**
	 * Method getLoginStatus 
	 * @return
	 */

	public boolean getLoginStatus() {
		return _loginStatus;
	}
}    // class LoginDialog

/**
 * Class UpperCaseDocument
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

class UpperCaseDocument
	extends PlainDocument {

	/**
	 * Method insertString 
	 * @param offset
	 * @param string
	 * @param attributeSet
	 *
	 * @throws BadLocationException
	 */

	public void insertString(int offset, String string,
							 AttributeSet attributeSet)
		throws BadLocationException {

		string = string.toUpperCase();
		super.insertString(offset, string, attributeSet);
	}
}
