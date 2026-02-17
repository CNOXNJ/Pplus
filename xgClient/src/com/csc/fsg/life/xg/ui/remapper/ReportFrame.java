package com.csc.fsg.life.xg.ui.remapper;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;

import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.UIManager;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;

import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.PrintMe;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class ReportFrame implements ActionListener{

	private final XGApplet parentFrame;
	private JPanel mainPanel;
	private JButton cancelBtn;
	private JButton copyAllBtn;
	private JButton printButton;
	private StringBuffer report = null;
	private JInternalFrame xmlFrame;
	private JEditorPane editorPane;

	public ReportFrame(XGApplet parentFrame, StringBuffer report) {
		this.parentFrame = parentFrame;
		DNDFrame frame = parentFrame.getDNDFrame();
		this.report = report;
		initComponents();
		xmlFrame = new JOptionPane().createInternalFrame(frame, "Remap Report");
		xmlFrame.setClosable(true);
		xmlFrame.setIconifiable(true);
		xmlFrame.setContentPane(mainPanel);
		xmlFrame.setSize(950, 750);
		Utils.centerComponent(xmlFrame, parentFrame);
		xmlFrame.setResizable(true);
		xmlFrame.setMaximizable(true);
		try {
			xmlFrame.setMaximum(true);
		} catch (PropertyVetoException e) {
		}
		xmlFrame.setClosable(true);
		xmlFrame.setFrameIcon(parentFrame.getCscIcon());
	}
	private void initComponents() {
		mainPanel = new JPanel(new BorderLayout());

		initEditorPane();
		editorPane.setEditable(false);
		editorPane.setCaretPosition(0);

		JScrollPane scrollPane = new JScrollPane(editorPane);
		mainPanel.add(scrollPane, BorderLayout.CENTER);

		cancelBtn = new JButton("Cancel");
		copyAllBtn = new JButton("Copy All");
		printButton = new JButton("Print Report");

		JPanel butPanel = new JPanel();
		butPanel.add(printButton);
//		butPanel.add(copyAllBtn);
		butPanel.add(cancelBtn);

		copyAllBtn.addActionListener(this);
		cancelBtn.addActionListener(this);
		printButton.addActionListener(this);
		mainPanel.add(butPanel, BorderLayout.SOUTH);
	}
	private void initEditorPane() {
		editorPane = new JEditorPane();
		editorPane.setEditorKit(new HTMLEditorKit());
		editorPane.setContentType("text/html");
		editorPane.setText(report.toString());
		editorPane.setCaretPosition(0);
		Font font = UIManager.getFont("Label.font");
        String bodyRule = "body { font-family: " + font.getFamily() + "; " +
                "font-size: " + 10 + "pt; }";
//
//        // DEFAULT: body { font-family: Dialog; font-size: 12pt; }
////        System.out.println(bodyRule);
        ((HTMLDocument)editorPane.getDocument()).getStyleSheet().addRule(bodyRule);
	}
	public void actionPerformed(ActionEvent event) {
		if(event.getSource().equals(printButton)){
			PrintMe printMe = new PrintMe();
			printMe.setScaleWidthToFit(true);
			printMe.print(editorPane);
//			Printable printable = editorPane.getPrintable(null, null);
//			PrinterJob pj = PrinterJob.getPrinterJob();
//			pj.setPrintable(printable);
//			try {
//				pj.print();
//			} catch (PrinterException e) {
//				e.printStackTrace();
//			}
		}
		else if (event.getSource().equals(copyAllBtn)) {
			editorPane.selectAll();
			editorPane.copy();
			editorPane.select(0, 0);
			JOptionPane.showMessageDialog(parentFrame, "Report is copied to your clipboard, you can paste it in any editor of your choice.");
		} else if (event.getSource().equals(cancelBtn)) {
			xmlFrame.dispose();
		}
	}
	public void show() {
		xmlFrame.setVisible(true);
	}
}
