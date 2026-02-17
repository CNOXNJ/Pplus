package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.*;
import java.awt.event.MouseAdapter;

public class WaitCursor {

	int _level;
	Component _gp;
	Cursor _cursor;
	MouseAdapter _ma;

	public WaitCursor(Component glassPane) {

		_gp = glassPane;
		_ma = new MouseAdapter() {
		};

	}

	public void on() {

		_level++;

		if (_level == 1) {
			_cursor = _gp.getCursor();
			_gp.addMouseListener(_ma);
			_gp.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
			_gp.setVisible(true);
		}
	}

	public void off() {

		_level--;

		if (_level == 0) {
			_gp.removeMouseListener(_ma);
			_gp.setCursor(_cursor);
			_gp.setVisible(false);
		}
	}
}
