/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

/* Modifications: ENH961 */
// ENH961 - use ModalInternalFrame 

/**
 * This class can be used to display a large amount of data in the form of a
 * pop-up dialog with a TextArea, for a Component such as JApplet,JFrame
 * etc...Inorder to display the information, the pop-up dialog might show the
 * scrollbars.
 * 
 * @author Muralidhar R Gandham
 * @date 11-15-2001
 */

public final class CscDialog implements ActionListener {

	private ProductWizardApplet parent = null;

	private String title = null;

	private JTextArea textArea = null;

	private JTextArea printArea = null;

	private ModalInternalFrame modalFrame = null;

	private boolean printOption = false;

	/**
	 * This constructor gives the default title "CscDialog" to the pop-up dialog
	 * 
	 * @param parent
	 */

	public CscDialog(ProductWizardApplet parent) {
		this("CscDialog", parent);
	}

	/**
	 * Constructor CscDialog
	 * 
	 * @param title
	 * @param parent
	 */

	public CscDialog(String title, ProductWizardApplet parent) {

		this.parent = parent;
		this.title = title;
		initialize();
	}

	/**
	 * Constructor CscDialog
	 * 
	 * @param title
	 * @param parent
	 * @param printOption
	 */

	public CscDialog(String title, ProductWizardApplet parent, boolean printOption) {

		this.parent = parent;
		this.title = title;
		this.printOption = printOption;
		initialize();
	}

	private void initialize() {

		JPanel container = new JPanel();

		container.setLayout(new BorderLayout());

		textArea = new JTextArea();
		printArea = new JTextArea();
		textArea.setEditable(false);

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

		// area.setPreferredSize(new Dimension(400,300));

		JScrollPane scrollPane = new JScrollPane(textArea,
		        ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
		        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		container.add(scrollPane);
		
        modalFrame = new ModalInternalFrame(title, 
                parent.getRootPane(), parent.getDesktopPane(), container,
                okButton, okButton);
        //modalFrame.setResizable(true);
        modalFrame.setFrameIcon(ImageLoader.getFrameIcon());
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
	 * This method should be used to add all the display information to the
	 * textarea contained in the dialog
	 * 
	 * @param information
	 */

	public void addInformation(String information) {

		if (information == null)
			return;

		information = information.replaceAll("<HTML>", "");
		information = information.replaceAll("<html>", "");
		information = information.replaceAll("</HTML>", "");
		information = information.replaceAll("</html>", "");
		information = information.replaceAll("<BR>", "\n");
		information = information.replaceAll("<br>", "\n");
		
		textArea.append(information);
		textArea.setCaretPosition(0);
		addPrintInformation(information);

		Dimension parentSize = ProductWizardApplet.getInstance().getSize();
		Dimension size = modalFrame.getPreferredSize();
		if ( size.width > 600 )
			size.width = 600;
		if ( size.height > 400 )
			size.height = 400;
		if ( size.width < 200 )
			size.width = 230;  // provide room to eliminate progress bar.
		if ( size.height < 100 )
			size.height = 100;
		modalFrame.setBounds((parentSize.width - size.width)/2,
				(parentSize.height - size.height)/2, size.width, size.height);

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
			String text = textArea.getText();

			textArea.setText(printArea.getText());
			PrintUtilities.printComponent(textArea);
			textArea.setText(text);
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
	
	public static void main(String[] args) {
		// FOR TESTING GUI
		final JFrame jf = new JFrame();

		JPanel buttonPanel = new JPanel();
		GoButton goButton = new GoButton("Click Me");
		goButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				// DO SOME THING
			}
		});
		buttonPanel.add(goButton);
		jf.getContentPane().add(buttonPanel, BorderLayout.SOUTH);

		jf.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent we) {
				System.exit(0);
			}
		});
		jf.setSize(200, 200);
		jf.setVisible(true);
	}

}
