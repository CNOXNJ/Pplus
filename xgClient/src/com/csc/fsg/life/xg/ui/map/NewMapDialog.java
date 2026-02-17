/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.map;

import java.util.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.communication.HttpObjectComm;

public class NewMapDialog {

	private DNDFrame parentFrame;

	private char UNDER_SCORE = '_';
	private char HYPHEN = '-';
	private String mapName = null;

	public NewMapDialog(DNDFrame parentFrame) {
		this.parentFrame = parentFrame;
		initComponents();
	}

	public NewMapDialog(DNDFrame parentFrame, String mapName) {
		this.parentFrame = parentFrame;
		this.mapName = mapName;
		initComponents();
	}

	private void initComponents() {
		JTextField newMapName = new JTextField();
		JTextFieldFilter filter =
			new JTextFieldFilter(
				JTextFieldFilter.ALPHA_NUMERIC + UNDER_SCORE + HYPHEN);
		filter.setMaximunLength(25);
		newMapName.setDocument(filter);
		if (mapName != null)
			newMapName.setText(mapName);
		Object[] mapTypes = getModel();
		Object selectedValue =
			JOptionPane.showInternalInputDialog(
				parentFrame,
				newMapName,
				"Enter New Map Name",
				JOptionPane.PLAIN_MESSAGE,
				null,
				mapTypes,
				mapTypes[0]);

		String mapName = newMapName.getText();

		try {
			performAction(mapName, (String) selectedValue);
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}

	private void performAction(String mapName, String type) throws Exception {
		if (mapName == null || type == null) {
			// CANCEL option
			return;
		}
		if (mapName.trim().length() == 0) {
			JOptionPane.showMessageDialog(
				parentFrame,
				"Please enter a Map Name");
			new NewMapDialog(parentFrame);
			return;
		}

		if (type.trim().equals("Select Map type")) {
			JOptionPane.showMessageDialog(
				parentFrame,
				"Please choose a Map type");
			new NewMapDialog(parentFrame, mapName);
			return;
		}

		Map<String, String> mapNames = getExistingMapNames(parentFrame.getParentFrame());
		//System.out.println("New Map Name "+mapName);
		//DeleteMapFrame.printMapNames(mapNames);
		if (mapNames != null) {
			if (mapNames.containsKey(mapName.trim())) {
				JOptionPane.showMessageDialog(
					parentFrame,
					"Map Name already exists!");
				new NewMapDialog(parentFrame);
				return;
			}
		}

		// Extract the map type from the selected combo-box entry.
		StringTokenizer st = new StringTokenizer(type);
		String srcType = st.nextToken().trim();
		st.nextToken(); 
		String trgType = st.nextToken().trim();

		// Ask the DNDFrame to build a new map.
		parentFrame.newMap(mapName, srcType, trgType);
	}
	
	private Map<String, String> getExistingMapNames(XGApplet applet) throws Exception {
		
		List<String> list = new ArrayList<String>();
		list.add("ALLMAPNAMES");
		return (Map<String, String>) HttpObjectComm.postObject(
			applet.getServerURL() + "servlet/SelectionPanelServlet",
			list,
			false,
			applet.getWaitCursor());
	}
	
	private Object[] getModel() {
		List<String> v = new ArrayList<String>();
		v.add("Select Map type");
		v.add("COPYBOOK TO COPYBOOK");
		v.add("COPYBOOK TO XML");
		v.add("XML TO COPYBOOK");
		v.add("XML TO XML");
		return v.toArray();
	}
}
