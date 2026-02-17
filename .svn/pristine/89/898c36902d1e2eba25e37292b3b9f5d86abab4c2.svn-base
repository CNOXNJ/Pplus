package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;

import javax.swing.DefaultListSelectionModel;
import javax.swing.JDialog;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class RequiredListDialog implements ListSelectionListener,
		ActionListener {

	private JDialog dialog;
	private JList reqList;
	private DNDFrame parentFrame;
	private XGTree tree;

	public RequiredListDialog(List lst, DNDFrame parentFrame, XGTree tree) {

		this.parentFrame = parentFrame;
		this.tree = tree;
		Vector v = new Vector();
		v.addAll(lst);
		reqList = new JList(v);
		reqList.setSelectionMode(DefaultListSelectionModel.SINGLE_SELECTION);
		dialog = new JOptionPane().createDialog(parentFrame, "Required Fields");
		dialog.setModal(false);
		initComponents();
		dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
	}

	private void initComponents() {

		JPanel mainPanel = new JPanel(new BorderLayout());

		JPanel buttonsPanel = new JPanel();
		RoundedButton okButton = new RoundedButton("OK");
		buttonsPanel.add(okButton);
		okButton.addActionListener(this);

		JScrollPane scroll = new JScrollPane(reqList);
		mainPanel.add(scroll, BorderLayout.CENTER);
		mainPanel.add(buttonsPanel, BorderLayout.SOUTH);
		dialog.setContentPane(mainPanel);

		dialog.setSize((parentFrame.getParentFrame().getWidth() / 3) + 20, (parentFrame.getParentFrame().getHeight() / 3) + 60);
		dialog.setLocationRelativeTo(parentFrame);
		dialog.setResizable(false);
		dialog.setVisible(true);
	}

	public void actionPerformed(ActionEvent ae) {
		dialog.dispose();
	}

	public void valueChanged(ListSelectionEvent evt) {
		if (!evt.getValueIsAdjusting()) {
			JList list = (JList) evt.getSource();
			Object selected = list.getSelectedValue();
			// changePath();
			tree.expandPath(new TreePath(selected));
			tree.setSelectionPath(new TreePath(selected));
			// tree.updateUI();
		}
	}
}