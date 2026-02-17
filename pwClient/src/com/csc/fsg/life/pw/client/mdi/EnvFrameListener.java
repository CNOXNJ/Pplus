package com.csc.fsg.life.pw.client.mdi;

import javax.swing.event.*;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: WMABASEIXI-160, WMABASEIXI-3671, CCCV-E814, WMABASEIXI-3751,T0120, WMABASEIXI-4515, WMABASEIXI-4651, WMABASEIXI-4650 */
// CCCV-E814 - handle applet frame management (add/remove)

public class EnvFrameListener extends InternalFrameAdapter {

	private EnvironmentFrame envFrame;

	private ProductWizardApplet applet;

	//private String promotionSchema
	private String schema;

	private CscTree tree;

	private CscTable table;

	private BooleanChangeSupport bcs;

	private static Log _log = PWClientLogManager.getLog();

	public EnvFrameListener(EnvironmentFrame envFrame) {
		this.envFrame = envFrame;
		init();
	}

	private void init() {
		applet = envFrame.getApplet();
	//	promotionSchema = envFrame.getPromotionTarget();
		schema = envFrame.getSchema();
		bcs = envFrame.getBooleanChangeSupport();
	}

	public void internalFrameOpened(InternalFrameEvent e) {
		ProductWizardApplet.getInstance().addToFrames(envFrame);
	} 

	public void internalFrameActivated(InternalFrameEvent e) {

		boolean b;
		tree = envFrame.getTree();
		table = envFrame.getTable();
		_log.debug(envFrame.getTitle() + " activated");

		// WMABASEIXI-160 - reselect current selection so clipboard-based menu items are reevaluated
		//TreePath currentSelection = tree.getSelectionPath();
		//tree.setSelectionPath(null);
		//tree.setSelectionPath(currentSelection);
		// WMABASEIXI-160 - force reevaluation of clip board-based menu items
		tree.enableDropItems();
		
		// WMABASEIXI-3751 - enable export in changes only
		if ( envFrame._viewMode == AppletConstants.VIEW_CHANGES_ONLY ) {
			applet.setExportSource(schema);
			// WMABASEIXI-4650 - changes only no longer uses BPC_EXPORT
			bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else if (envFrame._isPromotionFilter || envFrame._isApplyChangesFilter) {
			//applet.setExportSource(envFrame.getPromotionTarget());
			// WMABASEIXI-4651 - disable export in promote and apply
			bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);
		} else {
			applet.setExportSource(schema);
			// V1 SPR 96 - don't allow T000X export in BR view- SPR 6568
			if (tree!=null && table!=null && (tree.is_isEntireTableFilter() || !table.getId().equals(Constants.TABLE_ZERO_ID))) {
				bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, true);
				if ((tree != null) && (tree.getSelectedNode() != null)) 
					applet.setExportSQL(tree.getSelectedNode().getExportSQL());
			}
		}

		applet.setViewMode(envFrame._viewMode);
		//applet.setSchema(schema);

		//b = ((tree != null) && tree.isExportable());
		//bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, b);

		// build menu based on selected node
		if ( tree != null ) {
			CscTreeNode node = tree.getSelectedNode();
			if ( node != null ) {
				try {
					tree.buildMenuEditTree(node);
				} catch (Exception ex) {
					_log.error("", ex);
				}
			}
		} else {
		applet.rebuildMenuEditTree(); // WMA TT SPR# 208-214
		}

		applet.getMenuEditTree().setEnabled(true);
		if ( table != null ) {
			applet.getMenuEditTable().setEnabled(true);
			table.buildMenuEditTable();
		}

		// if (!envFrame.isReadOnly()
		// && (envFrame.getEnvironmentElement().getHighestAuthority() >
		// EnvironmentElement.VIEW)) {
		// envFrame.enableEditing();
		// } else if (envFrame.getEnvironmentElement().getHighestAuthority() >
		// EnvironmentElement.VIEW) {
		// envFrame.enableWizards(true);
		// } else {
		// envFrame.disableEditing();
		// envFrame.enableSaveButton(false);
		// }

//		boolean appUpdate = applet.getUser().isPermitted(schema,
//		        applet.getCurrentCompanyCode(), PolicyConstants.UPDATE);
		if (!envFrame.isReadOnly()) {
			envFrame.enableEditing();
		} else {
			envFrame.disableEditing();
			envFrame.enableSaveButton(false);
		}
		
		if (! (envFrame._viewMode == AppletConstants.VIEW_WITHOUT_CHANGES))
			envFrame.enableWizards(true);

		
		applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_DELETE_SUBTREE, false);
		applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_SUBTREE, false);
		applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_TABLEROWS, false);
		
		if ( envFrame._viewMode == AppletConstants.VIEW_CHANGES_ONLY ) {
			if (!tree.hasInquiryNode()){
				applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_DELETE_SUBTREE, true);
			}
			// WMABASEIXI-4515 - disable report/export if tree has disabled node
			boolean enable = !tree.hasDisabledNode();
			if(ClientConfig.getInstance().isCompDesigner())
				envFrame.get_exportButton().setEnabled(false);
			else
				envFrame.get_exportButton().setEnabled(enable);
			applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_REPORT, enable);
		} else {
			// WMABASEIXI-4515 - check for update as well as promote		
			boolean canPromote = false;
			if ( envFrame.getPromotionTarget()!=null && applet.getUser().hasEnvPermission(envFrame.getPromotionTarget(), User.PROMOTE) ) {
				if ( applet.getUser().hasEnvPermission(envFrame.getPromotionTarget(), User.UPDATE) )
					canPromote = true;
			}
			if (envFrame.getFilterType().equalsIgnoreCase(EnvironmentFrame.APPLY_CHANGES) ||
					envFrame.getFilterType().equalsIgnoreCase(EnvironmentFrame.PROMOTION) ){
				if (!tree.hasInquiryNode()){
					applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_PROMOTE_CHANGES, true);
					applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_SUBTREE, true);
					// WMABASEIXI-4651 - enable exclude rows conditionally
					boolean enable = (table != null) && table.hasSelection() && !tree.hasInquiryNode();
					applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_EXCLUDE_TABLEROWS, enable);
				}
			}
			
			if (envFrame.getFilterType().equalsIgnoreCase(EnvironmentFrame.PROMOTION)){
				applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_PROMOTION, canPromote);
				applet.getBooleanChangeSupport().fireBooleanChange(this, AppletConstants.BPC_SAVE_WIP, canPromote);
			}
		}
		
	}

	public void internalFrameClosing(InternalFrameEvent e) {

		/*
		 * moved to vetoableChange
		 */
	}

	public void internalFrameClosed(InternalFrameEvent e) {

		_log.debug(envFrame.getTitle() + " closed");
		envFrame.cleanup();
		ProductWizardApplet.getInstance().removeFromFrames(envFrame);
	}

	public void internalFrameDeactivated(InternalFrameEvent e) {
		_log.debug(envFrame.getTitle() + " deactivated");
		applet.setExportSource(null);
		applet.setExportSQL(null);
		bcs.fireBooleanChange(this, AppletConstants.BPC_EXPORT, false);

		envFrame.disableEditing();
		applet.rebuildMenuEditTree(); // WMA TT SPR# 208-214

		table = envFrame.getTable();
		if ( table != null )
			table.cleanupMenuEditTable();
		applet.getMenuEditTable().setEnabled(false);
		applet.getMenuEditTree().setEnabled(false);
	}

}
