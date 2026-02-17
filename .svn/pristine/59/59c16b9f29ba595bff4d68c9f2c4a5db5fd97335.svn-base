package com.csc.fsg.life.pw.client.util;

/**
 * @author mgandham
 */
import java.awt.*;
import java.awt.event.*;
import java.util.StringTokenizer;
import java.util.Vector;

import javax.swing.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;

/* Modifications: T0091, ENH961 */
//ENH961 - use ModalInternalFrame 

public class ProjectsDialog implements ActionListener {

	JInternalFrame envFrame = null;

	Object[] projects = null;

	StringBuffer selProjects = null;

	private ProductWizardApplet parentFrame;

	private ModalInternalFrame modalFrame = null;

	private JList rootList;
	
	private JButton okButton = null;

	public ProjectsDialog() {
		super();
	}

	public ProjectsDialog(EnvironmentFrame envFrame, Vector v,
			StringBuffer selProjects) {
		super();
		this.envFrame = envFrame;
		this.parentFrame = envFrame.getApplet();
		this.selProjects = selProjects;
		rootList = new JList(v);

		Vector<String> prevSel = getVectorFromString(selProjects.toString());
		if (prevSel != null) {
			int[] indices = new int[prevSel.size()];
			for (int i = 0; i < prevSel.size(); i++) {
				indices[i] = v.indexOf(prevSel.get(i));
			}
			rootList.setSelectedIndices(indices);
		}
		initComponents();
	}

	private Vector<String> getVectorFromString(String projects) {

		if ((projects == null) || (projects.trim().length() == 0)) {
			return null;
		}

		Vector<String> prjList = new Vector<String>();
		StringTokenizer tokenizer = new StringTokenizer(projects, "\t");

		while (tokenizer.hasMoreTokens()) {
			prjList.addElement(tokenizer.nextToken());
		}
		return prjList;
	}

	private void initComponents() {

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(getPanel(rootList), BorderLayout.CENTER);

		JPanel buttonsPanel = getButtonsPanel();

		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout());
		contentPane.add(mainPanel, BorderLayout.CENTER);
		contentPane.add(buttonsPanel, BorderLayout.SOUTH);
		Component east = Box.createHorizontalStrut(10);
		contentPane.add(east, BorderLayout.EAST);
		Component west = Box.createHorizontalStrut(10);
		contentPane.add(west, BorderLayout.WEST);

		modalFrame = new ModalInternalFrame("WIP Project(s)", 
                parentFrame.getRootPane(),
                parentFrame.getDesktopPane(), contentPane, okButton,
                okButton);		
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

	public boolean show() {
		modalFrame.setVisible(true);
		return cancelled;
	}

	private JPanel getButtonsPanel() {
		JPanel buttonsPanel = new JPanel();

		okButton = new JButton("OK");
		buttonsPanel.add(okButton);
		okButton.addActionListener(this);
		JButton cancelButton = new JButton("Cancel");
		buttonsPanel.add(cancelButton);
		cancelButton.addActionListener(this);
		return buttonsPanel;
	}

	private JPanel getPanel(JList list) {
		JPanel panel = new JPanel();
		JScrollPane scroll = new JScrollPane(list);
		panel.setLayout(new BorderLayout());

		String header = "<HTML>Choose WIP Project(s) to be<BR>included in the Validation:";
		JLabel head = new JLabel(header);

		//panel.setBorder(BorderFactory.createTitledBorder(null, "Projects"));
		panel.add(head, BorderLayout.NORTH);
		panel.add(scroll, BorderLayout.CENTER);
		return panel;
	}

	boolean cancelled = false;

	public void actionPerformed(ActionEvent ae) {
		String value = ae.getActionCommand();
		if (value.equals("OK")) {
			selProjects.setLength(0);
			projects = rootList.getSelectedValues();
			// it's ok to select none
			for (Object project : projects) {
				// System.out.print(projects[i]+",");
				selProjects.append(project + "\t");
			}
			close();
			// }

		} else {
			cancelled = true;
			close();
		}
	}

	public StringBuffer getSelectedProjects() {
		return selProjects;
	}

	public static void main(String[] args) {
		// JFrame jf = new JFrame();
		//
		// Vector values = new Vector();
		// values.add(new String("1"));
		// values.add(new String("2"));
		// values.add(new String("3"));
		// values.add(new String("4"));
		// values.add(new String("5"));
		//
		// jf.setSize(600,600);
		// jf.setVisible(true);
		//
		// ProjectsDialog pd = new ProjectsDialog(values,jf);
		// pd.show();
	}
}
