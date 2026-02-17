/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.util.*;
import java.util.List;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.clientutils.Utils;

public class ActionRunService extends AbstractAction {

	private static final long serialVersionUID = 4398704202047552614L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private JPanel mainPanel;
	private JButton cancelBtn;
	private JButton runBtn;
	private JInternalFrame xmlFrame;
	private XGApplet parentFrame;
	private String testXML;
	private JPasswordField pwdField;
	private JTextField userField;

	public ActionRunService(XGApplet parentFrame) {
		this.parentFrame = parentFrame;
	}

	public void showFrame(String testXML) {

		initComponents();
		this.testXML = testXML;

		xmlFrame = new JOptionPane().createInternalFrame(parentFrame.getDNDFrame(), "Run service");
		xmlFrame.setClosable(true);
		xmlFrame.setContentPane(mainPanel);
		xmlFrame.setSize(300, 135);
		Utils.centerComponent(xmlFrame, parentFrame);
		xmlFrame.setResizable(true);
		xmlFrame.setMaximizable(true);
		xmlFrame.setVisible(true);
		xmlFrame.setClosable(true);
	}

	private void initComponents() {
		mainPanel = new JPanel(new BorderLayout());
		JPanel formPanel = getFormPanel();

		JPanel butPanel = new JPanel();
		runBtn = new JButton("Run");
		cancelBtn = new JButton("Cancel");
		butPanel.add(runBtn);
		runBtn.addActionListener(this);
		cancelBtn.addActionListener(this);
		butPanel.add(cancelBtn);
		mainPanel.add(formPanel, BorderLayout.CENTER);
		mainPanel.add(butPanel, BorderLayout.SOUTH);
	}

	private JPanel getFormPanel() {
		String[] labels = { "Host User* : ", "Host Password* : " };
		int numPairs = labels.length;

		JPanel p = new JPanel(new SpringLayout());
		JLabel useLbl = new JLabel("Host User* :", SwingConstants.TRAILING);
		p.add(useLbl);
		userField = new JTextField();
		userField.setPreferredSize(new Dimension(
				((int) Math.round(userField.getPreferredSize().getWidth())) + 125,
				23));
		userField.setEditable(true);
		useLbl.setLabelFor(userField);
		p.add(userField);

		JLabel pwdLbl = new JLabel("Host Password* :", SwingConstants.TRAILING);
		p.add(pwdLbl);
		pwdField = new JPasswordField();
		pwdField.setPreferredSize(new Dimension(
				((int) Math.round(pwdField.getPreferredSize().getWidth())) + 125,
				23));
		pwdField.setEditable(true);
		pwdLbl.setLabelFor(pwdField);
		p.add(pwdField);

		// Lay out the panel.
		SpringUtilities.makeCompactGrid(p, numPairs, 2, // rows, cols
		6, 6, // initX, initY
		6, 6); // xPad, yPad
		return p;
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource().equals(runBtn)) {

			String userName = userField.getText();
			char[] pwdChar = pwdField.getPassword();
			if ((userName == null || userName.trim().length() == 0)
					|| (pwdChar == null || pwdChar.length == 0)) {
				JOptionPane.showMessageDialog(parentFrame, "Invalid User and/or Password");
				return;
			}
			String pwd = new String(pwdChar);

			List<String> sendList = new ArrayList<String>();
			sendList.add(userName);
			sendList.add(pwd);
			sendList.add(this.testXML);
			sendList.add("-map");
			sendList.add(parentFrame.getDNDFrame().getMap().getLabel());
			sendList.add("-debug");
			sendList.add("0");
			String servResp = null;
			try {
				String runtimeURL = parentFrame.getParameter("RuntimeURL");
				// NEED TO GET THIS FROM CONFIG
				URL url = new URL(runtimeURL);
				servResp = (String) HttpObjectComm.postObject(url
						+ "/servlet/TestClientServlet", sendList, false);
			} catch (Exception e) {
				log.error("", e);
			}
			xmlFrame.dispose();
			displayResponse(servResp);
		} else if (event.getSource().equals(cancelBtn)) {
			xmlFrame.dispose();
		}
	}

	private void displayResponse(String servResp) {
		final JInternalFrame dispFrame = new JOptionPane().createInternalFrame(parentFrame.getDNDFrame(), "Map service output");

		JPanel respPanel = new JPanel(new BorderLayout());
		respPanel.add(new JScrollPane(new JTextArea(servResp)));
		respPanel.setPreferredSize(new Dimension(700, 500));
		JPanel buttonPanel = new JPanel();
		JButton close = new JButton("Close");
		close.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				dispFrame.dispose();
			}
		});
		buttonPanel.add(close);
		respPanel.add(buttonPanel, BorderLayout.SOUTH);

		dispFrame.setContentPane(respPanel);
		dispFrame.setSize(700, 450);
		Utils.centerComponent(dispFrame, parentFrame);
		dispFrame.setResizable(true);
		dispFrame.setMaximizable(true);
		dispFrame.setIconifiable(true);
		dispFrame.setClosable(true);
		dispFrame.setVisible(true);
	}
}
