/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.mapper;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.tree.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.*;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.utils.IndexHelper;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.exceptions.XGException;

public class OpenMapHelper extends BaseHelper {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private DNDFrame frame;
	private XGApplet xgApplet;

	public OpenMapHelper(DNDFrame frame) {
		super();
		this.frame = frame;
		this.xgApplet = frame.getParentFrame();
	}

	public void openMap(String mapLabel) {
		try {
			XGMap map = null;

			List<String> send = new ArrayList<String>();
			send.add(mapLabel);

			// Request Map from server.
			List list = (List) HttpObjectComm.postObject(xgApplet.getServerURL()
					+ "servlet/OpenMapServlet", send, true, xgApplet.getWaitCursor());

			// Bail if server has a failure.
			if (list == null) {
				// error at server
				// display dialog box & stop processing
				return;
			}

			// Build tree models from RootTypeNode's and
			// add mapping info to the tree models.

			// creating a single tree out of all models
			map = (XGMap) list.get(0);
			List sourcesList = (List) list.get(1);
			List targetsList = (List) list.get(2);

			// Map Lock Check Dialogue boxes

			String usrName = map.getLockUser();
			String mapLock = map.getLockStatus();
			if (usrName == null) {
				if (XGMap.RW_LOCK.equals(mapLock)) {
					// set the lock in xgmap
					map.setLockUser((String) list.get(3));
					buildMap(map, sourcesList, targetsList);
				} else if (XGMap.RO_LOCK.equals(mapLock)) {
					int returnValue = JOptionPane.showOptionDialog(xgApplet, "Map can only be opened in read only mode.Do you wish to continue?", "Map "
							+ mapLabel + " cannot be opened in write mode.", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
					if (returnValue == JOptionPane.NO_OPTION
							|| returnValue == JOptionPane.CLOSED_OPTION) {
						return;
					}
					buildMap(map, sourcesList, targetsList);
				}
			} else {

				if (XGMap.RW_LOCK.equals(mapLock)) {
					Object[] options = { "Write", "Read", "Cancel" };
					int returnValue = JOptionPane.showOptionDialog(xgApplet, "Do you wish to continue?", "Map "
							+ mapLabel + " Already locked by You", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[2]);
					if (returnValue == JOptionPane.CANCEL_OPTION
							|| returnValue == JOptionPane.CLOSED_OPTION) {
						return;
					} else if (returnValue == JOptionPane.YES_OPTION) {
						buildMap(map, sourcesList, targetsList);
					} else if (returnValue == JOptionPane.NO_OPTION) {
						map.setLockStatus(XGMap.RO_LOCK);
						buildMap(map, sourcesList, targetsList);
					}
				} else if (XGMap.RO_LOCK.equalsIgnoreCase(mapLock)
						|| (XGMap.RO_GLOBAL_LOCK.equalsIgnoreCase(mapLock))) {
					int returnValue = JOptionPane.showOptionDialog(xgApplet, "Map will be opened in read only mode.Do you wish to continue?", "Map "
							+ mapLabel + " Already locked by " + usrName, JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
					if (returnValue == JOptionPane.NO_OPTION
							|| returnValue == JOptionPane.CLOSED_OPTION) {
						return;
					}
					buildMap(map, sourcesList, targetsList);
				}
			}
		} catch (Exception e) {
			// e.printStackTrace();
			String errMessage = "Map open failed for map: " + mapLabel
					+ ".  See server log for details.\n" + e.getMessage();
			log.error(errMessage);
			JOptionPane.showMessageDialog(xgApplet, errMessage);
		}
	}

	public void openMapXMLEditor(String mapLabel) {
		try {
			String mapStr = null;

			List<String> send = new ArrayList<String>();
			send.add(mapLabel);
			send.add("XML_ONLY");

			// Request Map from server.
			List list = (List) HttpObjectComm.postObject(xgApplet.getServerURL()
					+ "servlet/OpenMapServlet", send, true, xgApplet.getWaitCursor());

			// Bail if server has a failure.
			if (list == null || list.isEmpty()) {
				// error at server
				// display dialog box & stop processing
				return;
			}
			mapStr = "" + list.get(0);
			displayMapXMLeditor(mapLabel, mapStr);

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	private void displayMapXMLeditor(final String mapLabel, final String mapStr) {
		JScrollPane mapXMLScroll = new JScrollPane();
		final JPanel editorPanel = new JPanel(new BorderLayout());
		JPanel buttonPanel = new JPanel();
		final JTextArea mapXMLTextArea = new JTextArea(mapStr);

		final Container contentPane = frame.getContentPane();

		JButton saveBtn = new JButton("Save");
		saveBtn.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				XGApplet applet = frame.getParentFrame();
				List<String> sendAL = new ArrayList<String>();
				sendAL.add(mapLabel);
				sendAL.add(mapXMLTextArea.getText());
				String msg = "";
				try {
					msg = (String) HttpObjectComm.postObject(applet.getServerURL()
							+ "servlet/SaveMapServlet", sendAL, false, applet.getWaitCursor());
					if (msg != null)
						JOptionPane.showMessageDialog(xgApplet, msg);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(xgApplet, e1.getMessage());
					e1.printStackTrace();
				}
			}

		});
		buttonPanel.add(saveBtn);

		JButton cancelBtn = new JButton("Cancel");
		cancelBtn.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				frame.getMainMenuBar().setVisible(true);
				frame.getMenuButtonsBar().setVisible(true);
				frame.getContentPane().remove(editorPanel);
				frame.setContentPane(contentPane);
			}

		});
		buttonPanel.add(cancelBtn);

		editorPanel.add(buttonPanel, BorderLayout.SOUTH);
		editorPanel.add(mapXMLScroll, BorderLayout.CENTER);
		mapXMLScroll.setViewportView(mapXMLTextArea);
		frame.getMainMenuBar().setVisible(false);
		frame.getMenuButtonsBar().setVisible(false);
		frame.setContentPane(editorPanel);
	}

	private void buildMap(XGMap map, List sourcesList, List targetsList) {

		try {
			XGTreeModel sourceTree = null;
			XGTreeModel targetTree = null;

			long startTime = System.currentTimeMillis();

			// Build the source and destination trees which may
			// comprise of multiple data sources.
			XGTreeNode srcRootNode = new XGTreeNode("Source");
			XGTreeNode trgRootNode = new XGTreeNode("Destination");
			buildActualRoot(map, srcRootNode, sourcesList);
			buildActualRoot(map, trgRootNode, targetsList);
			sourceTree = new XGTreeModel(srcRootNode);
			targetTree = new XGTreeModel(trgRootNode);

			map.setSrcTree(sourceTree);
			map.setTgtTree(targetTree);
			// Set the map annotations on the source and target trees.
			setNodeProperties(map);

			long endTime = System.currentTimeMillis();
			log.info("Map open time: " + (endTime - startTime)/ 1000.0);

			// Open Map on DNDFrame.
			frame.openMap(map, sourceTree, targetTree);
		} catch (Exception e) {
			log.error("Map open failed for map: " + map.getLabel()
					+ ". See server log for details.", e);
		}
	}

	private void buildActualRoot(XGMap map, XGTreeNode root, List l) throws Exception {
		for (Iterator itt = l.iterator(); itt.hasNext();) {
			XGTreeModel model = null;
			Object nextTree = itt.next();

			// If the type is XML, build the XGTreeModel from it.
			if (nextTree instanceof Schema) {
				Schema obj = (Schema) nextTree;
				RootTypeNode rtn = (RootTypeNode) itt.next();
				ValueMutableTreeNode rootValueNode = (rtn).getValueNode(null);
				expandSchemaModel(map.getOccursMap(),rootValueNode);
				SchemaTreeModel schemaTreeModel = new SchemaTreeModel(
						rootValueNode);
				schemaTreeModel.setUserObject(obj);
				rootValueNode.setModel(schemaTreeModel);
				model = schemaTreeModel;
			} else if (nextTree instanceof CopyBookTreeModel) {
				model = (XGTreeModel) nextTree;
				expandCopybookModel(map.getOccursMap(),model);
			} else {
				throw new XGException("Unexpected object type: "
						+ nextTree.getClass().getName()
						+ " in buildActualRoot.");
			}

			XGTreeNode actualRoot = (XGTreeNode) model.getRoot();
			if (model instanceof CopyBookTreeModel) {
				actualRoot = IndexHelper.modifyIndex(actualRoot, root);
				((CopyBookTreeNode) actualRoot).setModel((CopyBookTreeModel) model);
			}
			root.add(actualRoot);
		}
	}
	private void setNodeProperties(XGMap map) throws XGException {
		try {
			Iterator<MapElement> targetElems = map.getMapElems().values().iterator();
			TreePath treepath = null;

			boolean isTrgSchemaType = false;
			boolean isTrgCopybook = false;
			
			XGTreeModel targetTree = map.getTgtTree();
			

			DataSource dtSrc = map.getTrgDataSources().get(0);
			if (dtSrc.getType().equals(DataSource.XML_DOC))
				isTrgSchemaType = true;
			else if (dtSrc.getType().equals(DataSource.COPYBOOK))
				isTrgCopybook = true;


			Map<String, String> updatedMapElms = new HashMap<String, String>();
			// int updCount = 0;
			while (targetElems.hasNext()) {
				MapElement mapElement = targetElems.next();
				
				List<MapElementSourcePath> srcPaths = mapElement.getSrcElements();
				if (srcPaths == null || srcPaths.isEmpty()){
					log.info("Error:: NO Source elements for "+ mapElement.toString());
					map.addInvalidMapElement(mapElement);
					mapElement.setPathIndicator(MapElement.MISSING_SOURCE_PATHS);
					continue;
				}

				String tPath = mapElement.getTargetPath();

				Object obj = targetTree.getTreePathWithOccurs(Constants.TARGET_TREE_ROOT + tPath);

				if (obj == null) {
					// TODO alternative code is complete, delete the following after testing
//					if (isTrgSchemaType) {
//						ValueMutableTreeNode schemaRoot = (ValueMutableTreeNode) ((TreeNode) targetTree.getRoot()).getChildAt(0);
//						SchemaTreeModel schemaModel = (SchemaTreeModel) schemaRoot.getModel();
//						String updatedPath = getUpdatedPath(targetTree, schemaModel, tPath);
//						if (updatedPath != null	&& (!updatedPath.equals(tPath))) {
//
//							updatedMapElms.put(tPath, updatedPath);
//
//							mapElement.setTargetPath(updatedPath);
//							obj = targetTree.getTreePath(Constants.TARGET_TREE_ROOT	+ tPath );
//						} else {
//							updateSchemaModel(targetTree, schemaModel, tPath );
//							obj = targetTree.getTreePath(Constants.TARGET_TREE_ROOT+tPath );
//						}
//					} else if (isTrgCopybook) {
//						updateCopybookModel(false, targetTree, tPath);
//						obj = targetTree.getTreePath(Constants.TARGET_TREE_ROOT	+ tPath);
//					}
//					if (obj == null){
						map.addInvalidMapElement(mapElement);
						mapElement.setPathIndicator(MapElement.INVALID_PATH);
						continue;
						//throw new XGException("could not find matching target path="+ tPath );
//					}
				}

				if (obj instanceof TreePath) {
					treepath = (TreePath) obj;
				} else {
					// multiple treepaths stored in ArrayList due to copybook
					// field occurances. Get first one.
					treepath = (TreePath) ((List) obj).get(0);
				}

				XGTreeNode targetNode = (XGTreeNode) treepath.getLastPathComponent();

				if (targetNode == null) {
					throw new XGException("could not find matching target node");
				}

				boolean isGroupMapElement = setSoureNodeProperties(map, mapElement, targetNode);

				if ((mapElement.getPrimaryPath() != null)
						&& (mapElement.getPrimaryPath().trim().length() != 0)){
					targetNode.setPrimaryPath(mapElement.getPrimaryPath());
					checkPrimaryValidity(map,mapElement);
				}
				else
					targetNode.setPrimaryPath(null);
				targetNode.setOccursSpecificMapping(mapElement.isOccursSpecific());

				if (!isGroupMapElement) {
					targetNode.setDropped(true);

					if (mapElement.getRule() != null && !mapElement.getRule().isDefault()) {
						targetNode.setRuleApplied(true);
					}
					if (mapElement.getFunction() != null) {
						targetNode.setFunctionApplied(true);
					}
					checkRuleFunctionValidity(map,mapElement,mapElement);
				} else {
					if (mapElement.getRule() != null && !mapElement.getRule().isDefault()) {
						targetNode.setRuleApplied(true);
					}
					isGroupMapElement = false;
				}
			}

			Map<String, MapElement> actualMapElems = map.getMapElems();
			Set<String> keys = updatedMapElms.keySet();
			Iterator<String> keyIter = keys.iterator();
			while (keyIter.hasNext()) {
				String actualPath = keyIter.next();
				String updPath = updatedMapElms.get(actualPath);
				MapElement valueElement = actualMapElems.get(actualPath);
				actualMapElems.remove(actualPath);
				actualMapElems.put(updPath, valueElement);
			}
		} catch (XGException e) {
			throw e;
		}
	}

	private void checkRuleFunctionValidity(XGMap map, MapNode mapping, MapElement tgtElement) {
		Rule rule = mapping.getRule();
		checkRuleFunctionValidity(rule, map, mapping, tgtElement,true);
		Function func = mapping.getFunction();
		checkRuleFunctionValidity(func, map, mapping, tgtElement,false);
	}
	private void checkRuleFunctionValidity(RuleFunction ruleFunc, XGMap map, MapNode mapping, MapElement tgtElement,boolean parentIsRule) {
		XGTreeModel sourceTree = map.getSrcTree();		
		if( ruleFunc != null && !ruleFunc.isDefault() ){
			boolean isRule = ruleFunc.getType() == RuleFunction.RULE;
			Set<String> usedPaths = ruleFunc.getUsedPaths();
			for (String path : usedPaths) {
				XGTreeNode node = sourceTree.getNode(fixPath(path));
				
				if( node == null ){
					map.addInvalidMapElement(tgtElement);
					
					if( isRule || parentIsRule ) mapping.setRulePathIndicator(MapNode.INVALID_PATH_IN_RULE);
					else mapping.setFuncPathIndicator(MapNode.INVALID_PATH_IN_FUNCTION);						

					ruleFunc.addInvalidPath(path);
				}
			}
			Map<String, RuleFunction> innerFunctions = ruleFunc.getInnerFunctions();
			for (RuleFunction innerRF : innerFunctions.values()) {
				checkRuleFunctionValidity(innerRF, map, mapping, tgtElement,parentIsRule);
			}
		}		
	}
	private String fixPath(String path) {
		path = XGTreeModel.deleteOccuranceNumber(path);
		path = Constants.SOURCE_TREE_ROOT + path; 
		return path;
	}

	private void checkPrimaryValidity(XGMap map, MapElement mapElement) {
		XGTreeModel sourceTree = map.getSrcTree();
		String primaryPath = mapElement.getPrimaryPath();
		XGTreeNode node = sourceTree.getNode(fixPath(primaryPath));
		if( node == null ){
			map.addInvalidMapElement(mapElement);
			mapElement.setPrimaryPathIndicator(MapElement.INVALID_PRIMARY);
		}
	}

	private void updateCopybookModel(boolean isSource, XGTreeModel mapModel,
			String actualPath) {
		int rootInd = actualPath.indexOf(Constants.TREE_PATH_DELIMTER);
		if (rootInd == -1)
			return;
		String rootPath = actualPath.substring(0, rootInd);
		
		Object rootObj = null;
		String requiredPath = null; 
		if (isSource){
			requiredPath = Constants.SOURCE_TREE_ROOT+actualPath;
			rootObj = mapModel.getTreePathWithOccurs(Constants.SOURCE_TREE_ROOT + rootPath);
		}
		else{
			requiredPath = Constants.TARGET_TREE_ROOT+actualPath;
			rootObj = mapModel.getTreePathWithOccurs(Constants.TARGET_TREE_ROOT + rootPath);
		}
		if (rootObj == null)
			return;
		CopyBookTreeNode root = (CopyBookTreeNode) ((TreePath) rootObj).getLastPathComponent();
		CopyBookTreeModel model = (CopyBookTreeModel) root.getModel();
		model.addOccurencesAsNecessary(requiredPath,mapModel);
	}

	private String getUpdatedPath(XGTreeModel tree,
			SchemaTreeModel schemaModel, String path) {
		// If the path is already present, then just bail.
		Object pathObj = schemaModel.getTreePath(path);
		if (pathObj != null)
			return path;

		String rest = null;
		String current = path;
		int currIndex = -1;
		String retValue = null;
		while (true) {
			// Split the path into two parts:
			// o current - The path from root to the leaf's parent.
			// o rest - The leaf name.
			currIndex = current.lastIndexOf(Constants.TREE_PATH_DELIMTER);
			if (currIndex == -1)
				break;
			current = current.substring(0, currIndex);
			rest = path.substring(current.length() + 1);

			// See if we have the path for the current piece and if so,
			// just return it, otherwise ...
			pathObj = schemaModel.getTreePath(current);
			if (pathObj != null) {
				int restDelimIndex = rest.indexOf(Constants.TREE_PATH_DELIMTER);
				String firstAfterCurrent = (restDelimIndex != -1) ? (rest.substring(0, restDelimIndex))	: rest;
				String remaining = (restDelimIndex != -1) ? (rest.substring(restDelimIndex)) : "";

				// try with a occurence
				if( ! firstAfterCurrent.endsWith(")") ){
					String firstAfterCurrentOccr = current + Constants.TREE_PATH_DELIMTER	+ firstAfterCurrent + "(0)";
					pathObj = schemaModel.getTreePath(firstAfterCurrentOccr);
					if( pathObj != null ){
						retValue = getUpdatedPath(tree, schemaModel, firstAfterCurrentOccr + remaining);
						if (retValue != null)
							break;
					}
					else break; // ALL ATTEMPTS FAILED...BAD PATH
				}
				else if (firstAfterCurrent.endsWith(")")) {
					String indStr = firstAfterCurrent.substring(firstAfterCurrent.indexOf("(") + 1, firstAfterCurrent.indexOf(")"));
					int num = Integer.parseInt(indStr);
					if( num == 0 ){
						// PROBLEM : Element not in the tree
						break;
					}

					updateSchemaModel(tree, schemaModel, current + Constants.TREE_PATH_DELIMTER	+ firstAfterCurrent);
					retValue = getUpdatedPath(tree, schemaModel, current
							+ Constants.TREE_PATH_DELIMTER + firstAfterCurrent + remaining);
					if (retValue != null)
						break;
				} else {
					log.info("UNHANDLED:" + firstAfterCurrent);
				}
			}
		}

		return retValue;
	}

	private boolean setSoureNodeProperties(XGMap map, MapElement mapElement, XGTreeNode targetNode) throws XGException {
		
		TreePath treepath;
		Object obj;
		boolean isGroupMapElement = false;

		List<MapElementSourcePath> srcPaths = mapElement.getSrcElements();

		XGTreeModel targetTree = map.getTgtTree();
		XGTreeModel sourceTree = map.getSrcTree();

		for (int i = 0; i < srcPaths.size(); i++) {
			MapElementSourcePath srcPath = srcPaths.get(i);
			checkRuleFunctionValidity(map, srcPath, mapElement);

			if (srcPath.getType().equals(MapElementSourcePath.GROUP)) {
				isGroupMapElement = true;
				break;
			}

			boolean ruleApplied = false;
			boolean funcApplied = false;

			if (srcPath.getRule() != null && !srcPath.getRule().isDefault())
				ruleApplied = true;

			if (srcPath.getFunction() != null)
				funcApplied = true;

			if (srcPath.isConstant()) {

				XGTreeNode droppedNode = new XGTreeNode(srcPath.getSourcePath());
				droppedNode.setNodeValue(new XGObject(srcPath.getSourcePath()));
				droppedNode.setDraggedNdropped(true);
				droppedNode.setAssignedValue(true);

				if (ruleApplied)
					droppedNode.setRuleApplied(true);
				if (funcApplied)
					droppedNode.setFunctionApplied(true);

				targetNode.add(droppedNode);
				targetTree.addMappedPath(new TreePath(targetTree.getPathToRoot(droppedNode)));

			} else {

				String sPath = srcPath.getSourcePath();

				// get the source Node
				obj = sourceTree.getTreePathWithOccurs(Constants.SOURCE_TREE_ROOT + sPath);
				if (obj == null) {
					// TODO alternative code is complete, delete the following after testing
					// TRY FIXING THE PATH
//					obj = getNodeByFixingPath(map, srcPath);
//					// STILL NOT FOUND ??? ADD TO INVALID LIST AND CONTINUE
//					if (obj == null){
						map.addInvalidMapElement(mapElement);
						mapElement.setSrcPathsIndicator(MapElement.HAS_INVALID_SRC_PATHS);
						srcPath.setPathIndicator(MapElementSourcePath.INVALID_PATH);
						continue;
//					}
				}

				if (obj instanceof TreePath) {
					treepath = (TreePath) obj;
				} else {
					// multiple treepaths stored in ArrayList due to copybook
					// field occurances. Get first one.
					treepath = (TreePath) ((List) obj).get(0);
				}

				XGTreeNode sourceNode = (XGTreeNode) treepath.getLastPathComponent();
				if (sourceNode == null) {
					throw new XGException("could not find matching source node");
				}
				sourceTree.addMappedSourcePath(new TreePath(
						sourceTree.getPathToRoot(sourceNode)));

				// create the dropped node by cloning the source node & add it
				// to the target node as a child
				XGTreeNode droppedNode = (XGTreeNode) sourceNode.clone();
				droppedNode.setOldParentPath(new TreePath(sourceNode.getPath()));
				droppedNode.setDraggedNdropped(true);
				if (ruleApplied)
					droppedNode.setRuleApplied(true);
				if (funcApplied)
					droppedNode.setFunctionApplied(true);

				// remove if any attribute nodes
				droppedNode.removeAllChildren();

				targetNode.add(droppedNode);

				// set the properties on the sourceNode
				sourceNode.setDragged(true);
				sourceNode.incrementDragCount();

				targetTree.addMappedPath(new TreePath(
						targetTree.getPathToRoot(droppedNode)));
			}

		} // end for loop on srcPaths
		
		return isGroupMapElement;
	}

	private Object getNodeByFixingPath(XGMap map, MapElementSourcePath sourcePath) {
		boolean isSchemaType = false;

		DataSource dsSrc = map.getSrcDataSources().get(0);
		if (dsSrc.getType().equals(DataSource.XML_DOC))
			isSchemaType = true;
		XGTreeModel sourceTree = map.getSrcTree();

		if (isSchemaType) {
			ValueMutableTreeNode schemaRoot = (ValueMutableTreeNode) ((TreeNode) sourceTree.getRoot()).getChildAt(0);
			SchemaTreeModel schemaModel = (SchemaTreeModel) schemaRoot.getModel();
			String updatedPath = getUpdatedPath(sourceTree, schemaModel, sourcePath.getSourcePath());
			if (updatedPath != null
					&& (!updatedPath.equals(sourcePath.getSourcePath()))) {
				sourcePath.setSourcePath(updatedPath);
			} else {
				updateSchemaModel(sourceTree, schemaModel, sourcePath.getSourcePath());
			}
			return sourceTree.getTreePathWithOccurs(Constants.SOURCE_TREE_ROOT	+ sourcePath.getSourcePath());
		}
		return null;
	}

	private void updateSchemaModel(XGTreeModel tree, SchemaTreeModel model,
			String path) {
		Object pathObj;
		String rest = null;
		String current = path;
		int currIndex = -1;
		while (true) {
			currIndex = current.lastIndexOf(Constants.TREE_PATH_DELIMTER);
			if (currIndex == -1)
				break;
			current = current.substring(0, currIndex);
			rest = path.substring(current.length() + 1);

			pathObj = model.getTreePath(current);
			if (pathObj != null) {
				buildRestOfTheChain(tree, model, pathObj, rest, current);
				// tree.setAllPaths(null);
				break;
			}
		}
	}

	private void buildRestOfTheChain(XGTreeModel tree, SchemaTreeModel model,
			Object pathObj, String chain, String currentPath) {
		// build rest
		int index = chain.indexOf(Constants.TREE_PATH_DELIMTER);
		String firstNodePath = null;
		if (index == -1) {
			if (chain.trim().length() == 0)
				return;
			firstNodePath = chain.trim();
		} else
			firstNodePath = chain.substring(0, index);

		if (firstNodePath.endsWith(")")) {
			String indStr = firstNodePath.substring(firstNodePath.indexOf("(") + 1, firstNodePath.indexOf(")"));
			int num = Integer.parseInt(indStr);
			int inc = 1;
			String nextPath = currentPath + Constants.TREE_PATH_DELIMTER
					+ firstNodePath.substring(0, firstNodePath.indexOf("("))
					+ "(" + (num - inc) + ")";
			Object temp = model.getTreePath(nextPath);
			while (temp == null && num != 0) {
				inc++;
				nextPath = currentPath
						+ Constants.TREE_PATH_DELIMTER
						+ firstNodePath.substring(0, firstNodePath.indexOf("("))
						+ "(" + (num - inc) + ")";
				temp = model.getTreePath(nextPath);
			}
			if (temp == null) {
				// System.out.println("BUG");
			} else {
				TreePath tp = (TreePath) temp;
				log.info("Adding " + inc + " siblings for " + firstNodePath);
				List<TreePath> newPaths = model.replicateAndAddOccuringNode((ValueMutableTreeNode) tp.getLastPathComponent(), inc);
				Iterator<TreePath> newPathIter = newPaths.iterator();
				while (newPathIter.hasNext()) {
					TreePath newPath = (TreePath) newPathIter.next();
					tree.updateStoredPaths(newPath, true);
				}

				String compPath = currentPath + Constants.TREE_PATH_DELIMTER + chain;
				if (model.getTreePath(compPath) == null)
					updateSchemaModel(tree, model, compPath);
			}
		} 
		else {
			int num = 0;
			int inc = 1;

			String nextPath = currentPath + Constants.TREE_PATH_DELIMTER + firstNodePath + "(0)";
			Object temp = model.getTreePath(nextPath);
			while (temp == null && num != 0) {
				inc++;
				nextPath = currentPath
						+ Constants.TREE_PATH_DELIMTER
						+ firstNodePath.substring(0, firstNodePath.indexOf("("))
						+ "(" + (num - inc) + ")";
				temp = model.getTreePath(nextPath);
			}
			if (temp == null) {
				// System.out.println("BUG");
			} else {
				TreePath tp = (TreePath) temp;
				log.info("Adding " + inc + " siblings for " + firstNodePath);
				model.replicateAndAddOccuringNode((ValueMutableTreeNode) tp.getLastPathComponent(), inc);

				String compPath = currentPath + Constants.TREE_PATH_DELIMTER + chain;
				if (model.getTreePath(compPath) == null)
					updateSchemaModel(tree, model, compPath);
			}
		}
	}
}
