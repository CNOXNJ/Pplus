package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class ProgressBarFrame extends JInternalFrame {
	
	private DNDFrame dndFrame = null;
	private JLabel statusLabel = null;
	private JProgressBar pbar;

	private ProgressBarFrame() {
		super();
		BasicInternalFrameUI ui = (BasicInternalFrameUI) getUI();
		ui.setNorthPane(null);		
		UIManager.put("ProgressBar.selectionBackground", Color.BLACK);
		UIManager.put("ProgressBar.selectionForeground", Color.WHITE);
	}

	public ProgressBarFrame(DNDFrame dndFrame, String initialStatus) {
		this();
		this.dndFrame = dndFrame;
		Dimension size = new Dimension(500, 45);
		setPreferredSize(size);
		setSize(size);
		
		statusLabel = new JLabel(initialStatus);
		pbar = new JProgressBar(0, 100);
		dndFrame.getParentFrame().getDesktopPane().add(this, 2);
	}

	public boolean isSelected() {
		return true;
	}
	public void showProgress(boolean indeterminate) {
		JPanel progressPanel = new JPanel(new BorderLayout());
		pbar.setForeground(Color.GREEN);
		pbar.setStringPainted(true);
		pbar.setIndeterminate(indeterminate);
		progressPanel.add(statusLabel, BorderLayout.NORTH);
		progressPanel.add(pbar, BorderLayout.CENTER);

		this.getContentPane().add(progressPanel);
		this.setVisible(true);
		Utils.centerComponent(this, dndFrame.getParentFrame());
	}

	/**
	 * @param currentStatus the currentStatus to set
	 */
	public void setCurrentStatus(String currentStatus, int value) {
		this.statusLabel.setText(currentStatus);
		this.pbar.setValue(value);
	}
}
