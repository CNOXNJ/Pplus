/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.mapper;

import java.util.*;

import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.rulesnfunctions.RuleFunctionUtil;
import com.csc.fsg.life.xg.utils.Converter;

public class SaveMap {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private DNDFrame frame;

	public SaveMap(DNDFrame frame) {
		this.frame = frame;
	}

	public String saveMap(boolean saveAs) throws Exception {
		DNDFrameMapManager mapManager = frame.getMapManager();

		XGMap map = mapManager.getMap();

		if (!mapManager.isFirstSave())
			mapManager.setIsOpenMap(true);
		else
			mapManager.setFirstSave(false);

		if (mapManager.isOpenMap() && saveAs)
			map.setNew();

		if (mapManager.isOpenMap() && !saveAs)
			map.setUpdated();

		map.setLabel(mapManager.getMapName());

		String vRoot = getActualPath(mapManager.getVirtualRoot());

		map.setVirtualRoot(vRoot);

		mapManager.setVirtualRoot(vRoot);

		map.setUnlockMap(mapManager.getUnlockMap());
		map.setSrcDataSources(frame.getSelectionPanel().getSrcDataList());
		map.setTrgDataSources(frame.getSelectionPanel().getTrgDataList());

		// ArrayList trgPaths = new ArrayList();// 09/16
		// ArrayList droppedNodes = getAllDroppedNodes(trgPaths);
		List<XGTreeNode> droppedNodes = getAllDroppedNodes();

		addMapElements(droppedNodes);
		
		String validity = validateMappings(droppedNodes);

		if (!validity.equals("VALID"))
			return validity;


//		Utils.printMap(map);

		// map.setTargetPaths(trgPaths);
		return sendToServer(map);
	}

	private void addMapElements(List<XGTreeNode> allDroppedNodes) {

		XGMap map = frame.getMap();
		
		for (XGTreeNode dropNode : allDroppedNodes) {

			TreePath path = new TreePath(dropNode.getPath());

			RuleFunctionUtil.checkGroupMapping(map, path.toString());
			if (!dropNode.isDropped()) {
				// allDroppedNodes list contains dropped nodes as well as
				// the nodes with just the primary and/or filter rule applied.
				// these nodes should be stored as group mappings
				RuleFunctionUtil.createGroupMapElement(path.toString(), map);
			}

			MapElement me = map.getMapElement(path.toString());
			if (me == null) {
				me = new MapElement(path.toString());
				map.addMapElement(me);
			}

			List<MapElementSourcePath> srcElementList = me.getSrcElements();

			if (srcElementList.isEmpty() && dropNode.isDropped()) {
				TreePath srcPath = null;

				for (int j = 0; j < dropNode.getChildCount(); j++) {
					MapElementSourcePath mesp = new MapElementSourcePath();

					XGTreeNode childNode = (XGTreeNode) dropNode.getChildAt(j);

					if (childNode.isAttribute())
						continue;

					if (!childNode.isAssignedValue()) {
						srcPath = childNode.getOldParentPath();
						mesp.setSourcePath(srcPath.toString());
						mesp.setType(MapElementSourcePath.PATH);
					} else {
						mesp.setSourcePath(childNode.toString());
						mesp.setType(MapElementSourcePath.CONSTANT_VALUE);
					}
					srcElementList.add(mesp);
				}

				me.setSrcElements(srcElementList);
			}

			me.setOccursSpecific(dropNode.isOccursSpecificMapping());
			me.setPrimaryPath(dropNode.getPrimaryPath());

		}

	}

	private String sendToServer(XGMap map) throws Exception {

		XGApplet applet = frame.getParentFrame();
		String msg = (String) HttpObjectComm.postObject(
		// applet.getServerURL() + ServletCalls.SAVEMAP_SERVLET,
		applet.getServerURL() + "servlet/SaveMapServlet", map, false, applet.getWaitCursor());

		// log.info("Response from Server.."+msg);
		return msg;
	}

	// private ArrayList getAllDroppedNodes(ArrayList trgPaths) {
	private List<XGTreeNode> getAllDroppedNodes() {

		List<XGTreeNode> list = new ArrayList<XGTreeNode>();
		XGTreeModel model = (XGTreeModel) frame.getTargetTree().getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();
		Enumeration enumr = root.breadthFirstEnumeration();

		XGTreeNode node = null;

		while (enumr.hasMoreElements()) {
			node = (XGTreeNode) enumr.nextElement();
			if (node.isDropped()
					|| node.isOccursSpecificMapping()
					|| (node.getPrimaryPath() != null && !node.getPrimaryPath().trim().equals(""))
					|| node.isFilterRuleApplied()) {
				list.add(node);
				// TreePath tPath = new TreePath(node.getPath());
				// trgPaths.add(tPath);
			}
		}
		return list;
	}

	private String validateMappings(List<XGTreeNode> list) {
		XGMap map = frame.getMap();

		List<XGTreeNode> removedInvalidNodes = new ArrayList<XGTreeNode>();
		for (XGTreeNode dropNode : list) {

			if (!dropNode.isDropped())
				continue;

			TreePath path = new TreePath(dropNode.getPath());

			String errmsg = "Message::Apply function on " + path
					+ "\n or Rule on each child";

			MapElement me = map.getMapElement(path.toString());

			int childCount = dropNode.getChildCount();
			int attrCount = dropNode.getAttrCount();

			if ((childCount - attrCount) > 1) {
				if (me == null) {
					log.info("MapElement not found in XGMap:" + path);
					return errmsg;
				}

				if (me.getFunction() == null) {
					boolean valid = true;

					List<MapElementSourcePath> srcList = me.getSrcElements();

					if (srcList.size() != dropNode.getChildCount()) {
						log.info("Source Elem Count <> Dropped node count:");
						log.info("Target Elem:" + me.getTargetPath());
						return errmsg;
					}
					for (MapElementSourcePath mesp : srcList) {
						if (mesp.getRule().isDefault()) {
							log.info("Rule required on:"
									+ mesp.getSourcePath() + "under Target:"
									+ me.getTargetPath());
							valid = false;
						}
					}

					if (!valid)
						return errmsg;

				}
			}
			else{
				if( me == null ){
					// IGNORED node in the Invalid List
					removedInvalidNodes.add(dropNode);
				}
			}
		}
		list.removeAll(removedInvalidNodes);
		return "VALID";
	}

	private String getActualPath(String virtual) {
		// log.info("The Virtual root coming in is "+virtual);
		// if it is a open map then the virtualroot is already set
		if (frame.isOpenMap())
			return virtual;

		// if new map then find the complete path of the selected
		// virtual root

		if ((virtual == null) || virtual.trim().length() == 0)
			return virtual;

		try {
			XGTreeModel model = (XGTreeModel) frame.getSourceTree().getModel();
			List<XGTreeNode> possibleValues = model.findAll(virtual.trim(), (XGTreeNode) model.getRoot(), false, false, false);

			if (possibleValues.size() > 1)
				log.warn("WARNING:: The selected virtual root occurs morethan once :"
						+ virtual);

			XGTreeNode vRoot = null;
			
			for (XGTreeNode element : possibleValues) {
				String elemValue = element.toString().trim();
				elemValue = XGTreeModel.deleteOccuranceNumber(elemValue);
				if (elemValue.equalsIgnoreCase(virtual.trim())) {
					vRoot = element;
					break;
				}
			}

			if (vRoot == null) {
				log.error("ERROR The selected virtual root not found in the tree :"
						+ virtual);
			} else {
				virtual = vRoot.getCompletePath(Constants.TREE_PATH_DELIMTER);
				virtual = Converter.removeString(virtual, "Source/");
			}
		} catch (Exception ex) {
			log.error("", ex);
		}

		log.info("The Virtual root going out  is " + virtual);
		return virtual;
	}
}
