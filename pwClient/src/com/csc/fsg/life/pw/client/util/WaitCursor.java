/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.*;
import java.awt.event.*;

/**
 * Class WaitCursor
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WaitCursor {

	int _level;

	Component _gp;

	Cursor _cursor;

	MouseAdapter _ma;

	/**
	 * Constructor WaitCursor
	 * 
	 * @param glassPane
	 */

	public WaitCursor(Component glassPane) {

		_gp = glassPane;
		_ma = new MouseAdapter() {
		};
	}

	/**
	 * Method on
	 */

	public void on() {

		_level++;

		if (_level == 1) {
			_cursor = _gp.getCursor();
			_gp.addMouseListener(_ma);
			_gp.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
			_gp.setVisible(true);
		}
	}

	/**
	 * Method off
	 */

	public void off() {

		_level--;

		if (_level == 0) {
			_gp.removeMouseListener(_ma);
			_gp.setCursor(_cursor);
			_gp.setVisible(false);
		}
	}
}
