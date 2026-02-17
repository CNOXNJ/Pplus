/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.actions;

import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.*;

public class ActionGenerateXML extends AbstractAction {

	private static final long serialVersionUID = -4027704906542932491L;
	private JPanel mainPanel;
	private JButton cancelBtn;
	private JButton copyAllBtn;
	private JButton runServiceBtn;
	private JInternalFrame xmlFrame;
	private XGApplet parentFrame;
	private JTextArea textArea;

	public ActionGenerateXML(XGApplet parentFrame) {
		this.parentFrame = parentFrame;
	}

	private void showFrame() {

		initComponents();

		xmlFrame = new JOptionPane().createInternalFrame(parentFrame.getDNDFrame(), "Test XML Generator");
		xmlFrame.setClosable(true);
		xmlFrame.setContentPane(mainPanel);
		xmlFrame.setSize(600, 400);
		Utils.centerComponent(xmlFrame, parentFrame);
		xmlFrame.setResizable(true);
		xmlFrame.setMaximizable(true);
		xmlFrame.setVisible(true);
		xmlFrame.setClosable(true);
		xmlFrame.setFrameIcon(parentFrame.getCscIcon());
	}

	private void initComponents() {
		mainPanel = new JPanel(new BorderLayout());

		textArea = new JTextArea(25, 80);
		GenerateTestXML gtx = new GenerateTestXML(parentFrame);
		String output = null;
		try {
			output = gtx.process();
		} catch (Exception e) {
			output = e.getMessage();
		}
		textArea.setText(output);
		JScrollPane jsp = new JScrollPane(textArea);
		mainPanel.add(jsp, BorderLayout.CENTER);

		cancelBtn = new JButton("Cancel");
		copyAllBtn = new JButton("Copy All");
		runServiceBtn = new JButton("Run...");

		JPanel butPanel = new JPanel();
		butPanel.add(copyAllBtn);
		copyAllBtn.addActionListener(this);
		cancelBtn.addActionListener(this);
		runServiceBtn.addActionListener(this);
		butPanel.add(runServiceBtn);
		butPanel.add(cancelBtn);
		mainPanel.add(butPanel, BorderLayout.SOUTH);
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource().equals(runServiceBtn)) {
			new ActionRunService(parentFrame).showFrame(textArea.getText());
		} else if (event.getSource().equals(copyAllBtn)) {
			StringSelection ss = new StringSelection(textArea.getText());
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			JOptionPane.showMessageDialog(parentFrame, "XML has been copied, You can paste it in any XML editor");
		} else if (event.getSource().equals(cancelBtn)) {
			xmlFrame.dispose();
		} else {
			showFrame();
		}
	}
}
