package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.controller.*;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.copybook.translator.tree.template.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.engine.*;
import com.csc.fsg.life.xg.engine.handlers.*;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;
import com.csc.fsg.life.xg.treemodels.schema.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.treenodes.schema.*;


/**
 * The Class MapElementHandler2.
 */
public class MapElementHandler2 {

	private static final Log log = LogFactory.getLog(MapElementHandler2.class);
    private GatewayInput gatewayInput = null;
    private ITreeModel sourceTreeModel = null;
    private ITreeModel targetTreeModel = null;
    private boolean targetIsCopybook = false;
    private Schema targetSchema = null;
	private List<Mapping> allMappings = new ArrayList<Mapping>();
	private EngineData engineData = null;

    /** Executes a rule. */
    private boolean JUST_LOG = false;

    // Context object - only one is used for a single
    // map execution for performance.
    private XGContext context = null;

    // Rule handler, and Function handler.  Only
    // one copy of these b/c they are thread safe.
    private RuleHandler2 ruleHandler;

	private FunctionHandler2 functionHandler;

	private SelectorHandler selectorHandler;

    /**
     * The Constructor.
     *
     * @param input The Gateway input
     * @param dataSourceIds the data source ids
     * @param tgtSchema the target schema
     */
	public MapElementHandler2(GatewayInput input, List<DataSource> dataSources,
			Schema tgtSchema) {

		gatewayInput = input;
		engineData = new EngineData();
		gatewayInput.addEngineData(engineData);
		ruleHandler = new RuleHandler2(this);
		functionHandler = new FunctionHandler2(this);
		selectorHandler = new SelectorHandler(this, dataSources);
		this.targetSchema = tgtSchema;
		context = new XGContext(selectorHandler);
    }

    /**
     * Dlog.
     *
     * @param msg the message
     */
	public void dlog(String msg) {
		if (gatewayInput != null)
			gatewayInput.dlog(msg);
    }

	/**
	 * Profiles the message.
	 *
	 * @param msg the message
	 * @param startTime the start time
	 *
	 * @return the long
	 */
	private long profile(String msg, long startTime) {
		if (gatewayInput != null) {
			return gatewayInput.profile("  " + msg, startTime);
        }
        return 0;
    }

    /**
     * Executes the mappings for the specified map (specified in the constructor
     * via the input object).
     *
     * @param stm The source tree model.
     *
     * @return The complete target tree model after the mappings are executed.
     *
     * @throws XGException the XG exception
     */
	public ITreeModel handle(ITreeModel stm) throws XGException {
        long startT = System.currentTimeMillis();

        // Set the source tree model.
		sourceTreeModel = stm;
		engineData.setSourceModel(sourceTreeModel);


        startT = profile("Build source model", startT);

        // Build the target tree model
		if (gatewayInput.getOldCopybooks() != null)
			buildTargetTreeModel(gatewayInput.getOldCopybooks());
        else
            buildTargetTreeModel();

		engineData.setTargetModel(targetTreeModel);
		targetIsCopybook = (targetTreeModel instanceof MultiCopybookDataModel);
        startT = profile("Build Target Model", startT);

        // Retreive the mappings from the DB for this map.
		MapTreeBuilder builder = new MapTreeBuilder(gatewayInput.getEnvKey());
		allMappings = builder.buildMappings(gatewayInput.getMapLabel(), targetSchema);

        // evaluate error rule
        XGMap map = builder.getMap();
        Rule errorRule = map.getErrorRule();
		if (exprHasId(errorRule)) {
            RuleHandler2 rHandler = new RuleHandler2(this);
            boolean shouldMap = false;
			try {
                // Setup the context.
				TreeNode root = (TreeNode) ((TreeModel) sourceTreeModel).getRoot();
                List<TreeNode> prim = new ArrayList<TreeNode>();
                prim.add(root);
				context.reuse(null, null, prim, root, null);

                // Evaluate the rule.
                shouldMap = rHandler.evaluate(getCurrentContext(), errorRule);
			} catch (Exception e) {
				throw new XGException("Error applying the Error Rule.\n"
						+ e.getMessage());
            }

			if (!shouldMap) {
                throw new XGErrorRuleException("Missing required element(s)/value(s), error rule failed for the Map.");
            }
        }

		engineData.addAllMappings(allMappings);
        startT = profile("Build Mappings", startT);

        // Build the Mapping Tree.
		MapTreeNode root = builder.build(allMappings);
        startT = profile("Build Map Tree", startT);

        // Use to debug map tree build.
        dlog(root.dump());

        // Build the initial source context.
        Stack<List<Object>> sourceContext = new Stack<List<Object>>();
        List<Object> rootSource = new ArrayList<Object>();
		Object sourceRoot = ((TreeModel) sourceTreeModel).getRoot();
        rootSource.add(sourceRoot);
        sourceContext.push(rootSource);

        // Build the initial target context.
		TreeNode targetRoot = (TreeNode) ((TreeModel) targetTreeModel).getRoot();

        // Invoke the mapping function.
        mapping(root, sourceContext, targetRoot, "");
        startT = profile("Execute Mappings", startT);

		return targetTreeModel;
    }


    /**
     * Builds the target tree model.
     *
     * @throws XGException the XG exception
     */
	public void buildTargetTreeModel() throws XGException {

        // Build the target model
        ModelHandler targetModelHandler = null;
		try {
			List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(gatewayInput);
			targetModelHandler = ModelHandlerFactory.getTargetModelHandler(mapSources, gatewayInput);
			targetTreeModel = targetModelHandler.buildTargetModel(mapSources);
		} catch (Exception e) {
            log.error("Failure to build target model for map: "
					+ gatewayInput.getMapLabel(), e);
			throw new XGException("Failure to build target model for map: "
					+ gatewayInput.getMapLabel());
        }
    }

    /**
     * Builds the target tree model.
     *
     * @param oldCopybooks the old copybooks
     *
     * @throws XGException the XG exception
     */
	public void buildTargetTreeModel(List<CopybookData> oldCopybooks) throws XGException {

		try {
			List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(gatewayInput);
			ModelHandler targetModelHandler = new CopyBookModelHandler(gatewayInput);
			targetTreeModel = targetModelHandler.buildTargetModel(mapSources, oldCopybooks);
		} catch (Exception e) {
			log.error("Failure to build target model for map: "
					+ gatewayInput.getMapLabel(), e);
			throw new XGException("Failure to build target model for map: "
					+ gatewayInput.getMapLabel());
        }
    }

    /**
     * Mapping.
     *
     * @param mtn the MapTreeNode
     * @param sourceContext the source context
     * @param currentTargetNode the current target node
     * @param indent the indent
     *
     * @throws XGException the XG exception
     */
	private void mapping(MapTreeNode mtn, Stack<List<Object>> sourceContext,
			TreeNode currentTargetNode, String indent)

	throws XGException {

        // Get MTN data.
		if (mtn == null)
			return;

        dlog("");
        dlog(indent + "MTN: " + mtn.getName());
        dlog(indent + "--------------------------------------------");
        List<Mapping> mappings = mtn.getMappings();
        List<MapTreeNode> children = mtn.getChildren();
        List<Object> masterList = mtn.getMasterList();

        // Find the primary parent element
        String primary = mtn.getPrimary();
        dlog(indent + "Primary: " + primary);

        // If there are no mappings on the MTN and no primary
        // then simply recurse on the children
		if ((mappings.size() == 0) && (primary == null)) {
            // For all children nodes of the MTN
			for (Iterator<MapTreeNode> childItt = children.iterator(); childItt.hasNext();) {
                MapTreeNode nextChild = childItt.next();

                // Recursively call the mapping function.
                mapping(nextChild, sourceContext, currentTargetNode, indent + "   ");
            }

            // Bail b/c no mappings on this node.
            return;
        }

        // There are mappings or a primary on this MTN so ...

        // Create an empty list called primaryList.
        List primaryList = new ArrayList();

        // Get the top of the source context statck.
        List sourceContextTop = sourceContext.peek();
        dlog(indent + "Source Context Top: " + dumpNodeList(sourceContextTop, true));
        dlog(indent + "Current Target: " + NodeSelector.getCompletePath(currentTargetNode));

        // If a primary is found then set the primaryList
        // variable to all elements that match the primary
        // existing in the source document under the context
        // at the top of the sourceContextStack.
		if (primary != null) {
            primaryList = getPrimaryNodes(sourceContextTop, primary);
        }

        // Else, if no primary is found then set the
        // primaryList variable to a list containing
        // a single entry, which is the entry at the top of
        // the source context stack.
		else {
            primaryList = sourceContextTop;
        }

        // Get the matching targets for this MTN
        int currentTargetIndex = 0;
        Mapping groupMapping = mtn.getGroupMapping();
		List<Object> allTargets = getAllMatchingTargets(currentTargetNode, mtn
				.getPath(), ((groupMapping != null) && (groupMapping
				.getOccurSpecific())), false);

        // For all entries in the primaryList list.
        dlog(indent + "# Primaries: " + primaryList.size());
        int count = 0;
		try {
            boolean filterRoot = true;
			for (Iterator itt = primaryList.iterator(); itt.hasNext(); count++) {
                // Set a variable called currentPrimary to the next
                // item in the primaryList list.  If it isn't a list
                // then make it a list.
                List currentPrimary = getAsList(itt.next());

                // Debug print-out of the next primary.
                dlog("\n" + indent + "Next Primary #" + count + ": " + dumpNodeList(currentPrimary, false));

                // Test the currentPrimary against the filter rule
                // (if one is present on the MTN).  If the filter
                // rule fails continue on to the next primary in the
                // primary list.  Note: if the currentPrimary is a list,
                // then an error must be thrown b/c there cannot be a
                // filter rule in this scenario.
                Mapping targetMapping = mtn.getGroupMapping();

				if (targetMapping != null) {

                    // Execute the rule, if it fails continue.
					boolean ruleResult = runFilterRule(targetMapping, currentPrimary, mtn.getPath());

					if (ruleResult == false) {
                        dlog(indent + "Filter Rule failed, skipping this primary.");
                        continue;
                    }
                   // A primary passed so don't filter the root.
                   filterRoot = false;
                   dlog(indent + "Filter Rule passed, using this primary.");
                } else {
                    // No filter root and a primary so don't filter the root.
                    filterRoot = false;
                }

                // Set a variable called nextTargetNode to the next
                // available matching descendant of the current target
                // element.  If this MTN is marked as being a specific
                // target occurrence then get the specific target node
                // that matches the index of the target in this
                // group of mappings.

				TreeNode nextTargetNode = getNextTarget(allTargets, currentTargetIndex);
                dlog(indent + "Target: " + ((ITreeNode)nextTargetNode).getElementName());

				// The filter rule was passed and the next target node was
				// retrieved, so
                // update the target number for the next loop.
                currentTargetIndex++;

                // Create an empty list called nextSourceContext
                // and add the currentPrimary to it.
                List nextSourceContext = new ArrayList();
                for(Iterator primItt = currentPrimary.iterator(); primItt.hasNext();)
                    nextSourceContext.add(primItt.next());

                // Push the nextSourceContext list onto the sourceContextStack.
                sourceContext.push(nextSourceContext);

                // Create a new, empty set called targetNodesUsed.
                Set<String> targetNodesUsed = new HashSet<String>();

                // Create a selector cache - if we have already created a
                // selector for this primary looping, no need to execute it
                // again.
                Map<String, List<TreeNode>> selectorCache = new HashMap<String, List<TreeNode>>();

                // For all mappings and MTN Children the MTN
				for (Iterator masterItt = masterList.iterator(); masterItt.hasNext();) {

                    Object nextObj = masterItt.next();

					if (nextObj instanceof Mapping) {
						tryMapping((Mapping) nextObj, targetNodesUsed,
								currentPrimary, selectorCache, nextTargetNode,
                                   indent);
					} else if (nextObj instanceof MapTreeNode) {
                        // Recursively call the mapping function.
						mapping((MapTreeNode) nextObj, sourceContext,
								nextTargetNode, indent + "   ");
                    }
                }

                // Pop the sourceContextStack.
                sourceContext.pop();
            }

            // Filter the root if no primaries mapped in.
			if (targetIsCopybook){
				if(filterRoot)
					filterCopybook((CopyBookDataNode)allTargets.get(0));
				else buildCpyModel((CopyBookDataNode)allTargets.get(0));
			}
		} catch (XGException xge) {
            // Add more detail to exception.
            String primaryStr = dumpNodeList(primaryList, true);
			String msg = "MTN: " + mtn.dumpShort("") + "\n" + "Primaries: "
					+ primaryStr + "\n" + "On Primary #" + count + " "
					+ " next target #" + currentTargetIndex;
            xge.addMessage(msg);
            throw xge;
        }
    }

    private void buildCpyModel(CopyBookDataNode copyBookDataNode) {
		if (copyBookDataNode.isRootNode()) {
			//MultiCopybookDataModel cbModel = (MultiCopybookDataModel) targetTreeModel;

            CopyBookDataModel thisModel = (CopyBookDataModel)copyBookDataNode.getModel();
            thisModel.expandAllOccurs();
        }		
	}

	/**
     * Special case for copybooks. When copybook roots are filtered, then they
     * are removed.
     *
     * @param filterTargetNode the filter target node
     */
	private void filterCopybook(CopyBookDataNode filterTargetNode) {

		if (filterTargetNode.isRootNode()) {
			MultiCopybookDataModel cbModel = (MultiCopybookDataModel) targetTreeModel;

            CopyBookDataModel thisModel = (CopyBookDataModel)filterTargetNode.getModel();
            cbModel.removeModel(thisModel);
        }
    }

	/**
	 * Gets the nodes matching the path, under the specified context nodes.
	 *
	 * @param path The full path to the source node to select.
	 * @param nodes The set of nodes under which to search for the path. This
	 * list of nodes will be searched in order and the first one that has
	 * a hit will be used.
	 *
	 * @return the primary nodes
	 *
	 * @throws XGException the XG exception
	 */
	private List<TreeNode> getPrimaryNodes(List<TreeNode> nodes, String path) throws XGException {

        // No, cache.
        Map<String, List<TreeNode>> selectorCache = new HashMap<String, List<TreeNode>>();
		List<TreeNode> primaryList = NodeSelector.findNodes(nodes, path, selectorHandler, selectorCache);

        if (primaryList != null)
            return primaryList;

        // No matches found.
        return new ArrayList<TreeNode>();
    }

    /**
     * Gets the all matching targets.
     *
     * @param occurSpecific the occur specific
     * @param checkTopLevelForUsed the check top level for used
     * @param target the target
     * @param targetContext the target context
     *
     * @return the all matching targets
     *
     * @throws XGException the XG exception
     */
	private List getAllMatchingTargets(TreeNode targetContext, String target,
			boolean occurSpecific, boolean checkTopLevelForUsed)
			throws XGException {

		expandCopybookModels(targetContext, target);
		List<TreeNode> matchingTarget = NodeSelector.selectNodes(targetContext, target, true);

        if ((matchingTarget == null))
            throw new XGException("Target path " + target + " not found.");

		// If we are occurrence specifc, grab the occurrence and return that
		// one.
        List filteredList = new ArrayList();
        if (occurSpecific && (targetIsCopybook)) {
            int idx1 = target.lastIndexOf("(");
            int idx2 = target.lastIndexOf(")");
            String occStr = target.substring(idx1+1, idx2);
            int occNum = Integer.parseInt(occStr);
            occNum --;  // It is one's based in target, make it zero based.

            if (occNum > matchingTarget.size())
				throw new XGException("Target Occurance Specific (" + occNum
						+ "), but not enough targets: " + matchingTarget.size()
						+ " for target: " + target);
            filteredList.add(matchingTarget.get(occNum));
        }
        else if( occurSpecific ){
            Object newNode = getNextTarget( matchingTarget,matchingTarget.size() );
            if( newNode != null)
                filteredList.add(newNode);
            else throw new XGException("Target Occurance Specific "+target
					+ ", unable to find the node");               
        }
        else {
            // Filter out any that are already used.
            boolean foundFirstUsable = false;
			for (Iterator<TreeNode> itt = matchingTarget.iterator(); itt.hasNext();) {
                TreeNode nextTarget = itt.next();

                if (!foundFirstUsable && !isUsed(nextTarget, checkTopLevelForUsed))
                    foundFirstUsable = true;

                if (foundFirstUsable)
                    filteredList.add(nextTarget);
            }
        }


        if ((filteredList.size() == 0)){
			if( matchingTarget.isEmpty() ){
			    if( targetContext instanceof CopyBookDataNode ){
					List matchingTarget2 = NodeSelector.selectNodes(targetContext
						.getParent(), NodeSelector
						.getCompletePath(targetContext),
						true);
					for (Iterator iter = matchingTarget2.iterator(); iter.hasNext();) {
						CopyBookDataNode element = (CopyBookDataNode) iter.next();
						if( element.getChildCount() == 0 )
							continue;
						List<TreeNode> filteredList2 = NodeSelector.selectNodes(element, target, true);
						if(!filteredList2.isEmpty())
							return filteredList2;
					}
					// FILLER mappings
					throw new XGException("Mappings under FILLER...AMBIGUOUS");
			    }
			}
            // if the requested node is a copybook root, build a new model and
            // return the node
            Object newNode = getNextTarget( matchingTarget,matchingTarget.size() );
            if( newNode != null){
                filteredList.add(newNode);
            } else
            	throw new XGException("Target path " + target + " not found.");
        }

        return filteredList;
    }

    private void expandCopybookModels(TreeNode targetContext,String targetPath) throws XGException {
    	
//    	if( true ) return;
    	if(!targetIsCopybook ) return;
    	if( targetPath == null ) return;
    	
    	if( targetPath.startsWith(Constants.TREE_PATH_DELIMTER) ) targetPath = targetPath.substring(1);
    	
		if( targetPath.indexOf(Constants.TREE_PATH_DELIMTER) != -1 ) {
			String rootLabel = targetPath.substring(0,targetPath.indexOf(Constants.TREE_PATH_DELIMTER));
			List<TreeNode> rootNodes = NodeSelector.selectNodes(targetContext, rootLabel, true);
			
			if( rootNodes == null ) return;
			Iterator it = rootNodes.iterator();
			while (it.hasNext()) {
				CopyBookDataNode rNode = (CopyBookDataNode) it.next();
				CopyBookDataModel model = (CopyBookDataModel) rNode.getModel();
				if( model != null ){
					if( !model.isOccursExpanded() ){
						log.info("******** Occurs Expanded for "+rNode.getElementName()+" ********");
						model.expandAllOccurs();
						rNode.initialize();
					}
				}
			}
		}		
	}

	/**
     * Determine if this node, or any of its chidren nodes have their value set.
     *
     * @param checkNode Only check this node for a value if requested, Always
     * checks children nodes; this only affects the top-level node check.
     * <p>
     * This parameter was added to fix the issue that when the primary is
     * being found the element itself is not ruled out as used b/c it has
     * text. This fix was put in to support generating XML of the form:
     *
     * <pre>
     * &lt;ResultCode tc=&quot;1&quot;&gt;Success&lt;/ResultCode&gt;
     *
     * </pre>
     *
     * b/c for the
     * @param node The node to check.
     *
     * @return true, if is used
     *
     * @throws XGException the XG exception
     *
     * @tc the primary is ResultCode and that will already have text in it but
     * we it not be considered used.
     */
	private boolean isUsed(TreeNode node, boolean checkNode) throws XGException {
        // If this node has children then check the children
        int childCount = node.getChildCount();
		if (childCount > 0) {
			for (int i = 0; i < childCount; i++) {
                TreeNode nextChild = node.getChildAt(i);
                if (isUsed(nextChild, true))
                    return true;
            }
            return false;
		}
		// Check for a value on this node.
		if (checkNode == false)
			return false;
		XGTreeNode xgtn = (XGTreeNode) node;
		if (!xgtn.isValueApplied())
			return false;

		XGObject value = ((ITreeNode) node).getNodeValue();
		Object v = value.objectValue();
		if (v == null)
			return false;
		if (v.toString().length() == 0)
			return false;
		return true;
    }

    /**
     * Gets the specified target in the list, if not big enough, then a new node
     * is created and returned.
     *
     * @param allTargets the all targets
     * @param currentTargetIndex the current target index
     *
     * @return the next target
     *
     * @throws XGException the XG exception
     */
    private TreeNode getNextTarget(List allTargets, int currentTargetIndex)
			throws XGException {
        // If the list is big enough, return the entry.
        if (currentTargetIndex < allTargets.size())
            return (TreeNode)allTargets.get(currentTargetIndex);

        // If this is a copybook, then we have a serious problem
        // so throw an error.  If not, then add a new element
        // and return it.
        Object firstTarget = allTargets.get(0);
		if (firstTarget instanceof XMLNode) {
            XMLNode ctxNode = (XMLNode)firstTarget;
            XMLNode ctxParent = (XMLNode)ctxNode.getParent();
            XMLNode newChildNode = ctxParent.addNode(ctxNode.getElementName());
            allTargets.add(newChildNode);
			return newChildNode;
		} else if (firstTarget instanceof CopyBookDataNode) {
            CopyBookDataNode node = (CopyBookDataNode)allTargets.get(allTargets.size()-1);
            if( node.isRootNode() ){
                //build another copybook and return the rootnode
                String occrIndex = MultiCopybookDataModel.padLeadingZeros(2,currentTargetIndex);
				MultiCopybookDataModel cbModel = (MultiCopybookDataModel) targetTreeModel;

                //CHECK
                String tempModelKey = node.getElementName() + "(" + occrIndex + ")";
                CopyBookDataModel similarPreviousModel = null;
                CopyBook source = null;
                if( cbModel.hasModel(tempModelKey) ){
                    similarPreviousModel = cbModel.getLastSimilarModel(tempModelKey);
                    source = (CopyBook)similarPreviousModel.getUserObject();

                    currentTargetIndex = Integer.parseInt(similarPreviousModel.getOccurenceIndex()) + 1;
                    occrIndex = MultiCopybookDataModel.padLeadingZeros(2,currentTargetIndex);
                    source.setOccurenceIndex(currentTargetIndex);
				} else {
                    similarPreviousModel = (CopyBookDataModel)node.getModel();
                    source = (CopyBook)similarPreviousModel.getUserObject();
                    source.setOccurenceIndex(currentTargetIndex);
                }

                CopyBookDataModel model = CopyBookController.getInstance(gatewayInput.getEnvKey()).getTreeWithData(source, null);

                model.setOccurenceIndex( occrIndex );

                cbModel.updateSequenceNumbers( similarPreviousModel.getSequenceNumber(),true );
                model.setSequenceNumber(similarPreviousModel.getSequenceNumber()+1);
                cbModel.storeModel( model );

                CopyBookDataNode newModelRoot = (CopyBookDataNode)model.getRoot();
                XGTreeNode multiRoot = (XGTreeNode)cbModel.getRoot();
                multiRoot.add(newModelRoot);
                allTargets.add(newModelRoot);

                return newModelRoot;
            }
            throw new XGException("Error, target overflow on target: " +
                                  firstTarget.toString());
        } else {
            throw new XGException("Error, target overflow on target: " + firstTarget.toString());
        }
    }

    /**
     * Gets the matching target.
     *
     * @param target the target
     * @param targetContext the target context
     *
     * @return the matching target
     *
     * @throws XGException the XG exception
     */
    private ITreeNode getMatchingTarget(TreeNode targetContext, String target)
			throws XGException {
        List<Object> allMatches = getAllMatchingTargets(targetContext, target, false, false);

		// return first one without data
        return (ITreeNode)allMatches.get(0);
    }

    /**
     * Finds the matching source elements in the source tree for this current
     * mapping under the current primary.
     *
     * @param primary the primary
     * @param mapping the mapping
     * @param selectorCache the selector cache
     *
     * @return the mapping source
     *
     * @throws XGException the XG exception
     */
	private List getMappingSource(List primary, Mapping mapping,
			Map<String, List<TreeNode>> selectorCache) throws XGException {

        //dlog("getMappingSource");
        List sourceElements = null;

        // If the source node of this mapping is a constant
        // then set the currentSourceNode to the constant
        // and return.
		if (!mapping.isPath()) {
            sourceElements = new ArrayList();
            sourceElements.add(mapping.getSourceNode());
            return sourceElements;
        }

        // If the source node of this mapping is under the
        // currentPrimary then
        String mappingSource = mapping.getSourceNode();

        // Call findNodes() to find a node based on the primary list and the
        // requested mapping source.
		sourceElements = NodeSelector.findNodes(primary, mappingSource, selectorHandler, selectorCache);

        // Still no source? - bomb.
        if (sourceElements == null)
			throw new XGException("Mapping source: " + mappingSource
					+ " not possible under primary and no selectors found.");

        return sourceElements;
    }

    /**
     * Debug code to dump out a list of tree nodes to a string.
     *
     * @param list of tree nodes.
     * @param fullPath pass true for each list item to have the full path false
     * to have simply the node name for each element.
     * @param nodes the nodes
     *
     * @return the string
     */
	public String dumpNodeList(List nodes, boolean fullPath) {

        StringBuffer buf = new StringBuffer();
        buf.append("[");
        boolean firstOne = true;
		for (Iterator itt = nodes.iterator(); itt.hasNext();) {
            Object nextObj = itt.next();

            if (firstOne)
                firstOne = false;
            else
                buf.append(", ");

			if (fullPath) {
				if (nextObj instanceof TreeNode) {
                    TreeNode nextTN = (TreeNode)nextObj;
                    buf.append(NodeSelector.getCompletePath(nextTN));
				} else {
                    buf.append(nextObj.toString());
                }
			} else {
				if (nextObj instanceof ITreeNode) {
                    ITreeNode nextTN = (ITreeNode)nextObj;
                    buf.append(nextTN.getElementName());
				} else {
                    buf.append(nextObj.toString());
                }
            }
        }
        buf.append("]");
        return buf.toString();
    }

    /**
     * Trys to get source for a specific mapping and if source is found attempts
     * to execute that mapping.
     *
     * @param currentPrimary the current primary
     * @param mapping the mapping
     * @param selectorCache the selector cache
     * @param nextTargetNode the next target node
     * @param indent the indent
     * @param targetNodesUsed the target nodes used
     *
     * @throws XGException the XG exception
     */
	private void tryMapping(Mapping mapping, Set<String> targetNodesUsed,
			List currentPrimary, Map<String, List<TreeNode>> selectorCache, TreeNode nextTargetNode,
			String indent) throws XGException {

        String mapIndent = indent + "   ";
        dlog("\n" + mapIndent + "Mapping: " + mapping.shortToString());

        // If the target node of the mapping is in the set
        // called targetNodesUsed then continue on to the next
        // mapping on the MTN.
        String mappingTarget = mapping.getTargetNode();
        if (targetNodesUsed.contains(mappingTarget))
            return;

        // Set the currentSourceNode via the algorithm detailed
        // below passing in the mapping and the currentPrimary.
        // If one wasn't found then throw an error.
		List sourceElements = getMappingSource(currentPrimary, mapping, selectorCache);

        // Debug code for the source elements matching for this mapping
        dlog(mapIndent + "Source: " + dumpNodeList(sourceElements, false));

        // Get the target element for this mapping.
		ITreeNode mappingTargetNode = getMatchingTarget(nextTargetNode, mappingTarget);
        dlog(mapIndent + "Target: " + mappingTargetNode.getElementName());

        // Execute this mapping.
		boolean mappingResult = executeMapping(mapping, sourceElements,
				mappingTargetNode, currentPrimary, selectorCache, mapIndent);

        // If executing the mapping succeeds then add the target
        // node of the mapping to the targetNodesUsed set.
        if (mappingResult == true)
            targetNodesUsed.add(mappingTarget);
    }

	/**
	 * Attempt to excute this mapping on the give source and put the result in
	 * the given target.
	 *
	 * @param primary the primary
	 * @param mapping the mapping
	 * @param targetNode the target node
	 * @param sourceElements the source elements
	 * @param selectorCache the selector cache
	 * @param indent the indent
	 *
	 * @return true, if execute mapping
	 *
	 * @throws XGException the XG exception
	 */
	private boolean executeMapping(Mapping mapping, List sourceElements,
			ITreeNode targetNode, List primary, Map<String, List<TreeNode>> selectorCache, String indent)
			throws XGException {

		try {
            // Iterate over the source nodes passed in.
            // Usually, there is just one source node,
            // but there may be a list of them.
            Rule sourceRule = mapping.getSourceRule();
            Function sourceFunc = mapping.getSourceFunction();
            Rule targetRule = mapping.getTargetRule();
            Function targetFunc = mapping.getTargetFunction();
            int sourceCount = 0;
			for (Iterator itt = sourceElements.iterator(); itt.hasNext(); sourceCount++) {
                // Source may be a constant or a tree node.
                Object nextSource = itt.next();

                // Build a context object
				context.reuse(nextSource, mapping, primary,
						(TreeNode) ((TreeModel) sourceTreeModel).getRoot(),
                                selectorCache);

                XGObject sourceValue = null;
				try {
                    // Execute the target rule first, if it fails, then bail
					if (exprHasId(targetRule)) {
                        if (!targetRule.isDefault())
                            dlog(indent + "Target Rule: " + targetRule.getHandlerClassName());
                        boolean ruleResult = runRule(targetRule);
						if (ruleResult == false) {
                            dlog(indent + "Target Rule failed.");
                            continue;
                        }
                    }

                    // Execute the target funcion,
                    sourceValue = runFunction(targetFunc);

					// Execute the source rule only if there is not a target
					// function,
                    // if it fails continue.
					if ((!exprHasId(targetFunc)) && exprHasId(sourceRule)) {
                        if (!sourceRule.isDefault())
                            dlog(indent + "Source Rule: " + sourceRule.getHandlerClassName());
                        boolean ruleResult = runRule(sourceRule);
						if (ruleResult == false) {
                            dlog(indent + "Source Rule failed.");
                            continue;
                        }
                    }

					// If there is no target function, then execute the source
					// function
                    // to produce the computed source value.
                    // If it fails an exception will be thrown.
                    if ( ! exprHasId(targetFunc) )
                        sourceValue = runFunction(sourceFunc);

                    // Get the source value if not set yet.
					if (sourceValue == null) {

                        dlog("Source not set by function: " + nextSource.getClass().getName());

                        if (nextSource instanceof ITreeNode)
                            sourceValue = ((ITreeNode)nextSource).getNodeValue();
                        else
                            sourceValue = new XGString(nextSource.toString());
                    }

					dlog("Mapping source value: " + (sourceValue == null ? "null" : sourceValue.toString()));

                    // Copy source value to the target node.
                    targetNode.setNodeValue(sourceValue);
				} catch (XGException xge) {
					xge.addMessage("Source value executed: " + sourceCount + " source value: " + sourceValue);
                    throw xge;
                }

                return true;
            }
		} catch (XGException executeE) {
			String msg = "Mapping: " + mapping.shortToString() + "\n"
					+ "Source: " + dumpNodeList(sourceElements, false) + "\n"
					+ "Target: " + targetNode.getElementName();
            executeE.addMessage(msg);
            throw executeE;
		} catch (Error err) {
            log.error("Error executing mapping: " + mapping, err);
            throw err;
        }

        return false;
    }

	/**
	 * Checks if the Expression has id.
	 *
	 * @param rf the rf
	 *
	 * @return true, if expr has id
	 */
	private boolean exprHasId(RuleFunction rf) {
		if (rf == null)
			return false;
        return true;
    }

	/**
	 * Run rule.
	 *
	 * @param rule the rule
	 *
	 * @return true, if run rule
	 *
	 * @throws XGException the XG exception
	 */
	private boolean runRule(Rule rule) throws XGException {
        return runRule(rule, false);
    }

	/**
	 * Run filter rule.
	 *
	 * @param mapping the mapping
	 * @param primary the primary
	 * @param targetPath the target path
	 *
	 * @return true, if run filter rule
	 *
	 * @throws XGException the XG exception
	 */
	private boolean runFilterRule(Mapping mapping, List primary,
			String targetPath) throws XGException {

        // get filter rule.
        Rule filterRule = mapping.getTargetRule();
		if (exprHasId(filterRule)) {
            if (primary.size() > 1)
				throw new XGException("Error: filter rule present on target: "
						+ targetPath + " but current primary is a list. ");

			context.reuse(null, // No source for a filter rule.
					mapping, primary, (TreeNode) ((TreeModel) sourceTreeModel)
							.getRoot(), null);

            return runRule(filterRule, true);
        }

        return true;
    }

	/**
	 * Run rule.
	 *
	 * @param rule the rule
	 * @param filter the filter
	 *
	 * @return true, if run rule
	 *
	 * @throws XGException the XG exception
	 */
	private boolean runRule(Rule rule, boolean filter) throws XGException {

        boolean ruleResult = false;
		try {
			ruleResult = ruleHandler.evaluate(context, rule);
		} catch (XGException e) {
			String msg = (filter ? "Filter " : "") + "Rule: "
					+ ruleHandler.getRuleName(rule) +  " failed: " + e.getMessage();

            if (JUST_LOG) {
				log.info(msg);
			}

            //e.printStackTrace();
			if (!JUST_LOG || filter) {
                e.addMessage(msg);
                throw e;
            }
        }
        return ruleResult;
    }

    /**
     * Executes a function.
     *
     * @param func the function
     *
     * @return the XG object
     *
     * @throws XGException the XG exception
     */
	private XGObject runFunction(Function func) throws XGException {

        Object value = null;
		if (exprHasId(func)) {
			try {
				value = functionHandler.evaluate(context, func);
			} catch (XGException e) {
                //e.printStackTrace();
				String newMsg = "Function: "
						+ functionHandler.getFunctionName(func) + " failed: " + e.getMessage();
                if (JUST_LOG) {
					log.info(newMsg);
				} else {
                    e.addMessage(newMsg);
                    throw e;
                }
            }
        }

        if (value ==  null)
            return null;

        return new XGObject(value);
    }

	/**
	 * Utility function to get a list.
	 *
	 * @param obj the obj
	 *
	 * @return the as list
	 */
	private List<Object> getAsList(Object obj) {

        List<Object> result;
		if (obj instanceof List) {
            result = (List<Object>)obj;
		} else {
            result = new ArrayList<Object>();
            result.add(obj);
        }
        return result;
    }

    /**
     * Gets the current context.
     *
     * @return the current context
     */
    public XGContext getCurrentContext() {
		return context;
    }

	/**
	 * Gets the gateway input.
	 *
	 * @return the gatewayInput
	 */
	public GatewayInput getGatewayInput() {
		return gatewayInput;
	}
}
