/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.client.plaf.IPWTheme;
import com.jgoodies.looks.plastic.PlasticLookAndFeel;
import com.jgoodies.looks.plastic.PlasticTheme;

import javax.print.Doc;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.DocFlavor.STRING;
import javax.print.SimpleDoc;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.awt.*;
import java.awt.event.*;
import java.awt.print.PrinterJob;
import java.util.*;

/* Modifications: ENH959 */
// ENH959 - added class 

/**
 * Present a dialog containing a results tab and a details tab
 */
public final class CscResultsDialog implements ActionListener, ChangeListener {

	private static final String TITLE_RESULTS = "Results";
	private static final String TITLE_DETAILS = "Progress Log";

	private ProductWizardApplet parent = null;

	private String title = null;
	private String results = null;
	private String details = null;
	
	private JTabbedPane tabs;

	private JTextArea resultsTextArea = null;
	private JTextArea detailsTextArea = null;

	private JTextArea printArea = null;

	private ModalInternalFrame modalFrame = null;

	private boolean printOption = true;
	private JButton okButton = null;

	public CscResultsDialog(String title, String results, String details, ProductWizardApplet parent) {

		this.parent = parent;
		this.title = title;
		this.results = stripHTML(results);
		this.details = stripHTML(details);
		initialize();
	}

	private String stripHTML(String input) {
		input = input.replaceAll("<HTML>", "");
		input = input.replaceAll("<html>", "");
		input = input.replaceAll("</HTML>", "");
		input = input.replaceAll("</html>", "");
		input = input.replaceAll("<BR>", "\n");
		input = input.replaceAll("<br>", "\n");

		return input;
	}
	
	private void initialize() {
		tabs = new JTabbedPane(SwingConstants.TOP);
		UIManager.put(tabs.getUIClassID(),
				"com.csc.fsg.life.pw.client.plaf.PlasticTabbedPaneUI");
		//tabs.setBackground(unselBg);

		tabs.addTab(TITLE_RESULTS, null, buildResults(), TITLE_RESULTS);
		tabs.addTab(TITLE_DETAILS, null, buildDetails(), TITLE_DETAILS);
		tabs.addChangeListener(this);
		setBackgroundColors();

		printArea = new JTextArea();
		
        modalFrame = new ModalInternalFrame(title, 
                parent.getRootPane(), parent.getDesktopPane(), tabs,
                okButton, okButton);
        //modalFrame.setResizable(true);
        modalFrame.setFrameIcon(ImageLoader.getFrameIcon());
	}
	
	public Component buildResults() {
		JPanel container = new JPanel();
		container.setLayout(new BorderLayout());
		resultsTextArea = new JTextArea(results);
		resultsTextArea.setEditable(false);

		JPanel buttonsPanel = new JPanel();
		okButton = new JButton("OK");
		okButton.addKeyListener(new KeyListener() {

			public void keyPressed(KeyEvent ke) {
				if ( ke.getKeyCode() == KeyEvent.VK_ENTER ) {
					close();
				} else if ((ke.getKeyCode() == KeyEvent.VK_ESCAPE)) {
					close();
				}
			}

			public void keyReleased(KeyEvent ke) {
			}

			public void keyTyped(KeyEvent ke) {
			}
		});

		okButton.addActionListener(this);
		buttonsPanel.add(okButton);

		if (printOption) {
			JButton printButton = new JButton("Print");

			printButton.addActionListener(this);
			buttonsPanel.add(printButton);
		}

		container.add(buttonsPanel, BorderLayout.SOUTH);

		JScrollPane scrollPane = new JScrollPane(resultsTextArea,
		        ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
		        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		container.add(scrollPane);
		return container;
	}
	
	public Component buildDetails() {
		JPanel container = new JPanel();
		container.setLayout(new BorderLayout());
		detailsTextArea = new JTextArea(details);
		detailsTextArea.setEditable(false);

		JPanel buttonsPanel = new JPanel();
		JButton okButton = new JButton("OK");
		okButton.addKeyListener(new KeyListener() {

			public void keyPressed(KeyEvent ke) {
				if ( ke.getKeyCode() == KeyEvent.VK_ENTER ) {
					close();
				} else if ((ke.getKeyCode() == KeyEvent.VK_ESCAPE)) {
					close();
				}
			}

			public void keyReleased(KeyEvent ke) {
			}

			public void keyTyped(KeyEvent ke) {
			}
		});

		okButton.addActionListener(this);
		buttonsPanel.add(okButton);

		if (printOption) {
			JButton printButton = new JButton("Print");

			printButton.addActionListener(this);
			buttonsPanel.add(printButton);
		}

		container.add(buttonsPanel, BorderLayout.SOUTH);

		JScrollPane scrollPane = new JScrollPane(detailsTextArea,
		        ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
		        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		container.add(scrollPane);
		return container;
	}

	public void setFrameIcon(Icon icon) {
        modalFrame.setFrameIcon(icon);
	}
	
	public void setVisible(boolean visible) {
		modalFrame.setVisible(visible);
	}
	
	/**
	 * Close this dialog.
	 */
	void close() {
		setVisible(false);
	}

	/**
	 * This method 'has to' be invoked inorder to show the pop-up dialog
	 */

	public void show() {
		setVisible(true);
	}

	/**
	 * Method addPrintInformation
	 * 
	 * @param information
	 */

	public void addPrintInformation(String information) {

		if (information == null) {
			return;
		}
		printArea.setText("");
		StringTokenizer tokenizer = new StringTokenizer(information, "\n");

		while (tokenizer.hasMoreTokens()) {
			printArea.append(processInfo(tokenizer.nextToken()) + "\n");
		}
	}

	private String processInfo(String information) {

		information = information.trim();
		if (information.length() <= 70) {
			return information;
		}
		StringBuffer retInfo = new StringBuffer();

		while (information.length() > 70) {
			retInfo.append(information.substring(0, 70));
			retInfo.append("\n");
			information = information.substring(70);
		}
		retInfo.append(information);
		return retInfo.toString();
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		if (ae.getActionCommand().equals("Print")) {
			int index = tabs.getSelectedIndex();
			if ( index == 0 ) {
				//addPrintInformation(results);
				//PrintUtilities.printComponent(printArea);
				PrintText printer = new PrintText();
				printer.doPrint(results);
			} else if ( index == 1 ) {
				//addPrintInformation(details);
				//PrintUtilities.printComponent(printArea);
				PrintText printer = new PrintText();
				printer.doPrint(details);
			}
		} else if (ae.getActionCommand().equals("OK")) {
			close();
		}
	}
	
	public void setBounds(int x, int y, int width, int height) {
		modalFrame.setBounds(x, y, width, height);
	}

	public Dimension getPreferredSize() {
		return modalFrame.getPreferredSize();
	}
	
	public void stateChanged(ChangeEvent e) {
		setBackgroundColors();
	}
	
	private void setBackgroundColors() {
		int i = tabs.getSelectedIndex();

		Color selBg = Color.WHITE;
		Color unselBg = Color.GRAY;
		PlasticTheme theme = PlasticLookAndFeel.getPlasticTheme();
		if (theme instanceof IPWTheme) {
			IPWTheme pwTheme = (IPWTheme) theme;
			selBg = pwTheme.getTabSelectedBackground();
			unselBg = pwTheme.getTabUnselectedBackground();
		}

		for (int j = 0; j < tabs.getTabCount(); j++) {
			if (j == i)
				tabs.setBackgroundAt(j, selBg);
			else
				tabs.setBackgroundAt(j, unselBg);
		}
		
	}
}
