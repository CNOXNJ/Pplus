/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.mapper;

import java.util.Enumeration;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

public class BaseHelper {

	public BaseHelper() {
		super();
	}

	protected void expandCopybookModel(Map<String, Integer> occursMap, XGTreeModel model) {
		CopyBookTreeModel cModel = (CopyBookTreeModel) model;
		
		Map<String, Integer> sortedMap = new TreeMap<String, Integer>(occursMap);
		Set<String> keySet = sortedMap.keySet();
		for (String key : keySet) {
			CopyBookTreeNode rootNode = (CopyBookTreeNode) model.getRoot();
			if( !key.startsWith(rootNode.toString()))
					continue;
			Integer occurs = sortedMap.get(key);
			if( occurs.intValue() == 1)
				continue;
			CopyBookTreeNode matchingNode = (CopyBookTreeNode) getMatchingNode(rootNode, key+"(001)");
			if (matchingNode == null)
				continue;
			rootNode.setModel(cModel);
			matchingNode.addAdditionalSiblings(occurs.intValue()-1);
		}
	}

	protected void expandSchemaModel(Map<String, Integer> occursMap, ValueMutableTreeNode rootValueNode)
			throws Exception {
				Map<String, Integer> sortedMap = new TreeMap<String, Integer>(occursMap);
				Set<String> keySet = sortedMap.keySet();
				for (String key : keySet) {
					if( !key.startsWith(rootValueNode.toString()))
							continue;
					ValueMutableTreeNode matchingNode = (ValueMutableTreeNode) getMatchingNode(rootValueNode, key+"(0)");
					if( matchingNode == null ) continue;
					Integer occurs = sortedMap.get(key);
					replicateAndAddOccuringNode(matchingNode, occurs.intValue());
				}
			}

	public void replicateAndAddOccuringNode(ValueMutableTreeNode node, int count) {
		for (int i = 0; i < count; i++) {
			ValueMutableTreeNode parent = (ValueMutableTreeNode) node.getParent();
			try {
				ValueMutableTreeNode clonedNode = parent.clone(node, false);
				clonedNode.resetSubTree();
				clonedNode.setOccrIndex(i+1);
				parent.addChild(clonedNode, (node.getIndex() + clonedNode.getOccrIndex()) - node.getOccrIndex());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public XGTreeNode getMatchingNode(XGTreeNode root, String sourceNodePath) {
	
		int i = 0;
		for (Enumeration<XGTreeNode> enumeration = root.breadthFirstEnumeration(); enumeration.hasMoreElements();) {
			XGTreeNode nextTargetNode = enumeration.nextElement();
			if( i++ == 0) continue;
	
			TreePath path = new TreePath(nextTargetNode.getPath());
			String pathFromRoot = MapElement.parseTreePath(path.toString());
				
			if( pathFromRoot == null ) continue;
			if( pathFromRoot.equals(sourceNodePath) )
				return nextTargetNode;
			if( sourceNodePath.startsWith(pathFromRoot))
				return getMatchingNode(nextTargetNode, sourceNodePath);
			// FOR SCHEMA NODES
			if( pathFromRoot.endsWith("(0)") ){
				
				String tPath = pathFromRoot.substring(0,pathFromRoot.lastIndexOf("(0)"));
				if( sourceNodePath.startsWith(tPath+Constants.TREE_PATH_DELIMTER)){
					String updatedSrcPath = sourceNodePath.replace(tPath, pathFromRoot);
					return getMatchingNode(nextTargetNode, updatedSrcPath);
				}
			}
		}
		return null;
	}

}