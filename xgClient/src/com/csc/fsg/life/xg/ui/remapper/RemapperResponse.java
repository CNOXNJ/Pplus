/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.remapper;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;

import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class RemapperResponse implements ActionListener {

	private JInternalFrame remapperResponse;
	private DNDFrame parentFrame;
	private JPanel mainPanel;
	private JPanel buttonPanel;
	private final List<String> trfList;
	private final List<String> rfList;
	private final List<String> mapsList;

	public RemapperResponse(DNDFrame parentFrame, List<String> mapsList, List<String> rfList, List<String> trfList) {
		this.parentFrame = parentFrame;
		this.mapsList = mapsList;
		this.rfList = rfList;
		this.trfList = trfList;

		initComponents();

		String title = "Re-Mapper Response";
		remapperResponse = new JOptionPane().createInternalFrame(parentFrame, title);
		remapperResponse.setClosable(true);
		remapperResponse.setName(title);
		remapperResponse.setContentPane(mainPanel);
		remapperResponse.setSize(422, 300);
		Utils.centerComponent(remapperResponse, parentFrame);
		remapperResponse.setResizable(true);
		remapperResponse.setVisible(true);
	}

	private void initComponents() {
		mainPanel = new JPanel(new BorderLayout());
		mainPanel.add(getTitlePanel(),BorderLayout.NORTH);
		mainPanel.add(getButtonPanel(),BorderLayout.SOUTH);
		mainPanel.add(getTabbedPanel(),BorderLayout.CENTER);
	}

	private JLabel getTitlePanel() {
		JLabel label = new JLabel();
		label.setText("<html>Following artifacts have been effected. Some of them are not modified " +
				"<br>because of the remaining unresolved conflicts</br></html>");
		return label;
	}

	private JPanel getRuleFunctionTablePanel() {
		String[][] rowData = getTableRowData(rfList);
		String[] cols = new String[]{"Name"};

		JTable rfTable = getTable(rowData,cols);
		JScrollPane rfsScroll = new JScrollPane(rfTable);
		JPanel rfsPanel = new JPanel(new BorderLayout());
		rfsPanel.add(rfsScroll,BorderLayout.CENTER);
		return rfsPanel;
	}
	private JPanel getTransformationTablePanel() {
		String[][] rowData = getTableRowData(trfList);
		String[] cols = new String[]{"Name"};

		JTable trfTable = getTable(rowData,cols);
		JScrollPane trfsScroll = new JScrollPane(trfTable);
		JPanel trfsPanel = new JPanel(new BorderLayout());
		trfsPanel.add(trfsScroll,BorderLayout.CENTER);
		return trfsPanel;
	}

	private JPanel getMapsTablePanel() {
		String[][] rowData = getTableRowData(mapsList);
		String[] cols = new String[]{"Name"};

		JTable mapsTable = getTable(rowData,cols);
		JScrollPane mapsScroll = new JScrollPane(mapsTable);
		JPanel mapsPanel = new JPanel(new BorderLayout());
		mapsPanel.add(mapsScroll,BorderLayout.CENTER);
		return mapsPanel;
	}

	private JTable getTable(String[][] rowData, String[] cols) {
		JTable table = new JTable(rowData,cols){

			private static final long serialVersionUID = -5821242535318994848L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
//		table.setRowHeight(22);
		return table;
	}

	private String[][] getTableRowData(List<String> dataList){
		Set<String> sortedSet = new TreeSet<String>(dataList);
		String[][] rowData = new String[sortedSet.size()][1];
		int i = 0;
		for (String value : sortedSet) {
			rowData[i][0] = value ;
			i++;
		}
		return rowData;
	}



	private JPanel getTabbedPanel() {

		JPanel tabPanel = new JPanel(new BorderLayout());
		JTabbedPane tabPane = new JTabbedPane();

        tabPane.addTab("Map(s)", getMapsTablePanel());
        tabPane.addTab("Rules/functions",getRuleFunctionTablePanel());
        tabPane.addTab("Transformations", getTransformationTablePanel());

        tabPanel.add(tabPane,BorderLayout.CENTER);
	    return tabPanel;
	}

	private Component getButtonPanel() {
		if( buttonPanel != null ) return this.buttonPanel;
		buttonPanel = new JPanel();

		JButton okButton = new JButton("Ok");
		okButton.addActionListener(this);
		buttonPanel.add(okButton);
		return buttonPanel;
	}

	public void actionPerformed(ActionEvent e) {
		if ( e.getActionCommand().equals("Ok")){
			remapperResponse.dispose();
		}
	}
}
