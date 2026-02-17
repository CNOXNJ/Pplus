package com.csc.fsg.life.xg.ui.actions;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.XGApplet;

public abstract class TranslationAction extends AbstractAction {

	private static final long serialVersionUID = 5927047091545980347L;
	protected XGApplet applet;

	public TranslationAction(String name, Icon icon) {
		super(name, icon);
	}
	public TranslationAction(XGApplet applet, String name, Icon icon) {
		super(name, icon);
		this.applet = applet;
	}
}
