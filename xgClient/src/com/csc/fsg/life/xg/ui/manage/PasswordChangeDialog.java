/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.manage;

import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;

/**
 * The Class UserInfoFrame.
 */
public class PasswordChangeDialog implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	/** The Constant title. */
	private static final String title = "Change Password";
	private UserManagerFrame userManagerFrame;
	private JInternalFrame passwordFrame;
	private JPasswordField currentPassPF;
	private JPasswordField newPassPF;
	private JPasswordField confirmNewPassPF;

	/**
	 * The Constructor.
	 * 
	 * @param userManagerFrame the user manager frame
	 */
	public PasswordChangeDialog(UserManagerFrame userManagerFrame) {

		this.userManagerFrame = userManagerFrame;
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			Object[] btns = getButtons();
			JPanel mainPanel = getMainPanel();
			JOptionPane jop = new JOptionPane(mainPanel, JOptionPane.PLAIN_MESSAGE, JOptionPane.NO_OPTION, null, btns);
			passwordFrame = jop.createInternalFrame(userManagerFrame.getUserManager(), title);
			passwordFrame.setClosable(true);
			passwordFrame.setVisible(true);
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(userManagerFrame.getUserManager(), e.getMessage());
		}
	}

	/**
	 * This method initializes jContentPane.
	 * 
	 * @return javax.swing.JPanel
	 */
	private JPanel getMainPanel() {

		JPanel uiPanel = new JPanel(new SpringLayout());

		JLabel currentPassLbl = new JLabel("Current password: ", JLabel.TRAILING);
		uiPanel.add(currentPassLbl);
		currentPassPF = new JPasswordField();
		uiPanel.add(currentPassPF);

		JLabel newPassLbl = new JLabel("New password: ", JLabel.TRAILING);
		uiPanel.add(newPassLbl);
		newPassPF = new JPasswordField();
		uiPanel.add(newPassPF);

		JLabel confirmPassLbl = new JLabel("Confirm new password: ", JLabel.TRAILING);
		uiPanel.add(confirmPassLbl);
		confirmNewPassPF = new JPasswordField();
		uiPanel.add(confirmNewPassPF);

		// Lay out the panel.
		SpringUtilities.makeCompactGrid(uiPanel, 3, 2, 6, 6, 6, 6);
		return uiPanel;
	}

	/**
	 * This method initializes jPanel.
	 * 
	 * @return javax.swing.JPanel
	 */
	private Object[] getButtons() {

		RoundedButton changeBtn = new RoundedButton("Change");
		changeBtn.addActionListener(this);
		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.addActionListener(this);

		Object[] btns = new Object[]{changeBtn, cancelBtn};
		return btns;
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {

		String command = e.getActionCommand();
		if ("Change".equals(command)) {
			String currentPass = new String(currentPassPF.getPassword());
			String newPass = new String(newPassPF.getPassword());
			String confirmNewPass = new String(confirmNewPassPF.getPassword());
			if (currentPass.equals(newPass)) {
				JOptionPane.showMessageDialog(passwordFrame, "Old and new passwords are same.", "Password Change", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (!newPass.equals(confirmNewPass)) {
				JOptionPane.showMessageDialog(passwordFrame, "Confirm New password does not match with New password.", "Password Change", JOptionPane.ERROR_MESSAGE);
				return;
			}
			changePassword(currentPass, newPass);
			passwordFrame.dispose();
		} else if ("Cancel".equals(command)) {
			passwordFrame.dispose();
		}
	}

	/**
	 * Change password.
	 * 
	 * @param currentPass the current pass
	 * @param newPass the new pass
	 */
	private void changePassword(String currentPass, String newPass) {

		try {
			List<String> reqList = new ArrayList<String>();
			reqList.add("CHANGEPASSWORD");
			XGApplet applet = userManagerFrame.getApplet();
			reqList.add(applet.getUser());
			reqList.add(currentPass);
			reqList.add(newPass);

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String message = (String) resList.get(0);
			JOptionPane.showMessageDialog(passwordFrame, message);

		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(passwordFrame, "Unable to change password :" + ex.getMessage(), title, JOptionPane.ERROR_MESSAGE);
		}
	}

}