package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.Component;
import java.awt.event.MouseEvent;
import java.io.Serializable;
import java.util.EventObject;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.TableCellEditor;
import javax.swing.tree.TreeCellEditor;

/**
 * The Class JComponentCellEditor.
 */
public class JComponentCellEditor implements TableCellEditor, TreeCellEditor,
		Serializable {

	private static final long serialVersionUID = 9127294204113342933L;
	
	/** The listener list. */
	protected EventListenerList listenerList = new EventListenerList();
	
	/** The change event. */
	transient protected ChangeEvent changeEvent = null;

	/** The editor component. */
	protected JComponent editorComponent = null;
	
	/** The container. */
	protected JComponent container = null; // Can be tree or table

	/**
	 * Gets the component.
	 * 
	 * @return the component
	 */
	public Component getComponent() {
		return editorComponent;
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#getCellEditorValue()
	 */
	public Object getCellEditorValue() {
		return editorComponent;
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#isCellEditable(java.util.EventObject)
	 */
	public boolean isCellEditable(EventObject anEvent) {
		return true;
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#shouldSelectCell(java.util.EventObject)
	 */
	public boolean shouldSelectCell(EventObject anEvent) {
		if (editorComponent != null && anEvent instanceof MouseEvent
				&& ((MouseEvent) anEvent).getID() == MouseEvent.MOUSE_PRESSED) {
			Component dispatchComponent = SwingUtilities.getDeepestComponentAt(editorComponent, 3, 3);
			MouseEvent e = (MouseEvent) anEvent;
			MouseEvent e2 = new MouseEvent(dispatchComponent,
					MouseEvent.MOUSE_RELEASED, e.getWhen() + 100000,
					e.getModifiers(), 3, 3, e.getClickCount(),
					e.isPopupTrigger());
			dispatchComponent.dispatchEvent(e2);
			e2 = new MouseEvent(dispatchComponent, MouseEvent.MOUSE_CLICKED,
					e.getWhen() + 100001, e.getModifiers(), 3, 3, 1,
					e.isPopupTrigger());
			dispatchComponent.dispatchEvent(e2);
		}
		return false;
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#stopCellEditing()
	 */
	public boolean stopCellEditing() {
		fireEditingStopped();
		return true;
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#cancelCellEditing()
	 */
	public void cancelCellEditing() {
		fireEditingCanceled();
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#addCellEditorListener(javax.swing.event.CellEditorListener)
	 */
	public void addCellEditorListener(CellEditorListener l) {
		listenerList.add(CellEditorListener.class, l);
	}

	/* (non-Javadoc)
	 * @see javax.swing.CellEditor#removeCellEditorListener(javax.swing.event.CellEditorListener)
	 */
	public void removeCellEditorListener(CellEditorListener l) {
		listenerList.remove(CellEditorListener.class, l);
	}

	/**
	 * Fire editing stopped.
	 */
	protected void fireEditingStopped() {
		Object[] listeners = listenerList.getListenerList();
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for (int i = listeners.length - 2; i >= 0; i -= 2) {
			if (listeners[i] == CellEditorListener.class) {
				// Lazily create the event:
				if (changeEvent == null)
					changeEvent = new ChangeEvent(this);
				((CellEditorListener) listeners[i + 1]).editingStopped(changeEvent);
			}
		}
	}

	/**
	 * Fire editing canceled.
	 */
	protected void fireEditingCanceled() {
		// Guaranteed to return a non-null array
		Object[] listeners = listenerList.getListenerList();
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for (int i = listeners.length - 2; i >= 0; i -= 2) {
			if (listeners[i] == CellEditorListener.class) {
				// Lazily create the event:
				if (changeEvent == null)
					changeEvent = new ChangeEvent(this);
				((CellEditorListener) listeners[i + 1]).editingCanceled(changeEvent);
			}
		}
	}

	/* (non-Javadoc)
	 * @see javax.swing.tree.TreeCellEditor#getTreeCellEditorComponent(javax.swing.JTree, java.lang.Object, boolean, boolean, boolean, int)
	 */
	public Component getTreeCellEditorComponent(JTree tree, Object value,
			boolean isSelected, boolean expanded, boolean leaf, int row) {
		//String stringValue = tree.convertValueToText(value, isSelected, expanded, leaf, row, false);

		editorComponent = (JComponent) value;
		container = tree;
		return editorComponent;
	}

	/* (non-Javadoc)
	 * @see javax.swing.table.TableCellEditor#getTableCellEditorComponent(javax.swing.JTable, java.lang.Object, boolean, int, int)
	 */
	public Component getTableCellEditorComponent(JTable table, Object value,
			boolean isSelected, int row, int column) {

		editorComponent = (JComponent) value;
		container = table;
		return editorComponent;
	}
}
