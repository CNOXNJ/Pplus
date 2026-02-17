/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.Component;
import java.awt.datatransfer.*;
import java.awt.dnd.DnDConstants;
import java.io.*;
import java.util.*;

import javax.swing.*;
import javax.swing.tree.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/**
 * Class DndDropTargetRules
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH761, T0103, T0091, ENH961, ENH959, ENH962, WMABASEIXI-2230 */
// ENH962 - get structure nodes by product prefix and plan type

public final class DndDropTargetRules extends DndRules {

	// Class variables

	private static Log _log = PWClientLogManager.getLog();

	private final static int[] VALID_ACTIONS = { DnDConstants.ACTION_NONE, // NODE_DISPLAY
	        DnDConstants.ACTION_NONE, // NODE_PACKAGE
	        DnDConstants.ACTION_COPY, // NODE_PROJECT
	        DnDConstants.ACTION_COPY, // NODE_COMPANY
	        DnDConstants.ACTION_COPY, // NODE_ANNUITIY
	        DnDConstants.ACTION_COPY, // NODE_UNIV_LIFE
	        DnDConstants.ACTION_COPY, // NODE_TRADITIONAL
	        DnDConstants.ACTION_COPY, // NODE_COMMON_TABLE_FOLDER
	        DnDConstants.ACTION_COPY, // NODE_PLAN_FOLDER
	        DnDConstants.ACTION_COPY, // NODE_RIDER_FOLDER
	        DnDConstants.ACTION_COPY, // NODE_PLAN
	        DnDConstants.ACTION_COPY, // NODE_RIDER
	        DnDConstants.ACTION_COPY, // NODE_TABLE
	        DnDConstants.ACTION_COPY, // NODE_COMMON_TABLE
	        DnDConstants.ACTION_COPY, // NODE_TABLE_SUBSET
	        DnDConstants.ACTION_NONE, // DUMMY // WMA TT SPR#2
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_COPY, // NODE_COMMON_FOLDER
	        DnDConstants.ACTION_COPY, // DUMMY
	        DnDConstants.ACTION_COPY, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_NONE, // DUMMY
	        DnDConstants.ACTION_COPY, // NODE_PAYOUT_PLAN
	        DnDConstants.ACTION_COPY // NODE_PAYOUTPLAN_FOLDER
	};

	private final static int _validDropTargets = MASK_PROJECT | MASK_COMPANY
	        | MASK_ANNUITIY_FOLDER | MASK_UNIV_LIFE_FOLDER
	        | MASK_TRADITIONAL_FOLDER | MASK_COMMON_TABLE_FOLDER
	        | MASK_PLAN_FOLDER | MASK_RIDER_FOLDER | MASK_PLAN | MASK_RIDER
	        | MASK_TABLE | MASK_COMMON_TABLE | MASK_TABLE_SUBSET | MASK_ORPHAN_TABLE_SUBSET | MASK_POINTED_BY_ORPHAN;

	private static Object _flavors[];

	private static boolean _treeChangesToSave = false;

	static {
		createDropTargetFlavors();
	}

	private static void createDropTargetFlavors() {

		int len = CscTreeNode.NODE_TYPES.length;
		DataFlavor f[];

		// create an array of valid drop DataFlavors for each node type

		_flavors = new Object[len];
		_flavors[CscTreeNode.NODE_DISPLAY] = null;
		_flavors[CscTreeNode.NODE_PACKAGE] = null;

		f = new DataFlavor[7];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMPANY);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_PLAN);
		f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_RIDER);
		f[3] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		f[4] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_TABLE);
		f[5] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[6] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_FOLDER);
		_flavors[CscTreeNode.NODE_PROJECT] = f;

		f = new DataFlavor[6];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_PLAN);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_RIDER);
		f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		f[3] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_TABLE);
		f[4] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[5] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_FOLDER);
		_flavors[CscTreeNode.NODE_COMPANY] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		_flavors[CscTreeNode.NODE_ANNUITIY_FOLDER] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		_flavors[CscTreeNode.NODE_UNIV_LIFE_FOLDER] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		_flavors[CscTreeNode.NODE_TRADITIONAL_FOLDER] = f;

		f = new DataFlavor[2];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_TABLE);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_FOLDER);
		_flavors[CscTreeNode.NODE_COMMON_TABLE_FOLDER] = f;

		f = new DataFlavor[3];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_PLAN);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		_flavors[CscTreeNode.NODE_PLAN_FOLDER] = f;

		f = new DataFlavor[3];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_RIDER);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		_flavors[CscTreeNode.NODE_RIDER_FOLDER] = f;

		f = new DataFlavor[3]; // WMA TT SPR#2
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_PAYOUT_PLAN);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		_flavors[CscTreeNode.NODE_PAYOUTPLAN_FOLDER] = f;

		f = new DataFlavor[2];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_ORPHAN_TABLE_SUBSET);
	//	f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_POINTED_BY_ORPHAN);
		_flavors[CscTreeNode.NODE_PLAN] = f;

		f = new DataFlavor[2];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_ORPHAN_TABLE_SUBSET);
		//f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_POINTED_BY_ORPHAN);
		_flavors[CscTreeNode.NODE_RIDER] = f;

		f = new DataFlavor[2]; // WMA TT SPR#2
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_ORPHAN_TABLE_SUBSET);
	//	f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_POINTED_BY_ORPHAN);
		_flavors[CscTreeNode.NODE_PAYOUT_PLAN] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE);
		_flavors[CscTreeNode.NODE_TABLE] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_TABLE);
		_flavors[CscTreeNode.NODE_COMMON_TABLE] = f;

		f = new DataFlavor[1];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_COMMON_TABLE);
		_flavors[CscTreeNode.NODE_COMMON_FOLDER] = f;

		f = new DataFlavor[2];
		f[0] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_TABLE_SUBSET);
		f[1] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_ORPHAN_TABLE_SUBSET);
		//f[2] = DndDragSourceRules.getDataFlavor(CscTreeNode.NODE_POINTED_BY_ORPHAN);
		_flavors[CscTreeNode.NODE_TABLE_SUBSET] = f;
	}

	/**
	 * Method getValidActions
	 * 
	 * @param nodeType
	 * @return
	 */

	public static int getValidActions(int nodeType) {
		return VALID_ACTIONS[nodeType];
	}

	/**
	 * Method getValidFlavors
	 * 
	 * @param type
	 * @return
	 */

	public static DataFlavor[] getValidFlavors(int type) {
		return (DataFlavor[]) _flavors[type];
	}

	/**
	 * Method doDrop
	 * 
	 * @param action
	 * @param sourceNode
	 * @param destNode
	 * @param data
	 * @param tree
	 * @return
	 */

	public static boolean doDrop(int action, CscTreeNode sourceNode,
	        CscTreeNode destNode, Transferable data, CscTree tree) {

		CscTreeNode parentNode = null;
		String destProdPrefix = destNode.getProductPrefix().trim();
		String sourceProdPrefix = sourceNode.getProductPrefix().trim();

		switch (sourceNode.getType()) {

			case CscTreeNode.NODE_TABLE_SUBSET:
			case CscTreeNode.NODE_ORPHAN_TABLE_SUBSET:
			//case CscTreeNode.NODE_POINTED_BY_ORPHAN:
				
				if (sourceNode == destNode)
					return false;
			
				if (!isAuthorizedSubset(destNode, sourceNode, tree)){
					CscModalDialog.showInfo(" You do not have sufficient authority to update table "
					                + sourceNode.getTableId(),"SECURITY");
					return false;
				}

				if (sourceNode.getTableId().trim().equalsIgnoreCase("H01") && destNode.getPlanType().trim().equalsIgnoreCase("R")) {
					CscModalDialog.showInfo("HCC Combination node cannot be pasted on a Rider node type.",
			                "Drop Validation");
					return false;
				}

				if (destProdPrefix.equals(sourceProdPrefix)) 
					tableSubsetValidation(destNode, sourceNode,parentNode, tree);
				else
				{ 
					if (destProdPrefix.equals("P") && sourceProdPrefix.equals("N")) 
						tableSubsetValidation(destNode, sourceNode, parentNode, tree);
					else
						CscModalDialog.showInfo("The node can be pasted only on a node of the same product type.", 
				           	"Message");
				}

				if (_treeChangesToSave){
					tree.getCscTreeInterface().enableSaveButton(true);
					tree.setDirtyTree(true);
				}
				break;

			case CscTreeNode.NODE_PLAN:
			case CscTreeNode.NODE_RIDER:
			case CscTreeNode.NODE_PAYOUT_PLAN: 
				
				if (tree.isDirty()) {
					int userResponse = CscModalDialog.askYesNo("You have unsaved changes in the tree.\nDo you want to save before continuing?",
					                "Unsaved Changes", CscModalDialog.WARNING_MESSAGE);

					if (userResponse == CscModalDialog.OPTION_YES) 
						getEnvFrame(tree).treeSave();
				}

				if (((CscTreeNode) destNode.getParent()).getProductPrefix().trim().equals(sourceNode.getProductPrefix().trim())) 
				{
					planValidation(destNode, sourceNode, parentNode,tree);
				} else 
				{
					if (destNode.getProductPrefix().trim().equals("P") && sourceNode.getProductPrefix().trim().equals("N")) 
						planValidation(destNode, sourceNode,parentNode, tree);
				    else if (destNode.getDisplay().trim().equals("Common Coverage") && sourceProdPrefix.equals("H")) 
						planValidation(destNode, sourceNode, parentNode, tree);
					else 
						CscModalDialog.showInfo("The node can be pasted only on a node of the same product type.", 
						           	"Message");
				}
				break;

			case CscTreeNode.NODE_COMMON_TABLE:
			case CscTreeNode.NODE_COMMON_FOLDER:
				commontblValidation(destNode, sourceNode, parentNode,tree);
				break;
		}
		
		return true;
	}

	/**
	 * Method commontblValidation
	 * 
	 * @param destNode
	 * @param sourceNode
	 * @param parentNode
	 * @param tree
	 */

	public static void commontblValidation(CscTreeNode destNode,
	        CscTreeNode sourceNode, CscTreeNode parentNode, CscTree tree) {

		CscTreeNode sourceNodeCloned = null;
		String oldCompanyCode = "";
		oldCompanyCode = sourceNode.getCompanyCode().trim();

		if (CscTreeDropTarget.envSchema != null) {
			if (CscTreeDropTarget.envSchema.equals(getEnvFrame(tree)
			        .getSchema())
			        && sourceNode.getCompanyCode().trim().equals(
			                destNode.getCompanyCode().trim())) {
				CscModalDialog.showError("Paste of common table is not possible within the same company.",
				                "Common Table");
			} else if (!(destNode.toString().equals(sourceNode.getParent()
			        .toString()))) // WMA TT SPR#175
			{
				CscModalDialog.showError("Paste not possible, need appropriate parent to paste a child.",
					"Common Table");
			} else {
				if (!isAuthorizedSubset(destNode, sourceNode, tree)) {
					CscModalDialog.showInfo(" You do not have sufficient authority to update table "
					                + sourceNode.getTableId(), "SECURITY");
					return;
				}

				sourceNodeCloned = getSubBranchCloned(sourceNode,
				        destNode, Constants.INSERT_DROP, tree, sourceNode
				                .getType(),"");

				String tableIdSrcCltn = null;
				if (ClientConfig.getInstance().isCompDesigner())
					tableIdSrcCltn = getTableIdsForCDCommonTbl(sourceNodeCloned);
				else
				  tableIdSrcCltn = getTableIdsForCommonTbl(sourceNodeCloned);
				if (tableIdSrcCltn != null) {
					StringTokenizer st1 = new StringTokenizer(tableIdSrcCltn
					        .toString(), Constants.STAB);
					for (int i = 0; i < st1.countTokens(); i++) {
						String sourceToken = st1.nextToken().trim();
					
						if (isTheCommonTblExists(sourceToken, destNode)) {
							CscModalDialog.showError("Paste not possible, selected common table already exists in the target company.",
							                "Common Table");
							return;
						}
					}
				}

				// There is no duplicate table and it is ok to save
				((DefaultTreeModel) tree.getModel()).insertNodeInto(
				        sourceNodeCloned, destNode, 0);
				boolean isSuccess = treeCloneCommonTblSave(tableIdSrcCltn, oldCompanyCode,
				                  destNode.getCompanyCode().trim(),getEnvFrame(tree));
				if (!isSuccess) {
					if (ClientConfig.getInstance().isCompDesigner())
						sourceNodeCloned.removeAllChildren();
				
					((DefaultTreeModel) tree.getModel())
					        .removeNodeFromParent(sourceNodeCloned);
				}
			}
		}

	}
	
	public static String getTableIdsForCDCommonTbl(CscTreeNode nodePassed) {
		String tableId = nodePassed.getTableId();
		
		
		if (nodePassed.getTableSubset()!=null && nodePassed.getTableSubset().trim().length()>0)
			tableId = tableId+"-"+nodePassed.getTableSubset();
				
		return tableId;
	}
	
	private static boolean treeCloneCommonTblSave(String tableId, String oldCmpyCode,String newCmpyCode,EnvironmentFrame ef ) {

		String envSchema = ef.getSchema();
		String userId = ef.getApplet().getUserId();
		String prjtName = ef.getProject();
		
		StringBuffer sb = new StringBuffer(256);

		boolean response = false;
		HttpComm _httpComm = ef.getApplet().getHttpComm();
		_httpComm.addFormParameter("table_id", tableId);
		_httpComm.addFormParameter("old_company", oldCmpyCode);
		_httpComm.addFormParameter("environment_old",
				CscTreeDropTarget.envSchema);
		_httpComm.addFormParameter("environment_new", envSchema);
		_httpComm.addFormParameter("new_company", newCmpyCode);
		_httpComm.addFormParameter("user_id", userId);
		_httpComm.addFormParameter("project_name", prjtName);
		_httpComm.addFormParameter("product_prefix",
				Constants.COMMON_TABLE_PREFIX);

		try {
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.CloneCommonTblAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				CscTreeDropTarget.envSchema = "";
				CscModalDialog.showInfo(sb.toString(),"Common Table");
				response = true;

			} else {
				CscModalDialog.showError(_httpComm.getMessage(),"Common Table");
			}
		} catch (Exception exp) {
			CscModalDialog.showError("WIP insertion failed "+ exp.getMessage(), "Error");
			_log.error(exp.getMessage(), exp);
			response = false;
		}

		return response;

	}
	
	/**
	 * Method isTheCommonTblExists
	 * 
	 * @param tblId
	 * @param destNode
	 * @return
	 */

	public static boolean isTheCommonTblExists(String tblId,
	        CscTreeNode destNode) {

		int childCount = destNode.getChildCount();
		CscTreeNode childNode = null;

		for (int lc = 0; lc < childCount; lc++) {
			childNode = (CscTreeNode) destNode.getChildAt(lc);
			if (childNode.getTableId()!=null){
				if (tblId.trim().equals(childNode.getTableId().trim())) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Method getTableIdsForCommonTbl
	 * 
	 * @param nodePassed
	 * @return
	 */

	public static String getTableIdsForCommonTbl(CscTreeNode nodePassed) {

		java.util.Enumeration eNum;
		String tableId = "";

		eNum = nodePassed.breadthFirstEnumeration();
		while (eNum.hasMoreElements()) {
			CscTreeNode traversedNode = (CscTreeNode) eNum.nextElement();

			// WMA TT SPR# 311 - Do not append TAB at the end of String.
			if (tableId.trim().length() > 0)
				tableId = tableId + Constants.HTAB + traversedNode.getTableId();
			else
				tableId = traversedNode.getTableId();
		}
		return tableId;
	}

	/**
	 * Method planValidation
	 * 
	 * @param destNode
	 * @param sourceNode
	 * @param parentNode
	 * @param tree
	 */

	public static void planValidation(CscTreeNode destNode,
	        CscTreeNode sourceNode, CscTreeNode parentNode, CscTree tree) {
		
		planNodeDrop(destNode,sourceNode,tree);
	}
	
	
	public static void planNodeDrop(CscTreeNode destNode, CscTreeNode sourceNode,  CscTree tree) 
	{
		String srcEnvId = CscTreeDropTarget.envSchema;
		EnvironmentFrame envFrame = getEnvFrame(tree);
		String destEnvId = envFrame.getSchema();
		String srcCompnayCode =  sourceNode.getCompanyCode();
		String destCompanyCode =  destNode.getCompanyCode();
		
		StringBuffer msg = new StringBuffer("Do you want to create a new plan");
		if (!srcCompnayCode.equals(destCompanyCode))
			msg.append(" across companies");
		else if (!destEnvId.equals(srcEnvId))
				msg.append(" across environments");
		 msg.append("?");
		 
		int userSelection = CscModalDialog.askYesNo(msg.toString(), "Clone Plan", CscModalDialog.QUESTION_MESSAGE); 

		if ( userSelection != CscModalDialog.OPTION_YES )
				return;

		CscTreeNode sourceNodeCloned = getSubBranchCloned(sourceNode,destNode,Constants.INSERT_DROP,tree,CscTreeNode.NODE_PLAN,"");
		envFrame.setOldPlanNode((CscTreeNode) sourceNodeCloned.clone());
		sourceNodeCloned.setDisplay("Copy of "+ sourceNodeCloned.getDisplay());
		sourceNodeCloned.setCompanyCode(destCompanyCode);
		((DefaultTreeModel) tree.getModel()).insertNodeInto(sourceNodeCloned, destNode, 0);
		tree.getSelectionModel().setSelectionPath(new TreePath(sourceNodeCloned.getPath()));
		
		boolean isAcrossCompanyOrEnv = !(srcCompnayCode.equals(destCompanyCode) && srcEnvId.equals(destEnvId)) ;
		 
		if (!isAcrossCompanyOrEnv){
			// ENH961 - PlanKeyFrame uses ModalInternalFrame
			//PlanKeyDialog dlg = new PlanKeyDialog(sourceNodeCloned,envFrame);
			PlanKeyFrame dlg = new PlanKeyFrame(sourceNodeCloned,envFrame);
	        dlg.setVisible(true); 
	        if (sourceNodeCloned.getUserObject().equals("CANCELLED")){
				((DefaultTreeModel) tree.getModel()).removeNodeFromParent(sourceNodeCloned);
	        	return;
	        }
		}

		boolean allNewSubsets = isAcrossCompanyOrEnv || (sourceNodeCloned.getUserObject()!=null && sourceNodeCloned.getUserObject().equals("NEW"));
		String subsetPrefix = "";
		if (allNewSubsets){
			// V1 SPR 46 - use SubsetPrefixDialog to control subset prefix chars and len
			SubsetPrefixDialog dlg = new SubsetPrefixDialog(envFrame, true);
			dlg.setVisible(true);
			subsetPrefix = dlg.getUserResponse();
			if (subsetPrefix==null){
				((DefaultTreeModel) tree.getModel()).removeNodeFromParent(sourceNodeCloned);
				return;
			}
		}
	
		treeClonePlanSave(tree,allNewSubsets,subsetPrefix);
		updateCompanyCode(sourceNodeCloned,destCompanyCode);
		

	}
	
	
	
	private static void treeClonePlanSave(CscTree tree,boolean allNewSubsets,String subsetPrefix) {

		EnvironmentFrame envFrame = getEnvFrame(tree);
		
		CscTreeNode oldPlanNode = envFrame.getOldPlanNode();
		CscTreeNode selectedNode = (CscTreeNode) (tree.getSelectionPath()).getLastPathComponent();
			
		HttpComm _httpComm = envFrame.getApplet().getHttpComm();		
		
		// refactor plan key.
		PlanCriteriaTO planCriteriaOld = new PlanCriteriaTO(oldPlanNode.getPlanRow());
		planCriteriaOld.setEnvironment(CscTreeDropTarget.envSchema);
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteriaOld.toStream());

		PlanCriteriaTO planCriteriaNew = new PlanCriteriaTO(selectedNode.getPlanRow());
		planCriteriaNew.setEnvironment(envFrame.getSchema());
		planCriteriaNew.setProjectName(envFrame.getProject());
		planCriteriaNew.setUserName(envFrame.getApplet().getUserId());
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_NEW_STREAM_KEY, planCriteriaNew.toStream());
		/*
		_httpComm.addFormParameter("environment", CscTreeDropTarget.envSchema);
		_httpComm.addFormParameter("OLD_COMPANY", oldPlanNode.getCompanyCode());
		_httpComm.addFormParameter("OLD_PRODUCT", oldPlanNode.getProductPrefix()+oldPlanNode.getProductSuffix());
		_httpComm.addFormParameter("OLD_PLAN", oldPlanNode.getPlanCode());
		_httpComm.addFormParameter("OLD_ISSUE_STATE", oldPlanNode.getIssueState());
		_httpComm.addFormParameter("OLD_LOB", oldPlanNode.getLineOfBusiness());
		_httpComm.addFormParameter("OLD_EFFDATE", oldPlanNode.getEffectiveDate());
		
		_httpComm.addFormParameter("NEW_ENVIRONMENT", envFrame.getSchema());
		_httpComm.addFormParameter("COMPANY_CODE", selectedNode.getCompanyCode());
		_httpComm.addFormParameter("PRODUCT_PREFIX", selectedNode.getProductPrefix());
		_httpComm.addFormParameter("PRODUCT_SUFFIX", selectedNode.getProductSuffix());
		_httpComm.addFormParameter("PLAN_CODE", selectedNode.getPlanCode());
		_httpComm.addFormParameter("ISSUE_STATE", selectedNode.getIssueState());
		_httpComm.addFormParameter("LINE_OF_BUSINESS", selectedNode.getLineOfBusiness());
		_httpComm.addFormParameter("EFFECTIVE_DATE", selectedNode.getEffectiveDate());
		_httpComm.addFormParameter("PLAN_TYPE", selectedNode.getPlanType());
		_httpComm.addFormParameter("PROJECT_NAME", envFrame.getProject());
		_httpComm.addFormParameter("USER_ID", envFrame.getApplet().getUserId());
		*/
		_httpComm.addFormParameter("TYPE", "SAVE");
		_httpComm.addFormParameter("SUBSET", "");
		
		
		
		if (allNewSubsets)
			_httpComm.addFormParameter("NEW_SUBSETS", "Y");
		else
			_httpComm.addFormParameter("NEW_SUBSETS", "N");
		
		_httpComm.addFormParameter("subsetPrefix", subsetPrefix);

		_httpComm.addFormParameter(Actions.ACTION, Actions.ClonePlanAction);
		
		try {

			StringBuffer sb = new StringBuffer();
			// ENH961 - use TaskFrame
			//int rc = _httpComm.postForm(sb, false);
			TaskFrame dlg = new TaskFrame(envFrame.getApplet(), "Clone Plan", _httpComm);
			dlg.setVisible(true);
			if ( dlg.isSuccessful() ) {
				CscTreeDropTarget.envSchema = "";
				if (allNewSubsets)
					refreshTree(selectedNode, dlg.getPayload(), "plan");
			} else {
				((DefaultTreeModel) tree.getModel()).removeNodeFromParent(selectedNode);
			}
		} catch (Exception exp) {
			CscModalDialog.showError(exp.getMessage(), "Clone Plan");
		} 
	}
	

	/**
	 * Method isTheCompanyCodeExists
	 * 
	 * @param companyCode
	 * @param destNode
	 * @return
	 */

	public static boolean isTheCompanyCodeExists(String companyCode,
	        CscTreeNode destNode) {

		int siblCount = destNode.getSiblingCount();

		CscTreeNode siblNode = null;
		CscTreeNode parentNode = (CscTreeNode) destNode.getParent();

		for (int lc = 0; lc < siblCount; lc++) {
			siblNode = (CscTreeNode) parentNode.getChildAt(lc);
			if (companyCode.trim().equals(siblNode.getCompanyCode().trim())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Method isThePlanKeyExists
	 * 
	 * @param planKey
	 * @param destNode
	 * @return
	 */

	public static boolean isThePlanKeyExists(String planKey,
	        CscTreeNode destNode) {

		int childCount = destNode.getChildCount();
		CscTreeNode childNode = null;

		for (int lc = 0; lc < childCount; lc++) {
			childNode = (CscTreeNode) destNode.getChildAt(lc);
			if (planKey.trim().equals(childNode.getPlanKeyInfo().trim())) {
				return true;
			}
		}
		return false;
	}

	// SPR2132 start

	/**
	 * Method tableSubsetValidation
	 * 
	 * @param destNode
	 * @param sourceNode
	 * @param parentNode
	 * @param tree
	 */

	public static void tableSubsetValidation(CscTreeNode destNode,
	        CscTreeNode sourceNode, CscTreeNode parentNode, CscTree tree) {
		tableSubsetDrop(destNode, sourceNode, tree,false);
	}
	
	private static void updateCompanyCode(CscTreeNode sourceNodeCloned,String company) {
		Enumeration iter = sourceNodeCloned.children();
		while (iter.hasMoreElements()){
			CscTreeNode node = (CscTreeNode)iter.nextElement();
			node.setCompanyCode(company);
			updateCompanyCode(node,company);
		}
		
	}

	// SPR2132 end

	/**
	 * Method isAuthorizedSubset
	 * 
	 * @param destNode
	 * @param sourceNode
	 * @param tree
	 * @return
	 */

	public static boolean isAuthorizedSubset(CscTreeNode destNode,
	        CscTreeNode sourceNode, CscTree tree) {

		boolean isSameCompany = destNode.getCompanyCode().equals(
		        sourceNode.getCompanyCode());
		boolean isSameEnv = CscTreeDropTarget.envSchema
		        .equals(getEnvFrame(tree).getSchema());
		if (isSameEnv && isSameCompany) {
			return true;
		}
		EnvironmentFrame envFrame = getEnvFrame(tree);
		User user = envFrame.getApplet().getUser();
		if (!destNode.hasUpdateAuthority())

		//if (!user.isPermitted(envFrame.getSchema(), destNode.getCompanyCode(),
		  //      sourceNode.getTableId(), PolicyConstants.UPDATE))
			return false;

		return true;
	}

	/**
	 * Method isTheSameNodeExist
	 * 
	 * @param dropNode
	 * @param nodeId
	 * @param targetSubset
	 * @return
	 */

	public static CscTreeNode isTheSameNodeExist(CscTreeNode dropNode,
	        CscTreeNode sourceNode, StringBuffer targetSubset) {

		CscTreeNode childNode;
		String nodeId = sourceNode.getNodeId();
		try {
			if (dropNode != null) {
				int immChildCount = dropNode.getChildCount();

				if (sourceNode.isOrphanTableSubset()){
					
					String tableId = sourceNode.getTableId().trim();
					String subset = sourceNode.getTableSubset().trim();
					
					for (int i = 0; i < immChildCount; i++) {
						childNode = (CscTreeNode) dropNode.getChildAt(i);
						if ( (childNode.getTableId().trim().equals(tableId)) && (childNode.getTableSubset().trim().equals(subset)) ) 
						{
							targetSubset = targetSubset.append(childNode.getTableSubset());
							return childNode;
						}
					}
				}else{
					for (int i = 0; i < immChildCount; i++) {
						childNode = (CscTreeNode) dropNode.getChildAt(i);
						
						if (childNode.getNodeId().trim().equals(nodeId)) 
						{
							if (childNode.getTableSubset() != null) 
								targetSubset = targetSubset.append(childNode.getTableSubset());
							return childNode;
						}
					}
				}
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}

		return null;
	}

	/**
	 * Method isDropOk
	 * 
	 * @param dragSource
	 * @param dropTarget
	 * @param tree
	 * @return
	 */

	public static boolean isDropOk(CscTreeNode dragSource,
	        CscTreeNode dropTarget, CscTree tree) {

		// see CscTreeDropTarget.isDragOk before modifying this method

		// last chance to invalidate drop target: only put node specific
		// validation here

		return true;
	}

	/**
	 * Method isValidDropTarget
	 * 
	 * @param node
	 * @param tree
	 * @return
	 */

	public static boolean isValidDropTarget(CscTreeNode node, CscTree tree) {
		return ((_validDropTargets & BITMASK[node.getType()]) != 0);
	}

	private DndDropTargetRules() { /* this class cannot be instantiated */
	}

	/**
	 * Method getSubBranchCloned
	 * 
	 * @param nodeSelected
	 * @param destNode
	 * @param mode
	 * @param tree
	 * @param nodeType
	 * @return
	 */
	
	private static CscTreeNode getSubBranchCloned(CscTreeNode sourceNode, CscTreeNode destNode, String mode, CscTree tree, int nodeType,String selectedVariation) {

		Hashtable<String, CscTreeNode> hTable = new Hashtable<String, CscTreeNode>();
		Enumeration eNum = sourceNode.preorderEnumeration();
		
		CscTreeNode nodeSelectedCloned = null;
		
		while (eNum.hasMoreElements()) 
		{
			CscTreeNode traversedNode = (CscTreeNode) eNum.nextElement();

			int currLevel = traversedNode.getLevel();
			
			CscTreeNode ClonedTraversedNode = (CscTreeNode) traversedNode.clone();
			// WMABASEIXI-3750 - call setTree
			ClonedTraversedNode.setTree(tree);

			boolean isCommonRSubsetType = (nodeType == CscTreeNode.NODE_TABLE_SUBSET) 
								 || (nodeType == CscTreeNode.NODE_COMMON_FOLDER) 
								 || (nodeType == CscTreeNode.NODE_COMMON_TABLE);
			
			if (hTable.containsKey(String.valueOf(currLevel - 1))) 
			{
				CscTreeNode parentNode = hTable.get(String.valueOf(currLevel - 1));
				parentNode.add(ClonedTraversedNode);

				if (isCommonRSubsetType) { 
					// refactor plan key
					ClonedTraversedNode.setPlanKey(new PlanTO(destNode.getPlanRow()));
					//ClonedTraversedNode.replacePlanKeyInfo(destNode);
				}
				
				ClonedTraversedNode.setLevel(parentNode.getLevel() + 1);
				setNodeId(ClonedTraversedNode,(CscTreeNode) ClonedTraversedNode.getParent(), tree);
				if (hTable.containsKey(String.valueOf(currLevel))) 
				{
					hTable.remove(String.valueOf(currLevel));
					hTable.put(String.valueOf(currLevel), ClonedTraversedNode);
				} else 
				{
					hTable.put(String.valueOf(currLevel), ClonedTraversedNode);
				}
			} else 
			{
				hTable.put(String.valueOf(currLevel), ClonedTraversedNode);
				nodeSelectedCloned = ClonedTraversedNode;
				if (isCommonRSubsetType) { 
					// refactor plan key
					nodeSelectedCloned.setPlanKey(new PlanTO(destNode.getPlanRow()));
					//nodeSelectedCloned.replacePlanKeyInfo(destNode);
				}
							
				if (mode.trim().equals(Constants.REPLACE_DROP)) 
				{
					nodeSelectedCloned.setLevel(destNode.getLevel());
					nodeSelectedCloned.setTableVariance(destNode.getTableVariance());
					//nodeSelectedCloned.setDisplay(destNode.getDisplay());
					nodeSelectedCloned.setNodeId(destNode.getNodeId());
				} else if (mode.trim().equals(Constants.INSERT_DROP)) {
					nodeSelectedCloned.setLevel(destNode.getLevel() + 1);
					nodeSelectedCloned.setTableVariance(selectedVariation.trim());
					setNodeId(nodeSelectedCloned, destNode, tree);
				}
				
			}
		}
		return nodeSelectedCloned;
	}

	/**
	 * Method setNodeId
	 * 
	 * @param currentNode
	 * @param parentToCurrrentNode
	 * @param tree
	 */

	private static synchronized void setNodeId(CscTreeNode currentNode,
	        CscTreeNode parentToCurrrentNode, CscTree tree) {
		
		if (currentNode.getTableId().equals("000")){
			currentNode.setNodeId("0");
			return;
		}
		
		// TW65X is common and subset table so check if under common table or subset 
		if (SpecialHandling.getInstance().isCommonTable(currentNode.getName()) || SpecialHandling.getInstance().isCommonTable(parentToCurrrentNode.getName())){
			currentNode.setNodeId("999999");
			return;
		}
		
		String parentNodeId = parentToCurrrentNode.getNodeId();

		String productPrefix = currentNode.getProductPrefix();
		String planType = currentNode.getPlanType();
		String tblVariance = currentNode.getTableVariance();
	//	String nodeLevel = String.valueOf(currentNode.getLevel());
		String tblId = currentNode.getTableId();

		String nodeId = "111111";
		List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
		// WMABASEIXI-2230 - check for null
		if ( nodes != null ) {
			for ( StructureNode strNode : nodes ) {
				if ( strNode.getTableId().equals(tblId)
	//					&& strNode.getLevel().trim().equals(nodeLevel.trim())
						&& strNode.getValidDrop().trim().equals(parentNodeId.trim())
						&& strNode.getVariation().trim().equals(tblVariance.trim()) ) {
					nodeId = strNode.getNodeId() + "";
					
					//String varText = strNode.getTranslateText();
					//if (varText.trim().length()>0){
						//String label = varText+" "+currentNode.getDisplay();
						//currentNode.setDisplay(label);
					//}
					
					break;
				}
			}
		}
		
	//	if (!nodeId.equals("")) {
			currentNode.setNodeId(nodeId);
//		}
	}

	/**
	 * Method traverseRecord
	 * 
	 * @param nodePassed
	 * @param mode
	 * @param tree
	 */

	public static void traverseRecord(CscTreeNode traversedNode, int mode, CscTree tree) 
	{

		if (!(mode == Constants.DELETE_NODE || mode == Constants.INSERT_NODE))
			return;

		String planKeyInfo = traversedNode.getPlanKeyInfo();

		if (!traversedNode.isPlanNode()) 
		{ 
			CscTreeNode parentPlanNode = traversedNode .getParentPlanOrRider();
			if (parentPlanNode != null)
				planKeyInfo = parentPlanNode.getPlanRow().getPlanKey(Constants.SPIPE)
				        + Constants.SPIPE + traversedNode.getPlanType()
				        + Constants.SPIPE + traversedNode.getTableId()
				        + Constants.SPIPE + traversedNode.getTableVariance()
				        + Constants.SPIPE + traversedNode.getTableSubset();

		}

		String hashKey = planKeyInfo + "~" + traversedNode.getNodeId() + "~"+ traversedNode.getTableSubset();

		ChangeNodeInfo changeNodeInfo = new ChangeNodeInfo();
		changeNodeInfo.setPlanKeyInfo(planKeyInfo);
		changeNodeInfo.setNodePertainedInfo(traversedNode .getNodePertainedInfo());
		changeNodeInfo.setNode(traversedNode);
		changeNodeInfo.setHashEntryKey(hashKey);

		Vector<Object> dataVector = new Vector<Object>();

		if (mode == Constants.DELETE_NODE) {
			changeNodeInfo.setDBoperation(ChangeNodeInfo.DELETE);
			dataVector.addElement("D");

		} else if (mode == Constants.INSERT_NODE) {
			changeNodeInfo.setDBoperation(ChangeNodeInfo.INSERT);
			dataVector.addElement("I");
		}

		dataVector.addElement(hashKey);
		dataVector.addElement(changeNodeInfo);
		getEnvFrame(tree).addDataToChangeRecord(dataVector);

	}

	/**
	 * Method traverseRecord
	 * 
	 * @param sourceNode
	 * @param tree
	 * @param destNode
	 */

	public static void traverseRecord(CscTreeNode sourceNode, CscTree tree,
	        CscTreeNode destNode) {

		Vector<Object> dataVector = new Vector<Object>();

		String hashKey = "";

		ChangeNodeInfo changeNodeInfo;

		hashKey = sourceNode.getPlanKeyInfo() + "~" + sourceNode.getNodeId()
		        + "~" + sourceNode.getTableSubset();

		changeNodeInfo = new ChangeNodeInfo();
		changeNodeInfo.setPlanKeyInfo(sourceNode.getPlanKeyInfo());
		changeNodeInfo.setHashEntryKey(hashKey);
		changeNodeInfo.setNodePertainedInfo(sourceNode.getNodePertainedInfo());
		changeNodeInfo.setDBoperation(ChangeNodeInfo.UPDATE);
		changeNodeInfo.setNode(sourceNode);

		changeNodeInfo.setDestPlanKeyInfo(destNode.getPlanKeyInfo());

		dataVector.addElement("U");
		dataVector.addElement(hashKey);
		dataVector.addElement(changeNodeInfo);

		getEnvFrame(tree).addDataToChangeRecord(dataVector);
	}

	/**
	 * Method getEnvFrame
	 * 
	 * @param tree
	 * @return
	 */

	public static EnvironmentFrame getEnvFrame(CscTree tree) {

		Component cmpt = null;

		while (true) {
			if (cmpt == null) {
				cmpt = tree.getParent();
			} else {
				if (cmpt.getClass().getName().equals(
				        "com.csc.fsg.life.pw.client.mdi.EnvironmentFrame")) {
					break;
				}
				cmpt = cmpt.getParent();
			}
		}

		return (EnvironmentFrame) cmpt;
	}

	
	private static String refreshTree(CscTreeNode node, StringBuffer sb, String clone) {

		CscTreeNode currNode = null;
		String newSubset = null;

		HashMap<String,String> newSubsets = getHashMap(sb);
		Enumeration en = node.preorderEnumeration();

		if (clone.equalsIgnoreCase("plan"))
			en.nextElement(); // Ignore root node which corresponds to T000X

		while (en.hasMoreElements()) {
			currNode = (CscTreeNode) en.nextElement();
			newSubset = newSubsets.get(currNode.getTableId().trim()
					+ "~" + currNode.getTableSubset().trim() + "~"
					+ currNode.getTableVariance().trim());
			if (newSubset != null) {
				currNode.setOldTableSubset(currNode.getTableSubset());
				currNode.setTableSubset(newSubset);
			}
		}
		return newSubset;
	}

	private static HashMap<String,String> getHashMap(StringBuffer sb) {

		HashMap<String,String> map = new HashMap<String,String>();

		IOTokenizer stLine = null;
		String table = null;
		String oldSubset = null;
		String newSubset = null;
		String variation = null;

		IOTokenizer st = new IOTokenizer(sb.toString(), "\n");
		st.nextToken(); // Consume first line which doesn't have any table
		// specific information

		while (st.hasMoreTokens()) {
			String nextLine = st.nextToken();
			if (nextLine.trim().length()==0)
				continue;
			stLine = new IOTokenizer(nextLine, "\t");
			table = stLine.nextToken().trim();
			oldSubset = stLine.nextToken().trim();
			newSubset = stLine.nextToken().trim();
			variation = stLine.nextToken().trim();
			map.put(table + "~" + oldSubset + "~" + variation, newSubset);
		}

		return map;
	}
	
	// ENH959 - rewrite to split into cloneSubset and associateSubset
	public static void tableSubsetDrop(CscTreeNode destNode, CscTreeNode sourceNode, CscTree tree,boolean cloneOption) 
	{
		String srcEnvId = CscTreeDropTarget.envSchema;
		String destEnvId = getEnvFrame(tree).getSchema();		
		String srcCompanyCode =  sourceNode.getCompanyCode();
		String destCompanyCode =  destNode.getCompanyCode();
		
		boolean isAcrossCompanyOrEnv = !(srcCompanyCode.equals(destCompanyCode) && srcEnvId.equals(destEnvId)) ;
		if ( !isAcrossCompanyOrEnv && !cloneOption ) {
			associateSubset(destNode, sourceNode, tree, cloneOption);
		} else {
			cloneSubset(destNode, sourceNode, tree, cloneOption);
		}
	}
		
	// ENH959 - new method deals with associate subset only
	private static void associateSubset(CscTreeNode destNode, CscTreeNode sourceNode, CscTree tree,boolean cloneOption) 
	{
		String destEnvId = getEnvFrame(tree).getSchema();
		
		String productPrefix = destNode.getProductPrefix();
		String planType = destNode.getPlanType();
		
		String srcTableId = sourceNode.getTableId();
		String destNodeId = destNode.getNodeId();
		
		String srcSubset = sourceNode.getTableSubset();
		
		boolean isLevelOneDrop = destNode.isPlanNode();
		
		boolean isOrphanDrop =  sourceNode.isOrphanTableSubset(); //|| sourceNode.isPointedByOrphan();
					
		String var = getDroppedNodeVariation(destEnvId, productPrefix, planType, srcTableId, destNodeId);
		if ( var == null )
			return;
	
		EnvironmentFrame ef = tree.getCscTreeInterface().getEnvFrame();
 
		Map<String, CscTreeNode> matchingNodes = new TreeMap<String, CscTreeNode>();
		for (int i = 0; i < destNode.getChildCount(); i++) {
			
			CscTreeNode childNode = (CscTreeNode) destNode.getChildAt(i);
			if (childNode.getTableId().trim().equals(srcTableId) && childNode.getTableVariance().trim().equals(var.trim()))
			{
					matchingNodes.put(childNode.getTableSubset().trim(),childNode);
					if (childNode.getTableSubset().equals(srcSubset)){
						CscModalDialog.showError(
								"Identical "+ childNode.getName()+" table subset '" + srcSubset.trim()+"' already exists in this location.\n\nNOTE: If you want to clone the subset, please right-click on the subset and use ‘Clone Subset’ option.",
								"Identical Subset");
			            return;
					}
			}
		}
		
		boolean nodeAlreadyexists = !matchingNodes.isEmpty();
		
		int userSelection = CscModalDialog.OPTION_NO;
		
		CscTreeNode nodeToAttach = null;
		CscTreeNode nodeToReplace = null;
		
		if (nodeAlreadyexists) {
			if (isLevelOneDrop) {
				nodeToReplace = matchingNodes.values().iterator().next();
				
				userSelection = CscModalDialog.askYesNo(nodeToReplace.getName()+" table subset '"+nodeToReplace.getTableSubset().trim()+"' exists in this location. Do you want to replace this?",
	                "Subset Association Warning", CscModalDialog.WARNING_MESSAGE);
				if (userSelection != CscModalDialog.OPTION_YES) 
					return;
							
				nodeToAttach = getSubBranchCloned(sourceNode,nodeToReplace, Constants.REPLACE_DROP,
							tree,CscTreeNode.NODE_TABLE_SUBSET,var);
			}else{
				List<CscTreeNode> results = new ArrayList<CscTreeNode>();
				if ( !getReplaceNode(matchingNodes, results, "Subset Association Question") )
					return;		// canceled
				if ( results.size() > 0 )
					nodeToReplace = results.get(0);
						
				if (nodeToReplace!=null){
					nodeToAttach = getSubBranchCloned(sourceNode,nodeToReplace, Constants.REPLACE_DROP,
							tree,CscTreeNode.NODE_TABLE_SUBSET,var);
				}else{
					nodeToAttach = getSubBranchCloned(sourceNode, destNode, Constants.INSERT_DROP, 
							tree, CscTreeNode.NODE_TABLE_SUBSET,var);
				}
			}
		}else{
			nodeToAttach = getSubBranchCloned(sourceNode, destNode, Constants.INSERT_DROP, 
					tree, CscTreeNode.NODE_TABLE_SUBSET,var);
		}

		StringBuffer invalidNodesInfo = nodeToAttach.getInvalidNodesInfo();
		if (invalidNodesInfo.toString().trim().length()>0){
			CscModalDialog.showError("The following subsets are invalid under the "+destNode.getName()+" table:\n" +invalidNodesInfo.toString()
					+"\nNOTE: You may disassociate the invalid subset(s) from "+ sourceNode.getName()+" table first and then paste on the "+destNode.getName() +" node. " +
							"\nYou may also create a new "+sourceNode.getName()+" orphan subset and then paste on the "+destNode.getName()+" node."
					,"Subset Association Failed");
            return;
		}

		
		
		handleVariationChange(destEnvId, productPrefix, planType, srcTableId,
				destNodeId, nodeToAttach, var);
		
		HttpComm _httpComm = ef.getApplet().getHttpComm();
		StringBuffer results = new StringBuffer(256);
		String updateParent = "N";
		if (!isLevelOneDrop && nodeToReplace!=null){
			updateParent = askParentUpdate(destNode, ef);
			if ( updateParent == null )
				return;
		}
			
		_httpComm.addFormParameter(Actions.ACTION,Actions.AssociateSubsetAction);
		// refactor plan key
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(nodeToAttach.getPlanRow());
		planCriteria.setEnvironment(destEnvId);
		planCriteria.setTablePtrId(srcTableId);
		planCriteria.setTablePtrSubset(srcSubset);
		planCriteria.setTablePtrVar(var);
		planCriteria.setUserName(ef.getApplet().getUserId());
		planCriteria.setProjectName(ef.getProject());
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
		_httpComm.addFormParameter("isOrphan", isOrphanDrop+"");
		if (nodeToReplace!=null){
			_httpComm.addFormParameter("replace_subset", nodeToReplace.getTableSubset());
			_httpComm.addFormParameter("replace_variation", nodeToReplace.getTableVariance());
		}
		_httpComm.addFormParameter("updateParent", updateParent);
		_httpComm.addFormParameter("isLevelOne", isLevelOneDrop+"");
		if ( !isLevelOneDrop ){
			_httpComm.addFormParameter("parent_table_id", destNode.getTableId());
			_httpComm.addFormParameter("parent_subset", destNode.getTableSubset());
		}
		
		int rc = -1;
		try {
			rc = _httpComm.postForm(results, false);
		}  catch (Exception e) {
			CscModalDialog.showError(e.getMessage(),"Communication Error");
		}
		if (rc!=200){
			CscModalDialog.showError(_httpComm.getMessage(),"Subset Association Failed");
			return;
		}
		
		int destNodePosition = 0;
			
		if (nodeToReplace != null){				
			destNodePosition = ((DefaultTreeModel) tree.getModel()).getIndexOfChild(destNode, nodeToReplace);
			((DefaultTreeModel) tree.getModel()).removeNodeFromParent(nodeToReplace);
		} else {
			for ( ; destNodePosition < destNode.getChildCount(); destNodePosition++ ){
				CscTreeNode node = (CscTreeNode)destNode.getChildAt(destNodePosition);
				if ( nodeToAttach.getTableId().compareTo(node.getTableId()) < 0 )
					break;
				if ( nodeToAttach.getTableId().compareTo(node.getTableId()) == 0 ) {
					if ( nodeToAttach.getTableVariance().compareTo(node.getTableVariance()) < 0 )
						break;
					if ( nodeToAttach.getTableVariance().compareTo(node.getTableVariance()) == 0 ) {
						if ( nodeToAttach.getTableSubset().compareTo(node.getTableSubset()) < 0 )
							break;
					}
				}
			}
		}
		
		if (isOrphanDrop){
			nodeToAttach.setType(CscTreeNode.NODE_TABLE_SUBSET);
			((DefaultTreeModel) tree.getModel()).removeNodeFromParent(sourceNode);
		}
		
		String updMsg = "";
		if ( results.length() == 0 )
			updMsg = "SUCCESS";
		else {
			int index = results.indexOf("\n");
			updMsg = results.substring(0,index);
		}
		
		((DefaultTreeModel) tree.getModel()).insertNodeInto(nodeToAttach,destNode, destNodePosition);
		tree.getSelectionModel().setSelectionPath(new TreePath(nodeToAttach.getPath()));
			
		StringBuffer outMsg = new StringBuffer();
		if (!isLevelOneDrop)
		{
			String parentName = destNode.getName();
			String childName = nodeToAttach.getName();
			if (updateParent.equals("Y") && updMsg.equals("SUCCESS") ){
				outMsg.append("Subset Association is successful and the "+parentName+" parent table is updated.");
			}else{
				String subsetToAssociate = nodeToAttach.getTableSubset();
	    		StringSelection clipString = new StringSelection(subsetToAssociate);
				ef.getApplet().getClipboard().setContents(clipString,clipString);
				if (updateParent.equals("Y") && !updMsg.equals("SUCCESS")){
					outMsg.append("Subset Association is successful, however the "+parentName+" parent table is not updated for the following reason(s):\n");
					outMsg.append(updMsg+"\n\n");
				}
				
				// TT wmA SPR 6177 - fix message wording
				outMsg.append("The new " + childName + " subset is '"+ subsetToAssociate+"'.\nPlease update the "+parentName+" parent table to point to the new child subset." +
						"\n\nNOTE: The new "+childName+" subset '"+ subsetToAssociate+"' is copied to the clipboard.\nYou may use the Ctrl-P key combination to paste this subset into the parent table's cell.");
			}
			tree.getSelectionModel().setSelectionPath(new TreePath(destNode.getPath()));
		}else{
			outMsg.append("The subset was associated successfully.");
		}
		
		CscModalDialog.showInfo(outMsg.toString(),"Subset Association Successful");
		tree.updateUI();
		tree.explodeNode();
	}
	
	// ENH959 - new method deals with clone subset only.
	// Uses TaskFrame to display progress and results.
	private static void cloneSubset(CscTreeNode destNode, CscTreeNode sourceNode, CscTree tree,boolean cloneOption) 
	{
		String srcEnvId = CscTreeDropTarget.envSchema;
		String destEnvId = getEnvFrame(tree).getSchema();
		
		String srcCompanyCode =  sourceNode.getCompanyCode();
		String destCompanyCode =  destNode.getCompanyCode();
		
		String productPrefix = destNode.getProductPrefix();
		String planType = destNode.getPlanType();
		
		String srcTableId = sourceNode.getTableId();
		String destNodeId = destNode.getNodeId();
		
		boolean isAcrossCompanyOrEnv = !(srcCompanyCode.equals(destCompanyCode) && srcEnvId.equals(destEnvId)) ;
		
		boolean isLevelOneDrop = destNode.isPlanNode();
		
		boolean isOrphanDrop =  sourceNode.isOrphanTableSubset(); //|| sourceNode.isPointedByOrphan();
		
		EnvironmentFrame ef = tree.getCscTreeInterface().getEnvFrame();

		String var = getDroppedNodeVariation(destEnvId, productPrefix, planType, srcTableId, destNodeId);
		if ( var == null )
			return;
	
		Map<String, CscTreeNode> matchingNodes = new TreeMap<String, CscTreeNode>();
		for (int i = 0; i < destNode.getChildCount(); i++) {			
			CscTreeNode childNode = (CscTreeNode) destNode.getChildAt(i);
			if (childNode.getTableId().trim().equals(srcTableId) && childNode.getTableVariance().trim().equals(var.trim()))
			{
				matchingNodes.put(childNode.getTableSubset().trim(),childNode);
			}
		}
		
		boolean nodeAlreadyexists = !matchingNodes.isEmpty();
		
		int userSelection = CscModalDialog.OPTION_NO;
		
		CscTreeNode nodeToAttach = null;
		CscTreeNode nodeToReplace = null;
		
		if (nodeAlreadyexists) {
			if (isLevelOneDrop) {
				nodeToReplace = matchingNodes.values().iterator().next();
				if ( !cloneOption ) {
					userSelection = CscModalDialog.askYesNo(nodeToReplace.getName()+" table subset '"+nodeToReplace.getTableSubset().trim()+"' exists in this location. Do you want to replace this?",
	                	"Subset Clone Warning", CscModalDialog.WARNING_MESSAGE);
					if (userSelection != CscModalDialog.OPTION_YES) 
						return;
				}
				nodeToAttach = getSubBranchCloned(sourceNode,nodeToReplace, Constants.REPLACE_DROP,
							tree,CscTreeNode.NODE_TABLE_SUBSET,var);
			} else {
				if ( cloneOption ) {
					nodeToReplace = sourceNode;
				} else {
					List<CscTreeNode> results = new ArrayList<CscTreeNode>();
					if ( !getReplaceNode(matchingNodes, results, "Subset Clone Question") )
						return;		// canceled
					if ( results.size() > 0 )
						nodeToReplace = results.get(0);
				}
				if (nodeToReplace!=null){
					nodeToAttach = getSubBranchCloned(sourceNode,nodeToReplace, Constants.REPLACE_DROP,
							tree,CscTreeNode.NODE_TABLE_SUBSET,var);
				}else{
					nodeToAttach = getSubBranchCloned(sourceNode, destNode, Constants.INSERT_DROP, 
							tree, CscTreeNode.NODE_TABLE_SUBSET,var);
				}
			}
		}else{
			nodeToAttach = getSubBranchCloned(sourceNode, destNode, Constants.INSERT_DROP, 
					tree, CscTreeNode.NODE_TABLE_SUBSET,var);
		}
		
		StringBuffer invalidNodesInfo = nodeToAttach.getInvalidNodesInfo();
		//boolean invalidNodeCount = invalidNodesInfo.indexOf("\n")>1;
		if (invalidNodesInfo.toString().trim().length()>0){
			int chosenOption = CscModalDialog.askYesNo("The following subsets are invalid under the "+destNode.getName()+" table:\n"+invalidNodesInfo.toString()+"\n" +
					"Do you want to continue?\n\nNOTE: Please disassociate the invalid subset(s) from "+nodeToAttach.getName()+" table after the drop.",
					"Subset Clone Question", CscModalDialog.QUESTION_MESSAGE);
			if (chosenOption == CscModalDialog.OPTION_NO) 
			            return;
		}

		handleVariationChange(destEnvId, productPrefix, planType, srcTableId,
				destNodeId, nodeToAttach, var);
		
		HttpComm _httpComm = ef.getApplet().getHttpComm();
		
		userSelection = (isAcrossCompanyOrEnv) ? CscModalDialog.OPTION_YES : CscModalDialog.OPTION_NO;
		if (cloneOption && sourceNode.getChildCount()>0){
			userSelection = CscModalDialog.askYesNo("This table subset is a parent to other table subsets. Do you want to include the child table subsets in the clone process?",
					"Subset Clone Question", CscModalDialog.QUESTION_MESSAGE);
			if ( userSelection == CscModalDialog.OPTION_CANCEL )
				return;
		}

		// V1 SPR 46 - use SubsetPrefixDialog to control subset prefix chars and len
		boolean bPrefix;		
		if (userSelection == CscModalDialog.OPTION_NO || sourceNode.getChildCount()==0){
			_httpComm.addFormParameter("parent_only_clone", "Y");
			bPrefix = false;
		}else{
			bPrefix = true;
		}
		
		// ENH961 - SubsetPrefixDialog uses ModalInternalFrame
		SubsetPrefixDialog dlg = new SubsetPrefixDialog(ef, bPrefix);
		dlg.setVisible(true);
		String subsetPrefix = dlg.getUserResponse();
			
		if (subsetPrefix==null)
			return;
			
		String updateParent = "N";		
		if (!isLevelOneDrop && nodeToReplace!=null){
			updateParent = askParentUpdate(destNode, ef);
			if ( updateParent == null )
				return;
		}
		
		_httpComm.addFormParameter("updateParent", updateParent);
		_httpComm.addFormParameter("subsetPrefix", subsetPrefix);

			
		_httpComm.addFormParameter(Actions.ACTION,Actions.CloneSubsetAction);

		// refactor plan key
		PlanCriteriaTO planCriteriaNew = new PlanCriteriaTO(nodeToAttach.getPlanRow());
		planCriteriaNew.setEnvironment(destEnvId);
		planCriteriaNew.setTablePtrVar(var);
		planCriteriaNew.setUserName(ef.getApplet().getUserId());
		planCriteriaNew.setProjectName(ef.getProject());
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_NEW_STREAM_KEY, planCriteriaNew.toStream());

		PlanCriteriaTO planCriteriaOld = new PlanCriteriaTO(sourceNode.getPlanRow());
		planCriteriaOld.setEnvironment(srcEnvId);
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_OLD_STREAM_KEY, planCriteriaOld.toStream());
		
		_httpComm.addFormParameter("isLevelOne", isLevelOneDrop+"");
		
		if (!destNode.isPlanNode()) {
			_httpComm.addFormParameter("parent_table_id", destNode.getTableId());
			_httpComm.addFormParameter("parent_subset", destNode.getTableSubset());
		}
		
		if (nodeToReplace!=null)
			_httpComm.addFormParameter("target_subset", nodeToReplace.getTableSubset());

		TaskFrame taskDlg = new TaskFrame(ef.getApplet(), "Clone Subset", _httpComm);
		taskDlg.setVisible(true);
		if ( !taskDlg.isSuccessful() )
			return;
		
		int destNodePosition = 0;
			
		if (nodeToReplace != null){				
			destNodePosition = ((DefaultTreeModel) tree.getModel()).getIndexOfChild(destNode, nodeToReplace);
			((DefaultTreeModel) tree.getModel()).removeNodeFromParent(nodeToReplace);
		} else {
			for ( ; destNodePosition < destNode.getChildCount(); destNodePosition++ ){
				CscTreeNode node = (CscTreeNode)destNode.getChildAt(destNodePosition);
				if ( nodeToAttach.getTableId().compareTo(node.getTableId()) < 0 )
					break;
				if ( nodeToAttach.getTableId().compareTo(node.getTableId()) == 0 ) {
					if ( nodeToAttach.getTableVariance().compareTo(node.getTableVariance()) < 0 )
						break;
					if ( nodeToAttach.getTableVariance().compareTo(node.getTableVariance()) == 0 ) {
						if ( nodeToAttach.getTableSubset().compareTo(node.getTableSubset()) < 0 )
							break;
					}
				}
			}
		}
		
		if (isOrphanDrop){
			nodeToAttach.setType(CscTreeNode.NODE_TABLE_SUBSET);
			((DefaultTreeModel) tree.getModel()).removeNodeFromParent(sourceNode);
		}
		
		refreshTree(nodeToAttach, taskDlg.getPayload(), "subset");
		
		((DefaultTreeModel) tree.getModel()).insertNodeInto(nodeToAttach,destNode, destNodePosition);
		tree.getSelectionModel().setSelectionPath(new TreePath(nodeToAttach.getPath()));
			
		if ( !isLevelOneDrop ) {
			String subsetToAssociate = nodeToAttach.getTableSubset();
			StringSelection clipString = new StringSelection(subsetToAssociate);
			ef.getApplet().getClipboard().setContents(clipString,clipString);
			tree.getSelectionModel().setSelectionPath(new TreePath(destNode.getPath()));
		}

		tree.updateUI();
		tree.explodeNode();

	}
	
	private static String askParentUpdate(CscTreeNode destNode, EnvironmentFrame ef)
	{
		Object[] options = {"Yes. Update Parent Rows", "No. I will update the Parent Rows", "Cancel"};
		int userSelection = CscModalDialog.askYesNoCancel("Do you want the parent "+destNode.getName()+" ("+destNode.getTableSubset().trim()
					+") to be updated with the new child subset?\nPlease note that the parent subset may be shared.\n" +
					"The parent subset will not be updated if its changes are pending in the WIP.",
				"Parent Update Question",
				options,
				options[0], CscModalDialog.QUESTION_MESSAGE);

		String updateParent = null;	// means user canceled
		if ( userSelection == CscModalDialog.OPTION_YES )
			updateParent = "Y";
		else if ( userSelection == CscModalDialog.OPTION_NO )
			updateParent = "N";
		return updateParent;
	}
	
	// ENH959 - used in both cloneSubset and associateSubset
	private static String getDroppedNodeVariation(String envId, String productPrefix,
			String planType, String tableId, String nodeId) {
		// WMABASEIXI-4702 - call getVariations	
		Set<String> variations = ProductWizardApplet.getVariations(productPrefix, planType, tableId, nodeId);
		
		String var = "";
		if (!variations.isEmpty()){
			if (variations.size()==1 && variations.contains(" - Blank")){
			}else{
				String userSelection = CscModalDialog.selectOne("Select the variation:",
						"Select Variation", variations.toArray(), null);
				if ( userSelection == null ) {
					var = null;
				} else {
					String[] tokens = userSelection.split("-");
					var = tokens[0].trim();
				}
			}
		}
		return var;
	}
	
	// ENH959 - used in both cloneSubset and associateSubset
	private static void handleVariationChange(String envId, String productPrefix,
			String planType, String tableId, String destNodeId, CscTreeNode node, String var) {

		// Handle case where not replacing a node and variation changed from source
		if ( !var.trim().equals(node.getTableVariance().trim()) ) {
			String oldPrepend = "";
			boolean foundOld = false;
			String newPrepend = "";
			boolean foundNew = false;
			List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
			for ( StructureNode strNode : nodes ) {
				String stableId = strNode.getTableId();
				String sDropNodeId = strNode.getValidDrop();
				String sVar = strNode.getVariation();
				
				if ( stableId.equals(tableId) && sVar.trim().equals(node.getTableVariance()) ) {
					oldPrepend = strNode.getTranslateText().trim();
					foundOld = true;
					if ( foundNew )
						break;
				}
				if ( stableId.equals(tableId) && sDropNodeId.equals(destNodeId)
						&& sVar.trim().equals(var.trim()) ) {
					newPrepend = strNode.getTranslateText().trim();
					foundNew = true;
					if ( foundOld )
						break;
				}
			}
			String oldDisplay = node.getDisplay();
			if ( newPrepend.length() > 0 )
				newPrepend += " ";
			if ( oldPrepend.length() > 0 )
				oldDisplay = oldDisplay.substring(oldPrepend.length()).trim();
			node.setDisplayValue(newPrepend + oldDisplay);
			node.setTableVariance(var);
		}
	}
	
	/**
	 * 
	 * @param matchingNodes
	 * @param results holds nodeToReplace on exit
	 * @return false if canceled, true otherwise
	 */
	// ENH959 - used in both cloneSubset and associateSubset
	private static boolean getReplaceNode(Map<String, CscTreeNode> matchingNodes,
			List<CscTreeNode> results, String questionTitle) {
		CscTreeNode nodeToReplace = null;
		String option1;
		String msg;
		CscTreeNode tmp = matchingNodes.values().iterator().next();
		if (matchingNodes.keySet().size()>1){
			option1 = "Replace an existing subset";
			msg = tmp.getName() + " table subsets already exist in this location. Do you want to replace any of these or create a new one?";
		} else {
			option1 = "Replace the existing subset";
			msg = tmp.getName()+" table subset '"+tmp.getTableSubset().trim()
				+"' exists in this location. Do you want to replace this or create a new one?";
		}
		Object[] options = {option1, "Attach as new subset", "Cancel"};
		int userSelection = CscModalDialog.askYesNoCancel(msg, questionTitle, options, options[2], CscModalDialog.QUESTION_MESSAGE);

		if (userSelection == CscModalDialog.OPTION_CANCEL)
			return false;
		
		if (userSelection== CscModalDialog.OPTION_YES){
			if (matchingNodes.keySet().size()>1){
				String choice = CscModalDialog.selectOne("Select a subset to replace:\n",
						"Replace Subset", matchingNodes.keySet().toArray(), "Select Subset");
				if ( choice == null )
					return false;
				nodeToReplace = matchingNodes.get(choice);
			}else{
				// V1 SPR 66 - set nodeToReplace to first in map
				nodeToReplace = matchingNodes.values().iterator().next();
			}
		}
		if ( nodeToReplace != null )
			results.add(nodeToReplace);
		return true;
	}
}

