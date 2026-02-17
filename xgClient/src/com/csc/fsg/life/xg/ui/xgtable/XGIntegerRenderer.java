package com.csc.fsg.life.xg.ui.xgtable;

import javax.swing.*;

public final class XGIntegerRenderer extends XGTableColorRenderer {

	private static final long serialVersionUID = -7405212295289322252L;
	private String tooltip;
	private String savedTip;
	private ImageIcon errorIcon;

	public XGIntegerRenderer() {
		super();
	}
	public XGIntegerRenderer(String tooltip) {

		this();
		this.tooltip = tooltip;
		savedTip = tooltip;
	}
	public String getToolTipText() {
		return tooltip;
	}
	protected void setValue(Object obj) {

		if ((obj != null) && (obj instanceof XGTableString)) {
			setText(((XGTableString) obj).toString());
			setHorizontalAlignment(SwingConstants.RIGHT);
			tooltip = savedTip;
		} else {
			super.setValue(obj);
		}
	}
}
