/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.Collator;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListModel;

import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;

/* Modifications: T0091 */

/**
 * This class can be used to display a pair of listboxes with 'Add' and 'Remove'
 * buttons for adding the selected values from List1 to List2 and for removing
 * the selected value from List2 to List1.the method getSelections() will return
 * a String array containing the selected values in the List2
 */

public class ListChooser implements ActionListener {

	private JPanel lcPanel;

	private JButton Add;

	private JButton Remove;

	private MutableList JList1;

	private MutableList JList2;

	private JScrollPane JList1ScrollPane;

	private JScrollPane JList2ScrollPane;

	private Hashtable<String, String> JList1Indexes = null;

	public static final int ADD = 1;

	public static final int REMOVE = 2;

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {

		int[] indices = null;

		if (e.getActionCommand().equals("Add")) {
			indices = JList1.getSelectedIndices();
			if (indices != null) {
				for (int i = 0; i < indices.length; i++) {
					if (i != 0) {
						indices[i] = indices[i] - i;
					}
					String prj = (String) (JList1.getContents()
					        .elementAt(indices[i]));

					JList2.getContents().addElement(prj);
					JList1.getContents().removeElementAt(indices[i]);
				}
			}
			sortList(JList1);
			sortList(JList2);
		}
		if (e.getActionCommand().equals("Remove")) {
			indices = JList2.getSelectedIndices();
			if (indices != null) {
				for (int i = 0; i < indices.length; i++) {
					if (i != 0) {
						indices[i] = indices[i] - i;
					}
					String prj = (String) (JList2.getContents()
					        .elementAt(indices[i]));

					int position = Integer.parseInt(JList1Indexes
					        .get(prj));

					if (position > (JList1.getContents()).getSize()) {
						JList1.getContents().addElement(prj);
					} else {
						JList1.getContents().insertElementAt(prj, position);
					}
					JList2.getContents().removeElementAt(indices[i]);
				}
			}
			sortList(JList1);
			sortList(JList2);
		}
	}

	/**
	 * Method getMutableModel
	 * 
	 * @return
	 */
	public ListModel getMutableModel() {
		return new MutableList().getModel();
	}

	/**
	 * This method returns the selected elements of the second List as a String
	 * array
	 * 
	 * @return String[]
	 */
	public String[] getSelections() {
		return getListData(JList2);
	}

	// WMA PHI SPR# 1194
	/**
	 * This method returns the selected elements of the First List as a String
	 * array
	 * 
	 * @return String[]
	 */
	public String[] getFirstListValues() {
		return getListData(JList1);
	}

	/**
	 * This method returns the selected elements of a list as a String array
	 * 
	 * @param JList
	 * @return String[]
	 */
	private String[] getListData(JList l) {

		ListModel lm = l.getModel();
		int items = lm.getSize();

		if (items == 0) {
			return null;
		}
		String s[] = new String[items];

		for (int i = 0; i < items; i++) {
			s[i] = (String) lm.getElementAt(i);
		}
		return s;
	}

	/**
	 * This is an Inner class which is used to build a list
	 */
	class MutableList extends JList {

		private DefaultListModel listmodel = null;

		/**
		 * Constructor MutableList
		 */

		MutableList() {
			super(new DefaultListModel());
		}

		/**
		 * Method getContents
		 * 
		 * @return
		 */

		DefaultListModel getContents() {
			return (DefaultListModel) getModel();
		}

		/**
		 * Constructor MutableList
		 * 
		 * @param listData
		 */

		public MutableList(java.lang.Object[] listData) {

			super();
			listmodel = new DefaultListModel();
			for (Object element : listData) {
				listmodel.addElement(element);
			}
			setModel(listmodel);
		}

		/**
		 * Constructor MutableList
		 * 
		 * @param listData
		 */

		public MutableList(java.util.Vector<String> listData) {

			super();
			listmodel = new DefaultListModel();
			for (int i = 0; i < listData.size(); i++) {
				listmodel.addElement(listData.elementAt(i));
			}
			setModel(listmodel);
		}

		/**
		 * Constructor MutableList
		 * 
		 * @param dataModel
		 */

		public MutableList(ListModel dataModel) {
			super(dataModel);
		}
	}

	/**
	 * Insert the method's description here. Creation date: (03/08/2001 3:46:49
	 * PM)
	 */
	public ListChooser() {
	}

	/**
	 * Insert the method's description here. Creation date: (03/08/2001 3:46:49
	 * PM)
	 * 
	 * @param width
	 * @param height
	 */
	public ListChooser(int width, int height) {
		JList1 = new MutableList();
		JList2 = new MutableList();
		drawPanel(width, height);
	}

	/**
	 * Constructor ListChooser
	 * 
	 * @param choices
	 * @param PanelWidth
	 * @param PanelHeight
	 */
	public ListChooser(Vector<String> choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
			JList1Indexes = getIndexes(JList1);
		}

		JList2 = new MutableList();
		drawPanel(PanelWidth, PanelHeight);

	}

	/**
	 * Constructor ListChooser
	 * 
	 * @param choices
	 * @param PanelWidth
	 * @param PanelHeight
	 */
	public ListChooser(String[] choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
			JList1Indexes = getIndexes(JList1);
		}

		JList2 = new MutableList();
		drawPanel(PanelWidth, PanelHeight);
	}

	/**
	 * Constructor ListChooser
	 * 
	 * @param choices
	 * @param PanelWidth
	 * @param PanelHeight
	 */
	public ListChooser(ListModel choices, int PanelWidth, int PanelHeight) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
		}

		JList2 = new MutableList();
		drawPanel(PanelWidth, PanelHeight);
	}

	/**
	 * Method drawPanel
	 * 
	 * @param PanelWidth
	 * @param PanelHeight
	 */
	public void drawPanel(int PanelWidth, int PanelHeight) {

		JList1ScrollPane = new JScrollPane(JList1);
		JList2ScrollPane = new JScrollPane(JList2);
		Add = new JButton("Add");
		Remove = new JButton("Remove");

		Add.addActionListener(this);
		Remove.addActionListener(this);
	}

	/**
	 * Method addListElements Adds elements to List 1 (Left List) using Object[]
	 * 
	 * @param values
	 */
	public void addListElements(Object[] values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (Object value : values) {
			model.addElement(value);
		}
		JList1.setModel(model);
		JList1Indexes = getIndexes(JList1);

	}

	/**
	 * Method addListElements Adds elements to List 1 (left list) using a Vector
	 * 
	 * @param values
	 */
	public void addListElements(Vector<String> values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (int i = 0; i < values.size(); i++) {
			model.addElement(values.elementAt(i));
		}
		JList1.setModel(model);
		JList1Indexes = getIndexes(JList1);

	}

	/**
	 * Method addListElements Adds elements to List1 (Left List) using a
	 * ListModel.
	 * 
	 * @param model
	 */
	public void addListElements(DefaultListModel model) {
		JList1.setModel(model);
		JList1Indexes = getIndexes(JList1);
	}

	/**
	 * Method initLists This method initializes both lists
	 */
	public void initLists() {
		JList1.getContents().removeAllElements();
		JList2.getContents().removeAllElements();
		JList1Indexes = null;
	}

	private Hashtable<String, String> getIndexes(JList list) {

		Hashtable<String, String> indexes = null;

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

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("leftPane", JList1ScrollPane);
		compMap.put("rightPane", JList2ScrollPane);
		compMap.put("addButton", Add);
		compMap.put("removeButton", Remove);
		return compMap;
	}

	public JPanel getMainPanel() {
		if (lcPanel == null)
			lcPanel = new PanelBuilderFactory().create(
			        getClass().getResource("ListChooser.pls.txt"), initMap())
			        .getPanel();

		return lcPanel;
	}

	/**
	 * Method addListener Adds custom action listeners for objects (buttons) of
	 * this class .
	 * 
	 * @param al
	 * @param command
	 *            ADD - Add listener for Add button REMOVE - Add listener for
	 *            Remove button
	 */
	public void addListener(ActionListener al, int command) {
		if (command == ADD)
			Add.addActionListener(al);
		else if (command == REMOVE)
			Remove.addActionListener(al);
	}

	/**
	 * Method getList1
	 * 
	 * @return
	 */
	public JList getList1() {
		sortList(JList1);
		sortList(JList2);

		return JList1;
	}

	/**
	 * Method getList2
	 * 
	 * @return
	 */
	public JList getList2() {
		sortList(JList1);
		sortList(JList2);

		return JList2;
	}

	/**
	 * Method sortList
	 * 
	 * @param list
	 */
	private void sortList(JList list) {

		DefaultListModel dlm = (DefaultListModel) list.getModel();
		int numItems = dlm.getSize();
		String[] a = new String[numItems];

		for (int i = 0; i < numItems; i++) {
			a[i] = (String) dlm.getElementAt(i);
		}
		sortArray(Collator.getInstance(), a);
		for (int i = 0; i < numItems; i++) {
			dlm.setElementAt(a[i], i);
		}
	}

	/**
	 * Method sortArray
	 * 
	 * @param collator
	 * @param strArray
	 */
	public static void sortArray(Collator collator, String[] strArray) {

		String tmp;

		if (strArray.length == 1) {
			return;
		}

		for (int i = 0; i < strArray.length; i++) {
			for (int j = i + 1; j < strArray.length; j++) {
				if (collator.compare(strArray[i], strArray[j]) > 0) {
					tmp = strArray[i];
					strArray[i] = strArray[j];
					strArray[j] = tmp;
				}
			}
		}
	}

}
