package com.csc.fsg.life.xg.ui.textcomponent;

import java.util.List;

import javax.swing.text.*;

public class XGStyledDocument extends DefaultStyledDocument {

	private static final long serialVersionUID = -545004027039836142L;
	private List offsets = null;

	public XGStyledDocument() {
		super();
	}

	public void insertString(int offs, String str, AttributeSet a)
			throws BadLocationException {
		super.insertString(offs, str, a);

	}

	public List getOffsets() {
		return offsets;
	}

	public void setOffsets(List offsets) {
		this.offsets = offsets;
	}
}
