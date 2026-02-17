/*
 * Modifications: Technical Enhancement #T0106
 */
 
package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EtchedBorder;

public class ListChooser extends JPanel implements ActionListener {

	private static final long serialVersionUID = -8264778328111297904L;
	private RoundedButton Add;
	private RoundedButton Remove;
	private RoundedButton upSort;
	private RoundedButton downSort;
	private MutableList JList1;
	private MutableList JList2;
	private JScrollPane JList1ScrollPane;
	private JScrollPane JList2ScrollPane;
	private Map<String, String> JList1Indexes = null;

	public void actionPerformed(ActionEvent e) {

		int[] indices = null;

		if (e.getActionCommand().equals(">>")) {
			indices = JList1.getSelectedIndices();
			if (indices != null) {
				for (int i = 0; i < indices.length; i++) {
					if (i != 0) {
						indices[i] = indices[i] - i;
					}
					String prj =
						(String) (JList1.getContents().elementAt(indices[i]));

					JList2.getContents().addElement(prj);
					JList1.getContents().removeElementAt(indices[i]);
				}
			}
		}
		if (e.getActionCommand().equals("<<")) {
			indices = JList2.getSelectedIndices();
			if (indices != null) {
				for (int i = 0; i < indices.length; i++) {
					if (i != 0) {
						indices[i] = indices[i] - i;
					}
					String prj =
						(String) (JList2.getContents().elementAt(indices[i]));

					int position =
						Integer.parseInt(JList1Indexes.get(prj));

					if (position > (JList1.getContents()).getSize()) {
						JList1.getContents().addElement(prj);
					} else {
						JList1.getContents().insertElementAt(prj, position);
					}
					JList2.getContents().removeElementAt(indices[i]);
				}
			}
		}
	}

	public String[] getSelections() {
		return getListData(JList2);
	}

	private String[] getListData(JList l) {

		ListModel lm = l.getModel();
		int items = lm.getSize();

		if (items == 0) {
			return null;
		}
		String[] s = new String[items];

		for (int i = 0; i < items; i++) {
			s[i] = (String) lm.getElementAt(i);
		}
		return s;
	}

	class MutableList extends JList {

		private static final long serialVersionUID = 3037807131741060881L;
		private DefaultListModel listmodel = null;

		MutableList() {
			super(new DefaultListModel());
		}

		DefaultListModel getContents() {
			return (DefaultListModel) getModel();
		}

		public MutableList(Object[] listData) {

			super();
			listmodel = new DefaultListModel();
			for (int i = 0; i < listData.length; i++) {
				listmodel.addElement(listData[i]);
			}
			setModel(listmodel);
		}

		public MutableList(List listData) {

			super();
			listmodel = new DefaultListModel();
			for (int i = 0; i < listData.size(); i++) {
				//listmodel.addElement(listData.elementAt(i));
				listmodel.addElement(listData.get(i));
			}
			setModel(listmodel);
		}

		public MutableList(javax.swing.ListModel dataModel) {
			super(dataModel);
		}
	}

	public ListChooser(List choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
			JList1Indexes = getIndexes(JList1);
		}

		JList2 = new MutableList();
		drawPanel();

	}

	public ListChooser(String[] choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
			JList1Indexes = getIndexes(JList1);
		}

		JList2 = new MutableList();
		drawPanel();
	}

	public ListChooser(ListModel choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
		}

		JList2 = new MutableList();
		drawPanel();
	}

	public void drawPanel() {

		setLayout(new BorderLayout());
		setBorder(new EtchedBorder());

		JPanel basePanel = new JPanel(new GridLayout(1, 2));

		JPanel leftPanel = new JPanel(new BorderLayout());
		JPanel rightPanel = new JPanel(new BorderLayout());

		JList1ScrollPane = new javax.swing.JScrollPane(JList1);
		JList2ScrollPane = new javax.swing.JScrollPane(JList2);

		Add = new RoundedButton(">>");
		Remove = new RoundedButton("<<");
		upSort = new RoundedButton("up");
		downSort = new RoundedButton("down");

		Add.addActionListener(this);
		Remove.addActionListener(this);
		upSort.addActionListener(this);
		downSort.addActionListener(this);

		leftPanel.add(JList1ScrollPane, BorderLayout.CENTER);
		JPanel btnPanel = new JPanel(new BorderLayout());
		btnPanel.add(Add, BorderLayout.NORTH);
		btnPanel.add(Remove, BorderLayout.SOUTH);
		leftPanel.add(btnPanel, BorderLayout.EAST);
		basePanel.add(leftPanel);

		rightPanel.add(JList2ScrollPane, BorderLayout.CENTER);

		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.add(upSort, BorderLayout.NORTH);
		centerPanel.add(downSort, BorderLayout.SOUTH);
		rightPanel.add(centerPanel, BorderLayout.EAST);
		basePanel.add(rightPanel);

		add(basePanel, BorderLayout.CENTER);

		JPanel applyBasePanel = new JPanel();

		add(applyBasePanel, BorderLayout.SOUTH);

		JPanel mapNamePanel = new JPanel(new BorderLayout());
		mapNamePanel.add(new JLabel("  Maps"));

		add(mapNamePanel, BorderLayout.NORTH);
		JPanel applyPanel = new JPanel(null);
		RoundedButton applyBtn = new RoundedButton("Apply MapRules");
		applyBtn.setBounds(5, 5, 50, 30);
		applyPanel.add(applyBtn);
		add(applyPanel, BorderLayout.EAST);

	}

	public ListChooser() {

		JList1 = new MutableList();
		JList2 = new MutableList();
		drawPanel();
	}

	public void addListElements(Object[] values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (int i = 0; i < values.length; i++) {
			model.addElement(values[i]);
		}
		JList1.setModel(model);
		JList1Indexes = getIndexes(JList1);

	}
	public void addListElements(Vector values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (int i = 0; i < values.size(); i++) {
			model.addElement(values.elementAt(i));
		}
		JList1.setModel(model);
		JList1Indexes = getIndexes(JList1);

	}
	public void initLists() {

		JList1.getContents().removeAllElements();
		JList2.getContents().removeAllElements();
		JList1Indexes = null;
	}

	private Map<String, String> getIndexes(JList list) {

		Map<String, String> indexes = null;

		if (list != null) {
			indexes = new Hashtable<String, String>();
			String[] listItems = getListData(list);

			if (listItems != null) {
				for (int i = 0; i < listItems.length; i++) {
					String key = listItems[i];
					String value = "" + i;
					indexes.put(key, value);
				}
			}
		}
		return indexes;
	}
}
