package com.csc.fsg.life.xg.ui.textcomponent;

import javax.swing.event.*;
import javax.swing.text.*;

public class XGDocumentListener implements DocumentListener {

	public void insertUpdate(DocumentEvent e) {
		//XGStyledDocument doc = (XGStyledDocument)e.getDocument();

		// 	System.out.println("In insert mode..");
		//displayEditInfo(e);
	}

	public void removeUpdate(DocumentEvent e) {
		// displayEditInfo(e);
	}

	public void changedUpdate(DocumentEvent e) {
		// displayEditInfo(e);
	}

	private void displayEditInfo(DocumentEvent e) {
		/*     Document doc = (Document)e.getDocument();
		     int changeLength = e.getLength();
		    
		     System.out.println(e.getType().toString() + ": " +
		         changeLength + " character" +
		         ((changeLength == 1) ? ". " : "s. ") +
		         " Text length = " + doc.getLength() + "." + "\n");*/
	}

	private SimpleAttributeSet getDefaultAttrSet() {
		SimpleAttributeSet attr = new SimpleAttributeSet();
		StyleConstants.setFontFamily(attr, "SansSerif");
		StyleConstants.setFontSize(attr, 12);
		return attr;
	}
}
