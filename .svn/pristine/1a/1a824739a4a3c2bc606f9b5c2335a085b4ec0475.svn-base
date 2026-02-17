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
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;

/**
 * The Class UserInfoFrame.
 */
public class UserInfoFrame implements ActionListener{

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private RoundedButton manageBtn = null;
	private XGApplet applet;
	private JTextField userIdTF = null;
	private JTextField firstNameTF = null;
	private JTextField lastNameTF = null;
	private JTextField middleInitialTF = null;
	private JTextField emailIdTF = null;
	private UserManagerFrame userManagerFrame;
	private ManagerRow row = null;
	private boolean isUpdate;
	private JInternalFrame userInfoFrame;

	/**
	 * This is the xxx default constructor.
	 * 
	 * @param userManagerFrame the user manager frame
	 * @param isUpdate the is update
	 */
	public UserInfoFrame(UserManagerFrame userManagerFrame, boolean isUpdate) {

		this.userManagerFrame = userManagerFrame;
		this.isUpdate = isUpdate;
		applet = userManagerFrame.getApplet();
		if (isUpdate){
			row = userManagerFrame.getSelectedRow();
		}
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			Object[] btns = getButtons();
			JPanel mainPanel = getUIPanel();
			JOptionPane jop = new JOptionPane(mainPanel, JOptionPane.PLAIN_MESSAGE, JOptionPane.NO_OPTION, null, btns);
			userInfoFrame = jop.createInternalFrame(userManagerFrame.getUserManager(), "User Information");
			userInfoFrame.setClosable(true);
			userInfoFrame.setVisible(true);

		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(userManagerFrame.getUserManager(), e.getMessage());
		}
	}

	/**
	 * This method initializes jPanel.
	 * 
	 * @return javax.swing.JPanel
	 */
	private Object[] getButtons() {

		if (isUpdate) {
			manageBtn = new RoundedButton("Update");
			manageBtn.setActionCommand("Update");
		} else {
			manageBtn = new RoundedButton("Add");
			manageBtn.setActionCommand("Add");
		}
		manageBtn.addActionListener(this);

		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.setActionCommand("Cancel");
		cancelBtn.addActionListener(this);

		Object[] btns = new Object[]{manageBtn, cancelBtn};
		return btns;
	}

	/**
	 * This method initializes jPanel1.
	 * 
	 * @return javax.swing.JPanel
	 */
	private JPanel getUIPanel() {

		JPanel uiPanel = new JPanel(new SpringLayout());

		JLabel userIdLbl = new JLabel("User Id: ", JLabel.TRAILING);
		uiPanel.add(userIdLbl);
		userIdTF = new JTextField();
		userIdTF.setEditable(true);
		uiPanel.add(userIdTF);

		JLabel firstNameLbl = new JLabel("First Name: ", JLabel.TRAILING);
		uiPanel.add(firstNameLbl);
		firstNameTF = new JTextField(25);
		uiPanel.add(firstNameTF);

		JLabel lastNameLbl = new JLabel("Last Name: ", JLabel.TRAILING);
		uiPanel.add(lastNameLbl);
		lastNameTF = new JTextField(25);
		uiPanel.add(lastNameTF);

		JLabel middleInitialLbl = new JLabel("Middle Initial: ", JLabel.TRAILING);
		uiPanel.add(middleInitialLbl);
		middleInitialTF = new JTextField(25);
		uiPanel.add(middleInitialTF);

		JLabel emailIdLbl = new JLabel("E-Mail Id: ", JLabel.TRAILING);
		uiPanel.add(emailIdLbl);
		emailIdTF = new JTextField(25);
		uiPanel.add(emailIdTF);

		if (isUpdate) {
			manageBtn.setText("Update");
			manageBtn.setActionCommand("Update");
			userIdTF.setText((String) row.getValue(0));
			userIdTF.setEditable(false);
			firstNameTF.setText((String) row.getValue(1));
			lastNameTF.setText((String) row.getValue(2));
			middleInitialTF.setText((String) row.getValue(3));
			emailIdTF.setText((String) row.getValue(4));
		}
		// Lay out the panel.
		SpringUtilities.makeCompactGrid(uiPanel, 5, 2, 6, 6, 6, 6);
		return uiPanel;
	}


	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		if ("Cancel".equals(command)){
			userInfoFrame.dispose();
		} else {
			manageUser(command);
		}
	}

	/**
	 * Manage user.
	 * 
	 * @param operation the operation
	 */
	private void manageUser(String operation) {

		try {
			List reqList = new ArrayList();
			reqList.add(operation.toUpperCase() + "USER");
			if (row == null){
				// if row is null then it is an Add
				ManagerModel model = (ManagerModel) userManagerFrame.getXgTable().getModel();
				row = new ManagerRow(model.getColumnNames());
				row.setValue(getUserId(), 0);
			}
			row.setValue(getFirstName(), 1);
			row.setValue(getLastName(), 2);
			row.setValue(getMiddleInitial(), 3);
			row.setValue(getEmailId(), 4);
			reqList.add(row);

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String message = (String) resList.get(0);
			JOptionPane.showMessageDialog(userInfoFrame, message);

			// update the users info table with latest info
			//String[] columns = (String[]) resList.get(1);
			Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(2);
			//ManagerModel managerModel = new ManagerModel(rows, columns);
			ManagerModel managerModel = (ManagerModel) userManagerFrame.getXgTable().getModel();
			managerModel.setRowsVector(rows);
			userManagerFrame.getXgTable().updateUI();
			userInfoFrame.dispose();

		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(applet, "Unable to " + operation + " user :" + ex.getMessage());
		}
	}

	/**
	 * Gets the middle initial.
	 * 
	 * @return the middleInitial
	 */
	public String getMiddleInitial() {

		return middleInitialTF.getText();
	}

	/**
	 * Gets the last name.
	 * 
	 * @return the lastName
	 */
	public String getLastName() {

		return lastNameTF.getText();
	}

	/**
	 * Gets the first name.
	 * 
	 * @return the firstName
	 */
	public String getFirstName() {

		return firstNameTF.getText();
	}

	/**
	 * Gets the email id.
	 * 
	 * @return the emailId
	 */
	public String getEmailId() {

		return emailIdTF.getText();
	}

	/**
	 * Gets the user id.
	 * 
	 * @return the userId
	 */
	public String getUserId() {

		return userIdTF.getText();
	}

	/**
	 * Gets the applet.
	 * 
	 * @return the applet
	 */
	public XGApplet getApplet() {

		return applet;
	}
}