package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.util.ArrayList;
import java.util.List;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;

public class RuleFunctionUtil {

	private RuleFunctionUtil() {
		super();
	}

	public static  void createMapElement(
		XGMap map,
		XGTreeNode dropNode,
		RuleFunction obj,
		boolean rule)
		throws Exception {
		
		String path = new TreePath(dropNode.getPath()).toString();
		MapElement me = map.getMapElement(path);

		if (me == null){
			me = new MapElement(path);
			map.addMapElement(me);
		}

		if (!rule) {
			me.setFunction((Function) obj);
			dropNode.setFunctionApplied(true);
		} else {
			me.setRule((Rule) obj);
			dropNode.setRuleApplied(true);
		}
		
		//bug fix 10/27/2003
		checkGroupMapping(map, path);
	}

	public static void checkGroupMapping(XGMap map, String path) {
		String parentGroup = Utils.getParentGroup(MapElement.parseTreePath(path));
		if (parentGroup.trim().length()>0)
			RuleFunctionUtil.createGroupMapElement(parentGroup,map);
	}
	
		
	public static void createGroupMapElement(String target,XGMap map) {
	
		MapElement me = map.getMapElement(target);
		
		if (me==null){
			me = new MapElement(target);
			map.addMapElement(me);
		}
		
		if (me.getSrcElements().isEmpty())
		{
			MapElementSourcePath mesp = new MapElementSourcePath();
			mesp.setSourcePath("GROUP");
			mesp.setType(MapElementSourcePath.GROUP);
			List<MapElementSourcePath> list = new ArrayList<MapElementSourcePath>();
			list.add(mesp);
			me.setSrcElements(list);
		}
	}

	public static  void createMapElementSourcePath(
		XGMap map,
		XGTreeNode droppedSrcNode,
		RuleFunction obj,
		boolean rule)
		throws Exception {


		XGTreeNode parentNode = (XGTreeNode) droppedSrcNode.getParent();

		String path = new TreePath(parentNode.getPath()).toString();

		MapElement me = map.getMapElement(path);

		if (me == null) {
			me = new MapElement(path);
			map.addMapElement(me);
		}

		String srcPath = null;

		if (droppedSrcNode.isAssignedValue())
			srcPath = droppedSrcNode.toString();
		else
			srcPath = droppedSrcNode.getOldParentPath().toString();

		MapElementSourcePath mesp = me.getMapElementSrcPath(srcPath);

		if (mesp == null) {
			mesp = new MapElementSourcePath();
			mesp.setSourcePath(srcPath);
			if (!droppedSrcNode.isAssignedValue())
				mesp.setType(MapElementSourcePath.PATH);
			else
				mesp.setType(MapElementSourcePath.CONSTANT_VALUE);
				
			me.addMapElementSrcPath(mesp);
		}

		if (!rule) {
			mesp.setFunction((Function) obj);
			droppedSrcNode.setFunctionApplied(true);
		} else {
			mesp.setRule((Rule) obj);
			droppedSrcNode.setRuleApplied(true);
		}
		//bug fix 10/27/2003
		checkGroupMapping(map, path);
	}
}
