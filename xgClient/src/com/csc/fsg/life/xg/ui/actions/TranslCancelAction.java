package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.Icon;

import com.csc.fsg.life.xg.ui.translation.TranslationFrame;

public class TranslCancelAction extends TranslationAction {

	private static final long serialVersionUID = -5423296686508722621L;
	private TranslationFrame frame = null;

	public TranslCancelAction(TranslationFrame frame, String name, Icon icon) {
		super(frame.getApplet(), name, icon);
		this.frame = frame;
	}

	public TranslCancelAction(String name, Icon icon) {
		super(name, icon);
	}

	public void actionPerformed(ActionEvent e) {
		frame.dispose();
	}
}
