package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.stream.WhereUsedBean;
import com.csc.fsg.life.pw.common.stream.WhereUsedStream;
import com.csc.fsg.life.pw.common.stream.TablePtrBean;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.tree.TreeUtils;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: ENH761, T0103, T0091, ENH962 */

public class WhereUsedAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(WhereUsedAction.class
	        .getPackage().getName());

	public void process(IRequest reqObj, IResponse res) throws Exception {
		HashMap req = reqObj.getRequest();
		
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		
		_log.info("User " + reqObj.getUser().getUserId() + " is calling where used on <"
				+ planCriteria.getFullPlanKey("|") + ">" + " table " + planCriteria.getTablePtrId()
				+ " subset " + planCriteria.getTablePtrSubset());

		WhereUsedAssistent wua = new WhereUsedAssistent(EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment()));
		
		Vector<List<PlanTreeNode>> plans = wua.whereUsed(planCriteria);
		if(EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment()).isCompDesigner() && plans.isEmpty()){
			PlanCriteriaTO newPlan = new PlanCriteriaTO();
			newPlan.setTablePtrId(planCriteria.getTablePtrId());
			newPlan.setTablePtrSubset(planCriteria.getTablePtrSubset());
			newPlan.setPlanType(planCriteria.getPlanType());
			newPlan.setProductPrefix(planCriteria.getProductPrefix());
			newPlan.setPlanCode(WhereUsedStream.ORPHAN_PLAN);
			PlanTreeNode child = new PlanTreeNode(newPlan);
			List<PlanTreeNode> nodes = new ArrayList<PlanTreeNode>();
			nodes.add(child);
			plans.add(nodes);
		}
		Collections.sort(plans, new WhereUsedComparator());
		
		WhereUsedStream wus = new WhereUsedStream();
		Iterator<List<PlanTreeNode>> itPlan = plans.iterator();
		while ( itPlan.hasNext() ) {
			WhereUsedBean plan =  new WhereUsedBean();
			List hierarchy = itPlan.next();
			Iterator ith = hierarchy.iterator();
			int level = 1;
			String parentNodeId = "0";
			while ( ith.hasNext() ) {
				PlanTreeNode node = (PlanTreeNode) ith.next();
				if ( level == 1 ) {
					// first node details plan
					plan.setPlanCode(node.getPlanCriteria().getPlanCode());
					plan.setProductPrefix(node.getPlanCriteria().getProductPrefix());
					plan.setProductSuffix(node.getPlanCriteria().getProductSuffix());
					plan.setIssueState(node.getPlanCriteria().getIssueState());
					plan.setLineOfBusiness(node.getPlanCriteria().getLineOfBusiness());
					plan.setEffectiveDate(node.getPlanCriteria().getEffectiveDate());
					plan.setPlanType(node.getPlanCriteria().getPlanType());
				}

				TablePtrBean ptr = new TablePtrBean();
				ptr.setTablePtrId(node.getPlanCriteria().getTablePtrId());
				ptr.setTablePtrSubset(node.getPlanCriteria().getTablePtrSubset());
				ptr.setTablePtrVar(node.getPlanCriteria().getTablePtrVar());
				
				parentNodeId = setTableName(planCriteria.getEnvironment(),
						plan.getProductPrefix(), plan.getPlanType(),
						node.getPlanCriteria().getTablePtrId(), node.getPlanCriteria().getTablePtrVar(),
						ptr, level, parentNodeId);
				
		        plan.addTablePtr(ptr);
		        level++;
			}
			wus.addPlan(plan);
		}
		if(EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment()).isCompDesigner())
			res.println(wus.toCDStream());
		else
			res.println(wus.toStream());
	}

	class WhereUsedComparator implements java.util.Comparator<List<PlanTreeNode>> {
		public int compare(List<PlanTreeNode> o1, List<PlanTreeNode> o2) {
			List<PlanTreeNode> list1 =  o1;
			List<PlanTreeNode> list2 =  o2;
			PlanCriteriaTO node1 = (list1.get(0)).getPlanCriteria();
			PlanCriteriaTO node2 = (list2.get(0)).getPlanCriteria();
			
			if ( !node1.getPlanCode().equals(node2.getPlanCode()) )
				return node1.getPlanCode().compareTo(node2.getPlanCode());
			if ( !node1.getProductPrefix().equals(node2.getProductPrefix()) )
				return node1.getProductPrefix().compareTo(node2.getProductPrefix());
			if ( !node1.getProductSuffix().equals(node2.getProductSuffix()) )
				return node1.getProductSuffix().compareTo(node2.getProductSuffix());
			if ( !node1.getIssueState().equals(node2.getIssueState()) )
				return node1.getIssueState().compareTo(node2.getIssueState());
			if ( !node1.getLineOfBusiness().equals(node2.getLineOfBusiness()) )
				return node1.getLineOfBusiness().compareTo(node2.getLineOfBusiness());
			if ( !node1.getEffectiveDate().equals(node2.getEffectiveDate()) )
				return node1.getEffectiveDate().compareTo(node2.getEffectiveDate());
			
			for (int i=0; i < list1.size() && i < list2.size(); i++) {
				node1 = (list1.get(i)).getPlanCriteria();
				node2 = (list2.get(i)).getPlanCriteria();
				if ( !node1.getTablePtrId().equals(node2.getTablePtrId()) )
					return node1.getTablePtrId().compareTo(node2.getTablePtrId());
			}
			return list1.size() - list2.size();
		}
	}

	private String setTableName(String envId, String productPrefix, String planType,
			String tableId, String tableVar, TablePtrBean ptr,
			int level, String parentNodeId)
	{
		String tableName = tableId;
		String ddlName = EnvironmentManager.getInstance()
			.getEnvironment(envId).getTableDescMgr().getDDLName(tableId);
		String nodeId = "111111";
		if (ddlName != null) {
			String tablePrepend = "";
			if ( productPrefix.trim().length() > 0 ) {
				// ENH962 - use TreeUtils.getStructureNode
				StructureNode sn = TreeUtils.getStructureNode(productPrefix,
						planType, tableId, tableVar, level + "", parentNodeId);
				nodeId = sn.getNodeId() + "";
				tablePrepend = sn.getTranslateText();
				if ( tablePrepend == null )
					tablePrepend = "";
				
				if ( tableVar.trim().length() == 0 ) {
					if ( showBlankVariation(productPrefix, planType, tableId, parentNodeId) )
						ptr.setTablePtrVar("Blank");
				}
			}
			if ( tablePrepend.length() > 0 )
				tablePrepend += " ";
			
			tableName = tablePrepend + AVManager.getTableName(envId, ddlName).trim();
			ptr.setTableDDLName(ddlName);
		}
		ptr.setTableName(tableName);
		
		return nodeId;
	}
	
	// WMABASEIXI-4702 - added showBlankVariation
	public static boolean showBlankVariation(String productPrefix, String planType, String tableId, String parentNodeId){
		Set<String> variations = new TreeSet<String>();
		List<StructureNode> nodes = StructureTableCache.getInstance().getStructureNodes(productPrefix, planType);
		if ( nodes != null ) {
			for ( StructureNode strNode : nodes ) {
				String stableId = strNode.getTableId();
				String sDropNodeId = strNode.getValidDrop();
			
				if ( stableId.equals(tableId) && sDropNodeId.equals(parentNodeId) ) {
					String var = strNode.getVariation().trim();
					String translate = ( var.length() == 0 ) ? "Blank" : strNode.getTranslateText().trim();
					variations.add(strNode.getVariation().trim() + " - " + translate);
					if ( variations.size() > 1 )
						break;
				}
			}
		}
		return (variations.size() > 1);
	}
}