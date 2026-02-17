/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
 
package com.csc.fsg.life.xg.treenodes.schema;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.exceptions.XGException;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public abstract class BaseTypeNode implements Serializable {

	private static final long serialVersionUID = -8163649141688496381L;
	static int NODE_ID_COUNTER = 0;

	private int nodeID;

	// Caution: RootNode's Parent is null
	private BaseTypeNode parent;

	private String name;
	private String dataType;
	private int minOccurs;
	private int maxOccurs;
	private String fixedValue;
	//private boolean isEditable;
	private boolean isRequired;

	// Children nodes
	private List<BaseTypeNode> childNodes;

	// Attribute nodes.
	private List<BaseTypeNode> attrNodes;

	// the id of the first choice node parent
	private int choiceConstraintNodeID = Constants.DEFAULT_CHOICE_CONSTRAINT_NODE_ID;
	private BaseTypeNode choiceParent;

	// List of values.
	private List<String> enumList;

	public BaseTypeNode() {
		setNodeID(NODE_ID_COUNTER++);
	}

	/**
	 * Gets the attrNodes
	 * 
	 * @return Returns a ArrayList
	 */
	public List<BaseTypeNode> getAttrNodes() {
		if (attrNodes == null) {
			attrNodes = new ArrayList<BaseTypeNode>();
		}

		return attrNodes;
	}

	/**
	 * Sets the attrNodes
	 * 
	 * @param attrNodes The attrNodes to set
	 */
	public void setAttrNodes(List<BaseTypeNode> attrNodes) {
		this.attrNodes = attrNodes;
	}

	/**
	 * Gets the childNode
	 * 
	 * @return Returns a ArrayList
	 */
	public List<BaseTypeNode> getChildNodes() {
		if (childNodes == null) {
			childNodes = new ArrayList<BaseTypeNode>();
		}

		return childNodes;
	}

	/**
	 * Sets the childNode
	 * 
	 * @param childNode The childNode to set
	 */
	public void setChildNodes(List<BaseTypeNode> childNodes) {
		this.childNodes = childNodes;
	}

	/**
	 * Gets the dataType
	 * 
	 * @return Returns a String
	 */
	public String getDataType() {
		return dataType;
	}

	/**
	 * Sets the dataType
	 * 
	 * @param dataType The dataType to set
	 */
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	/**
	 * Gets the name
	 * 
	 * @return Returns a String
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name
	 * 
	 * @param name The name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	public boolean hasChildren() {
		if (childNodes != null && !childNodes.isEmpty()) {
			return true;
		}
		return false;
	}

	public boolean hasAttributes() {
		if (attrNodes != null && !attrNodes.isEmpty()) {
			return true;
		}
		return false;

	}

	/**
	 * Gets the parent
	 * 
	 * @return Returns a Node
	 */
	public BaseTypeNode getParent() {
		return parent;
	}

	/**
	 * Sets the parent
	 * 
	 * @param parent The parent to set
	 */
	public void setParent(BaseTypeNode parent) {
		this.parent = parent;
	}

	/**
	 * Gets a ValueMutableTreeNode for this node.
	 * @throws XGException 
	 */
	public ValueMutableTreeNode getValueNode(ValueMutableTreeNode visibleParent) 
			throws XGException {
		
		if (visibleParent == null) {
			throw new XGException("Visible Parent is null for element:"
					+ this.getName());
		}
		ValueMutableTreeNode vNode = null;

		short conflictVal = XGTreeNode.NO_CONFLICT;
		if( visibleParent.getConflict() != XGTreeNode.NO_CONFLICT )
			conflictVal = XGTreeNode.PATH_NEW;


		if (isVisible()) {
			vNode = new ValueMutableTreeNode(this);
			visibleParent.insertSequenceSibling(vNode);
		} else {
			vNode = visibleParent;
		}
		vNode.setConflict(conflictVal);
		if (hasAttributes()) {
			for (int i = 0; i < getAttrNodes().size(); i++) {
				BaseTypeNode n = getAttrNodes().get(i);
				n.getValueNode(vNode);
			}
		}

		if (hasChildren()) {
			for (int i = 0; i < getChildNodes().size(); i++) {
				BaseTypeNode n = childNodes.get(i);

				ValueMutableTreeNode nodeToAdd = null;
				if (!getVMTN(vNode, n))
					nodeToAdd = n.getValueNode(vNode);
			}
		}

		return vNode;
	}

	private boolean getVMTN(ValueMutableTreeNode element, BaseTypeNode bn) {
		String completePath = element.getCompletePath();
		if (completePath.indexOf("/" + bn.getName() + "/") >= 0)
			return true;
		return false;
	}

	public String toString() {

		return getName();
	}

	public abstract boolean isVisible();

	/**
	 * Gets the maxOccurs
	 * 
	 * @return Returns a int
	 */
	public int getMaxOccurs() {
		// System.out.println("Name" + getName() + "maxOccurs" + _maxOccurs);
		return maxOccurs;
	}

	/**
	 * Sets the maxOccurs
	 * 
	 * @param maxOccurs The maxOccurs to set
	 */
	public void setMaxOccurs(int maxOccurs) {
		this.maxOccurs = maxOccurs;
	}

	/**
	 * Gets the minOccurs
	 * 
	 * @return Returns a int
	 */
	public int getMinOccurs() {
		// System.out.println("Name" + getName() + "minOccurs" + _minOccurs);
		return minOccurs;
	}

	/**
	 * Sets the minOccurs
	 * 
	 * @param minOccurs The minOccurs to set
	 */
	public void setMinOccurs(int minOccurs) {
		this.minOccurs = minOccurs;
	}

	/**
	 * Gets the isRequired
	 * 
	 * @return Returns a boolean
	 */
	public boolean getIsRequired() {
		return isRequired;
	}

	/**
	 * Sets the isRequired
	 * 
	 * @param isRequired The isRequired to set
	 */
	public void setIsRequired(boolean isRequired) {
		this.isRequired = isRequired;
	}

	/**
	 * Gets the attrCount
	 * 
	 * @return Returns a int
	 */
	public int getAttrCount() {
		if (hasAttributes()) {
			return attrNodes.size();
		}
		return 0;
	}

	/**
	 * Gets the nodeID
	 * 
	 * @return Returns a int
	 */
	public int getNodeID() {
		return nodeID;
	}

	/**
	 * Sets the nodeID
	 * 
	 * @param nodeID The nodeID to set
	 */
	public void setNodeID(int nodeID) {
		this.nodeID = nodeID;
	}

	public abstract String getNodeType();

	/**
	 * Gets the node_type
	 * 
	 * @return Returns a int
	 */
	public int getNode_type() {
		return Constants.BASE_TYPE_NODE;
	}

	/**
	 * Gets the choiceConstraintNodeID
	 * 
	 * @return Returns a int
	 */
	public BaseTypeNode getChoiceConstraint() {
		if (choiceConstraintNodeID != Constants.CHOICE_CONSTRAINT_NODE_ID_NOT_FOUND) {
			intializeChoiceConstraint();
		}

		return choiceParent;

	}

	public void intializeChoiceConstraint() {
		choiceConstraintNodeID = Constants.CHOICE_CONSTRAINT_NODE_ID_NOT_FOUND;
		// _choiceParent = null;
		if (parent != null) {
			if (getNode_type() != Constants.ROOT_TYPE_NODE
					&& parent.getNode_type() == Constants.CHOICE_COMPOSITOR_NODE) {
				choiceParent = parent;
				choiceConstraintNodeID = parent.getNodeID();
			} else if (parent.getChoiceConstraint() != null) {
				choiceParent = parent.getChoiceConstraint();
				choiceConstraintNodeID = choiceParent.getNodeID();
			}
		}
	}

	/**
	 * Gets the choiceConstraintNodeID
	 * 
	 * @return Returns a int
	 */
	public int getChoiceConstraintNodeID() {
		if (choiceConstraintNodeID == Constants.DEFAULT_CHOICE_CONSTRAINT_NODE_ID) {
			intializeChoiceConstraint();
		}

		return choiceConstraintNodeID;
	}

	public boolean hasEnumList() {
		if (enumList != null && enumList.size() > 0) {
			return true;
		}
		return false;
	}

	/**
	 * Gets the enumList
	 * 
	 * @return Returns a StringList
	 */
	public List<String> getEnumList() {
		return enumList;
	}

	public void setEnumList(List<String> l) {
		enumList = l;
	}

	public String getPath() {
		return getName();
	}

	public BaseTypeNode getNextVisibleParent() {
		if (!parent.isVisible()) {
			return parent.getNextVisibleParent();
		}

		return parent;
	}

	public List<BaseTypeNode> getAllChildren() {
		List<BaseTypeNode> children = new ArrayList<BaseTypeNode>();

		children.addAll(getChildNodes());
		children.addAll(getAttrNodes());

		return children;
	}

	protected void setParentEditable() {
	}

	/**
	 * Returns the isAttribute.
	 * 
	 * @return boolean
	 */
	public boolean isAttribute() {
		return false;
	}

	public String getFixedValue() {
		return fixedValue;
	}

	public void setFixedValue(String fixedValue) {
		this.fixedValue = fixedValue;
	}

}
