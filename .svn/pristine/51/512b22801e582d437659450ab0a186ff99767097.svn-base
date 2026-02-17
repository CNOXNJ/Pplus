/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/*
 * Program : List Chooser for Update Interst Rate Programmer : Tushar Gadhave
 * Start Date : 05/22/2001 End Date : 05/31/2001 BA : Kathe H. Objective :
 * Exporting data depend on User selection for Update Reserve Interest Rate
 * Table Tables Used : T000, TA59F, T009X, T024X Total 225 Lines Classes Depends
 * are 1. ResIntRate.java 2. ResIntRateInternalFrame.java 3.
 * IRTWizardManager.java 4. ReserveInterestRateHealper.java 5.
 * UpdExportServlet.java 6. ListChooserUpd.java 7. UpdExport.jsp
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.Collator;
import java.util.Vector;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListModel;

/* Modifications: T0091 */

/**
 * This class can be used to display a pair of listboxes with 'Add' and 'Remove'
 * buttons for adding the selected values from List1 to List2 and for removing
 * the selected value from List2 to List1.the method getSelections() will return
 * a String array containing the selected values in the List2
 */

public class ListChooserUpd extends JPanel implements ActionListener {

	private JButton Add;

	private JButton Remove;

	private MutableList JList1;

	private MutableList JList2;

	private JScrollPane JList1ScrollPane;

	private JScrollPane JList2ScrollPane;

	private JPanel pnlMain;

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		int[] indices = null;

		if (e.getActionCommand().equals("Add")) {
			pnlMain.setEnabled(false);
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

					JList1.getContents().addElement(prj);
					JList2.getContents().removeElementAt(indices[i]);
				}
			}
			sortList(JList1);
			sortList(JList2);

		}
	} // m-actionPerformed

	/**
	 * This method returns the selected elements of the second List as a String
	 * array
	 * 
	 * @return
	 */

	public String[] getSelections() {
		return getListData(JList2);
	}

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
	 * Method getMutableModel
	 * 
	 * @return
	 */

	public ListModel getMutableModel() {
		return new MutableList().getModel();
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

		public MutableList(javax.swing.ListModel dataModel) {
			super(dataModel);
		}
	} // c-MutableList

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

	/**
	 * Constructor ListChooserUpd
	 */

	public ListChooserUpd() {
	}

	/**
	 * Class PropEve
	 * 
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class PropEve implements PropertyChangeListener {

		/**
		 * Method propertyChange
		 * 
		 * @param evt
		 */

		public void propertyChange(PropertyChangeEvent evt) {

			sortList(JList1);
		}
	}

	/**
	 * Constructor ListChooserUpd
	 * 
	 * @param choices
	 * @param PanelX
	 * @param PanelY
	 * @param PanelWidth
	 * @param PanelHeight
	 * @param isWide
	 */

	public ListChooserUpd(Vector<String> choices, int PanelX, int PanelY,
	        int PanelWidth, int PanelHeight, boolean isWide) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
			JList1.addPropertyChangeListener(new PropEve());
			firePropertyChange("HI", true, false);
		}

		sortList(JList1);

		JList2 = new MutableList();
		drawPanel(PanelX, PanelY, PanelWidth, PanelHeight, isWide);
		new ActionEvent(Remove, ActionEvent.ACTION_PERFORMED, "Remove");
		sortList(JList1);
		sortList(JList2);

	}

	/**
	 * Constructor ListChooserUpd
	 * 
	 * @param choices
	 * @param PanelX
	 * @param PanelY
	 * @param PanelWidth
	 * @param PanelHeight
	 * @param isWide
	 */

	public ListChooserUpd(String[] choices, int PanelX, int PanelY,
	        int PanelWidth, int PanelHeight, boolean isWide) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
		}

		JList2 = new MutableList();
		drawPanel(PanelX, PanelY, PanelWidth, PanelHeight, isWide);
	}

	/**
	 * Constructor ListChooserUpd
	 * 
	 * @param choices
	 * @param PanelX
	 * @param PanelY
	 * @param PanelWidth
	 * @param PanelHeight
	 * @param isWide
	 */

	public ListChooserUpd(ListModel choices, int PanelX, int PanelY,
	        int PanelWidth, int PanelHeight, boolean isWide) {

		if (choices == null) {
			JList1 = new MutableList();
		} else {
			JList1 = new MutableList(choices);
		}

		JList2 = new MutableList();
		sortList(JList1);
		sortList(JList2);

		drawPanel(PanelX, PanelY, PanelWidth, PanelHeight, isWide);
		new ActionEvent(Remove, ActionEvent.ACTION_PERFORMED, "Remove");
	}

	/**
	 * Method getList1
	 * 
	 * @return
	 */

	public JList getList1() {

		// newly inserted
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

		// newly inserted
		sortList(JList1);
		sortList(JList2);
		return JList2;
	}

	/**
	 * Method drawPanel
	 * 
	 * @param PanelX
	 * @param PanelY
	 * @param PanelWidth
	 * @param PanelHeight
	 * @param isWide
	 */

	public void drawPanel(int PanelX, int PanelY, int PanelWidth,
	        int PanelHeight, boolean isWide) {

		setSize(PanelWidth, PanelHeight);
		setLayout(null);
		JList1ScrollPane = new javax.swing.JScrollPane(JList1);
		JList2ScrollPane = new javax.swing.JScrollPane(JList2);

		JList1.setName("List1");
		JList2.setName("List2");
		sortList(JList1);
		sortList(JList2);

		Add = new javax.swing.JButton("Add");
		Add.setName("BtnAdd");
		Remove = new javax.swing.JButton("Remove");
		Add.setName("BtnRemove");

		int gap = 5; // (int)(PanelWidth*0.025);

		int ButtonWidth = 100;
		int ButtonHeight = 20; // ((int)(ListHeight/2))-(gap);

		if (isWide == false) {

			/*
			 * == + == == + ==
			 */

			int Center = (PanelHeight / 2) - ButtonHeight - gap;
			int ListWidth = (int) (PanelWidth * 0.35);
			int ListHeight = (int) (PanelHeight * 0.90);

			JList1ScrollPane.setBounds(3, 3, ListWidth, ListHeight);
			Add.setBounds(ListWidth + gap, Center, ButtonWidth, ButtonHeight);

			JList2ScrollPane.setBounds(ListWidth + gap + ButtonWidth + gap, 3,
			        ListWidth, ListHeight);
			Remove.setBounds(ListWidth + gap, Center + ButtonHeight + gap,
			        ButtonWidth, ButtonHeight);

		} else {

			/*
			 * ==== + + ====
			 */

			int Center = (PanelWidth / 2) - ButtonWidth - gap;
			int ListWidth = (int) (PanelWidth * 0.90);
			int ListHeight = (int) (PanelHeight * 0.35);

			JList1ScrollPane.setBounds(3, 3, ListWidth, ListHeight);
			Add.setBounds(Center, ListHeight + gap, ButtonWidth, ButtonHeight);

			Remove.setBounds(Center, ListHeight + gap + ButtonHeight + gap,
			        ButtonWidth, ButtonHeight);
			JList2ScrollPane.setBounds(3, ListHeight + gap
			        + ((ButtonHeight + gap) * 2), ListWidth, ListHeight);

		}

		Add.addActionListener(this);
		Remove.addActionListener(this);

		pnlMain = new JPanel();
		pnlMain.setBackground(java.awt.Color.white);
		pnlMain.setLayout(null);
		pnlMain.setBounds(PanelX, PanelY, PanelWidth, PanelHeight);

		pnlMain.add(JList1ScrollPane);
		pnlMain.add(Add);
		pnlMain.add(Remove);
		pnlMain.add(JList2ScrollPane);
		add(pnlMain);

		// JScrollPane j = (JScrollPane) pnlMain.getComponent(0);
	}

	/**
	 * Method getMainPanel
	 * 
	 * @return
	 */

	public JPanel getMainPanel() {
		return pnlMain;
	}

	/**
	 * Constructor ListChooserUpd
	 * 
	 * @param PanelX
	 * @param PanelY
	 * @param width
	 * @param height
	 * @param isWide
	 */

	public ListChooserUpd(int PanelX, int PanelY, int width, int height,
	        boolean isWide) {

		JList1 = new MutableList();
		JList2 = new MutableList();
		drawPanel(PanelX, PanelY, width, height, isWide);
	}

	/**
	 * Method addListElements
	 * 
	 * @param values
	 */

	public void addListElements(Object[] values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (Object value : values) {
			model.addElement(value);
		}

		JList1.setModel(model);

	}

	/**
	 * Method addListElements
	 * 
	 * @param values
	 */

	public void addListElements(Vector values) {

		DefaultListModel model = (DefaultListModel) JList1.getModel();

		for (int i = 0; i < values.size(); i++) {
			model.addElement(values.elementAt(i));
		}

		JList1.setModel(model);
	}

	/**
	 * Method initLists
	 */

	public void initLists() {

		JList1.getContents().removeAllElements();
		JList2.getContents().removeAllElements();
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(String args[]) {

		Vector<String> v = new Vector<String>();
		JFrame f = new JFrame("Test List Chooser");

		v.addElement("21");
		v.addElement("45");
		v.addElement("11");
		v.addElement("44");
		v.addElement("1213");
		v.addElement("9879");
		v.addElement("8723");
		v.addElement("Tushar");
		v.addElement("Tushar");
		v.addElement("Tushar");

		ListChooserUpd l = new ListChooserUpd(v, 33, 33, 470, 200, false);
		// DefaultListModel listmodel = new DefaultListModel();

		// listmodel.addElement("Sonu");
		// JList lst = l.getList1();
		// lst.setModel(listmodel);

		f.getContentPane().add(l);
		f.setSize(400, 500);
		f.setVisible(true);
		f.addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent we) {
				System.exit(0);
			}

		});
	}
}
