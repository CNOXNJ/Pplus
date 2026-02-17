/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.textcomponent;

import java.awt.event.ActionEvent;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.undo.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class XGUndoableEditListener implements UndoableEditListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	public UndoManager undo = new UndoManager();
	protected UndoAction undoAction;
	protected RedoAction redoAction;

	public void undoableEditHappened(UndoableEditEvent e) {
		// Remember the edit and update the menus.

		undoAction = new UndoAction();
		redoAction = new RedoAction();

		undo.addEdit(e.getEdit());
		undoAction.updateUndoState();
		redoAction.updateRedoState();
	}

	class UndoAction extends AbstractAction {

		private static final long serialVersionUID = -1708736268731881071L;

		public UndoAction() {
			super("Undo");
			setEnabled(false);
		}

		public void actionPerformed(ActionEvent e) {
			try {
				undo.undo();
			} catch (CannotUndoException ex) {
				log.error("Unable to undo.", ex);
			}
			updateUndoState();
			redoAction.updateRedoState();
		}

		protected void updateUndoState() {
			if (undo.canUndo()) {
				setEnabled(true);
				putValue(Action.NAME, undo.getUndoPresentationName());
			} else {
				setEnabled(false);
				putValue(Action.NAME, "Undo");
			}
		}
	}

	class RedoAction extends AbstractAction {

		private static final long serialVersionUID = -6508465936610578614L;

		public RedoAction() {
			super("Redo");
			setEnabled(false);
		}

		public void actionPerformed(ActionEvent e) {
			try {
				undo.redo();
			} catch (CannotRedoException ex) {
				log.error("Unable to redo.", ex);
			}
			updateRedoState();
			undoAction.updateUndoState();
		}

		protected void updateRedoState() {
			if (undo.canRedo()) {
				setEnabled(true);
				putValue(Action.NAME, undo.getRedoPresentationName());
			} else {
				setEnabled(false);
				putValue(Action.NAME, "Redo");
			}
		}
	}
}
