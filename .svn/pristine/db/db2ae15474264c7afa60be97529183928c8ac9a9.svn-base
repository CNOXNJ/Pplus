/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.translation;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.util.Map.Entry;

import javax.swing.*;
import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.mapper.*;

/**
 * The Class MaintainTranslationDialog.
 */
public class MaintainTranslationDialog implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private DNDFrame parentFrame;
	private Object[] allFunctionNames = null;
	private Map<String, List<String>> functionLists;
	private JTextField filterField;
	private JCheckBox matchCaseCheck;
	private JList functionNamesList;
	private JInternalFrame translationsFrame;
	private String selectedSystem = TranslationModel.NATIVE_SYSTEM;

	/**
	 * Instantiates a new maintain translation dialog.
	 * 
	 * @param parentFrame the parent frame
	 */
	public MaintainTranslationDialog(DNDFrame parentFrame) {
		this.parentFrame = parentFrame;
		try {
			if (functionLists == null)
				functionLists = getFunctionLists();
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}

	/**
	 * Shows translation maintain frame.
	 * 
	 * @param system the system
	 */
	public void showMaintainFrame(String system) {
		try {
			allFunctionNames = getFunctionNames(system);

			filterField = new JTextField(20);
			filterField.requestFocus();
			filterField.addKeyListener(new KeyAdapter() {

				@Override
				public void keyReleased(KeyEvent e) {
					SwingUtilities.invokeLater(new Runnable() {

						public void run() {
							filter();
						}
					});
				}
			});

			functionNamesList = new JList(allFunctionNames);
			functionNamesList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			JScrollPane scrollPane = new JScrollPane(functionNamesList);
			functionNamesList.setVisibleRowCount(10);

			JPanel filterPanel = new JPanel(new BorderLayout());
			filterPanel.add(new JLabel("Filter"), BorderLayout.WEST);
			filterPanel.add(filterField, BorderLayout.CENTER);

			JPanel mainPanel = new JPanel(new BorderLayout());
			mainPanel.add(filterPanel, BorderLayout.NORTH);
			mainPanel.add(scrollPane, BorderLayout.CENTER);

			matchCaseCheck = new JCheckBox("Match Case");
			matchCaseCheck.addItemListener(new ItemListener() {

				public void itemStateChanged(ItemEvent e) {
					if (filterField.getText() != null &&
							 filterField.getText().trim().length() != 0) {
						SwingUtilities.invokeLater(new Runnable() {

							public void run() {
								filter();
							}
						});
					}
				}
			});

			RoundedButton openBtn = new RoundedButton("Open");
			openBtn.addActionListener(this);

			RoundedButton closeBtn = new RoundedButton("Cancel");
			closeBtn.addActionListener(this);

			JPanel buttonPanel = new JPanel();
			buttonPanel.add(matchCaseCheck);
			buttonPanel.add(openBtn);
			buttonPanel.add(closeBtn);
			mainPanel.add(buttonPanel, BorderLayout.SOUTH);

			translationsFrame = new JOptionPane().createInternalFrame(parentFrame, "Choose a translation to update");
			translationsFrame.setContentPane(mainPanel);
			translationsFrame.setSize(300, 225);
			Utils.centerComponent(translationsFrame, parentFrame);
			translationsFrame.setResizable(false);
			translationsFrame.setVisible(true);
			translationsFrame.setFrameIcon(parentFrame.getParentFrame().getCscIcon());

		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}

	/**
	 * Shows new translation frame.
	 */
	public void showNewFrame() {

		try {
			TranslationFrame transFrame = new TranslationFrame(parentFrame
					.getParentFrame(), functionLists
					.get(TranslationModel.NATIVE_SYSTEM));
			parentFrame.getParentFrame().getDesktopPane().add(transFrame,
					Integer.valueOf(2));
			transFrame.pack();
			Utils.centerComponent(transFrame, parentFrame);
			transFrame.toFront();
			transFrame.setSelected(true);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	private void filter() {
		String filterText = filterField.getText();
		boolean matchCase = matchCaseCheck.isSelected();

		int defSize = allFunctionNames.length;

		Vector<String> filtered = new Vector<String>();
		boolean wildCard = false;
		if (filterText.startsWith("*")) {
			filterText = filterText.substring(1);
			wildCard = true;
		}

		String rhs = matchCase ? filterText : filterText.toUpperCase();

		for (int i = 0; i < defSize; i++) {
			String currentElem = (String) allFunctionNames[i];

			String lhs = matchCase ? currentElem : currentElem.toUpperCase();

			if (wildCard) {
				if (lhs.indexOf(rhs) != -1)
					filtered.add(currentElem);
			} else if (lhs.startsWith(rhs))
				filtered.add(currentElem);
		}

		functionNamesList.setListData(filtered);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent ae) {
		if (ae.getActionCommand().equals("Open"))
			performAction((String) functionNamesList.getSelectedValue());
		else
			translationsFrame.dispose();
	}

	private void performAction(String selectedValue) {

		if (selectedValue == null)
			return;

		if (selectedValue.trim().length() == 0) {
			JOptionPane.showMessageDialog(parentFrame, "Please select a translation");
			MaintainTranslationDialog mtd = new MaintainTranslationDialog(parentFrame);
			mtd.showMaintainFrame(selectedSystem);
			return;
		}

		try {
			TranslationFrame transFrame = new TranslationFrame(parentFrame.getParentFrame(), selectedSystem, functionLists.get(selectedSystem), selectedValue);
			parentFrame.getParentFrame().getDesktopPane().add(transFrame, Integer.valueOf(2));
			transFrame.pack();
			Utils.centerComponent(transFrame, parentFrame);
			transFrame.toFront();
			transFrame.setSelected(true);
			translationsFrame.dispose();
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(parentFrame, e.getMessage());
		}
	}

	private Object[] getFunctionNames(String system) {
		return functionLists.get(system).toArray();
	}

	/**
	 * Gets the all system names.
	 * 
	 * @return the all system names
	 */
	public Object[] getAllSystemNames() {
		Object[] sysNames = null;
		sysNames = functionLists.keySet().toArray();
		return sysNames;
	}

	@SuppressWarnings("unchecked")
	private Map<String, List<String>> getFunctionLists() throws Exception {

		List<String> toSend = new ArrayList<String>();
		toSend.add("TRANSLATIONS");
		Map<String, List<String>> map = (Map<String, List<String>>) HttpObjectComm.postObject(parentFrame.getParentFrame().getServerURL()
				+ "servlet/TranslationInfoServlet", toSend, false, parentFrame.getParentFrame().getWaitCursor());
		Set<Entry<String, List<String>>> entrySet = map.entrySet();
		for (Entry<String, List<String>> entry : entrySet) {

			List<String> list = entry.getValue();
			list.add(0, "");
			// entry.setValue(new Vector<String>(list));
		}
		return map;
	}
}
