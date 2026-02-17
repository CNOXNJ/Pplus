/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.map.PropertiesDialog;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class ActionProperties extends AbstractAction {

	private static final long serialVersionUID = -6511545346828500216L;
	private XGTreeNode node;
	private DNDFrame parentFrame;
	private JApplet applet;

	public ActionProperties(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	public ActionProperties(String s, XGTreeNode node, JApplet parentFrame) {
		super(s);
		this.node = node;
		this.applet = parentFrame;
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionProperties() {
		super();
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionProperties(String arg0) {
		super(arg0);
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionProperties(String arg0, Icon arg1) {
		super(arg0, arg1);
	}

	/**
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent arg0) {
		if (parentFrame != null) {
			new PropertiesDialog(parentFrame, node);
		} else {
			new PropertiesDialog(applet, node);
		}
	}
}
