package com.csc.fsg.life.webapp.pplus.hierarchy;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_EFF_DATE;
import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.REPORT_PRODUCER_KEY;

import java.io.*;
import java.text.*;
import java.util.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.event.*;
import javax.faces.model.*;

import org.ajax4jsf.model.*;
import org.richfaces.component.*;
import org.richfaces.event.*;
import org.richfaces.model.*;
import org.springframework.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * Container for data associated with display of a hierarchy tree in the
 * Hierarchy Management page.
 */
public class HierarchyTreeView
	implements Serializable
{
	private static final long serialVersionUID = 9043282745652932531L;

	private FacesErrorUtil errorUtil = null;
	private HierarchyTreeViewHost viewHost;

	private String taxId = null;
	private String name = null;
	private String id = null;
	private String profile = null;

	private Map<String, List<String>> matchingAgreements = null;

	private UITree tree = null;
	private Boolean isNodeRenderedOpen = null;

	private TreeNode treeModel = null;
	private Collection<TreeNode> checkedNodes = null;

	private HierarchyChangeHistoryView moveHistory = null;
	private TreeNode lastLocatedNode = null;

	/**
	 * Constructor.
	 */
	HierarchyTreeView(HierarchyTreeViewHost viewHost, FacesErrorUtil errorUtil)
	{
		this.viewHost = viewHost;
		this.errorUtil = errorUtil;
	}

	/**
	 * @return Current value of the property <em>taxId</em>.
	 */
	public String getTaxId()
	{
		return taxId;
	}

	/**
	 * @param taxId
	 *        New value of the property <em>taxId</em>.
	 */
	public void setTaxId(String taxId)
	{
		this.taxId = taxId;
	}

	/**
	 * @return Current value of the property <em>name</em>.
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * @param name
	 *        New value of the property <em>name</em>.
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * @return Current value of the property <em>id</em>.
	 */
	public String getId()
	{
		return id;
	}

	/**
	 * @param id
	 *        New value of the property <em>id</em>.
	 */
	public void setId(String id)
	{
		this.id = id;
	}

	/**
	 * @return Current value of the property <em>profile</em>.
	 */
	public String getProfile()
	{
		return profile;
	}

	/**
	 * @param profile
	 *        New value of the property <em>profile</em>.
	 */
	public void setProfile(String profile)
	{
		this.profile = profile;
	}

	/**
	 * Reset the current value of the property <em>profile</em>.
	 */
	public void clearProfile()
	{
		profile = null;
	}

	/**
	 * Set value of <em>matchingAgreements</em>, which represents a collection
	 * of all agent ids matching the search criteria, each along with full list
	 * of corresponding profiles.
	 */
	void setMatchingAgreements(Map<String, List<String>> matchingAgreements)
	{
		this.matchingAgreements = matchingAgreements;
	}

	/**
	 * @return A flag indicating whether the corresponding producer id dropdown
	 *         should be rendered.
	 */
	public boolean isIdSelectRendered()
	{
		return matchingAgreements != null && matchingAgreements.size() > 0;
	}

	/**
	 * @return A flag indicating whether the corresponding producer profile
	 *         dropdown should be rendered.
	 */
	public boolean isProfileSelectRendered()
	{
		return isIdSelectRendered();
	}

	/**
	 * @return Current value of the property <em>moveHistory</em>.
	 */
	public HierarchyChangeHistoryView getMoveHistory()
	{
		return moveHistory;
	}

	/**
	 * @return Current value of the property <em>idOptions</em>, which
	 *         represents a list of options for the Producer ID dropdown.
	 */
	public List<SelectItem> getIdOptions()
	{
		List<SelectItem> idOptions = new ArrayList<SelectItem>();
		idOptions.add(new SelectItem(""));

		if (matchingAgreements != null)
			for (String id : matchingAgreements.keySet())
				idOptions.add(new SelectItem(id));

		return idOptions;
	}

	/**
	 * @return Current value of the property <em>profileOptions</em>, which
	 *         represents a list of options for the Producer Profile dropdown.
	 */
	public List<SelectItem> getProfileOptions()
	{
		List<SelectItem> profileOptions = new ArrayList<SelectItem>();
		profileOptions.add(new SelectItem(""));

		if (matchingAgreements != null && StringUtils.hasText(id))
		{
			List<String> profiles = matchingAgreements.get(id);
			if (profiles != null)
				for (String profile : profiles)
					profileOptions.add(new SelectItem(profile));
		}

		return profileOptions;
	}

	/**
	 * @return Current value of the property <em>lastLocatedNodeData</em>.
	 */
	public HierarchyNodeData getLastLocatedNodeData()
	{
		if (lastLocatedNode == null)
		{
			HieruplModel model = new HieruplModelImpl();
			HierarchyNodeKey key = new HierarchyNodeKey(model);
			return new HierarchyNodeData(key, model, null);
		}
		else
		{
			return (HierarchyNodeData) lastLocatedNode.getData();
		}
	}

	/**
	 * @return Current value of the property <em>tree</em>.
	 */
	public UITree getTree()
	{
		return tree;
	}

	/**
	 * @param treeModel
	 *        New value of the property <em>Model</em>.
	 */
	public void setTree(UITree tree)
	{
		this.tree = tree;
	}

	/**
	 * @return Current value of the property <em>treeModel</em>.
	 */
	public TreeNode getTreeModel()
	{
		return treeModel;
	}

	/**
	 * @param treeModel
	 *        New value of the property <em>treeModel</em>.
	 */
	void setTreeModel(TreeNode treeModel)
	{
		this.treeModel = treeModel;
	}

	/**
	 * If tree representated by this object is null, then <em>newBranch</em>
	 * will become the tree. Otherwise, the entire producer structure of
	 * <em>newBranch</em> will be attached to the top of the existing tree.
	 */
	void appendTreeModel(TreeNode newBranch)
	{
		if (treeModel == null)
		{
			treeModel = newBranch;
		}
		else
		{
			@SuppressWarnings("unchecked")
			Map.Entry<HierarchyNodeKey, TreeNode> treeCompanyEntry = (Map.Entry<HierarchyNodeKey, TreeNode>) treeModel.getChildren().next();
			TreeNode treeCompanyNode = treeCompanyEntry.getValue();

			@SuppressWarnings("unchecked")
			Map.Entry<HierarchyNodeKey, TreeNode> branchCompanyEntry = (Map.Entry<HierarchyNodeKey, TreeNode>) newBranch.getChildren().next();
			TreeNode branchCompanyNode = branchCompanyEntry.getValue();

			@SuppressWarnings("unchecked")
			Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> i = (Iterator<Map.Entry<HierarchyNodeKey, TreeNode>>) branchCompanyNode.getChildren();
			while (i.hasNext())
			{
				Map.Entry<HierarchyNodeKey, TreeNode> child = i.next();
				TreeNode childNode = child.getValue();
				HierarchyNodeKey childKey = child.getKey();

				childNode.setParent(treeCompanyNode);
				treeCompanyNode.addChild(childKey, childNode);
			}
		}
	}

	/**
	 * @return A flag indicating whether the source hierarchy tree should be
	 *         rendered.
	 */
	public boolean isTreeRendered()
	{
		return treeModel != null;
	}

	/**
	 * @return Text to be used as title of displayed hierarchy tree.
	 */
	public String getTreeViewLabel()
	{
		if (treeModel == null)
			return "";

		StringBuffer buf = new StringBuffer();

		String companyCode = viewHost.getCompanyCode();
		if (companyCode != null)
			buf.append(companyCode.trim().toUpperCase());

		buf.append('|');
		if (id != null)
			buf.append(id.trim().toUpperCase());

		buf.append('|');
		if (profile != null)
			buf.append(profile.trim().toUpperCase());

		buf.append('|');
		Date effectiveDate = viewHost.getEffectiveDate();
		if (effectiveDate != null)
		{
			DateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			buf.append(formatter.format(effectiveDate));
		}

		return buf.toString();
	}

	/**
	 * Respond to user clicking on a tree in order to expand or collapse a node.<br>
	 * The action taken in response will set a flag to prevent further automatic
	 * expansion of all tree nodes.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being expanded or collapsed.
	 */
	public void onNodeExpand(NodeExpandedEvent event)
	{
		isNodeRenderedOpen = null;
	}

	/**
	 * Force all tree nodes to be rendered in the expanded state.
	 */
	void expandAllNodes()
	{
		isNodeRenderedOpen = Boolean.TRUE;
	}

	/**
	 * @param tree
	 *        The JSF component corresponding to the tree, whose nodes are being
	 *        rendered.
	 * 
	 * @return A flag indicating whether the currently-rendered node child of
	 *         <em>tree</em> is to be rendered in the open state.
	 */
	public Boolean adviseNodeOpened(UITree tree)
	{
		return isNodeRenderedOpen;
	}

	/**
	 * @param tree
	 *        The JSF component corresponding to the tree, whose nodes are being
	 *        rendered.
	 * 
	 * @return A flag indicating whether the currently-rendered node child of
	 *         <em>tree</em> is to be rendered selected.
	 */
	public Boolean adviseNodeSelected(UITree tree)
	{
		// TreeNode currentNode = tree.getTreeNode();
		// HierarchyNodeData data = (HierarchyNodeData) currentNode.getData();
		//
		// if (data.isLocated())
		// return Boolean.TRUE;
		// else
		// return null;

		return Boolean.FALSE;
	}

	/**
	 * Returning a set with one empty key instance will force the entire tree to
	 * be rerendered.
	 */
	public Set<ListRowKey> getAjaxKeySet()
	{
		Set<ListRowKey> keySet = new HashSet<ListRowKey>();
		ListRowKey key = new ListRowKey();
		keySet.add(key);
		return keySet;
	}

	/**
	 * @return A flag indicating whether the node selector (i.e. checkboxes) in
	 *         any node of the source hierarchy tree has been checked.
	 */
	public boolean isAtLeastOneSourceTreeCheckboxChecked()
	{
		Collection<TreeNode> checkedSourceTreeNodes = viewHost.getSourceTreeCheckedNodes();
		return checkedSourceTreeNodes != null && checkedSourceTreeNodes.size() > 0;
	}

	/**
	 * @return Current value of the property <em>checkedNodes</em>.
	 */
	public Collection<TreeNode> getCheckedNodes()
	{
		Collection<TreeNode> checkedNodesCopy = new ArrayList<TreeNode>();
		if (checkedNodes != null)
			checkedNodesCopy.addAll(checkedNodes);

		return checkedNodesCopy;
	}

	/**
	 * Build a collection of node data keys corresponding to nodes, whose
	 * checkboxes have been checked in the hierarchy tree reflecting this
	 * object.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String copyCheckboxes()
	{
		viewHost.clearAllLocationHighlights();

		lastLocatedNode = null;
		checkedNodes = new ArrayList<TreeNode>();

		try
		{
			tree.walkModel(FacesContext.getCurrentInstance(), new DataVisitor()
			{
				public void process(FacesContext arg0, Object arg1, Object arg2)
					throws IOException
				{
					ListRowKey nodeKey = (ListRowKey) arg1;
					UITree tree = (UITree) arg2;
					TreeNode node = tree.getTreeNode(nodeKey);

					HierarchyNodeData nodeData = (HierarchyNodeData) node.getData();
					if (nodeData.isChecked())
						checkedNodes.add(node);
				}
			}, null, null, tree);
		}
		catch (IOException e)
		{
		}

		if (checkedNodes.isEmpty())
			errorUtil.addBundleMessage("no_nodes_checked");

		return null;
	}

	/**
	 * Uncheck all checkboxes in the hierarchy tree reflecting this object.
	 */
	void clearCheckboxes()
	{
		checkedNodes = null;

		try
		{
			tree.walkModel(FacesContext.getCurrentInstance(), new DataVisitor()
			{
				public void process(FacesContext arg0, Object arg1, Object arg2)
					throws IOException
				{
					ListRowKey nodeKey = (ListRowKey) arg1;
					UITree tree = (UITree) arg2;
					HierarchyNodeData nodeData = (HierarchyNodeData) tree.getTreeNode(nodeKey).getData();
					nodeData.setChecked(false);
				}
			}, null, null, tree);
		}
		catch (IOException e)
		{
		}
	}

	/**
	 * Clear all location highlights left over from a previous operation, in
	 * preparation for display of the <em>Locate</em> modal panel.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void clearLocationHighlights(ActionEvent event)
	{
		try
		{
			tree.walkModel(FacesContext.getCurrentInstance(), new DataVisitor()
			{
				public void process(FacesContext arg0, Object arg1, Object arg2)
					throws IOException
				{
					ListRowKey nodeKey = (ListRowKey) arg1;
					UITree tree = (UITree) arg2;
					HierarchyNodeData nodeData = (HierarchyNodeData) tree.getTreeNode(nodeKey).getData();
					nodeData.setLocated(false);
				}
			}, null, null, tree);
		}
		catch (IOException e)
		{
		}
	}

	/**
	 * @return Packaged values submitted from the page, and collectively
	 *         representing the key used to identify the <em>event</em> source
	 *         node.
	 */
	private NodeShortKey getCurrentEventSourceNodeKey(ActionEvent event)
	{
		Map<String, Object> attributes = event.getComponent().getAttributes();

		String id = (String) attributes.get("nodeId");
		String producerId = (String) attributes.get("nodeProducerId");
		String producerProfile = (String) attributes.get("nodeProducerProfile");

		return new NodeShortKey(id, producerId, producerProfile);
	}

	/**
	 * @return Tree model node corresponsing to the key data supplied in
	 *         <em>key</em>.
	 */
	private TreeNode getModelNode(NodeShortKey key)
	{
		TreeNode modelNode = null;

		List<Object> walkParameters = new ArrayList<Object>();
		walkParameters.add(tree);
		walkParameters.add(key);

		try
		{
			tree.walkModel(FacesContext.getCurrentInstance(), new DataVisitor()
			{
				public void process(FacesContext arg0, Object arg1, Object arg2)
					throws IOException
				{
					@SuppressWarnings("unchecked")
					List<Object> walkParameters = (List<Object>) arg2;
					UITree tree = (UITree) walkParameters.get(0);
					NodeShortKey key = (NodeShortKey) walkParameters.get(1);

					ListRowKey nodeKey = (ListRowKey) arg1;
					TreeNode node = tree.getTreeNode(nodeKey);
					HierarchyNodeData nodeData = (HierarchyNodeData) node.getData();
					if (nodeData.getNodeId().equals(key.getKeyNodeId()))
						walkParameters.add(node);
				}
			}, null, null, walkParameters);
		}
		catch (IOException e)
		{
		}

		modelNode = (TreeNode) walkParameters.get(2);
		return modelNode;
	}

	/**
	 * @param event
	 *        JSF-fired event indicating that a user action has occurred in the
	 *        corresponding tree.
	 * 
	 * @return The tree component, whose direct or indirect descendant node
	 *         triggered the drag operation, which eventually resulted in
	 *         <em>event</em>.
	 */
	private UITree getDragEventSourceTree(DropEvent dropEvent)
	{
		Draggable source = dropEvent.getDraggableSource();

		if (source instanceof UITree)
			return ((UITree) source);

		if (source instanceof UITreeNode)
		{
			UITreeNode sourceComponent = (UITreeNode) source;
			return (UITree) sourceComponent.getParent();
		}

		return null;
	}

	/**
	 * @param event
	 *        JSF-fired event indicating that a user action has occurred in the
	 *        corresponding tree.
	 * 
	 * @return The tree component, whose direct or indirect descendant node
	 *         triggered <em>event</em>.
	 */
	private UITree getEventTargetTree(FacesEvent event)
	{
		UIComponent component = event.getComponent();

		if (component instanceof UITree)
			return ((UITree) component);

		if (component instanceof UITreeNode)
			return ((UITree) component.getParent());

		return null;
	}

	/**
	 * Respond to user clicking on the <em>Show All Subordinates</em> context
	 * menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void showAllSubordinates(ActionEvent event)
	{
		NodeShortKey key = getCurrentEventSourceNodeKey(event);

		TreeNode sourceNode = getModelNode(key);
		String keyProducerId = key.getKeyProducerId();
		String keyProducerProfile = key.getKeyProducerProfile();

		viewHost.downlineSearch(sourceNode, keyProducerId, keyProducerProfile);
	}

	/**
	 * Respond to user's click on the <em>Locate</em> button.
	 * 
	 * @return A flag inicating whether the node to be located was found.
	 */
	boolean locate(HierarchyNodeKey key)
	{
		List<Object> walkParameters = new ArrayList<Object>();
		walkParameters.add(0, tree);
		walkParameters.add(1, key);
		walkParameters.add(2, Boolean.FALSE);
		lastLocatedNode = null;

		try
		{
			tree.walkModel(FacesContext.getCurrentInstance(), new DataVisitor()
			{
				public void process(FacesContext arg0, Object arg1, Object arg2)
					throws IOException
				{
					@SuppressWarnings("unchecked")
					List<Object> walkParameters = (List<Object>) arg2;
					UITree tree = (UITree) walkParameters.get(0);
					HierarchyNodeKey key = (HierarchyNodeKey) walkParameters.get(1);

					ListRowKey nodeKey = (ListRowKey) arg1;
					TreeNode node = tree.getTreeNode(nodeKey);
					HierarchyNodeData nodeData = (HierarchyNodeData) node.getData();
					if (nodeData.getNodeKey().equalsAtBusinessLevel(key))
					{
						tree.queueNodeExpand(nodeKey);
						nodeData.setLocated(true);
						walkParameters.add(2, Boolean.TRUE);
						walkParameters.add(3, node);
					}
					else
					{
						nodeData.setLocated(false);
					}
				}
			}, null, null, walkParameters);
		}
		catch (IOException e)
		{
		}

		Boolean isNodeFound = (Boolean) walkParameters.get(2);
		if (isNodeFound.booleanValue())
			lastLocatedNode = (TreeNode) walkParameters.get(3);

		return isNodeFound.booleanValue();
	}

	/**
	 * Respond to user clicking on the <em>Move History</em> context menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void showMoveHistory(ActionEvent event)
	{
		NodeShortKey key = getCurrentEventSourceNodeKey(event);
		String keyProducerId = key.getKeyProducerId();
		String keyProducerProfile = key.getKeyProducerProfile();

		HieruplModel model = new HieruplModelImpl();
		model.setCompanyCode(viewHost.getCompanyCode().trim().toUpperCase());
		model.setAgentId(keyProducerId);
		model.setAgentProfile(keyProducerProfile);

		HierarchyNodeKey nodeKey = new HierarchyNodeKey(model);
		locate(nodeKey);

		// Identify tree node, whose move history is to be provided.
		TreeNode selectedNode = getModelNode(key);

		// Retrieve history of the move of the node identified above,
		// and wrap it in the applicable presentation object.
		HierarchyChange move = viewHost.getChangeHistory(selectedNode);
		moveHistory = new HierarchyChangeHistoryView(move);
	}

	/**
	 * Respond to user clicking on the <em>Properties</em> context menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void showNodeProperties(ActionEvent event)
	{
		NodeShortKey key = getCurrentEventSourceNodeKey(event);
		String keyProducerId = key.getKeyProducerId();
		String keyProducerProfile = key.getKeyProducerProfile();

		HieruplModel model = new HieruplModelImpl();
		model.setCompanyCode(viewHost.getCompanyCode().trim().toUpperCase());
		model.setAgentId(keyProducerId);
		model.setAgentProfile(keyProducerProfile);

		HierarchyNodeKey nodeKey = new HierarchyNodeKey(model);
		locate(nodeKey);
	}

	/**
	 * Respond to user clicking on the <em>Print Tree Hierarchy</em> context
	 * menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void printHierarchyTree(ActionEvent event)
	{
		NodeShortKey key = getCurrentEventSourceNodeKey(event);
		TreeNode printRoot = cloneBranch(getModelNode(key));

		PPlusUserContext userContext = (PPlusUserContext) viewHost.getUserContext();
		userContext.setUserData(printRoot);
	}

	/**
	 * @return A deep copy of the hierarchy tree branch rooted at
	 *         <em>source</em>.
	 */
	private TreeNode cloneBranch(TreeNode source)
	{
		if (source == null)
			return null;

		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		HierarchyNodeKey copyKey = new HierarchyNodeKey(sourceData.getNodeKey());
		HierarchyNodeData copyData = new HierarchyNodeData(copyKey, sourceData);

		TreeNode copyNode = new TreeNodeImpl();
		copyNode.setData(copyData);

		@SuppressWarnings("unchecked")
		Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> children = source.getChildren();
		while (children.hasNext())
		{
			TreeNode child = children.next().getValue();
			TreeNode childCopy = cloneBranch(child);

			HierarchyNodeData childCopyData = (HierarchyNodeData) childCopy.getData();
			HierarchyNodeKey childCopyKey = childCopyData.getNodeKey();
			copyNode.addChild(childCopyKey, childCopy);
			childCopy.setParent(copyNode);
		}

		return copyNode;
	}

	/**
	 * Respond to user clicking on the <em>Print Entire Hierarchy</em> context
	 * menu item.
	 * 
	 * @param event
	 *        JSF-fired event encapsulating information related to the user's
	 *        action.
	 */
	public void printEntireHierarchy(ActionEvent event)
	{
		// Identify producer, for whom the report will be generated.
		NodeShortKey key = getCurrentEventSourceNodeKey(event);
		TreeNode selectedNode = getModelNode(key);

		HierarchyNodeData selectedData = (HierarchyNodeData) selectedNode.getData();
		HierarchyNodeKey selectedKey = new HierarchyNodeKey(selectedData.getNodeKey());

		// Build report input parameters.
		HashMap<String, Object> parameterMap = new HashMap<String, Object>();
		parameterMap.put(REPORT_PRODUCER_KEY, selectedKey);
		parameterMap.put(REPORT_EFF_DATE, viewHost.getEffectiveDate());

		// Put report input parameters in user context, for the report generator
		// to access.
		PPlusUserContext userContext = (PPlusUserContext) viewHost.getUserContext();
		userContext.setUserData(parameterMap);
	}

	/**
	 * Copy each of those nodes in the source hierarchy tree, whose checkboxes
	 * have been checked when the <em>Copy</em> button was pressed, to the
	 * location indicated by node attributes submitted along with the given
	 * <em>event</em>.
	 */
	public void pasteCheckedSourceNodes(ActionEvent event)
	{
		viewHost.clearAllLocationHighlights();
		lastLocatedNode = null;

		Collection<TreeNode> checkedSourceTreeNodes = viewHost.getSourceTreeCheckedNodes();
		NodeShortKey key = getCurrentEventSourceNodeKey(event);
		TreeNode pasteTarget = getModelNode(key);

		try
		{
			// Validate the change.
			editProposedChange(checkedSourceTreeNodes, pasteTarget);

			// Copy pasted nodes into their new location.
			for (TreeNode node : checkedSourceTreeNodes)
			{
				HierarchyChange change = new HierarchyChange(errorUtil);
				change.execute(node, pasteTarget, checkedSourceTreeNodes);
				viewHost.saveChange(change);
			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Respond to user's dropping of a tree node.
	 * 
	 * @param event
	 *        The JSF-fired event encapsulating information associated with a
	 *        tree node being dropped.
	 */
	public void onNodeDrop(DropEvent event)
	{
		viewHost.clearAllLocationHighlights();
		lastLocatedNode = null;

		// Get the dragged tree node.
		UITree sourceTree = getDragEventSourceTree(event);
		ListRowKey dragSourceNodeModelKey = (ListRowKey) event.getDragValue();
		TreeNode dragSourceNode = sourceTree.getTreeNode(dragSourceNodeModelKey);

		// Get the tree node, which received the drop event.
		UITree targetTree = getEventTargetTree(event);
		ListRowKey dropTargetNodeModelKey = (ListRowKey) event.getDropValue();
		TreeNode dropTargetNode = targetTree.getTreeNode(dropTargetNodeModelKey);

		try
		{
			// Validate the change.
			Collection<TreeNode> dragSourceNodeSet = new ArrayList<TreeNode>();
			dragSourceNodeSet.add(dragSourceNode);
			editProposedChange(dragSourceNodeSet, dropTargetNode);

			// Copy the dragged node into new location.
			HierarchyChange change = new HierarchyChange(errorUtil);
			change.execute(dragSourceNode, dropTargetNode, null);
			viewHost.saveChange(change);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
		}
	}

	private void editProposedChange(Collection<TreeNode> newChildren, TreeNode newParent)
		throws BusinessObjectException
	{
		HierarchyNodeData newParentData = (HierarchyNodeData) newParent.getData();
		HierarchyNodeKey newParentKey = newParentData.getNodeKey();
		int newParentLevel = newParentData.getModel().getHierarchyLevel().intValue();

		for (TreeNode newChild : newChildren)
		{
			// Change is not allowed if the superior of the producer in the
			// source
			// node is the same as the superior of the producer corresponding to
			// the target node.
			TreeNode oldParent = newChild.getParent();
			HierarchyNodeData oldParentData = (HierarchyNodeData) oldParent.getData();
			HierarchyNodeKey oldParentKey = oldParentData.getNodeKey();

			if (newParentKey.equalsAtBusinessLevel(oldParentKey))
			{
				BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_same_superiors"));
				throw new BusinessObjectException(msg);
			}

			HierarchyNodeData newChildData = (HierarchyNodeData) newChild.getData();
			HierarchyNodeKey newChildKey = newChildData.getNodeKey();

			// Change is not allowed if a node with producer matching that in
			// the
			// source node is already a child of the target node.
			@SuppressWarnings("unchecked")
			Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> existingChildrenIterator = newParent.getChildren();
			while (existingChildrenIterator.hasNext())
			{
				TreeNode existingChild = existingChildrenIterator.next().getValue();
				HierarchyNodeData existingChildData = (HierarchyNodeData) existingChild.getData();
				HierarchyNodeKey existingChildKey = existingChildData.getNodeKey();

				if (newChildKey.equalsAtBusinessLevel(existingChildKey))
				{
					BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_subordinate_exists"));
					throw new BusinessObjectException(msg);
				}
			}

			// Hierarchy level of a producer in a child node must be less than
			// that of a producer in its parent node.
			int newChildLevel = newChildData.getModel().getHierarchyLevel().intValue();
			if (newChildLevel >= newParentLevel)
			{
				BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("invalid_change_wrong_level"));
				throw new BusinessObjectException(msg);
			}
		}
	}

	/**
	 * Clear all user input, search results, and tree contents from this
	 * Hierarchy Tree view.
	 */
	void clearView()
	{
		taxId = null;
		name = null;
		id = null;
		profile = null;
		matchingAgreements = null;

		tree = null;
		isNodeRenderedOpen = null;

		treeModel = null;
		checkedNodes = null;
		lastLocatedNode = null;
	}

	/**
	 * Container for key data related to a selected tree node.
	 */
	private class NodeShortKey
		implements Serializable
	{
		private static final long serialVersionUID = 7840457366327684892L;

		private String keyNodeId = null;
		private String keyProducerId = null;
		private String keyProducerProfile = null;

		/**
		 * Constructor.
		 */
		private NodeShortKey(String keyNodeId, String keyProducerId, String keyProducerProfile)
		{
			this.keyNodeId = keyNodeId;
			this.keyProducerId = keyProducerId;
			this.keyProducerProfile = keyProducerProfile;
		}

		/**
		 * @return Current value of the property <em>keyNodeId</em>.
		 */
		private String getKeyNodeId()
		{
			return keyNodeId;
		}

		/**
		 * @return Current value of the property <em>keyProducerId</em>.
		 */
		private String getKeyProducerId()
		{
			return keyProducerId;
		}

		/**
		 * @return Current value of the property <em>keyProducerProfile</em>.
		 */
		private String getKeyProducerProfile()
		{
			return keyProducerProfile;
		}
	}
}
