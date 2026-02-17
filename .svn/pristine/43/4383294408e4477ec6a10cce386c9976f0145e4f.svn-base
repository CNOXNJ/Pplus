package com.csc.fsg.life.xg.remapper;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.dbtable.Remapping;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class RemapReportData implements Serializable{

	private static final long serialVersionUID = -6622845334807475818L;
	private Map<String, String> extnsToRemove;
	private Map<String, String> extnsToKeep;
	private Map<String, List<String>> potentialMatches;
	private List<String> unresolvableConflicts;
	private Map<String, Remapping> remappings;

	// Data Source object (Schema or Copybook) for source and target
	private ITreeModelUserObject source = null;
	private ITreeModelUserObject target = null;
	private String srcIdentifier = null;
	private String tgtIdentifier = null;
	
	private String remapKey;
	private String userId;
	private String remapType;
	
	//AFTER APPLY
	private Map<String, Map<String, String>> changesByMap;
	private Map<String, Map<String, String>> changesByRuleFunction;
	
	private RemapReportData() {
	}
	
	public static RemapReportData getEmptyInstance(){
		RemapReportData reportData = new RemapReportData();
		Map<String, Map<String, String>> changesByMap = new HashMap<String, Map<String,String>>();
		Map<String, Map<String, String>> changesByRuleFunction = new HashMap<String, Map<String,String>>();
		reportData.setChangesByMap(changesByMap);
		reportData.setChangesByRuleFunction(changesByRuleFunction);
		return reportData;
	}

	public static RemapReportData getInstance(RemapResults remapResults){
		RemapReportData reportData = new RemapReportData();
		Map<String, List<String>> potentialMatches = new HashMap<String, List<String>>();
		List<String> unresolvableConflicts = new ArrayList<String>();
		
		reportData.setPotentialMatches(potentialMatches);
		reportData.setUnresolvableConflicts(unresolvableConflicts);
		
		reportData.setSource(remapResults.getSource());
		reportData.setTarget(remapResults.getTarget());
		reportData.setUserId(remapResults.getUserId());
		reportData.setRemapKey(remapResults.getRemapKey());
		reportData.setExtnsToKeep(remapResults.getExtnsToKeep());
		reportData.setExtnsToRemove(remapResults.getExtnsToRemove());
		reportData.setRemappings(remapResults.getRemappings());
		
		Map<XGTreeNode, List<XGTreeNode>> pms = remapResults.getPotentialMatches();
		Iterator<XGTreeNode> keyIter = pms.keySet().iterator();
		while (keyIter.hasNext()) {
			XGTreeNode keyNode = (XGTreeNode) keyIter.next();
			List<XGTreeNode> nodes = pms.get(keyNode);
			List<String> nodePaths = convertToStringPaths(nodes);
			
			String conflictNodePath = MapElement.parseTreePath(new TreePath(keyNode.getPath()).toString());
			reportData.addPotentialMatches(conflictNodePath, nodePaths);
//			reportData.addPotentialMatches(keyNode.getCompletePath(Constants.TREE_PATH_DELIMTER), nodePaths);
		}
		
		List<XGTreeNode> ucs = remapResults.getUnresolvableConflicts();
		for (XGTreeNode treeNode : ucs) {
			String conflictNodePath = MapElement.parseTreePath(new TreePath(treeNode.getPath()).toString());
			reportData.addUnresolvableConflict(conflictNodePath);
//			reportData.addUnresolvableConflict(treeNode.getCompletePath(Constants.TREE_PATH_DELIMTER));
		}
		reportData.updatePotentialMatches();
		reportData.filterUnResolvableConflicts();
		return reportData;
	}
	
	private void updatePotentialMatches() {
		Iterator<String> keyIter = remappings.keySet().iterator();
		while (keyIter.hasNext()) {
			Set<String> pMatches = potentialMatches.keySet();
			String conflictNodePath = (String) keyIter.next();
			if(pMatches.contains(conflictNodePath)){
				potentialMatches.remove(conflictNodePath);
				Remapping conflictRemap = remappings.get(conflictNodePath);
				List<String> remapList = new ArrayList<String>();
				remapList.add(conflictRemap.getTargetPath());
				addPotentialMatches(conflictNodePath, remapList);
			}			
		}
	}

	private void filterUnResolvableConflicts() {
		Iterator<String> keyIter = remappings.keySet().iterator();
		while (keyIter.hasNext()) {
			if( unresolvableConflicts.isEmpty() ) break;
			String conflictNodePath = (String) keyIter.next();
			if(unresolvableConflicts.contains(conflictNodePath)){
				unresolvableConflicts.remove(conflictNodePath);
				Remapping conflictRemap = remappings.get(conflictNodePath);
				List<String> remapList = new ArrayList<String>();
				String targetPath = conflictRemap.getTargetPath();
				remapList.add(targetPath == null ? "MAPPING DELETED" : targetPath);
				addPotentialMatches(conflictNodePath, remapList);
			}			
		}
	}

	private static List<String> convertToStringPaths(List<XGTreeNode> nodes) {
		List<String> nodePaths = new ArrayList<String>(nodes.size());
		for (XGTreeNode treeNode : nodes) {
			String completePath = MapElement.parseTreePath(new TreePath(treeNode.getPath()).toString());
//			String completePath = treeNode.getCompletePath(Constants.TREE_PATH_DELIMTER);
			nodePaths.add(completePath);
		}
		return nodePaths;
	}

	/**
	 * @return the extnsToRemove
	 */
	public Map<String, String> getExtnsToRemove() {
		return extnsToRemove;
	}
	/**
	 * @param extnsToRemove the extnsToRemove to set
	 */
	public void setExtnsToRemove(Map<String, String> extnsToRemove) {
		this.extnsToRemove = extnsToRemove;
	}
	/**
	 * @return the extnsToKeep
	 */
	public Map<String, String> getExtnsToKeep() {
		return extnsToKeep;
	}
	/**
	 * @param extnsToKeep the extnsToKeep to set
	 */
	public void setExtnsToKeep(Map<String, String> extnsToKeep) {
		this.extnsToKeep = extnsToKeep;
	}

	/**
	 * @return the target
	 */
	public ITreeModelUserObject getTarget() {
		return target;
	}
	/**
	 * @param target the target to set
	 */
	public void setTarget(ITreeModelUserObject target) {
		this.target = target;
	}
	/**
	 * @return the source
	 */
	public ITreeModelUserObject getSource() {
		return source;
	}
	/**
	 * @param source the source to set
	 */
	public void setSource(ITreeModelUserObject source) {
		this.source = source;
	}
	/**
	 * @return the remapKey
	 */
	public String getRemapKey() {
		return remapKey;
	}
	/**
	 * @param remapKey the remapKey to set
	 */
	public void setRemapKey(String remapKey) {
		this.remapKey = remapKey;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getRemapType(){
		if( remapType != null ) return remapType;
		if( (source instanceof CopyBook ) && (target instanceof CopyBook ))
			return RemapDataSource.COPYBOOK_TO_COPYBOOK;
		if( (source instanceof Schema ) && (target instanceof Schema ))
			return RemapDataSource.XML_TO_XML;
		return "";
	}
	/**
	 * @return the potentialMatches
	 */
	public Map<String, List<String>> getPotentialMatches() {
		return potentialMatches;
	}
	/**
	 * @param possibleMatches 
	 * @param srcNode 
	 */
	public void addPotentialMatches(String srcNode, List<String> possibleMatches) {
		this.potentialMatches.put(srcNode, possibleMatches);
	}
	/**
	 * @return the unresolvableConflicts
	 */
	public List<String> getUnresolvableConflicts() {
		return unresolvableConflicts;
	}
	/**
	 * @param unresolvableConflicts the unresolvableConflicts to set
	 */
	public void addUnresolvableConflict(String unresolvableConflict) {
		if( !this.unresolvableConflicts.contains(unresolvableConflict) )
			this.unresolvableConflicts.add( unresolvableConflict );
	}
	public String getReport() {
		return toString();
	}

	/**
	 * @return the changesByMap
	 */
	public Map<String, Map<String, String>> getChangesByMap() {
		return changesByMap;
	}

	/**
	 * @return the changesByRuleFunction
	 */
	public Map<String, Map<String, String>> getChangesByRuleFunction() {
		return changesByRuleFunction;
	}

	/**
	 * @param changesByMap the changesByMap to set
	 */
	private void setChangesByMap(Map<String, Map<String, String>> changesByMap) {
		this.changesByMap = changesByMap;
	}

	/**
	 * @param changesByRuleFunction the changesByRuleFunction to set
	 */
	private void setChangesByRuleFunction(Map<String, Map<String, String>> changesByRuleFunction) {
		this.changesByRuleFunction = changesByRuleFunction;
	}

	/**
	 * @param potentialMatches the potentialMatches to set
	 */
	private void setPotentialMatches(Map<String, List<String>> potentialMatches) {
		this.potentialMatches = potentialMatches;
	}

	/**
	 * @param unresolvableConflicts the unresolvableConflicts to set
	 */
	private void setUnresolvableConflicts(List<String> unresolvableConflicts) {
		this.unresolvableConflicts = unresolvableConflicts;
	}

	public void addMapChange(String mapLabel, String oldPath, String newPath) {
		Map<String, String> map = changesByMap.get(mapLabel);
		if( map == null ){
			map = new HashMap<String, String>();
			changesByMap.put(mapLabel, map);
		}
		map.put(oldPath, newPath);
	}

	/**
	 * @param remapType the remapType to set
	 */
	public void setRemapType(String remapType) {
		this.remapType = remapType;
	}

	public void addRuleFunctionChange(String ruleFuncName, String oldPath, String newPath) {
		Map<String, String> ruleFuncPaths = changesByRuleFunction.get(ruleFuncName);
		if( ruleFuncPaths == null ){
			ruleFuncPaths = new HashMap<String, String>();
			changesByRuleFunction.put(ruleFuncName, ruleFuncPaths);
		}
		ruleFuncPaths.put(oldPath, newPath);
	}

	/**
	 * @return the srcIdentifier
	 */
	public String getSrcIdentifier() {
		return srcIdentifier;
	}

	/**
	 * @param srcIdentifier the srcIdentifier to set
	 */
	public void setSrcIdentifier(String srcIdentifier) {
		this.srcIdentifier = srcIdentifier;
	}

	/**
	 * @return the tgtIdentifier
	 */
	public String getTgtIdentifier() {
		return tgtIdentifier;
	}

	/**
	 * @param tgtIdentifier the tgtIdentifier to set
	 */
	public void setTgtIdentifier(String tgtIdentifier) {
		this.tgtIdentifier = tgtIdentifier;
	}

	/**
	 * @return the remappings
	 */
	public Map<String, Remapping> getRemappings() {
		return remappings;
	}

	/**
	 * @param remappings the remappings to set
	 */
	public void setRemappings(Map<String, Remapping> remappings) {
		this.remappings = remappings;
	}
}
