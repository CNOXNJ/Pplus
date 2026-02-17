package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.util.Vector;

import javax.swing.DefaultListModel;

public class XGListModel extends DefaultListModel {

	private static final long serialVersionUID = 5090076491762672411L;
	private Vector<String> v;

	public XGListModel() {
		super();
	}

	public XGListModel(Vector<String> v) {
		super();
		this.v = v;
		for (int i = 0; i < v.size(); i++) {
			add(i, v.elementAt(i));
		}
	}

	public int getSize() {
		return v.size();
	}

	public Object getElementAt(int index) {
		return v.elementAt(index);
	}

	public Vector<String> getAllElements() {
		return v;
	}
}
