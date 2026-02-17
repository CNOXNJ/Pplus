package com.csc.fsg.life.xg.treenodes;

import java.util.*;

import javax.swing.ImageIcon;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.ITreeModel;

public class XGTreeNode extends HideableTreeNode {

	private static final long serialVersionUID = -2295361296203215229L;

	protected TreePath oldParentPath;

	protected boolean ruleApplied;
	protected boolean functionApplied;
	protected boolean occrSpecificMapping;

	// For remapping.
	public static final short NO_CONFLICT = 0;
	public static final short PATH_CONFLICT = 1;
	public static final short TYPE_CONFLICT = 2;
	public static final short LENGTH_CONFLICT = 3;
	public static final short TYPE_LENGTH_CONFLICT = 4;
	public static final short PATH_NEW = 5;
	public static final short CHILD_PATH_CONFLICT = 6;
	
	private boolean removeRemapping = false;
	private List<XGTreeNode> possibleMatches;

	public List<XGTreeNode> getPossibleMatches() {
		return possibleMatches;
	}

	public void setPossibleMatches(List<XGTreeNode> possibleMatches) {
		this.possibleMatches = possibleMatches;
	}

	protected int dragCount = 0;
	public boolean isDirty;
	private String primaryPath = null;

	// RUNTIME uses these variables
	private boolean valueApplied = false;
	private Map<String, String> extraFields = new Hashtable<String, String>();
	private boolean expanded;
	protected int maxOccurs;

	public XGTreeNode() {
		super();
	}

	public XGTreeNode(Object arg0) {
		super(arg0);
	}

	public void setInitialIcon(ImageIcon initialIcon) {
	}

	public void setDraggedIcon(ImageIcon draggedIcon) {
	}

	public void setDroppedIcon(ImageIcon droppedIcon) {
	}

	public void setDropped(boolean isDropped) {
		this.isDropped = isDropped;
		setDirty(true);

	}

	public void setDragged(boolean isDragged) {
		this.isDragged = isDragged;
	}

	public void setDraggedNdropped(boolean isDraggedNDropped) {
		this.isDraggedNDropped = isDraggedNDropped;
	}

	public void setOldParentPath(TreePath path) {
		this.oldParentPath = path;
	}

	public TreePath getOldParentPath() {
		return oldParentPath;
	}

	public boolean isDropped() {
		return isDropped;
	}

	public boolean isDragged() {
		return isDragged;
	}

	public boolean isDraggedNDropped() {
		return isDraggedNDropped;
	}

	public void incrementDragCount() {
		dragCount++;
	}

	public void decrementDragCount() {
		dragCount--;
	}

	public int getDragCount() {
		return dragCount;
	}

	public int isValidDrop(ITreeNode srcNode) {
		return 0;
	}

	public boolean isDraggable() {
		if ( (conflict != NO_CONFLICT) ){
			if( removeRemapping ) return false;
			if((isUsedInMap || (!isLeaf() && hasAChildConflict(this)))){
				return (dragCount == 0);
			}
			return false;
		}

		return (isLeaf() || hasOnlyAttributes());
	}

	public boolean isDroppable() {
		if (conflict != NO_CONFLICT)
			return true;

		return (isLeaf() || hasOnlyAttributes());
	}

	public ImageIcon getInitialIcon() {
		Images imag = Images.getInstance();
		ImageIcon icon = null;
		if (isLeaf() || hasOnlyAttributes()) {
			if (isDragged()) { // mapped source nodes
				icon = getDraggedIcon();
			} else if (isDropped()) { // mapped target nodes
				icon = getDroppedIcon();
			} else if (isRoot()) {
				icon = imag.getDfltEmptyRoot();
			} else {
				icon = imag.getDfltMappable(); // unmapped nodes
			}
		} else {
			icon = expanded ? imag.treeOpenFolder : imag.treeClosedFolder;
		}

		// For remapping.
		if (conflict != NO_CONFLICT) {
			// Two sets of icons depending upon if this is used in a map or not.
			if (isUsedInMap) {
				if( conflict == PATH_CONFLICT )
					icon = imag.getUsedConflictIcon();
			}
//			else if( conflict == CHILD_PATH_CONFLICT ){
//				System.out.println("CHILD ICON:"+this);
//				icon = imag.getUsedChildConflictIcon();
//			}
			// For new paths in the target tree.
			if (conflict == PATH_NEW)
				icon = imag.getRemappingNew();

			// If the field has been marked for removal then.
			if (removeRemapping)
				icon = imag.getRemappingRemoved();
		}

		return icon;
	}

//	private void updateParentIcon(XGTreeNode pNode) {
//		XGTreeNode parent = (XGTreeNode) pNode.getParent();
//		if( parent == null ) return;
//		short parentConflict = parent.getConflict();
//		if( parentConflict != PATH_CONFLICT ){
//			parent.setConflict(CHILD_PATH_CONFLICT);//(Images.getInstance().getUsedChildConflictIcon());
//			updateParentIcon(parent);
//		}
//	}
//
	public boolean hasAChildConflict(XGTreeNode parent) {
		short parentConflict = parent.getConflict();
		if (parentConflict != NO_CONFLICT) {
			// Two sets of icons depending upon if this is used in a map or not.
			if (parent.getUsedInMap() == true ) {
				if( parentConflict == PATH_CONFLICT )
					return true;
			}
		}
		Enumeration pChildren = parent.children();
		while (pChildren.hasMoreElements()) {
			XGTreeNode pChild = (XGTreeNode) pChildren.nextElement();
			if( hasAChildConflict(pChild) )
				return true;
		}
		return false;
	}

	public void setConflict(short val) {
		conflict = val;
	}

	public short getConflict() {
		return conflict;
	}

	public void setUsedInMap(boolean val) {
		isUsedInMap = val;
	}

	public boolean getUsedInMap() {
		return isUsedInMap;
	}

	public void setRemoveRemapping(boolean val) {
		removeRemapping = val;
	}

	public boolean getRemoveRemapping() {
		return removeRemapping;
	}

	public ImageIcon getDraggedIcon() {
		return Images.getInstance().getDfltSourceNode();
	}

	public ImageIcon getDroppedIcon() {
		Images imag = Images.getInstance();
		ImageIcon icon = null;
		if (isRuleApplied() && isFunctionApplied()) {
			icon = imag.getDfltTargetNodeRuleFunc();
		} else if (isRuleApplied()) {
			icon = imag.getDfltTargetNodeRule();
		} else if (isFunctionApplied()) {
			icon = imag.getDfltTargetNodeFunc();
		} else if (isAssignedValue()) {
			icon = imag.getDfltConstantApplied();
		} else {
			icon = imag.getDfltTargetNode();
		}
		return icon;
	}

	public ImageIcon getDraggedNDroppedIcon() {
		Images imag = Images.getInstance();
		ImageIcon icon = null;

		if (isRuleApplied() && isFunctionApplied()) {
			icon = imag.getDfltTargetNodeRuleFunc();
		} else if (isRuleApplied()) {
			icon = imag.getDfltTargetNodeRule();
		} else if (isFunctionApplied()) {
			icon = imag.getDfltTargetNodeFunc();
		} else if (isAssignedValue()) {
			icon = imag.getDfltValue();
		} else {
			icon = imag.getDraggedNDroppedIcon();
		}
		return icon;
	}

	public boolean isAssignedValue() {
		return assignedValue;
	}

	public boolean isFunctionApplied() {
		return functionApplied;
	}

	public boolean isRuleApplied() {
		return ruleApplied;
	}

	public boolean isFilterRuleApplied() {
		if (isEligibleForPrimary())
			return ruleApplied;
		return false;
	}

	public void setAssignedValue(boolean assignedValue) {
		this.assignedValue = assignedValue;
		setDirty(true);
	}

	public void setFunctionApplied(boolean functionApplied) {
		this.functionApplied = functionApplied;
		setDirty(true);
	}

	public void setRuleApplied(boolean ruleApplied) {
		this.ruleApplied = ruleApplied;
		setDirty(true);
	}

	public Object clone() {
		XGTreeNode theClone = (XGTreeNode) super.clone();
		if (children != null) {
			for (int i = 0; i < children.size(); i++) {
				XGTreeNode child = (XGTreeNode) children.get(i);
				theClone.add((XGTreeNode) child.clone());
			}
		}
		return theClone;
	}

	// implementation will be in the derived classes
	// if the derived classes have no implementation then
	// the default value will be returned for the following methods

	public String getCompletePath(String delimter) {
		return null;
	}

	public String getElementName() {
		return toString();
	}

	public String getTooltipText() {
		StringBuffer sb = new StringBuffer();

		if (primaryPath != null)
			sb.append("PrimaryPath " + primaryPath + "  ");

		if (isAssignedValue()) {
			sb.append("Constant Value");
		} else if (isDropped()) {
			sb.append("Mapped");
			if (isRuleApplied() || isFunctionApplied()) {
				sb.append(" with ");
			}
			if (isRuleApplied()) {
				sb.append("Rule");
			}
			if (isFunctionApplied()) {
				if (isRuleApplied()) {
					sb.append(" & ");
				}
				sb.append("Function");
			}
		}
		if (isAssignedValue() || isRuleApplied() || isFunctionApplied()) {
			sb.append(" applied");
		}

		if (sb.length() > 0)
			return sb.toString();
		return null;
	}

	public int getDataType() {
		return -1;
	}

	// provide the implementation for these methods
	// in the subclasses. these methods are used by the runtime engine
	public ITreeModel getModel() {
		return null;
	}

	public XGObject getNodeValue() throws XGException {
		return null;
	}

	public void setNodeValue(XGObject value) throws XGException {
	}

	protected void resetBaseNodeProperties() {
		// reset all the drag drop flags
		setAssignedValue(false);
		setDragged(false);
		setDraggedNdropped(false);
		setDropped(false);
		setFunctionApplied(false);
		setRuleApplied(false);
		setOldParentPath(null);
	}

	public boolean isDirty() {
		return isDirty;
	}

	public void setDirty(boolean isDirty) {
		((XGTreeNode) getRoot()).isDirty = isDirty;
	}

	public boolean hasOnlyAttributes() {
		return false;
	}

	public boolean isAttribute() {
		return false;
	}

	public int getAttrCount() {
		return 0;
	}

	public boolean isEligibleForPrimary() {
		if (hasOnlyAttributes() && (!isAttribute()))
			return true;
		if (isDroppable() || isDropped())
			return false;
		if (isDraggedNDropped)
			return false;
		if (getChildCount() != 0
				&& ((XGTreeNode) getChildAt(0)).isAssignedValue())
			return false;
		return true;
	}

	public boolean isOccursNode() {
		// temp
//		if (toString().trim().endsWith(")")) {
//			// ')' character is only used to show that the node is occuring
//			// by no means it can be part of a label
//			return true;
//		}
		return maxOccurs > 1;
	}
	public int getMaxOccursValue(){
		return maxOccurs;
	}

	public String getPrimaryPath() {
		return primaryPath;
	}

	public void setPrimaryPath(String primaryPath) {
		this.primaryPath = primaryPath;
	}

	public boolean isOccursSpecificMapping() {
		return occrSpecificMapping;
	}

	public void setOccursSpecificMapping(boolean flag) {
		occrSpecificMapping = flag;
	}

	public boolean isValueApplied() {
		return valueApplied;
	}

	public void setValueApplied(boolean valueApplied) {
		this.valueApplied = valueApplied;
	}

	public String getExtraFieldValue(String key) {
		String retValue = extraFields.get(key);
		if (retValue == null)
			return "";
		return retValue;
	}

	public void setExtraFields(Map<String, String> exTable) {
		extraFields = exTable;
	}

	public void setExpanded(boolean b) {
		this.expanded = b;
	}
}
