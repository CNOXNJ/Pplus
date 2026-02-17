/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.manage;

import java.awt.Dimension;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.manage.MapsDisplayHelper.*;

/**
 * The Class DataSourceManagerFrame.
 */
public class MapInfoUpdateFrame implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGApplet applet;
	private JTextField mapNameTF = null;
	private JTextArea descTA = null;
	private JTextField lastModifiedOnTF = null;
	private JTextField lastModifiedByTF = null;
	private MapsManagerFrame mapsManagerFrame;
	private JInternalFrame mapInfoFrame;

	/**
	 * The Constructor.
	 * 
	 * @param mapsManagerFrame the maps manager frame
	 */
	public MapInfoUpdateFrame(MapsManagerFrame mapsManagerFrame) {

		this.mapsManagerFrame = mapsManagerFrame;
		applet = mapsManagerFrame.getParentFrame();
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			Object[] btns = getButtons();
			JPanel mainPanel = getUIPanel();
			JOptionPane jop = new JOptionPane(mainPanel, JOptionPane.PLAIN_MESSAGE, JOptionPane.NO_OPTION, null, btns);
			mapInfoFrame = jop.createInternalFrame(mapsManagerFrame, "Map Info Update");
			mapInfoFrame.setClosable(true);
			mapInfoFrame.setVisible(true);

		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(mapsManagerFrame, e.getMessage());
		}
	}

	/**
	 * Gets the buttons.
	 * 
	 * @return the buttons
	 */
	private Object[] getButtons() {

		RoundedButton updateBtn = new RoundedButton("Update");
		updateBtn.setActionCommand("Update");
		updateBtn.addActionListener(this);

		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.setActionCommand("Cancel");
		cancelBtn.addActionListener(this);

		Object[] btns = new Object[]{updateBtn, cancelBtn};
		return btns;
	}

	/**
	 * This method initializes jPanel1.
	 * 
	 * @return javax.swing.JPanel
	 */
	private JPanel getUIPanel() {

		ListSelectionModel selectionModel = mapsManagerFrame.getMapsTable().getSelectionModel();

		int minIndex = selectionModel.getMinSelectionIndex();
		ManagerModel model = (ManagerModel) mapsManagerFrame.getMapsTable().getModel();
		ManagerRow row = model.getRow(minIndex);

		JPanel uiPanel = new JPanel(new SpringLayout());

		JLabel nameLbl = new JLabel("Map: ", JLabel.TRAILING);
		uiPanel.add(nameLbl);
		mapNameTF = new JTextField(25);
		mapNameTF.setText((String) row.getValue(MapsDisplayHelper.MAP_NAME_COLUMN));
		mapNameTF.setEditable(false);
		uiPanel.add(mapNameTF);

		JLabel descLbl = new JLabel("Comments: ", JLabel.TRAILING);
		uiPanel.add(descLbl);
		
		descTA = new JTextArea();
		descTA.setDocument(new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC
				+ JTextFieldFilter.XML_ALLOWED_CHARS + JTextFieldFilter.SPACE));
		descTA.setText((String) row.getValue(MapsDisplayHelper.DESCRIPTION_COLUMN));
		descTA.setLineWrap(true);

		JScrollPane areaScrollPane = new JScrollPane(descTA);
		areaScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		areaScrollPane.setPreferredSize(new Dimension(150, 150));
		uiPanel.add(areaScrollPane);

		// Lay out the panel.
		SpringUtilities.makeCompactGrid(uiPanel, 2, 2, 6, 6, 6, 6);
		return uiPanel;
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {

		try {
			String command = e.getActionCommand();
			if (command.equals("Update")) {
				List<String> reqList = new ArrayList<String>();
				reqList.add("MAPUPDATE");
				reqList.add(getMapName());
				reqList.add(getDesc());

				List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
				String message = (String) resList.get(0);
				JOptionPane.showMessageDialog(mapInfoFrame, message);

				// update the maps info table with latest info
				String[] columns = (String[]) resList.get(1);
				Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(2);
				MapsTableModel managerModel = mapsManagerFrame.getDisplayHelper().new MapsTableModel(rows, columns);
				mapsManagerFrame.getMapsTable().setModel(managerModel);
                mapsManagerFrame.getMapsTable().setDimensions();
				mapsManagerFrame.updateUI();

				mapInfoFrame.dispose();
			} else if (command.equals("Cancel")) {
				mapInfoFrame.dispose();
			}
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(mapInfoFrame, ex.getMessage());
		}
	}

	/**
	 * Gets the desc.
	 * 
	 * @return the description
	 */
	public String getDesc() {

		return descTA.getText();
	}

	/**
	 * Gets the last modified by.
	 * 
	 * @return the lastModifiedBy
	 */
	public String getLastModifiedBy() {

		return lastModifiedByTF.getText();
	}

	/**
	 * Gets the last modified on.
	 * 
	 * @return the lastModified
	 */
	public String getLastModifiedOn() {

		return lastModifiedOnTF.getText();
	}

	/**
	 * Gets the map name.
	 * 
	 * @return the mapName
	 */
	public String getMapName() {

		return mapNameTF.getText();
	}
}