/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.remapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.communication.XgHttpCommException;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.dbtable.Remapping;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.remapper.RemapResults;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.RootTypeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.mapper.BaseHelper;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

/**
 * Helper class to open/save a remapping.
 */
public class RemapHelper extends BaseHelper {

	private DNDFrame frame;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private Map<String, String> extnsToRemove = new HashMap<String, String>();
	private Map<String, String> extnsToKeep = new HashMap<String, String>();
	private RemapResults resultObject = null;

	public static final String TREE_PATH_DELIMTER = "/";
	// COLLECTION STORES ALL THE PATHS USED IN ALL THE MAPS WHERE THE DATASOURCE
	// PICKED IN THIS
	// INSTANCE OF REMAPPER IS USED
	private TreeMap<String, XGTreeNode> usedPathsCollection = new TreeMap<String, XGTreeNode>(Collections.reverseOrder());
	// NON-CONFLICTING NODES ARE STORE IN THIS COLLECTION
	private List<XGTreeNode> foundMatches = new ArrayList<XGTreeNode>();
	private ProgressBarFrame progressBarFrame;

	public RemapHelper(DNDFrame frame,ProgressBarFrame progressBarFrame) {
		this.frame = frame;
		this.progressBarFrame = progressBarFrame;
	}
	public RemapHelper(ProgressBarFrame progressBarFrame) {
		this.progressBarFrame = progressBarFrame;
	}
	/**
	 * Opens a remapping.
	 * 
	 * @param remapTypeParam
	 */
	public RemapResults openNew(final Object source, final Object target) {
		try {
			List<Object> send = new ArrayList<Object>();
			send.add("NEW");
			send.add(source);
			send.add(target);
			updateProgress("Request sent to Server", 5);
			List<Object> list = callServer(send);
			updateProgress("Response obtained from Server", 25);
			processResults(list);
			return resultObject;
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(frame, e.getMessage());
			frame.closeRemap();
		}
		return null;
	}

	public RemapResults openExisting(final String remapKey) {
		try {
			List<Object> send = new ArrayList<Object>();
			send.add("OPEN");
			send.add(remapKey);

			updateProgress("Request sent to Server", 5);
			List<Object> list = callServer(send);
			updateProgress("Response obtained from Server", 25);
			list.add(remapKey);
			processResults(list);
			return resultObject;
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(frame, e.getMessage());
			frame.closeRemap();
		}
		return null;
	}

	private List<Object> callServer(List<Object> requestParamsList) throws XgHttpCommException, Exception {
		// Request Map from server.
		XGApplet applet = frame.getParentFrame();
		List<Object> list = (List<Object>) HttpObjectComm.postObject(applet.getServerURL() + "servlet/RemapServlet", requestParamsList,
				true, applet.getWaitCursor());
		// Bail if server has a failure.
		if (list == null)
			throw new Exception("Server Exception: No Response");
		resultObject = new RemapResults();
		resultObject.setUserId(frame.getParentFrame().getUser());
		return list;
	}

	private void processResults(List<Object> list) throws Exception {

		// Add the user objects to frame.
		ITreeModelUserObject remapSource = (ITreeModelUserObject) list.get(0);
		ITreeModelUserObject remapTarget = (ITreeModelUserObject) list.get(1);
		frame.addRemapSources(remapSource, remapTarget);
		resultObject.setSource(remapSource);
		resultObject.setTarget(remapTarget);
		// Extract remapping data.
		List<RemapUsedPath> usedPaths = (List<RemapUsedPath>) list.get(4);
		String remappingBuf = (String) list.get(5);
		String remapKey = (String) list.get(6);
		resultObject.setRemapKey(remapKey);
		Map<String, Integer> occursMap = buildOccursMap(usedPaths, remappingBuf);
		updateProgress("Identified required occurences count", 30);

		updateProgress("Building source tree.",30);
		XGTreeModel sourceTree = buildTree(list.get(2), occursMap);
		updateProgress("Building target tree ",35);
		XGTreeModel targetTree = buildTree(list.get(3), occursMap);

		XGTreeNode sourceRoot = (XGTreeNode) sourceTree.getRoot();
		XGTreeNode targetRoot = (XGTreeNode) targetTree.getRoot();

		// Build trees with base roots.
		XGTreeNode srcRootNode = new XGTreeNode("Source");
		XGTreeNode trgRootNode = new XGTreeNode("Destination");
		XGTreeModel fullSourceTree = new XGTreeModel(srcRootNode);
		XGTreeModel fullTargetTree = new XGTreeModel(trgRootNode);

		// TIME INTENSIVE TASK
		setRemapInfo(sourceTree, targetTree, usedPaths, remappingBuf, fullSourceTree, fullTargetTree);

		// Add source/destination roots.
		srcRootNode.add(sourceRoot);
		trgRootNode.add(targetRoot);

		// Open Map on DNDFrame.
		frame.setRemapKey(remapKey);
		updateProgress("Processing results is complete, starting the display...", 95);
		frame.remap(fullSourceTree, fullTargetTree);
	}

	private void setRemapInfo(XGTreeModel sourceTree, XGTreeModel targetTree, List<RemapUsedPath> usedPaths, String remappingBuf,
			XGTreeModel fullSourceTree, XGTreeModel fullTargetTree) throws XGException {
		// Build path collection in source and target tree.
		// Pass TRUE b/c we do care about occurance numbers in remapping
		updateProgress("Initializing source & target tree paths.",40);
		sourceTree.getAllPathsWithOccurs();
		targetTree.getAllPathsWithOccurs();
		sourceTree.getAllPathsWithNoOccurs();
		targetTree.getAllPathsWithNoOccurs();
		updateProgress("Initialized source & target tree paths.",45);
		
		// Apply used-in-map data.
		applyUsedInMap(usedPaths, sourceTree);
		updateProgress("Marked the fields used in map(s).",50);

		// Mark all source items that don't appear in the target (new)
		// version.
		markRemappings(fullSourceTree, fullTargetTree, sourceTree, targetTree);
		updateProgress("Marked fields, to be remapped.",60);

		// Apply all existing remapping data.
		if ((remappingBuf != null) && (remappingBuf.trim().length() > 0)){
			applyRemappings(remappingBuf, sourceTree, fullSourceTree, targetTree, fullTargetTree);
			updateProgress("Marked user applied remappings.",75);
		}

		if ((sourceTree instanceof SchemaTreeModel) && (targetTree instanceof SchemaTreeModel)) {
			updatePossibleMatchesForSchemaTrees(sourceTree, targetTree);
			resultObject.setExtnsToKeep(extnsToKeep);
			resultObject.setExtnsToRemove(extnsToRemove);
			log.info(resultObject.toString());
		} else
			updatePossibleMatchesForNonSchemaTrees(sourceTree, targetTree);
		updateProgress("Identified potential matches for conflicts.", 85);
	}

	private void updateProgress(String status, int intVal) {
		if( progressBarFrame != null )
			progressBarFrame.setCurrentStatus(status,intVal);
	}

	// FIND ALL THE MATCHES(EXACT LABEL MATCH) & FILTER THEM BY NAVIGATING THE
	// PARENT CHAIN AND
	// SET THE FILTERED MATCHES TO THE 'CONFLICT' NODE. FILTERED MATCHES ON THIS
	// NODE WILL BE USED
	// WHEN THE USER CHOOSES THE 'AUTO' RE-MAP OPTION.
	private void updatePossibleMatchesForNonSchemaTrees(XGTreeModel sourceTree, XGTreeModel targetTree) throws XGException {
		Iterator<String> usedPathsIter = usedPathsCollection.keySet().iterator();
		Map<String, List<XGTreeNode>> matchesCache = new HashMap<String, List<XGTreeNode>>();
		while (usedPathsIter.hasNext()) {
			String strPath = usedPathsIter.next();
			XGTreeNode srcNode = usedPathsCollection.get(strPath);
			if (!foundMatches.contains(srcNode)) {
				List<XGTreeNode> matches = null;
				String srcNodeName = srcNode.toString();
				matches = matchesCache.get(srcNodeName);
				if (matches == null) {
					matches = targetTree.findAll(srcNodeName, (XGTreeNode) targetTree.getRoot(), false, true, true);
					matchesCache.put(srcNodeName, matches);
				}
				List<XGTreeNode> filteredMatches = null;
				if (matches.size() > 1) {
					filteredMatches = new ArrayList<XGTreeNode>();
					filteredMatches.addAll(matches);
					filterMatches(filteredMatches, strPath, srcNode);
				} else{
					filteredMatches = matches;
					if( matches.isEmpty() ) resultObject.addUnresolvableConflict(srcNode);
				}
				srcNode.setPossibleMatches(filteredMatches);
				if( !filteredMatches.isEmpty() )
					resultObject.addPotentialMatches(srcNode,filteredMatches);
			}
//			else resultObject.addUnresolvableConflict(srcNode);
		}
	}

	private void updatePossibleMatchesForSchemaTrees(XGTreeModel sourceTree, XGTreeModel targetTree) throws XGException {
		Iterator<String> usedPathsIter = usedPathsCollection.keySet().iterator();
		while (usedPathsIter.hasNext()) {
			String srcCompletePath = usedPathsIter.next();
			ValueMutableTreeNode srcNode = (ValueMutableTreeNode) usedPathsCollection.get(srcCompletePath);
			String correctSrcPath = srcNode.getCompletePath(true);
			if (!foundMatches.contains(srcNode)) {
				if (correctSrcPath.indexOf("OLifEExtension") != -1) {
					correctSrcPath = removeOlifeExtnFromPath(correctSrcPath);
					Object tgtPathWithOccurs = targetTree.getTreePathWithOccurs(correctSrcPath);
					if (tgtPathWithOccurs != null) {
						updateNode(correctSrcPath, srcNode, tgtPathWithOccurs);
						extnsToRemove.put(replaceOccursIndex(correctSrcPath), replaceOccursIndex(srcCompletePath));
						continue;
					} else{
						extnsToKeep.put(replaceOccursIndex(correctSrcPath), replaceOccursIndex(srcCompletePath));
						resultObject.addUnresolvableConflict(srcNode);
					}
				}
				else resultObject.addUnresolvableConflict(srcNode);
			}
		}
	}

	private String removeOlifeExtnFromPath(String srcCompletePath) {
		int olifeIndex = srcCompletePath.indexOf("OLifEExtension");
		String olifeParentPath = srcCompletePath.substring(0, olifeIndex);
		String olifeChildPath = srcCompletePath.substring(olifeIndex + 1);
		int delimIndex = olifeChildPath.indexOf(Constants.TREE_PATH_DELIMTER);
		String extnFieldPath = olifeChildPath.substring(delimIndex + 1);
		delimIndex = extnFieldPath.indexOf(Constants.TREE_PATH_DELIMTER);
		extnFieldPath = extnFieldPath.substring(delimIndex + 1);

		srcCompletePath = olifeParentPath + extnFieldPath;
		return srcCompletePath;
	}

	private void updateNode(String srcCompletePath, XGTreeNode srcNode, Object tgtPathWithOccurs) {
		List<XGTreeNode> pMatches = new ArrayList<XGTreeNode>();
		if (tgtPathWithOccurs instanceof ArrayList) {
			List<TreePath> pPaths = (ArrayList<TreePath>) tgtPathWithOccurs;
			Iterator<TreePath> pPathsIter = pPaths.iterator();
			while (pPathsIter.hasNext()) {
				TreePath tp = (TreePath) pPathsIter.next();
				pMatches.add((XGTreeNode) tp.getLastPathComponent());
			}
		} else {
			ValueMutableTreeNode trgNode = (ValueMutableTreeNode) ((TreePath) tgtPathWithOccurs).getLastPathComponent();
			pMatches.add(trgNode);
			// log.info("Found:"+trgNode.getCompletePath(true));
		}
		resultObject.addPotentialMatches(srcNode,pMatches);		
		srcNode.setPossibleMatches(pMatches);
	}

	// FILTER TH MATCHES...
	// 1.
	private void filterMatches(List<XGTreeNode> matches, String sourcePath, XGTreeNode srcNode) {
		List<XGTreeNode> filtered = new ArrayList<XGTreeNode>();
		List<XGTreeNode> closerMatches = new ArrayList<XGTreeNode>();
		String sourcePathSegment = "";
		String requestedPath = sourcePath;

		StringTokenizer tokenizer = new StringTokenizer(sourcePath, Constants.TREE_PATH_DELIMTER);
		while (tokenizer.hasMoreTokens()) {
			filtered.clear();
			closerMatches.clear();
			String nextToken = tokenizer.nextToken();
			nextToken = Constants.TREE_PATH_DELIMTER + nextToken + Constants.TREE_PATH_DELIMTER;
			String fixedToken = null;

			for (int i = 0; i < matches.size(); i++) {
				XGTreeNode treeNode = matches.get(i);
				String matchPath = Constants.TREE_PATH_DELIMTER + getFullPathWithOccurs(treeNode);
				if (fixedToken != null) {
					// FIXED TOKEN VALUE WILL REPRESENT THE CORRECT TREE NODE
					// PATH
					if (matchPath.indexOf(fixedToken) != -1) {
						if (matchPath.indexOf(sourcePathSegment) != -1) {
							closerMatches.add(treeNode);
							if (matchPath.indexOf(sourcePath) != -1) {
								closerMatches.clear();
								closerMatches.add(treeNode);
								break;
							}
						} else
							filtered.add(treeNode);
					}
				} else {
					// UPDATE THE TOKEN BASED ON THE CURRENT TREE NODE PATH
					// THIS BLOCK IS EXECUTED ONCE PER EACH TOKEN
					if (matchPath.indexOf(nextToken) != -1) {
						fixedToken = nextToken;
						sourcePathSegment += nextToken.substring(1);
						if (matchPath.indexOf(sourcePathSegment) != -1) {
							closerMatches.add(treeNode);
							if (matchPath.indexOf(sourcePath) != -1) {
								closerMatches.clear();
								closerMatches.add(treeNode);
								break;
							}
						} else
							filtered.add(treeNode);
					} else if (treeNode instanceof ValueMutableTreeNode) {
						String nextTokenWithNoOccurs = XGTreeModel.deleteOccuranceNumber(nextToken);
						if (matchPath.indexOf(nextTokenWithNoOccurs) != -1) {
							fixedToken = nextTokenWithNoOccurs;
							sourcePathSegment += nextTokenWithNoOccurs.substring(1);
							if (matchPath.indexOf(sourcePathSegment) != -1) {
								closerMatches.add(treeNode);
								if (matchPath.indexOf(sourcePath) != -1) {
									closerMatches.clear();
									closerMatches.add(treeNode);
									break;
								}
							} else
								filtered.add(treeNode);
						} else {
							// TRY WITH FIRST OCCURS
							if (nextToken.indexOf("(") == -1) {
								String nextTokenWithOccurs = nextToken + "(0)";
								if (matchPath.indexOf(nextTokenWithOccurs) != -1) {
									fixedToken = nextTokenWithOccurs;
									sourcePathSegment += nextTokenWithOccurs.substring(1);
									if (matchPath.indexOf(sourcePathSegment) != -1) {
										closerMatches.add(treeNode);
										if (matchPath.indexOf(sourcePath) != -1) {
											closerMatches.clear();
											closerMatches.add(treeNode);
											break;
										}
									} else
										filtered.add(treeNode);
								}
							}
						}
					}
				}
			}
			if (!closerMatches.isEmpty()) {
				matches.clear();
				matches.addAll(closerMatches);
				if (matches.size() == 1) {
					break;
				}
			} else if (!filtered.isEmpty()) {
				matches.clear();
				matches.addAll(filtered);
				if (matches.size() == 1)
					break;
			}
		}
	}

	private static final String replaceOccursIndex(String path) {
		// return path.replaceAll("\\([1-9]+\\)", "(0)");
		return path.replaceAll("\\([0-9]+\\)", "");
	}

	public static String getFullPathWithOccurs(XGTreeNode treeNode) {
		boolean schemaNode = treeNode instanceof ValueMutableTreeNode;
		String fullPath = null;
		if (schemaNode)
			fullPath = ((ValueMutableTreeNode) treeNode).getCompletePath(true);
		else
			fullPath = treeNode.getCompletePath(TREE_PATH_DELIMTER);
		return fullPath;
	}

	private Map<String, Integer> buildOccursMap(List<RemapUsedPath> usedPaths, String remappingBuf) throws Exception {
		Map<String, Integer> occursMap = new HashMap<String, Integer>();
		if ((remappingBuf != null) && (remappingBuf.length() > 0)) {
			List<Remapping> remappings = Remapping.parse(remappingBuf);
			for (Remapping remapping : remappings) {
				if (remapping.isRemoveRemapping())
					continue;
				String sPath = MapElement.fixupPath(remapping.getSourcePath(), false);
				XGMap.updateOccursHash(sPath, occursMap);
				String tPath = MapElement.fixupPath(remapping.getTargetPath(), false);
				XGMap.updateOccursHash(tPath, occursMap);
			}
		}
		for (RemapUsedPath remapUsedPath : usedPaths) {
			String uPath = MapElement.fixupPath(remapUsedPath.getPath(), false);
			XGMap.updateOccursHash(uPath, occursMap);
		}
		return occursMap;
	}

	/**
	 * Opens a remapping.
	 */
	public List<RemapDataSource> getExistingRemaps() {
		try {
			List<Object> send = new ArrayList<Object>();
			send.add("GET-LIST");

			// Request Map from server.
			XGApplet applet = frame.getParentFrame();
			List list = (List) HttpObjectComm
					.postObject(applet.getServerURL() + "servlet/RemapServlet", send, true, applet.getWaitCursor());
			// Bail if server has a failure.
			if (list == null) {
				// error at server
				// display dialog box & stop processing
				return null;
			}

			List<RemapDataSource> remapList = (ArrayList<RemapDataSource>) list.get(0);
			return remapList;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
		}
		return null;
	}

	/**
	 * Builds the full tree for XML b/c a full tree is not sent over.
	 */
	private XGTreeModel buildTree(Object tree, Map<String, Integer> occursMap) {
		XGTreeModel model = null;

		// If the type is XML, build the XGTreeModel from it.
		try {
			if (tree instanceof RootTypeNode) {
				RootTypeNode rtn = (RootTypeNode) tree;
				ValueMutableTreeNode rootValueNode = rtn.getValueNode(null);
				expandSchemaModel(occursMap, rootValueNode);
				SchemaTreeModel schemaTreeModel = new SchemaTreeModel(rootValueNode);
				rootValueNode.setModel(schemaTreeModel);
				model = schemaTreeModel;
			} 
			else if( tree instanceof SchemaTreeModel){
				model = (XGTreeModel) tree;
				ValueMutableTreeNode rootValueNode = (ValueMutableTreeNode) model.getRoot();
				expandSchemaModel(occursMap, rootValueNode);
				SchemaTreeModel schemaTreeModel = new SchemaTreeModel(rootValueNode);
				rootValueNode.setModel(schemaTreeModel);
				model = schemaTreeModel;
			}
			else if (tree instanceof CopyBookTreeModel) {
				model = (XGTreeModel) tree;
				expandCopybookModel(occursMap, model);
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}

		if (model == null) {
			System.out.println("Unexpected object type: " + tree.getClass().getName() + " in buildTree.");
		}

		return model;
	}

	/**
	 * Saves a remapping.
	 */
	public void save() {
		try {
			System.out.println("Saving remapping ...");

			Map<String, Remapping> remapData = buildRemappings();

			List<Remapping> remapList = new ArrayList<Remapping>(remapData.values());
			String remapXML = Remapping.toXml(remapList, this.frame.getParentFrame().getUser());

			// Send remapping XML to server
			XGApplet applet = frame.getParentFrame();
			List<Object> send = new ArrayList<Object>();
			send.add("SAVE");
			send.add(remapXML);

			// Add remapKey
			send.add(frame.getRemapKey());

			String message = (String) HttpObjectComm.postObject(applet.getServerURL() + "servlet/RemapServlet", send, true, applet
					.getWaitCursor());

			// Handle save response.
			if (message != null)
				JOptionPane.showMessageDialog(frame, message);

			// Mark tree as saved.
			if (!(message.startsWith("ERROR") || message.startsWith("Message"))) {
				XGTreeNode rootNode = (XGTreeNode) ((XGTreeModel) frame.getTargetTree().getModel()).getRoot();
				rootNode.setDirty(false);
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
		}
	}
	public Map<String, Remapping> buildRemappings() {
		Map<String, Remapping> remapData = new HashMap<String, Remapping>();
		XGTreeModel sourceModel = (XGTreeModel) frame.getSourceTree().getModel();
		XGTreeModel targetModel = (XGTreeModel) frame.getTargetTree().getModel();
		
		XGTreeNode sourceRoot = (XGTreeNode) sourceModel.getRoot();
		XGTreeNode targetRoot = (XGTreeNode) targetModel.getRoot();

		addSources(remapData, sourceRoot);
		addTargets(remapData, targetRoot);
		return remapData;
	}

	public void apply() {
		try {
			XGTreeNode rootNode = (XGTreeNode) ((XGTreeModel) frame.getTargetTree().getModel()).getRoot();
			if (rootNode.isDirty) {
				int option = JOptionPane.showConfirmDialog(frame, "Do you wish to save your changes ?");
				if (option == JOptionPane.YES_OPTION)
					save();
			}
			XGTreeNode sourceRoot = (XGTreeNode) ((XGTreeModel) frame.getSourceTree().getModel()).getRoot();
			int invalidCount = RemapHelper.countMissing(sourceRoot,frame);
			if (invalidCount > 0) {
				int option = JOptionPane.showConfirmDialog(frame, "Still " + invalidCount
						+ " conflicts are not resolved\nRemapping will create Invalid Maps/Rules"
						+ "\n\nAre you sure, you want to continue ? ");
				if (option != JOptionPane.YES_OPTION) {
					return;
				}
			}

			XGApplet applet = frame.getParentFrame();
			List<Object> send = new ArrayList<Object>();
			send.add("APPLY");

			// Add remap key.
			send.add(frame.getRemapKey());

			List servletResonse = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/RemapServlet", send, true, applet
					.getWaitCursor());

			List messages = (List) servletResonse.get(0);

			// Handle save response.
			if (messages == null || messages.isEmpty())
				JOptionPane.showMessageDialog(frame, "Remappings applied successfully");

			List<String> maps = (List<String>) servletResonse.get(1);
			List<String> rulesFunctions = (List<String>) servletResonse.get(2);
			List<String> transformations = (List<String>) servletResonse.get(3);
//			new RemapperResponse(frame, maps, rulesFunctions, transformations);
			StringBuffer remapReportData = (StringBuffer) servletResonse.get(4);
			ReportFrame reportFrame = new ReportFrame(applet,remapReportData);
			reportFrame.show();
			if (!messages.isEmpty()) {
				JList list = new JList(messages.toArray());
				JOptionPane.showMessageDialog(frame, list);
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
		}
	}

	private void addSources(Map<String, Remapping> remapData, XGTreeNode node) {
		// If this node has a conflict
		boolean saveNode = false;

		// If this conflict is marked as removed, then save it.
		if (node.getRemoveRemapping())
			saveNode = true;

		// If this conflict has been resolved, then save it.
		if (node.isDragged())
			saveNode = true;

		if (saveNode) {
			Remapping r = new Remapping();
			String nodePath = MapElement.parseTreePath(new TreePath(node.getPath()).toString());
			r.setSourcePath(nodePath);
			// r.setSourcePath(MapperHelper.fixupPath(node.getCompletePath(TREE_PATH_DELIMTER),false));
			r.setUsedInAMap(node.getUsedInMap());
			r.setConflict(node.getConflict());
			r.setRemoveRemapping(node.getRemoveRemapping());
			remapData.put(r.getSourcePath(), r);
		}

		// Add any missing children.
		int count = node.getChildCount();
		if (count == 0)
			return;
		for (int i = 0; i < count; i++)
			addSources(remapData, (XGTreeNode) node.getChildAt(i));
	}

	private void addTargets(Map<String, Remapping> remapData, XGTreeNode node) {
		// Add this node is mapped.
		if (node.isDraggedNDropped()) {
			// System.out.println("DND Node: " + node);

			TreePath sourcePath = node.getOldParentPath();
			XGTreeNode sourceNode = (XGTreeNode) sourcePath.getLastPathComponent();
			String sp = MapElement.parseTreePath(new TreePath(sourceNode.getPath()).toString());

			// Get the remapping and add the target path.
			// String sp =
			// MapperHelper.fixupPath(sourceNode.getCompletePath(TREE_PATH_DELIMTER),false);
			Remapping remapping = remapData.get(sp);
			XGTreeNode parentNode = (XGTreeNode) node.getParent();
			String newTargetPath = MapElement.parseTreePath(new TreePath(parentNode.getPath()).toString());
			// String fixupPath =
			// MapElement.fixupPath(parentNode.getCompletePath(TREE_PATH_DELIMTER),false);
			remapping.setTargetPath(newTargetPath);
		}

		// Check children.
		int count = node.getChildCount();
		if (count == 0)
			return;
		for (int i = 0; i < count; i++)
			addTargets(remapData, (XGTreeNode) node.getChildAt(i));
	}

	/**
	 * Marks up the source and target tree with fields that need remapping.
	 */
	private void markRemappings(XGTreeModel fullSourceTree, XGTreeModel fullTargetTree, XGTreeModel sourceModel, XGTreeModel targetModel) {
		TreeNode sourceRoot = (TreeNode) sourceModel.getRoot();
		TreeNode targetRoot = (TreeNode) targetModel.getRoot();

		if (!sourceRoot.toString().equals(targetRoot.toString())) {
			setConflict(sourceModel, (XGTreeNode) sourceRoot, XGTreeNode.PATH_CONFLICT);
			setConflict(targetModel, (XGTreeNode) targetRoot, XGTreeNode.PATH_NEW);
		} else {
			foundMatches.add((XGTreeNode) sourceRoot);
			markRemappings(fullSourceTree, fullTargetTree, sourceRoot, targetRoot);
		}
	}

	private void markRemappings(XGTreeModel sourceModel, XGTreeModel targetModel, TreeNode sourceNode, TreeNode targetNode) {
		// Add all of the source nodes to a list. As each source
		// node is matched with a target node it will be removed
		// from the list. After all target nodes are exhausted,
		// All remaining nodes in the list should be mark as
		// needing remapping.
		int sourceCount = sourceNode.getChildCount();
		if (sourceCount == 0)
			return;
		List<TreeNode> sourceNodes = new ArrayList<TreeNode>();
		for (int i = 0; i < sourceCount; i++)
			sourceNodes.add(sourceNode.getChildAt(i));

		// A list to hold all unused targets.
		List<XGTreeNode> unusedTargets = new ArrayList<XGTreeNode>();

		// Loop over the target nodes ...
		int targetCount = targetNode.getChildCount();
		for (int i = 0; i < targetCount; i++) {
			XGTreeNode nextTarget = (XGTreeNode) targetNode.getChildAt(i);
			// String targetDT = getDataType(nextTarget);
			// String targetLenStr = getLength(nextTarget);

			// Look for this child in the sources list.
			boolean targetUsed = false;
			for (Iterator<TreeNode> itt = sourceNodes.iterator(); itt.hasNext();) {
				XGTreeNode nextSource = (XGTreeNode) itt.next();
				if (compareNodes(nextSource, nextTarget)) {

					// TODO TYPE & LENGTH CONFLICTS
					// // Warning if properties different (Size, type, etc)
					// String sourceDT = getDataType(nextSource);
					// boolean typeCon = false;
					// if (!sourceDT.equalsIgnoreCase(targetDT)) {
					// // System.out.println("Datatypes different: " +
					// // nextSource.getCompletePath(TREE_PATH_DELIMTER));
					//
					// typeCon = true;
					// nextSource.setConflict(XGTreeNode.TYPE_CONFLICT);
					// }
					// String sourceLenStr = getLength(nextSource);
					// if (!sourceLenStr.equals(targetLenStr)) {
					// // System.out.println("Lengths different: " +
					// // nextSource.getCompletePath(TREE_PATH_DELIMTER));
					// if (typeCon)
					// nextSource.setConflict(XGTreeNode.TYPE_LENGTH_CONFLICT);
					// else
					// nextSource.setConflict(XGTreeNode.LENGTH_CONFLICT);
					// }

					// TODO: Error if source is leaf, but target is not, or
					// vice-versa.

					// Check children for remapping.
					markRemappings(sourceModel, targetModel, nextSource, nextTarget);

					// Remove it b/c it doesn't need to be remapped.
					foundMatches.add(nextSource);
					itt.remove();
					targetUsed = true;
					break;
				}
			}

			// If the target wasn't used, add it to the unused list.
			if (!targetUsed) {
				unusedTargets.add(nextTarget);
			}
		}

		// Everything left should be mark for remapping.
		for (Iterator<TreeNode> itt = sourceNodes.iterator(); itt.hasNext();) {
			XGTreeNode nextSource = (XGTreeNode) itt.next();
			setConflict(sourceModel, nextSource, XGTreeNode.PATH_CONFLICT);
		}

		// Mark all unused targets as new.
		// System.out.println("NEW PATHS");
		for (Iterator<XGTreeNode> itt = unusedTargets.iterator(); itt.hasNext();) {
			XGTreeNode nextTarget = itt.next();
			setConflict(targetModel, nextTarget, XGTreeNode.PATH_NEW);
			// System.out.println(nextTarget.getCompletePath(TREE_PATH_DELIMTER));
		}
	}

	private boolean compareNodes(XGTreeNode nextSource, XGTreeNode nextTarget) {
		String targetName = nextTarget.toString();
		String sourceName = nextSource.toString();

		if (nextSource instanceof ValueMutableTreeNode && nextTarget instanceof ValueMutableTreeNode) {
			boolean srcOccrs = sourceName.indexOf("(") != -1;
			boolean trgOccrs = targetName.indexOf("(") != -1;
			if ((srcOccrs && !trgOccrs) || (!srcOccrs && trgOccrs)) {
				return XGTreeModel.deleteOccuranceNumber(sourceName).equals(XGTreeModel.deleteOccuranceNumber(targetName));
			}
		}
		return sourceName.equals(targetName);
	}

	private String getDataType(XGTreeNode node) {
		if (node instanceof ValueMutableTreeNode) {
			ValueMutableTreeNode vn = (ValueMutableTreeNode) node.getUserObject();

			if (node.isDroppable() || node.isDropped())
				return (vn.getTNode().getDataType()).toUpperCase();
		} else if (node instanceof CopyBookTreeNode) {
			// CopyBookTreeNode cbn = ((CopyBookTreeNode) node).getDataType();

			if (node.isDropped() || node.isDroppable())
				return Datatypes.getLabel(((CopyBookTreeNode) node).getDataType());
		}

		return "";
	}

	/**
	 * Get a nodes length. Un-available for schema.
	 */
	private String getLength(XGTreeNode node) {
		String lenStr = "";
		if (node instanceof CopyBookTreeNode) {
			CopyBookTreeNode cbn = (CopyBookTreeNode) node;
			lenStr += cbn.getNodeLength();
			lenStr += ".";
			lenStr += cbn.getDataScale();
		}
		return lenStr;
	}

	/**
	 * Set the conflict type recursively on a node.
	 */
	private void setConflict(XGTreeModel fullModel, XGTreeNode node, short conflict) {

		node.setConflict(conflict);

		// Only add it if no children, b/c the children will be added.
		// if (node.getChildCount() == 0){
		// List<TreePath> mappedSourcePaths = fullModel.getMappedSourcePaths();
		// TreePath tp = new TreePath(fullModel.getPathToRoot(node));
		// if(!mappedSourcePaths.contains(tp)) {
		// fullModel.addMappedSourcePath(tp);
		// System.out.println("Added treepath: "+tp);
		// }
		// }

		int count = node.getChildCount();
		for (int i = 0; i < count; i++) {
			XGTreeNode nextNode = (XGTreeNode) node.getChildAt(i);
			// if(nextNode.getUsedInMap() && conflict != XGTreeNode.PATH_NEW )
			// setConflictOnParent(nextNode);
			setConflict(fullModel, nextNode, conflict);
		}
	}

	/**
	 * @param allConflicts
	 **/
	private void applyUsedInMap(List<RemapUsedPath> usedPaths, XGTreeModel sourceTree) {
		// Iterate over the remappings and apply them to the source/target tree.
		for (Iterator<RemapUsedPath> itt = usedPaths.iterator(); itt.hasNext();) {
			RemapUsedPath r = itt.next();
			XGTreeNode sourceNode = null;
			String strPath = MapElement.fixupPath(r.getPath(), false);
			TreePath treePath = null;
			boolean pathHasOccurs = strPath.indexOf("(") != -1;

			if (pathHasOccurs) {
				// TRY WITH OCCURS... normal mappings (occurs indicator is
				// important)
				treePath = (TreePath) sourceTree.getTreePathWithOccurs(strPath);
			} else {
				// NOW TRY WITH-OUT OCCURS...for fields used in
				// rules/funcs/primary
				treePath = getTreePath(sourceTree, strPath, false);
			}

			// FOR INCONSISTENT OCCURENCE INDICATORS ON SCHEMA NODES
			// FOR EXAMPLE, SOME HODLING/OLIFEEXTENSION ELEMENTS HAVE
			// OCCURENCE INDICATORS AND SOME DOESN'T.
			if (treePath == null && pathHasOccurs) {
				if ((sourceTree.getRoot() instanceof ValueMutableTreeNode)) {
					// NOW TRY WITH-OUT OCCURS ON SOURCE PATH TOO
					String fixedPath = MapElement.fixupPath(strPath, true);
					Object pathObj = sourceTree.getTreePathWithNoOccurs(fixedPath);
					if (pathObj instanceof TreePath)
						treePath = (TreePath) pathObj;
					else {
						List<TreePath> paths = (List<TreePath>) pathObj;
						treePath = filterPaths(paths, strPath);
					}
				}
			}
			// FINAL CHECK
			if (treePath == null) {
				frame.addMissingRemapPaths(r);
				log.info("INVALID PATH:" + r.getPath() + ", USED IN MAPS " + r.getMapNames());
				continue;
			}
			sourceNode = (XGTreeNode) treePath.getLastPathComponent();

			if (sourceNode != null) {
				String key = MapElement.parseTreePath(strPath, true);
				usedPathsCollection.put(key, sourceNode);
				sourceNode.setUsedInMap(true);
			}
		}
	}

	// ONLY FOR SCHEMA TREE
	private TreePath filterPaths(List<TreePath> paths, String strPath) {
		if (paths == null || paths.isEmpty())
			return null;
		Iterator<TreePath> pathsIter = paths.iterator();
		TreePath correctPath = null;
		while (pathsIter.hasNext()) {
			TreePath treePath = (TreePath) pathsIter.next();

			ValueMutableTreeNode matchNode = (ValueMutableTreeNode) treePath.getLastPathComponent();
			String matchNodePath = matchNode.getCompletePath(true);
			boolean pathFixed = false;
			StringBuffer fixedPath = new StringBuffer();
			if (!pathFixed) {
				StringTokenizer tpTokenizer = new StringTokenizer(matchNodePath, TREE_PATH_DELIMTER);
				StringTokenizer spTokenizer = new StringTokenizer(strPath, TREE_PATH_DELIMTER);

				int matchPathTokenCount = tpTokenizer.countTokens();
				int srcPathTokenCount = spTokenizer.countTokens();

				if (matchPathTokenCount == srcPathTokenCount) {
					for (int i = 0; i < matchPathTokenCount; i++) {
						String tpToken = tpTokenizer.nextToken();
						String spToken = spTokenizer.nextToken();
						if (!tpToken.equals(spToken)) {
							if ((tpToken.indexOf("(0)") != -1) && (spToken.indexOf("(") == -1)) {
								fixedPath.append(spToken).append("(0)").append(TREE_PATH_DELIMTER);
								pathFixed = true;
							}
						} else
							fixedPath.append(spToken).append(TREE_PATH_DELIMTER);
					}
				}
			}
			if (fixedPath.toString().startsWith(matchNodePath)) {
				correctPath = treePath;
				break;
			}
		}
		return correctPath;
	}

	/**
	 * Apply the remappings received from the server on remap open time.
	 * 
	 * @param fullTargetTree2
	 */
	private void applyRemappings(String remappingBuf, XGTreeModel sourceTree, XGTreeModel fullSourceTree, XGTreeModel targetTree,
			XGTreeModel fullTargetTree) throws XGException {
		// Parse the remapping XML into a list of remappings.
		List remappings = null;
		try {
			remappings = Remapping.parse(remappingBuf);
		} catch (Exception e) {
			throw new XGException(e);
		}

		// Iterate over the remappings and apply them to the source/target
		// tree.
		for (Iterator itt = remappings.iterator(); itt.hasNext();) {
			Remapping r = (Remapping) itt.next();

			String sp = r.getSourcePath();
			TreePath sourceNodePath = (TreePath) sourceTree.getTreePathWithOccurs(sp);
			if (sourceNodePath == null) {
				// sourceNodePath = getTreePath(sourceTree, sp, false);
				// if( sourceNodePath == null )
				continue;
				// frame.addMissingRemapPaths(r);
				// SHOULD NOT HAPPEN
			}

			XGTreeNode sourceNode = (XGTreeNode) sourceNodePath.getLastPathComponent();
			sourceNode.setUsedInMap(r.isUsedInAMap());
			sourceNode.setConflict(r.getConflict());
			sourceNode.setRemoveRemapping(r.isRemoveRemapping());

			// If there is a target path then ...
			String tp = r.getTargetPath();
			if ((tp != null) && (tp.trim().length() > 0)) {
				// Find the target node.
				TreePath tpPath = (TreePath) targetTree.getTreePathWithOccurs(tp);

				XGTreeNode targetNode = (XGTreeNode) tpPath.getLastPathComponent();

				// Create the source node under the target.
				XGTreeNode droppedNode = (XGTreeNode) sourceNode.clone();
				droppedNode.setOldParentPath(new TreePath(sourceNode.getPath()));
				droppedNode.setDraggedNdropped(true);
				droppedNode.removeAllChildren();
				targetNode.insert(droppedNode, 0);

				// set the properties on the sourceNode
				sourceNode.setDragged(true);
				sourceNode.incrementDragCount();

				// Add the path to the target tree so it gets expanded.
				fullTargetTree.addMappedPath(new TreePath(fullTargetTree.getPathToRoot(droppedNode)));

				fullSourceTree.addMappedSourcePath(new TreePath(fullSourceTree.getPathToRoot(sourceNode)));
			}
		}
	}

	public static TreePath getTreePath(XGTreeModel sourceTree, String path, boolean maintainOccr) {

		Object pathObj = maintainOccr ? sourceTree.getTreePathWithOccurs(path) : sourceTree.getTreePathWithNoOccurs(path);

		// Path is either a TreePath or a list of TreePath's
		if (pathObj instanceof List) {
			List<TreePath> pathList = (List<TreePath>) pathObj;
			if (pathList.size() > 1) {
				log.info("Multiple matches:" + path);
			}
			return (TreePath) pathList.get(0);
		}
		return (TreePath) pathObj;
	}

	/**
	 * Count nodes that require remapping, but haven't been remapped yet.
	 * @param dndFrame 
	 */
	public static int countMissing(XGTreeNode node, DNDFrame dndFrame) {
		int total = 0;

		// Count this node only when it:
		// 1. is used in a map AND
		// 2. has a path conflict AND
		// 3. has not been remapped yet AND
		// 4. has not been marked for removal
		
		boolean nodeHasConflict = node.getUsedInMap() && (node.getConflict() == XGTreeNode.PATH_CONFLICT); 
		boolean nodeConflictUnResolved = !node.isDragged() && !node.getRemoveRemapping();
		boolean nodeConflictResolved = node.isDragged() || node.getRemoveRemapping();
		
		if ( nodeHasConflict && nodeConflictUnResolved) {
			total = 1;
		}else if (nodeHasConflict && nodeConflictResolved ){
//			dndFrame.getRemapResults().addResolvedConflicts(node, node);
		}

		// Count all children.
		int count = node.getChildCount();
		for (int i = 0; i < count; i++) {
			XGTreeNode nextNode = (XGTreeNode) node.getChildAt(i);
			total += countMissing(nextNode,dndFrame);
		}

		return total;
	}
}
