package com.csc.fsg.life.xg.ui.xgtable;

import javax.swing.*;

public final class XGStringRenderer extends XGTableColorRenderer {

	private static final long serialVersionUID = 1548244067081994586L;
	private String tooltip;
	private String savedTip;
	private ImageIcon errorIcon;

	public XGStringRenderer() {
		super();
	}

	public XGStringRenderer(String tooltip) {

		this();
		this.tooltip = tooltip;
		savedTip = tooltip;
	}

	protected void setValue(Object obj) {

		if ((obj != null) && (obj instanceof XGTableString)) {
			setText(((XGTableString) obj).toString());
			setHorizontalAlignment(SwingConstants.LEFT);

			tooltip = savedTip;
		} else {
			super.setValue(obj);
		}
	}

	public void setErrorIcon(ImageIcon errorIcon) {
		this.errorIcon = errorIcon;
	}

	public String getToolTipText() {
		return tooltip;
	}
}
