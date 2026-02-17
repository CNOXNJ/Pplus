package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;
import java.util.Vector;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class RuleDialog implements ActionListener, ItemListener {

	private JPanel centerPanel;
	private JPanel bottomPanel;
	private JPanel topPanel;

	private JPanel basePanel;

	private RoundedButton cancelBtn;
	private RoundedButton addToNew;
	private RoundedButton apply;
	private RoundedButton go;

	private JLabel selectLbl;
	private JComboBox ruleList;
	private JDialog dialog;
	private DNDFrame parentFrame;

	private List childNodes;
	private XGTreeNode node;

	private JTextPane pane;

	public RuleDialog(
		DNDFrame parentFrame,
		List childNodes,
		XGTreeNode node) {
		super();
		this.parentFrame = parentFrame;
		this.childNodes = childNodes;
		this.node = node;
		initComponents();
		dialog = new JOptionPane().createDialog(parentFrame, "Apply Rule");

		dialog.setContentPane(basePanel);
		dialog.setSize(540, 190);
		dialog.setLocationRelativeTo(parentFrame);
		dialog.setResizable(false);
		dialog.setVisible(true);
	}

	public void initComponents() {

		basePanel = new JPanel(new BorderLayout());

		topPanel = new JPanel(new BorderLayout());
		selectLbl = new JLabel("Select");
		ruleList = new JComboBox(getRuleNames());
		go = new RoundedButton("Go!");
		ruleList.addItemListener(this);
		topPanel.add(go, BorderLayout.EAST);
		topPanel.add(selectLbl, BorderLayout.WEST);
		topPanel.add(ruleList, BorderLayout.CENTER);

		centerPanel = new JPanel(new BorderLayout());

		//centerPanel.add(new JLabel("Description:"),BorderLayout.NORTH);
		pane = new JTextPane();
		centerPanel.add(new JScrollPane(pane), BorderLayout.CENTER);

		bottomPanel = new JPanel();

		cancelBtn = new RoundedButton("Cancel");
		cancelBtn.addActionListener(this);

		apply = new RoundedButton("Apply");
		apply.addActionListener(this);

		addToNew = new RoundedButton("Change/Append");
		addToNew.addActionListener(this);

		bottomPanel.add(apply);
		bottomPanel.add(addToNew);
		bottomPanel.add(cancelBtn);

		basePanel.add(topPanel, BorderLayout.NORTH);
		basePanel.add(centerPanel, BorderLayout.CENTER);
		basePanel.add(bottomPanel, BorderLayout.SOUTH);

	}

	public void actionPerformed(ActionEvent ae) {
		Object src = ae.getSource();
		if (src.equals(apply)) {

		} else if (src.equals(addToNew)) {
			//new PopUpFrames(parentFrame).popupRoolsFrame(childNodes,node,null);
		}
		dialog.dispose();
	}

	public Vector<String> getRuleNames() {

		Vector<String> v = new Vector<String>();
		v.addElement("  ");
		v.addElement("SCHEMARULE");
		v.addElement("PERCENTAGERULE");
		v.addElement("COMPARERULE");
		v.addElement("TRUNCATERULE");
		return v;
	}

	public String getDisplayText() {
		return "( SENDINGPARTY_ID > 125 ) AND ( RECEIVING_PARTY_ID != 900 )\n OR ( PERCENTAGE(STATUS)==50 )";
	}

	public void itemStateChanged(ItemEvent event) {
		if (event.getStateChange() == ItemEvent.SELECTED) {
			String s = ruleList.getSelectedItem().toString().trim();
			if (s.equals(""))
				pane.setText("");
			else {

				pane.setText(getDisplayText());
			}
		}
	}
}
