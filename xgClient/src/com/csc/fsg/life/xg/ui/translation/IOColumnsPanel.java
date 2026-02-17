package com.csc.fsg.life.xg.ui.translation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.border.EtchedBorder;

import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;

public class IOColumnsPanel
	extends JPanel
	implements ActionListener {

	private static final long serialVersionUID = 2942318286796806087L;
	private JSplitPane ioColumnSplit;
	private JSplitPane verticalSplit;

	private JList outputList;
	private JList allColumnsList;
	private JList inputList;

	private JScrollPane outputScroll;
	private JScrollPane imputScroll;
	private JScrollPane allColumnScroll;

	private JLabel outputLbl;
	private JLabel allColumnsLbl;
	private JLabel inputLbl;

	private JPanel allColumnsPanel;
	private JPanel inputPanel;
	private JPanel outputPanel;

	private JPanel ioColoumnsPanel;

	private RoundedButton inputIn;
	private RoundedButton inputOut;
	private RoundedButton outputIn;
	private RoundedButton outputOut;

	public IOColumnsPanel() {
		initComponents();
		setBorder(new EtchedBorder());
	}

	private void initComponents() {

		setLayout(new java.awt.BorderLayout());

		allColumnsPanel = new JPanel(new java.awt.BorderLayout());
		allColumnScroll = new JScrollPane();
		allColumnsList = new JList();
		allColumnsLbl = new JLabel("Available Columns");
		allColumnScroll.setViewportView(allColumnsList);
		allColumnsPanel.add(allColumnScroll, java.awt.BorderLayout.CENTER);
		allColumnsPanel.add(allColumnsLbl, java.awt.BorderLayout.NORTH);

		inputPanel = new JPanel(new java.awt.BorderLayout());
		imputScroll = new JScrollPane();
		inputList = new JList();
		inputLbl = new JLabel("Input Columns");
		imputScroll.setViewportView(inputList);
		inputPanel.add(imputScroll, java.awt.BorderLayout.CENTER);
		inputPanel.add(inputLbl, java.awt.BorderLayout.NORTH);
		JPanel tempPanel = new JPanel(new BorderLayout());
		tempPanel.setBackground(Color.white);
		inputIn = new RoundedButton(">>");
		inputIn.addActionListener(this);
		inputOut = new RoundedButton("<<");
		inputOut.addActionListener(this);
		tempPanel.add(inputIn, BorderLayout.NORTH);
		tempPanel.add(inputOut, BorderLayout.SOUTH);
		inputPanel.add(tempPanel, BorderLayout.WEST);

		outputPanel = new JPanel(new java.awt.BorderLayout());
		outputScroll = new JScrollPane();
		outputList = new JList();
		outputLbl = new JLabel("Output Column");
		outputScroll.setViewportView(outputList);
		outputPanel.add(outputScroll, java.awt.BorderLayout.CENTER);
		outputPanel.add(outputLbl, java.awt.BorderLayout.NORTH);
		JPanel tmpPanel = new JPanel(new BorderLayout());
		tmpPanel.setBackground(Color.white);
		outputIn = new RoundedButton(">>");
		outputIn.addActionListener(this);
		outputOut = new RoundedButton("<<");
		outputOut.addActionListener(this);
		tmpPanel.add(outputIn, BorderLayout.NORTH);
		tmpPanel.add(outputOut, BorderLayout.SOUTH);
		outputPanel.add(tmpPanel, BorderLayout.WEST);

		ioColoumnsPanel = new JPanel(new java.awt.BorderLayout());
		ioColumnSplit = new JSplitPane();
		ioColumnSplit.setOrientation(JSplitPane.VERTICAL_SPLIT);
		ioColumnSplit.setDividerSize(5);
		ioColumnSplit.setDividerLocation(100);
		ioColumnSplit.setLeftComponent(inputPanel);
		ioColumnSplit.setRightComponent(outputPanel);
		ioColoumnsPanel.add(ioColumnSplit, java.awt.BorderLayout.CENTER);

		verticalSplit = new JSplitPane();
		verticalSplit.setLeftComponent(allColumnsPanel);
		verticalSplit.setDividerSize(5);
		verticalSplit.setRightComponent(ioColoumnsPanel);

		add(verticalSplit, java.awt.BorderLayout.CENTER);

		inputList.setModel(new DefaultListModel());
		outputList.setModel(new DefaultListModel());
	}

	public List<String> getInputList() {
		DefaultListModel lm = (DefaultListModel) inputList.getModel();
		List<String> list = new ArrayList<String>();
		for (int i = 0; i < lm.size(); i++)
			list.add(lm.getElementAt(i).toString());
		return list;
	}

	public List<String> getOutputList() {
		DefaultListModel lm = (DefaultListModel) outputList.getModel();
		List<String> list = new ArrayList<String>();
		for (int i = 0; i < lm.size(); i++)
			list.add(lm.getElementAt(i).toString());
		return list;
	}

	public void setAvailColumnList(DefaultListModel model) {
		allColumnsList.setModel(model);
		this.updateUI();
	}

	public void actionPerformed(ActionEvent ae) {
		Object src = ae.getSource();

		if (src.equals(inputIn))
			inputIn();
		else if (src.equals(inputOut))
			inputOut();
		else if (src.equals(outputIn))
			outPutIn();
		else if (src.equals(outputOut))
			outputOut();
	}

	private void inputIn() {
		Object[] obj = allColumnsList.getSelectedValues();
		DefaultListModel inputModel = (DefaultListModel) inputList.getModel();
		DefaultListModel allModel =
			(DefaultListModel) allColumnsList.getModel();

		for (int i = 0; i < obj.length; i++) {
			inputModel.addElement(obj[i]);
			allModel.removeElement(obj[i]);
		}

	}

	private void inputOut() {
		Object[] obj = inputList.getSelectedValues();
		DefaultListModel inputModel = (DefaultListModel) inputList.getModel();
		DefaultListModel allModel =
			(DefaultListModel) allColumnsList.getModel();

		for (int i = 0; i < obj.length; i++) {
			inputModel.removeElement(obj[i]);
			allModel.addElement(obj[i]);
		}
	}
	private void outPutIn() {
		Object[] obj = allColumnsList.getSelectedValues();
		DefaultListModel outputModel = (DefaultListModel) outputList.getModel();
		if (!outputModel.isEmpty())
			return;
		DefaultListModel allModel =
			(DefaultListModel) allColumnsList.getModel();

		for (int i = 0; i < obj.length; i++) {
			outputModel.addElement(obj[i]);
			allModel.removeElement(obj[i]);
		}
	}
	private void outputOut() {
		Object[] obj = outputList.getSelectedValues();
		DefaultListModel outputModel = (DefaultListModel) outputList.getModel();
		DefaultListModel allModel =
			(DefaultListModel) allColumnsList.getModel();

		for (int i = 0; i < obj.length; i++) {
			outputModel.removeElement(obj[i]);
			allModel.addElement(obj[i]);
		}
	}

	public void clearInputList() {
		inputList.setModel(new DefaultListModel());
	}

	public void clearOutputList() {
		outputList.setModel(new DefaultListModel());
	}

	public void clearAllColumnList() {
		allColumnsList.setModel(new DefaultListModel());
	}

	public void setInputList(DefaultListModel model) {
		inputList.setModel(model);
		this.updateUI();
	}

	public void setOutputList(DefaultListModel model) {
		outputList.setModel(model);
		this.updateUI();
	}

	public void enableButtons(boolean b) {
		inputIn.setEnabled(b);
		inputOut.setEnabled(b);
		outputIn.setEnabled(b);
		outputOut.setEnabled(b);
	}
}
