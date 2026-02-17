/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.csc.fsg.life.xg.remapper.RemapResults;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.remapper.ReMapsManagerFrame;
import com.csc.fsg.life.xg.ui.remapper.RemapHelper;
import com.csc.fsg.life.xg.ui.remapper.ReMapsDisplayHelper.ReMapsTable;

/**
 * The Class ActionMapsManager.
 */
public class ActionReMapsManager extends AbstractAction {

	private static final long serialVersionUID = -3937140231465680143L;
	/** The Constant UNLOCK. */
	public static final String OPEN = "Open";
	public static final String REFRESH = "Refresh";

	private ReMapsManagerFrame reMapsManagerFrame;
	private DNDFrame dndFrame;

	/**
	 * The Constructor.
	 * 
	 * @param commandString the command string
	 * @param remapsManagerFrame the maps manager frame
	 */
	public ActionReMapsManager(String commandString,
			ReMapsManagerFrame remapsManagerFrame) {

		super(commandString);
		setEnabled(false);
		this.reMapsManagerFrame = remapsManagerFrame;
		dndFrame = remapsManagerFrame.getDndFrame();
	}

	/**
	 * Action performed.
	 * 
	 * @param event the event
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent event) {

		String command = event.getActionCommand();
		if (REFRESH.equals(command)) {
			dndFrame.reloadReMapsManager();
		} else if (OPEN.equals(command)) {
			open();
		}
	}
	public void open(){
		try {
			Thread backgroundThread = new Thread() {
				public void run() {
					openAction();
				}
			};
			SwingUtilities.invokeLater(backgroundThread);
		} catch (Throwable t) {
			t.printStackTrace();
		}
		
	}
	private void openAction() {
		ReMapsTable remapsTable = reMapsManagerFrame.getReMapsTable();
		int selectedRow = remapsTable.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this.dndFrame, "Please select a row in the list");
			return;
		}
		
		final String remapKey = (String) remapsTable.getModel().getValueAt(selectedRow, 5);
		
		if( remapKey == null ) JOptionPane.showMessageDialog(dndFrame, "Invalid Re-Mapper entry");
		Thread backgroundThread = new Thread() {
			public void run() {
				ProgressBarFrame progressBarFrame = new ProgressBarFrame(dndFrame,"Preparing request.");
				progressBarFrame.showProgress(false);
				try {
					RemapHelper helper = new RemapHelper(dndFrame,progressBarFrame);
					RemapResults remapResults = helper.openExisting(remapKey);
					dndFrame.setRemapResults(remapResults);
				}
				finally {
					progressBarFrame.dispose();
				}
			}
		};
		backgroundThread.start();
	}

}
