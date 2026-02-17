/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.help;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

/**
 * This class constructs the panel for the "Help-About" menu action
 */
public class HelpIconsPanel {

	private JTable table;
	private DNDFrame parentFrame;
	private Images imag;
	private JScrollPane scrollpane;

	public HelpIconsPanel(XGApplet applet) {
		parentFrame = applet.getDNDFrame();
		imag = Images.getInstance();
		initComponents();
		showDialog();
	}

	/**
	 * Method initComponents.
	 */
	private void initComponents()
	{
		Object[][] data;
		if (parentFrame.isUsingMap())
			data = getMappingIcons();
		else
			data = getRemappingIcons();

		Object[] names = new Object[2];
		names[0] = "Icon";
		names[1] = "Meaning";
		TestModel model = new TestModel(data, names);

		table = new JTable(model);
		table.setRowHeight(32);
		table.setEnabled(false);
		table.setShowHorizontalLines(false);
		table.setShowVerticalLines(false);
		table.getTableHeader().setReorderingAllowed(false);

		table.getColumn(table.getColumnName(0)).setMaxWidth(64);
		scrollpane = new JScrollPane(table);
	}

	private Object[][] getMappingIcons()
	{
		Object[][] data = new Object[12][2];
		data[0][0] = imag.getDfltEmptyRoot();
		data[1][0] = imag.getDfltMappable();
		data[2][0] = imag.getDfltSourceNode();
		data[3][0] = imag.getDfltTargetNode();
		data[4][0] = imag.getDraggedNDroppedIcon();
		data[5][0] = imag.getDfltValue();
		data[6][0] = imag.getDfltConstantApplied();
		data[7][0] = imag.getDfltTargetNodeRule();
		data[8][0] = imag.getDfltTargetNodeFunc();
		data[9][0] = imag.getDfltFilterRuleApplied();
		data[10][0] = imag.getDfltPrimaryApplied();
		data[11][0] = imag.getDfltFilterNPrimaryApplied();
		data[0][1] = "Source or Target Model not yet selected";
		data[1][1] = "Mappable Node";
		data[2][1] = "Mapped Source Node";
		data[3][1] = "Mapped Target Node";
		data[4][1] = "Successful Mapping";
		data[5][1] = "Assigned Value";
		data[6][1] = "Constant Value Applied";
		data[7][1] = "Rule Applied";
		data[8][1] = "Function Applied";
		data[9][1] = "Filter Rule Applied";
		data[10][1] = "Primary Assigned";
		data[11][1] = "Filter Rule & Primary Applied";
		return data;
	}

	private Object[][] getRemappingIcons()
	{
		Object[][] data = new Object[7][2];
//		data[0][0] = imag.getDfltMappable();
		data[0][0] = imag.getDfltSourceNode();
		data[1][0] = imag.getDfltTargetNode();
		data[2][0] = imag.getDraggedNDroppedIcon();
		data[3][0] = imag.getUsedConflictIcon();
//		data[5][0] = imag.getUsedTypeIcon();
//		data[6][0] = imag.getUsedLengthIcon();
//		data[7][0] = imag.getUsedTypeLengthIcon();
//		data[8][0] = imag.getUnusedConflictIcon();
//		data[9][0] = imag.getUnusedTypeIcon();
//		data[10][0] = imag.getUnusedLengthIcon();
//		data[11][0] = imag.getUnusedTypeLengthIcon();
		data[4][0] = imag.getRemappingNew();
		data[5][0] = imag.getRemappingRemoved();
		data[6][0] = imag.getUsedChildConflictIcon();
		
//		data[0][1] = "Remappable Node";
		data[0][1] = "Remapped Source Node";
		data[1][1] = "Remapped Target Node";
		data[2][1] = "Successful Remapping";
		data[3][1] = "Path Conflict Used in a Map";
//		data[5][1] = "Type Conflict Used in a Map";
//		data[6][1] = "Length Conflict Used in a Map";
//		data[7][1] = "Type & Length Conflict Used in a Map";
//		data[8][1] = "Path Conflcit Not Used in a Map";
//		data[9][1] = "Type Conflict Not Used in a Map";
//		data[10][1] = "Length Conflict Not Used in a Map";
//		data[11][1] = "Type & Length Conflict Not Used in a Map";
		data[4][1] = "New Path in Data Source";
		data[5][1] = "Field Removed From Data Source";
		data[6][1] = "One of the child has a path conflict";
		return data;
	}
	
	private void showDialog() {
		JOptionPane.showInternalMessageDialog(
			this.parentFrame,
			scrollpane,
			"Icons Used in Mapping",
			JOptionPane.CLOSED_OPTION,parentFrame.getParentFrame().getCscIcon());

	}

	class TestModel extends DefaultTableModel {
		private static final long serialVersionUID = 1533288197481233059L;
		public TestModel(Object[][] data, Object[] columnNames) {
			super(data, columnNames);
		}
		public Class<?> getColumnClass(int c) {
			return getValueAt(0, c).getClass();
		}
	}
}
