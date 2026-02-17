package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;

import javax.swing.JTable;
import javax.swing.table.DefaultTableColumnModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.action.ActionShowLocator;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.common.util.Utils;

/**
 * Class VerticalRowHeaderMouseListener - Mouse listener for the row header of a
 * vertical table
 */
 
 /* Modifications:  ENH961, T0114, WMABASEIXI-2720, WMABASEIXI-3860, WMABASEIXI-4702 */

public class VerticalRowHeaderMouseListener extends MouseAdapter implements
MouseMotionListener {

	private Log _log = PWClientLogManager.getLog();

	private VerticalTable _vtable;

	private CscTable _mainTable;

	private JTable _headerTable;

	private ICscTable _iTable;

	private CscTableModel _model;

	public VerticalRowHeaderMouseListener(JTable headerTable,
	        VerticalTable vtable) {
		_headerTable = headerTable;
		_vtable = vtable;
		_mainTable = _vtable.getMainTable();
		_iTable = _mainTable.getItable();
		_model = (CscTableModel) _mainTable.getModel();
	}

	/**
	 * Method mouseClicked
	 * 
	 * @param e
	 */

	public void mouseClicked(MouseEvent e) {
		if (e.getButton() == MouseEvent.BUTTON1) {
			// select corresponding row in vertical table
			int row = _headerTable.rowAtPoint(e.getPoint());
			_vtable.setRowSelectionInterval(row, row);

			// WMA TT SPR #260 - help upon double-click
			if (e.getClickCount() == 2) {
				// get help for DB column represented by vertical row
				if (row < 0)
					return;

				DefaultTableColumnModel colModel = (DefaultTableColumnModel) _mainTable
				        .getColumnModel();
				CscColumn col = (CscColumn) colModel.getColumn(row);

				if (!col.hasHelpUrl())
					return;

				// WMABASEIXI-3860 - call showHelpDocument
				String help = col.getHelpUrl();
				if (help != null) {
					_iTable.getApplet().showHelpDocument(help);
				}
			}
		}
		checkPopup(e);
	}

	/**
	 * Method mousePressed
	 * 
	 * @param e
	 */

	public void mousePressed(MouseEvent e) {
		checkPopup(e);
	}

	/**
	 * Method mouseReleased
	 * 
	 * @param e
	 */

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

	private void checkPopup(MouseEvent e) {

		Row row = _model.getRow(_vtable.getMainRow());
		// TT wmA SPR 6162 - Don't disable locator for WIP rows
		/*
		if (row.hasAuditInfo())
			_vtable._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
			        false);
		else
			_vtable._bcs.fireBooleanChange(this, AppletConstants.BPC_LOCATOR,
			        true);
		*/
		buildActionData(e);

		if (e.isPopupTrigger() && !_mainTable.isSelfContained()) {
			_vtable._tablePopupMenu.show(_headerTable, e.getX(), e.getY());
		}
	}

	private void buildActionData(MouseEvent e) {
		ActionShowLocator action = (ActionShowLocator) _iTable
		        .getAction(AppletConstants.BPC_LOCATOR);
		action.setSourceGridId(hashCode());
		action.setClickRow(_vtable.getMainRow());
	}

	// T0114 - show AV source in tooltip
	public void mouseMoved(MouseEvent e) {
		int row = _headerTable.rowAtPoint(e.getPoint());
		if (row < 0)
			return;

		DefaultTableColumnModel colModel = (DefaultTableColumnModel) _mainTable
		        .getColumnModel();
		CscColumn col = (CscColumn) colModel.getColumn(row);

		//table.getTableHeader().setToolTipText(col.getName());
		String tooltip = null;
		// WMABASEIXI-2720 - don't show AV source on read-only columns
		if ( !col.isReadOnly() && (col.getAvSourceName() != null) )
			tooltip = "Values from " + col.getAvSourceName();
		
		// ENH961 - display pointer table and variation
		if ( col.getPointerTable().trim().length() > 0 ) {
			if ( tooltip != null )
				tooltip += ", ";
			else
				tooltip = "";
			tooltip += "Points to " + col.getPointerTable();
			// WMABASEIXI-4702 - handle "Blank" variation
			if ( col.getPointerVariation().trim().length() > 0 ) {
				tooltip += ", Variation " + col.getPointerVariation();
			} else {
				CscTreeNode node = (CscTreeNode) _iTable.getTree().getLastSelectedPathComponent();
				Set<String> variations = ProductWizardApplet.getVariations(
						node.getProductPrefix(), node.getPlanType(),
						Utils.getTableIdFromDDL(col.getPointerTable()), node.getNodeId());
				if ( variations.size() > 1 )
					tooltip += ", Variation Blank";
			}
		}

		_headerTable.setToolTipText(tooltip);
    }
    
	public void mouseDragged(MouseEvent e) {
	}
}
