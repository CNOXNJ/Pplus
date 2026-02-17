package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;
import javax.swing.border.EtchedBorder;

import com.csc.fsg.life.xg.ui.mapper.DNDFrameMapManager;
import com.csc.fsg.life.xg.ui.mapper.SelectionPanel;


public class VirtualRootListDialog
	implements ActionListener
{
	private SelectionPanel parentFrame;
	private JDialog dialog;
	private JList virRootList;
	private String type;

	public VirtualRootListDialog(
		Vector<String> v,
		SelectionPanel parentFrame,
		String type) {
		this.parentFrame = parentFrame;
		this.type = type;
		virRootList = new JList(v);
		dialog =
			new JOptionPane().createDialog(
				parentFrame.getParentFrame(),
				"Select Virtual Root");
		initComponents();
		dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
	}

	private void initComponents() {

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new GridLayout());
		mainPanel.add(getPanel("Virtual Root", virRootList));

		JPanel buttonsPanel = getButtonsPanel();

		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout());
		contentPane.add(mainPanel, BorderLayout.CENTER);
		contentPane.add(buttonsPanel, BorderLayout.SOUTH);
		dialog.setContentPane(contentPane);

		Utils.setRelativeSize(dialog, parentFrame.getParentFrame(), 2, 2);
		dialog.setResizable(false);
		dialog.setVisible(true);
	}

	private JPanel getButtonsPanel() {
		JPanel buttonsPanel = new JPanel();

		RoundedButton okButton = new RoundedButton("OK");
		buttonsPanel.add(okButton);
		okButton.addActionListener(this);
		RoundedButton cancelButton = new RoundedButton("Cancel");
		buttonsPanel.add(cancelButton);
		cancelButton.addActionListener(this);
		return buttonsPanel;
	}

	private JPanel getPanel(String title, JList list) {
		JPanel panel = new JPanel();
		JScrollPane scroll = new JScrollPane(list);
		panel.setLayout(new BorderLayout());
		panel.setBorder(new EtchedBorder());
		panel.add(new JLabel(title), BorderLayout.NORTH);
		panel.add(scroll, BorderLayout.CENTER);
		return panel;
	}

	public void actionPerformed(ActionEvent ae) {
		String value = ae.getActionCommand();
		if (value.equals("OK"))
		{
			String virtualRoot = (String) virRootList.getSelectedValue();
			if (virtualRoot == null)
			{
				JOptionPane.showMessageDialog(
					parentFrame.getParentFrame(),
					"Select the Virtual Root from the list");
			}
			else
			{
				DNDFrameMapManager mapManager = parentFrame.getParentFrame().getMapManager();
				mapManager.setVirtualRoot(virtualRoot);
				parentFrame.getModelForRoot(mapManager.getSchemaRoot(), type);
				dialog.dispose();
			}
		}
		else
		{
			dialog.dispose();
		}
	}
}
