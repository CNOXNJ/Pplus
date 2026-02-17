/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.mapper;

import java.util.List;
import java.util.Set;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.rulesnfunctions.ViewRuleOrFunction;

public class MapperHelper {

	DNDFrame frame;
	private ViewRuleOrFunction viewApplied;

	public MapperHelper(DNDFrame frame) {
		super();
		this.frame = frame;
	}

	public void showAppliedRule(XGTreeNode node, boolean srcRule) {
		viewApplied = new ViewRuleOrFunction(frame, node, true, srcRule);
		frame.getParentFrame().getDesktopPane().add(
			viewApplied,
			Integer.valueOf(2));
	}

	public void deleteAppliedRule(XGTreeNode node, boolean srcRule) {

		XGMap map = frame.getMap();
		
		if (node==null){
			map.setErrorRule(null);
			return;	
		}

		if (!srcRule) {
			TreePath path = new TreePath(node.getPath());
			MapElement mapElement = map.getMapElement(path.toString());
			mapElement.setRule(new Rule(true));
			checkAndUpdateTargetInvalidPaths(mapElement, true);
		} else {
			XGTreeNode parentNode = (XGTreeNode) node.getParent();
			TreePath parentPath =	new TreePath(parentNode.getPath());
			MapElement me = map.getMapElement(parentPath.toString());
			
			String srcPath = null;
			if (!node.isAssignedValue())
				srcPath = node.getOldParentPath().toString();
			else
				srcPath = node.toString();
				
			MapElementSourcePath mesp = me.getMapElementSrcPath(srcPath);
			mesp.setRule(new Rule(true));
			checkAndUpdateSourceInvalidPaths(me,mesp, true);
		}

		node.setRuleApplied(false);
		
		XGTreeModel model =	(XGTreeModel) frame.getTargetTree().getModel();
		model.nodeChanged(node);

	}

	public void showAppliedFunction(XGTreeNode node, boolean srcFunction) {
		viewApplied = new ViewRuleOrFunction(frame, node, false, srcFunction);
		frame.getParentFrame().getDesktopPane().add(
			viewApplied,
			Integer.valueOf(2));
	}

	public void deleteAppliedFunction(XGTreeNode node, boolean srcFunc) {

		XGMap map = frame.getMap();
		if (!srcFunc) {
			TreePath path = new TreePath(node.getPath());
			MapElement mapElement = map.getMapElement(path.toString());
			mapElement.setFunction(null);
			checkAndUpdateTargetInvalidPaths(mapElement, false);
		} else {
			
			XGTreeNode parentNode = (XGTreeNode) node.getParent();
			TreePath parentPath =	new TreePath(parentNode.getPath());
			MapElement me = map.getMapElement(parentPath.toString());
						
			
			String srcPath = null;
			if (!node.isAssignedValue())
				srcPath = node.getOldParentPath().toString();
			else
				srcPath = node.toString();
			
			MapElementSourcePath mesp =
				me.getMapElementSrcPath(srcPath);
			mesp.setFunction(null);
			checkAndUpdateSourceInvalidPaths(me,mesp, false);
		}

		node.setFunctionApplied(false);
		
		XGTreeModel model =	(XGTreeModel) frame.getTargetTree().getModel();
		model.nodeChanged(node);

	}
	private void checkAndUpdateTargetInvalidPaths(MapElement tgtElement, boolean rule) {

		Set<MapElement> invalidMapElems = frame.getMap().getInvalidMapElems();
		int indicator = rule ? MapNode.INVALID_PATH_IN_RULE : MapNode.INVALID_PATH_IN_FUNCTION;
		for (MapElement mapElement : invalidMapElems) {
			if( mapElement.getTargetPath().equals(tgtElement.getTargetPath())){
				int invIndicator = rule ? mapElement.getRulePathIndicator() : mapElement.getFuncPathIndicator();
				if( invIndicator == indicator ){
					if( rule ) mapElement.setRulePathIndicator(MapNode.VALID_PATH);
					else mapElement.setFuncPathIndicator(MapNode.VALID_PATH);
					if( (mapElement.getPathIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getSrcPathsIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getPrimaryPathIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getFuncPathIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getRulePathIndicator() == MapElement.VALID_PATH )){
						invalidMapElems.remove(mapElement);
					}
				}
				break;
			}
		}
	}
	private void checkAndUpdateSourceInvalidPaths(MapElement tgtElement, MapElementSourcePath srcElement, boolean rule) {

		Set<MapElement> invalidMapElems = frame.getMap().getInvalidMapElems();
		int indicator = rule ? MapNode.INVALID_PATH_IN_RULE : MapNode.INVALID_PATH_IN_FUNCTION;
		for (MapElement mapElement : invalidMapElems) {
			boolean isInvalid = false;
			if( mapElement.getTargetPath().equals(tgtElement.getTargetPath())){
				List<MapElementSourcePath> srcElements = mapElement.getSrcElements();
				for (MapElementSourcePath mapElementSource : srcElements) {
					if( mapElementSource.getSourcePath().equals(srcElement.getSourcePath())){
						int invIndicator = rule ? mapElementSource.getRulePathIndicator() : mapElementSource.getFuncPathIndicator();
						
						if( invIndicator == indicator ){
							if( rule ) mapElementSource.setRulePathIndicator(MapElementSourcePath.VALID_PATH);
							else mapElementSource.setFuncPathIndicator(MapElementSourcePath.VALID_PATH);
						}
					}
					if( (mapElementSource.getPathIndicator() != MapElementSourcePath.VALID_PATH ) ||
							(mapElementSource.getFuncPathIndicator() != MapElementSourcePath.VALID_PATH ) ||
							(mapElementSource.getRulePathIndicator() != MapElementSourcePath.VALID_PATH )){
						isInvalid = true;
					}						
				}
				if( (mapElement.getPathIndicator() == MapElement.VALID_PATH ) &&
						(mapElement.getSrcPathsIndicator() == MapElement.VALID_PATH ) &&
						(mapElement.getPrimaryPathIndicator() == MapElement.VALID_PATH ) &&
						(mapElement.getFuncPathIndicator() == MapElement.VALID_PATH ) &&
						(!isInvalid ) && 
						(mapElement.getRulePathIndicator() == MapElement.VALID_PATH )){
					invalidMapElems.remove(mapElement);
				}
				break;
			}
		}
	}
	public static String fixupPath(XGTreeNode node) { return fixupPath(node, true); }
	public static String fixupPath(XGTreeNode node, boolean removeOcc)
	{
		String path = node.getCompletePath(Constants.TREE_PATH_DELIMTER);
		return MapElement.fixupPath(path, removeOcc);
	}
	
	public static String fixupPath(String p) { return MapElement.fixupPath(p, true); }
}
