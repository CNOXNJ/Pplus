package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Map;
import java.util.TreeMap;

import javax.faces.FacesException;

import org.richfaces.model.TreeNode;
import org.richfaces.model.TreeNodeImpl;

import com.csc.fsg.life.webapp.util.FacesUtils;

public class SimpleTreeBean {

	private TreeNode<AuthorityNodeData> rootNode = null;

	private String nodeTitle;

	private void addNodes(String path, TreeNode<AuthorityNodeData> node, Map<String, AuthorityNodeData> treeMap) {

		boolean end = false;

		int counter = 1;

		while (!end) {

			String key = path != null ? path + '.' + counter : String
					.valueOf(counter);
			
			AuthorityNodeData value = treeMap.get(key);

			if (value != null) {

				TreeNode<AuthorityNodeData> nodeImpl = new TreeNodeImpl<AuthorityNodeData>();

				nodeImpl.setData(value);

				node.addChild(new Integer(counter), nodeImpl);

				addNodes(key, nodeImpl, treeMap);

				counter++;

			} else {

				end = true;

			}

		}

	}

	private void loadTree() {


		try {
			
			Map <String, AuthorityNodeData>nodeTree = (TreeMap<String, AuthorityNodeData>)FacesUtils.getSessionAttribute("licMap");

			rootNode = new TreeNodeImpl<AuthorityNodeData>();

			addNodes(null, rootNode, nodeTree);

		} catch (Exception e) {

			throw new FacesException(e.getMessage(), e);

		}
	}

	public TreeNode<AuthorityNodeData> getTreeNode() {

		if (rootNode == null) {

			loadTree();

		}

		return rootNode;

	}

	public String getNodeTitle() {

		return nodeTitle;

	}

	public void setNodeTitle(String nodeTitle) {

		this.nodeTitle = nodeTitle;

	}	
}
