package com.csc.fsg.life.pw.client.tree;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.tree.action.*;
import com.csc.fsg.life.pw.client.action.*;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/**	CCCV-D988(1) - guideline generation menu option to be enabled only if project is entered */	
/* Modifications: CCCV-D987, CCCV-D988, T0103, CCCV-E501, ENH961,T0120 */
// CCCV-E501 - change from checking getProductSystem to checking v1mode

public class TreePopupMenuListener implements PopupMenuListener {

	private boolean promotionFlag = false;

	private CscTree tree;

	private ProductWizardApplet applet;

	private ICscTree iTree;

	private static Log _log = PWClientLogManager.getLog();
		
	private Boolean treeState = null;

	public TreePopupMenuListener(CscTree tree) {
		this.tree = tree;
		iTree = tree.getCscTreeInterface();
		applet = iTree.getApplet();
	}

	public TreePopupMenuListener(CscTree tree, boolean promflag) {
		this.tree = tree;
		iTree = tree.getCscTreeInterface();
		applet = iTree.getApplet();
		promotionFlag = promflag;
	}

	private JCheckBoxMenuItem getShowTableidSubsetItem(){
		String itemLabel = "Show Table ID and Subset";
		if(treeState == null)
			treeState = new Boolean(tree.isShowTableidSubsetSelected());
		JCheckBoxMenuItem cbShowTableidSubset = new JCheckBoxMenuItem(itemLabel,treeState);
		cbShowTableidSubset.setAction(new ActionShowTableidSubset(itemLabel, applet));
		cbShowTableidSubset.setEnabled(true);
		return cbShowTableidSubset;
	}
	
	private void includeShowTableidSubsetCheckbox(JMenuItem menuItem, JPopupMenu m, final CscTreeNode node){
		JCheckBoxMenuItem cbShowTableidSubset = getShowTableidSubsetItem();
		cbShowTableidSubset.addItemListener(new ItemListener(){

			public void itemStateChanged(ItemEvent e) {
				try {
					int eventState = e.getStateChange();
					if(eventState == ItemEvent.SELECTED || eventState == ItemEvent.DESELECTED){
						if(eventState == ItemEvent.SELECTED){
							treeState = true;
						}else{
							treeState = false;
						}
						buildMenuEditTree(node);
					}						
				} catch (Exception ex) {
					_log.error(ex.getMessage(), ex);
				}
			}			
		});
		menuItem = m.add(cbShowTableidSubset);
		menuItem.setEnabled(true);		
	}
	
	public void buildTreeMenu(JPopupMenu m, CscTreeNode node) {

		if (tree.isLockSetOnNode()) // V-D151
			return;

		try {
			CscTreeNode parent = (CscTreeNode) node.getParent();

			JMenuItem menuItem = null;

			if (!promotionFlag) {

				boolean readOnly = (!node.hasUpdateAuthority() || !tree.hasValidProject());//tree.isReadOnly();
				if (node.isTableSubset()) {
					// WMA TT SPR# 530
					m.add(new ActionCopyTree("Copy", applet, tree, node));

					menuItem = m.add(iTree.getAction(AppletConstants.BPC_PASTE_TREE));
					if (readOnly) {
						menuItem.setEnabled(false);
					}

					m.addSeparator();

					if (applet.getCurrentFrame().isProdWiz()) {
						menuItem = m.add(new ActionDisassociateSubset("Disassociate Subset", applet));
						if (!readOnly) { // WMA TT SPR# 208-214
							menuItem.setEnabled(true);
						}
					}

					menuItem = m.add(new ActionCloneSubset("Clone Subset", applet, tree, node));
					if (!readOnly) { // WMA TT SPR# 208-214
						menuItem.setEnabled(true);
					}

					if (applet.getCurrentFrame().isProdWiz()) {
						menuItem = m.add(new ActionRenameSubset("Rename Subset", applet, tree, node));
						if (!readOnly) { // WMA TT SPR# 208-214
							menuItem.setEnabled(true);
						}
					}

					m.addSeparator();
					menuItem = m.add(new ActionWhereUsed("Where "
									+ node.getTableSubset() + " is used",
									applet, tree));
					if (!parent.isOrphanFolder()) { // WMA TT SPR# 208-214
						menuItem.setEnabled(true);
					}
				}

				if (!ClientConfig.getInstance().isCompDesigner()){
					if (node.isCompany()) {
						if (!tree.isWithOutChanges()) {
							m.add(new ActionValidatePlan1("Validate Company",
								applet, tree, node));
						}
					}
				}

				if (node.isPlan() || node.isRider() || node.isPayoutPlan()) { // WMA
					m.add(new ActionCopyTree("Copy", applet, tree, node));
					menuItem = m.add(iTree.getAction(AppletConstants.BPC_PASTE_TREE));
					if (readOnly) {
						menuItem.setEnabled(false);
					}
					m.add(new ActionPlanSummary("Plan Summary", applet, tree, node));

					menuItem = m.add(new ActionValidatePlan1("Validate Plan", applet, tree, node));
					if (tree.isWithOutChanges()) {
						menuItem.setEnabled(false);
					}
					menuItem = m.add(new ActionDeletePlan("Delete Plan", applet, tree, node));
					if (readOnly) {
						menuItem.setEnabled(false);
					}

					menuItem = m.add(new ActionRenamePlan("Rename Plan", applet, tree, node));
					if (readOnly) {
						menuItem.setEnabled(false);
					}
					if ((node.isPlan() || node.isPayoutPlan())
							&& node.getProductPrefix().equals("A")) { // WMA
						PlanTO plan = new PlanTO(node.getPlanRow());
						ActionUpdateAvailFunds uaf = new ActionUpdateAvailFunds(
								"Available Funds Wizard", applet, (node.getPlanType().equals("W")), plan);
						uaf.setEnabled(true);
						m.add(uaf);
						
						if (readOnly) 
							uaf.setEnabled(false);
						
						if (!ClientConfig.getInstance().isV1mode()) {
							ActionUpdateAllocModel uam = new ActionUpdateAllocModel(
									"Allocation Model Wizard", applet, (node.getPlanType().equals("W")), plan);
							uam.setEnabled(true);
							m.add(uam);
						
							if (readOnly) 
								uam.setEnabled(false);
						}						
					}
				}

				if (node.isCommonTable()) {
					menuItem = m.add(new ActionCopyTree("Copy", applet, tree, node));
					if ((tree.getBehavior() == AppletConstants.COMP_DESIGNER)) {
						menuItem.setEnabled(false);
					}
				}

				if (node.isEnvironment()) {
					menuItem = m.add(iTree.getAction(AppletConstants.BPC_PASTE_TREE));
					if (readOnly) {
						menuItem.setEnabled(false);
					}
				}

				if (node.isAnyPlanFolder()
						|| node.getDisplay().trim().equals("Common Coverage")) {
					menuItem = m.add(iTree.getAction(AppletConstants.BPC_PASTE_TREE));
					if (readOnly) {
						menuItem.setEnabled(false);
					}
				}

				if (node.isCommonTblFldr()) {
					menuItem = m.add(iTree.getAction(AppletConstants.BPC_PASTE_TREE));
					if (readOnly) {
						menuItem.setEnabled(false);
					}
				}

				if (node.getHelpUrl() != null) {
					m.add(new ActionTreeHelp("Help on " + node.toString(), applet, tree));
				}
				
				if (node.isOrphanTableSubset() ){//|| node.isPointedByOrphan()) {

					CscTreeNode op = (CscTreeNode)node.getParent();
					if (op.isOrphanGroup())
					{
						
						m.add(new ActionCopyTree("Copy", applet, tree, node));
						
						//if (!node.isPointedByOrphan()){ //pointed by orphan cannot exist at level 1 (orphan group as parent)
							menuItem = m.add(new ActionDeleteSubset("Delete", applet, tree, node));
							if (readOnly) 
								menuItem.setEnabled(false);
						//}
					}			
				}
				
				if (node.isOrphanGroup()) {
					// V1 SPR 56 - disable if empty folder
					boolean empty = (node.getChildCount() == 0);
					menuItem = m.add(new ActionDeleteSubset("Delete All", applet, tree, node));
					if (readOnly || empty) 
						menuItem.setEnabled(false);
				}
				
				if (node.isOrphanFolder()) {	
					menuItem = m.add(new ActionCreateSubset("Create New", applet, tree, node));
					if (readOnly) 
						menuItem.setEnabled(false);
										
				}

			} else { // promotion tree
				// don't allow exclude on package
				if (!(node.isEnvironment() || node.isPackage())) {
					if (iTree.getViewMode().equals("only")) {
						if (!node.isRoot()) {
							m.add(applet.getAction(AppletConstants.BPC_DELETE_SUBTREE));
						}
					} else {
						m.add(applet.getAction(AppletConstants.BPC_EXCLUDE_SUBTREE));
					}
				}
			}
			if (! (node.isOrphanTableSubset() || node.isOrphanFolder() || node.isOrphanFolder() || tree.isWithOutChanges()) ){
				String ddlName = node.getName(); 
				if (ddlName!=null && SpecialHandling.getInstance().isGuideLineTable(ddlName)) {
					menuItem = m.add(new ActionRegen("Regenerate Commutations", applet,  node,"Commutations"));
					/**	CCCV-D988(1) - guideline generation menu option to be enabled only if project is entered */			
					if(iTree.getProject()!=null && iTree.getProject().trim().length()> 0)
						menuItem.setEnabled(true);
					else
						menuItem.setEnabled(false);
				}
				
				if (ddlName!=null && SpecialHandling.getInstance().isReservesTable(ddlName)) {
					menuItem = m.add(new ActionRegen("Regenerate Reserves", applet,  node,"Reserves"));
					if(iTree.getProject()!=null && iTree.getProject().trim().length()> 0)
						menuItem.setEnabled(true);
					else
						menuItem.setEnabled(false);
				}
			}
			includeShowTableidSubsetCheckbox(menuItem, m, node);			
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
	}
	
	public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

		if (tree.isLockSetOnNode()) // V-D151
			return;

		TreePath path = tree.getSelectionPath();

		if (path == null)
			return;

		JPopupMenu m = (JPopupMenu) e.getSource();
		CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
		buildTreeMenu(m, node);
		buildMenuEditTree(node);
	}

	public void buildMenuEditTree(CscTreeNode node) {

		JMenu m = applet.getMenuEditTree();
		m.removeAll();
		JPopupMenu popup = m.getPopupMenu(); 

		if (node == null)
			return;

		buildTreeMenu(popup, node);
		m.setEnabled(true);
	}

	/**
	 * Method popupMenuWillBecomeInvisible
	 * 
	 * @param e
	 */

	public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
		cleanup(e);
	}

	/**
	 * Method popupMenuCanceled
	 * 
	 * @param e
	 */

	public void popupMenuCanceled(PopupMenuEvent e) {
		cleanup(e);
	}

	private void cleanup(PopupMenuEvent e) {

		JPopupMenu m = (JPopupMenu) e.getSource();

		m.removeAll();
	}
}
