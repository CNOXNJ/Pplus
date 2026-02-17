package com.csc.fsg.life.pw.client.table;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;

import javax.swing.table.TableColumnModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.action.ActionReplace;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;

/* Modifications ENH764, ENH961, T0114, WMABASEIXI-2720, WMABASEIXI-3860, WMABASEIXI-4702 */

/**
 * Class TableHeaderMouseListener
 * 
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

class TableHeaderMouseListener extends MouseAdapter implements
MouseMotionListener {

	private TableColumnModel colModel;

	private CscTable table;

	private ICscTable _itable;

	private Log _log = PWClientLogManager.getLog();

	public TableHeaderMouseListener(CscTable table) {
		this.table = table;
		colModel = table.getColumnModel();
		_itable = table.getItable();
	}

	public void mouseClicked(MouseEvent e) {

		// ENH764
		checkPopup(e);
		
		if (e.getClickCount() == 2) {
			int columnModelIndex = colModel.getColumnIndexAtX(e.getX());

			if (columnModelIndex < 0) {
				return;
			}

			CscColumn col = (CscColumn) colModel.getColumn(columnModelIndex);

			if (!col.hasHelpUrl()) {
				return;
			}

			int modelIndex = col.getModelIndex();

			if (modelIndex < 0) {
				return;
			}

			_log.debug("double clicked on table header, modelIndex: "
			        + modelIndex);

			// WMABASEIXI-3860 - call showHelpDocument
			String help = col.getHelpUrl();
			if (help != null) {
				_itable.getApplet().showHelpDocument(help);				
			} else {
				_log.debug("help missing for column: " + modelIndex);
			}
		}
	}

	// ENH764
	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

	public void checkPopup(MouseEvent e) {
		if (e.isPopupTrigger() && !table._isSelfContained) {
			int columnModelIndex = colModel.getColumnIndexAtX(e.getX());
			if (columnModelIndex < 0) {
				return;
			}
			CscColumn col = (CscColumn) colModel.getColumn(columnModelIndex);
			
			CscTreeNode node = (CscTreeNode) _itable.getTree().getLastSelectedPathComponent();
			String tableId = (node.getTableId()).trim();
			boolean isEntireTable = _itable.getEnvFrame().isEntireTableView();
			boolean isApply = _itable.getEnvFrame().isApplyChangesView();
			boolean isPromote = _itable.getEnvFrame().isPromotion();
			boolean isChangesOnly = (_itable.getApplet().getViewMode() == AppletConstants.VIEW_CHANGES_ONLY);
			boolean enable = !_itable.getEnvFrame().isReadOnly() && !table.isReadOnly()
				&& !tableId.equals(Constants.TABLE_ZERO_ID)
				&& !tableId.equals(Constants.SUBSET_TABLE_ID)
				&& table.getModel().getRowCount() > 0
				&& !col.isReadOnly() && !col.isPointerColumn() && (ClientConfig.getInstance().isCompDesigner()? !col.isSubset():true)
				&& !isEntireTable && !isApply && !isPromote && !isChangesOnly;
			table._bcs.fireBooleanChange(this, AppletConstants.BPC_REPLACE, enable);

			ActionReplace action = (ActionReplace) _itable.getAction(AppletConstants.BPC_REPLACE);
			action.setTable(table);
			action.setColumn(col);
			table._tableHeaderPopupMenu.show(table.getTableHeader(), e.getX(), e.getY());
		}
	}
	// end ENH764
	
	// T0114 - show AV source in tooltip
	public void mouseMoved(MouseEvent evt) {
		int columnModelIndex = colModel.getColumnIndexAtX(evt.getX());
		if (columnModelIndex < 0) {
			return;
		}
		CscColumn col = (CscColumn) colModel.getColumn(columnModelIndex);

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
				CscTreeNode node = (CscTreeNode) _itable.getTree().getLastSelectedPathComponent();
				Set<String> variations = ProductWizardApplet.getVariations(
						node.getProductPrefix(), node.getPlanType(),
						Utils.getTableIdFromDDL(col.getPointerTable()), node.getNodeId());
				if ( variations.size() > 1 )
					tooltip += ", Variation Blank";
			}
		}

		table.getTableHeader().setToolTipText(tooltip);
    }
    
	public void mouseDragged(MouseEvent e) {
	}

}
