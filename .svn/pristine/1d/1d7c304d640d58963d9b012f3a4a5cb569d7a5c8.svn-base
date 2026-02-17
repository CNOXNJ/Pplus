/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treenodes.schema;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.exceptions.BaseException;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.exceptions.XGExceptionBuilder;
import com.csc.fsg.life.xg.schema.validators.datatype.DataTypeValidator;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.utils.Converter;

public class ValueMutableTreeNode extends XGTreeNode implements ISchemaTreeNode {

	private static final long serialVersionUID = -6895605166474299202L;

	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	private ITreeModel schemaModel = null;
    private BaseTypeNode _tNode;
    private int occrIndex = 0;
    private XGObject _value;
    boolean _hasChanged;
    boolean _choiceEditable = true;
    private int indexAtDeletion = 0;

    int _valueNodeID = -1;

    private static int VALUE_NODE_ID_COUNTER = 0;
    private static boolean TURN_OFF_VALUE_VALIDATION = false;

    public boolean isRequired() {
        if (_tNode instanceof RootTypeNode) {
            return true;
        }
		if (_tNode instanceof AttributeTypeNode) {
		    return _tNode.getIsRequired();
		}
		if (_tNode instanceof ElementTypeNode) {
		    return (_tNode.getMinOccurs() > 0);
		}
		return true;
    }

    private String toStringValue = null;
    public String toString() {
    	if( toStringValue != null ) return toStringValue;
    	
        StringBuilder sb = new StringBuilder(100);
        sb.append(_tNode.toString());
//        if (isEditable()) {
//        	sb.append("::");
//        if ((_value != null) && (_value.toString().trim().length() > 0)) {
//            sb.append(_value);
//        }
//        }

        int occrCount = getMaxOccurs();
        if (occrCount > 1 || occrCount == Constants.MAX_OCCURS_UNBOUNDED )
            sb.append("(" + occrIndex + ")");
        sb.trimToSize();
        toStringValue = sb.toString();
        return toStringValue;
    }

    public int getMaxOccurs() {
        String maxOccrs = getMaxOccursString();
        int occursCount = 0;
        if (maxOccrs.equals(" unbounded "))
            occursCount = Constants.MAX_OCCURS_UNBOUNDED; // unbounded indicator
        else {
            try {
                occursCount = Integer.parseInt(maxOccrs);
            } catch (Exception e) {
                //e.printStackTrace();
                occursCount = 0;
            }
        }

        return occursCount;
    }

    public ValueMutableTreeNode(BaseTypeNode tNode) {
        _tNode = tNode;
        setUserObject(this);
        _hasChanged = false;
        _valueNodeID = ValueMutableTreeNode.getNextValueNodeID();
        maxOccurs = getMaxOccurs();
    }

    public void dump(StringBuffer sb) {
    }

    /**
     * @see IValueNode#getNodeName()
     */
    public String getNodeName() {
        return _tNode.getName();
    }

    /**
     * @see IValueNode#getNodeValue()
     */
    public XGObject getNodeValue() {
        return _value;
    }

    public static void setTURN_OFF_VALUE_VALIDATION(boolean value) {
        TURN_OFF_VALUE_VALIDATION = value;
    }

    public boolean setValue(String value, boolean clone, boolean deferChoice) throws Exception {
        XGObject valObject = new XGObject(value);
        return setValue(valObject, clone, deferChoice);
    }

    public boolean setValue(XGObject value, boolean clone, boolean deferChoice) throws Exception {
        if (!TURN_OFF_VALUE_VALIDATION) {
            Vector<BaseTypeNode> siblings = getMyChoiceParentSiblings(this);
            if (siblings.size() != 0) {
                // check if any of the sibling has a value filled
                Iterator<BaseTypeNode> iter = siblings.iterator();
                //				while (iter.hasNext()) {
                //					ValueMutableTreeNode element = (ValueMutableTreeNode)
                // iter.next();
                //					if( hasAValueNode(element) ) {
                //						System.out.println("Cannot set the value
                // "+getCompletePath());
                //						break;
                //					}
                //				}

            }

            if (!clone && !_tNode.hasEnumList() && validate(value.toString()) == false) {
                return false;
            }
            boolean valueReset = false;
            //check for value reset
            if ((_value != null) && (_value.toString().trim().length() > 0)
                    && (value == null || value.toString().trim().length() <= 0)) {
                valueReset = true;
            }

            // check for Allow Values
            // set first value from allow value if the value passed in is not in
            // the allow vals list
            // if no allow vals, set the incoming
            if (value != null && _tNode.hasEnumList()) {
                if (_tNode.getEnumList().contains(value.toString())) {
                    _value = value;
                } else {
                    log.warn("WARNING: The value " + value + " is not in the list of allowed value for :\n\t\t"
                            + getCompletePath());
                    log.warn("\t\tALLOWED VALs for " + this.toString() + " are : "
                            + Converter.list2StrBuffer(_tNode.getEnumList(), "|"));
                    Object defValue = _tNode.getEnumList().get(0);
                    log.warn("\t\tINFO: Using the first value from the Allowable values for this field '"
                            + defValue + "'");

                    _value = new XGObject(defValue);
                }
            } else {
                _value = value;
            }
            if (getTNode().getChoiceConstraint() != null) {

                int dssd = 0;
            }

            if (!deferChoice) {
                if (!clone && hasChoiceConstraint() && valueReset) {
                    triggerChoiceConstraint(true, valueReset);
                } else {
                    triggerChoiceConstraint(false, valueReset);
                }
            }
            if (!clone) {
                String iddatatype = _tNode.getDataType();
                if (iddatatype != null) {
                    if (iddatatype.equals("ID")) {
                        DataTypeValidator.addID(_tNode.getNodeID(), _value.toString());
                    }
                }
            }
        } else {
            _value = value;

        }
        //		_value = Utils.escapeSpecialEntities(_value);
        return true;
    }

    private Vector<BaseTypeNode> getMyChoiceParentSiblings(ValueMutableTreeNode valueMutableTreeNode) {
        Vector<BaseTypeNode> siblings = new Vector<BaseTypeNode>();
        BaseTypeNode baseNode = valueMutableTreeNode.getTNode();
        ChoiceCompositorNode ccn = (ChoiceCompositorNode) baseNode.getChoiceConstraint();

        if (ccn != null) {
            List<BaseTypeNode> choiceChildren = ccn.getChildNodes();
            for (Iterator<BaseTypeNode> iter = choiceChildren.iterator(); iter.hasNext();) {
                BaseTypeNode choiceChild = iter.next();
                if (!(valueMutableTreeNode.getCompletePath().indexOf("/" + choiceChild.getName() + "/") != -1)) {

                    //		           	ValueMutableTreeNode treeParent =
                    // (ValueMutableTreeNode)((ValueMutableTreeNode)child).getParent();
                    //					BaseTypeNode parent = tNode.getParent();

                    siblings.add(choiceChild);
                }
            }
        }
        return siblings;
    }

    public static final Vector<ValueMutableTreeNode> getMembersOfTheSameChoice(ValueMutableTreeNode child) {
        Vector<ValueMutableTreeNode> siblings = new Vector<ValueMutableTreeNode>();
        if (child.hasChoiceConstraint()) {
            BaseTypeNode tNode = child.getTNode();
            ValueMutableTreeNode treeParent = (ValueMutableTreeNode) child.getParent();
            BaseTypeNode parent = tNode.getParent();

            Enumeration children = treeParent.children();

            while (children.hasMoreElements()) {
                ValueMutableTreeNode element = (ValueMutableTreeNode) children.nextElement();
                if (element.getTNode().getParent() == parent) {
                    siblings.add(element);
                }
            }
        }
        return siblings;
    }

    private void triggerChoiceConstraint(boolean v, boolean reset) {
        ValueMutableTreeNode root = getRootNode();
        if (root != null && _tNode.getChoiceConstraint() != null) {
            int siblings = root.getChildCount();
            ValueMutableTreeNode vSiblingNode = null;
            for (int i = 0; i < siblings; i++) {
                vSiblingNode = (ValueMutableTreeNode) root.getChildAt(i);
                if (vSiblingNode.getNodeId() != getNodeId() && !isCloneAtLevel(vSiblingNode)) {
                    vSiblingNode.setChoiceEditable(v, this, reset);
                }
            }
        }
    }

    //call it from triggerNode only.
    private boolean isCloneAtLevel(ValueMutableTreeNode vSiblingNode) {
        TreeNode[] path = this.getPath();
        boolean isCloneAtLevel = false;
        for (int i = 0; i < path.length; i++) {
            ValueMutableTreeNode pathNode = (ValueMutableTreeNode) path[i];
            if (pathNode.getNodeId() == vSiblingNode.getNodeId()
                    && pathNode.get_valueNodeID() != vSiblingNode.get_valueNodeID()) {
                isCloneAtLevel = true;
            }
        }
        return isCloneAtLevel;
    }

    /**
     * Sets the choiceEditable
     * 
     * @param choiceEditable
     *            The choiceEditable to set
     */
    public void setChoiceEditable(boolean choiceEditable, ValueMutableTreeNode triggerNode, boolean reset) {

        if (
        //		triggerNode.getChoiceNodeID() == getChoiceNodeID()
        //		&&
        !partOfSameGroup(triggerNode) && !isPartOfSameAncestorNoChoiceNode(triggerNode)) {
            _choiceEditable = choiceEditable;
        }
        if (reset) {
            _choiceEditable = true;
        }
        //			if (!_choiceEditable)
        {
            int childCount = getChildCount();
            ValueMutableTreeNode vChildNode = null;
            for (int i = 0; i < childCount; i++) {
                vChildNode = (ValueMutableTreeNode) getChildAt(i);
                if (vChildNode.getNodeId() != triggerNode.getNodeId() && !triggerNode.isCloneAtLevel(vChildNode)) {
                    vChildNode.setChoiceEditable(false, triggerNode, reset);
                }
            }
        }
    }

    private boolean isPartOfSameAncestorNoChoiceNode(ValueMutableTreeNode triggerNode) {
        return (((ValueMutableTreeNode) triggerNode.getSharedAncestor(this)).getNodeId() > this.getChoiceNodeID());
    }

    private ValueMutableTreeNode getRootNode() {
        if (_tNode.getNode_type() == Constants.ROOT_TYPE_NODE) {
            return this;
        } else if (getParent() != null) {
            return ((ValueMutableTreeNode) getParent()).getRootNode();
        }
        return null;
    }

    int getChoiceNodeID() {
        return _tNode.getChoiceConstraintNodeID();
    }

    int getNodeId() {
        return _tNode.getNodeID();
    }

    public boolean hasChoiceConstraint() {
        if (_tNode.getChoiceConstraintNodeID() != Constants.CHOICE_CONSTRAINT_NODE_ID_NOT_FOUND) {
            return true;
        }
        return false;
    }

    public String getNodeType() {
        return _tNode.getNodeType();
    }

    public boolean isCloneable() {
        int maxOccurs = getTNode().getMaxOccurs();
        if (maxOccurs == Constants.MAX_OCCURS_UNBOUNDED) {
            return true;
        } else if (maxOccurs > 1) {
            return checkSiblingCount(maxOccurs);
        }
        return false;
    }

    private boolean checkSiblingCount(int maxOccurs) {
        if (getOccurancesCount() >= maxOccurs) {
            return false;
        }
        return true;
    }

    public String getName() {
        return _tNode.getName();
    }

    /**
     * @see IPPWTreeNode#canHaveComments()
     */
    public boolean canHaveComments() {
        return false;
    }

    /**
     * @see IPPWTreeNode#canBeDeleted()
     */
    public int canBeDeleted() {
        if (_tNode.getNode_type() == Constants.ROOT_TYPE_NODE) {
            return -4;
        }
        if (_tNode.getIsRequired()) {
            return -1;
        }
		int currentoccurs = getOccurancesCount();
		if (currentoccurs == getTNode().getMinOccurs()) {
		    return -2;
		}
		//			else
		//				{
		//				if (currentoccurs == 1)
		//					{
		//					return -3;
		//				}
		//			}
        return 0;
    }

    public int getOccurancesCount() {
        if (getParent() != null) {
            ValueMutableTreeNode pNode = (ValueMutableTreeNode) this.getParent();
            return (pNode.getSiblingsOfType(this)).size();
        }
        return 0;
    }

    public List<ValueMutableTreeNode> deleteAllNodes() throws Exception {
        //DOUBLE CHECKING
        if (canBeDeleted() == 0) {
            ValueMutableTreeNode pNode = (ValueMutableTreeNode) this.getParent();
            List<ValueMutableTreeNode> siblingList = pNode.getSiblingsOfType(this);
            int siblingCount = 0;

            for (int i = 0; i < siblingList.size(); i++) {
                ValueMutableTreeNode cNode = siblingList.get(i);
                cNode.setIndexAtDeletion(cNode.getIndex());
                cNode.removeFromParent();
                siblingCount++;
            }
            //			return siblingCount;
            return siblingList;
        }
		throw new Exception("Nodes of type " + getName() + "cannot be deleted!");
    }

    //does not do any checks for use with removing and attaching parties
    public ArrayList<ValueMutableTreeNode> removeNodes() throws Exception {

        ValueMutableTreeNode pNode = (ValueMutableTreeNode) this.getParent();
        ArrayList<ValueMutableTreeNode> siblingList = pNode.getSiblingsOfType(this);
        int siblingCount = 0;

        for (int i = 0; i < siblingList.size() - 1; i++) {
            ValueMutableTreeNode cNode = siblingList.get(i);
            cNode.setIndexAtDeletion(cNode.getIndex());
            cNode.removeFromParent();
            siblingCount++;
        }
        return siblingList;

    }

    public ArrayList<ValueMutableTreeNode> getSiblingsOfType(ValueMutableTreeNode vNode) {
        //Called on a parent with childNode to get an arraylist of siblings of
        // type childNode
        ArrayList<ValueMutableTreeNode> siblingList = new ArrayList<ValueMutableTreeNode>();
        for (int i = 0; i < getChildCount(); i++) {
            ValueMutableTreeNode cNode = (ValueMutableTreeNode) getChildAt(i);
            if (cNode.getName().equals(vNode.getName())) {
                siblingList.add(cNode);
            }
        }
        return siblingList;
    }

    public ArrayList<ValueMutableTreeNode> getSiblingsOfType(String s) {
        //Called on a parent with childNode to get an arraylist of siblings of
        // type childNode
        ArrayList<ValueMutableTreeNode> siblingList = new ArrayList<ValueMutableTreeNode>();
        for (int i = 0; i < getChildCount(); i++) {
            ValueMutableTreeNode cNode = (ValueMutableTreeNode) getChildAt(i);
            if (cNode.getName().equals(s)) {
                siblingList.add(cNode);
            }
        }
        return siblingList;
    }

    private boolean validate(String value) throws Exception {
        //Only way to allow the user to blank an already entered value
        if (value == null || value.trim().length() == 0 || _tNode.getDataType() == null) {
            return true;
        }
		return DataTypeValidator.checkValue(this, value);
    }

    /**
     * Gets the tNode
     * 
     * @return Returns a BaseTypeNode
     */
    public BaseTypeNode getTNode() {
        return _tNode;
    }

    /**
     * Sets the tNode
     * 
     * @param tNode
     *            The tNode to set
     */
    public void setTNode(BaseTypeNode tNode) {
        _tNode = tNode;
    }

    public String getTooltipText() {
        String display = null;
        if ((display = super.getTooltipText()) != null) {
            return display;
        }
		display = "<html>MinOccurs: " + _tNode.getMinOccurs() + " <br>MaxOccurs: " + getMaxOccursString()
		        + " <br>Required: " + _tNode.getIsRequired();

		if (_tNode.getDataType() != null) {
		    display = display + " <br>Datatype: " + _tNode.getDataType();
		}
		return display;
    }

    public String getMaxOccursString() {
        return ((_tNode.getMaxOccurs() == Constants.MAX_OCCURS_UNBOUNDED) ? (" unbounded ") : Integer.toString(_tNode
                .getMaxOccurs()));
    }

    public ValueMutableTreeNode getClone(ValueMutableTreeNode childNode, boolean withValues) throws Exception {
        return clone(childNode, withValues);
    }

    public ValueMutableTreeNode clone(ValueMutableTreeNode childNode, boolean withValues) throws Exception {
        if (childNode.isCloneable()) {
            return cloneNode(childNode, withValues);
        }
		throw new Exception("This node is not cloneable");
    }

    public void addChild(ValueMutableTreeNode childNode, int childIndex) throws Exception {
        insert(childNode, childIndex);
        childNode.resetIndexAtDeletion();
    }

    private ValueMutableTreeNode cloneNode(ValueMutableTreeNode childNode, boolean withValues) throws Exception {
        ValueMutableTreeNode clonedNode = childNode.getTNode().getValueNode(this);
        clonedNode.removeFromParent();
        clonedNode.setChanged();
        if (withValues) {
            clonedNode.hydrateClone(childNode);
            //				clonedNode.setValue(childNode.getNodeValue());
        } else {
            clonedNode.setValue(new XGString(""), true, true);
        }
        int position = getIndex(childNode) + 1;
        insert(clonedNode, position);
        return clonedNode;
    }

    private void hydrateClone(ValueMutableTreeNode sourceNode) throws Exception {
        setValue(sourceNode.getNodeValue(), true, true);
        int childCount = getChildCount();
        int sourceChildCount = sourceNode.getChildCount();
        for (int j = 0; j < sourceChildCount; j++) {
            ValueMutableTreeNode sourceChildNode = (ValueMutableTreeNode) sourceNode.getChildAt(j);
            for (int i = 0; i < childCount; i++) {
                ValueMutableTreeNode clonedChildNode = (ValueMutableTreeNode) getChildAt(i);
                if (sourceChildNode.getName().equals(clonedChildNode.getName())) {
                    clonedChildNode.hydrateClone(sourceChildNode);
                }
            }
        }
    }

    /**
     * Gets the value
     * 
     * @return Returns a String
     */
    public String getValue() {
        if (_value != null && _value.objectValue() != null) {
            return _value.toString();
        }
        return null;
    }

    public boolean hasChanged() {
        return _hasChanged;
    }

    public void setChanged() {
        _hasChanged = true;
    }

    /**
     * Gets the choiceEditable
     * 
     * @return Returns a boolean
     */
    public boolean getChoiceEditable() {
        return _choiceEditable;
    }

    private boolean partOfSameGroup(ValueMutableTreeNode vNode) {
        if (_tNode.getParent() != null && vNode.getTNode().getParent() != null && _tNode.getParent() != null
                && _tNode.getParent().getNodeID() == vNode.getTNode().getParent().getNodeID()
                && _tNode.getParent().getNode_type() == Constants.GROUP_COMPOSITOR_NODE) {
            return true;
        }
        return false;
    }

    public String getDisplayName() {
        return _tNode.toString();
    }

    public boolean hasEnumList() {
        return _tNode.hasEnumList();
    }

    public List<String> getEnumList() {
        return _tNode.getEnumList();
    }

    public int getDataType() {
        if (_tNode.getDataType() == null)
            return -1;
        // need to be fixed
        return Datatypes.getType(_tNode.getDataType(), -1);
        //return -1;
    }

    public void printDataType() {
        log.info(_tNode.getName() + " : " + _tNode.getDataType());
    }

    //	public String getDataType() {
    //		return _tNode.getDataType();
    //	}

    public int getMinOccurs() {
        return _tNode.getMinOccurs();
    }

    //called on the parent
    //sSChildNode : sequenceSiblingChildNode
    public void insertSequenceSibling(ValueMutableTreeNode sSChildNode) {
        int lastSiblingPosition = getChildCount();
        for (int i = lastSiblingPosition - 1; i >= 0; i--) {
            ValueMutableTreeNode childNode = (ValueMutableTreeNode) getChildAt(i);
            //			if (childNode.getNodeName().equals(sSChildNode.getNodeName()))
            if (childNode.getNodeId() == sSChildNode.getNodeId()) {
                lastSiblingPosition = i + 1;
                break;
            }
        }
        insert(sSChildNode, lastSiblingPosition);
    }

    public int getIndex() {
        if (getParent() != null) {
            return getParent().getIndex(this);
        }
		return -1;
    }

    /**
     * Returns the vALUE_NODE_ID_COUNTER.
     * 
     * @return int
     */
    public static int getNextValueNodeID() {
        return VALUE_NODE_ID_COUNTER++;
    }

    /**
     * Returns the _valueNodeID.
     * 
     * @return int
     */
    public int get_valueNodeID() {
        return _valueNodeID;
    }

    /**
     * Sets the _valueNodeID.
     * 
     * @param _valueNodeID
     *            The _valueNodeID to set
     */
    public void set_valueNodeID(int _valueNodeID) {
        this._valueNodeID = _valueNodeID;
    }

    public void setIndexAtDeletion(int index) {
        indexAtDeletion = index;
    }

    public int getIndexAtDeletion() {
        return indexAtDeletion;
    }

    public void resetIndexAtDeletion() {

        indexAtDeletion = 0;
    }

    public void undoChange(boolean change) {
        _hasChanged = change;
    }

    public List<ISchemaTreeNode> getSiblingsOfType(ISchemaTreeNode node) {

        ValueMutableTreeNode vNode = (ValueMutableTreeNode) node;

        //Called on a parent with childNode to get an arraylist of siblings of
        // type childNode
        List<ISchemaTreeNode> siblingList = new ArrayList<ISchemaTreeNode>();

        for (int i = 0; i < getChildCount(); i++) {

            ValueMutableTreeNode cNode = (ValueMutableTreeNode) getChildAt(i);

            if (cNode.getName().equals(vNode.getName())) {

                siblingList.add(cNode);
            }
        }
        return siblingList;
    }

    public ValueMutableTreeNode getChildNode(String childName) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ValueMutableTreeNode child = (ValueMutableTreeNode) getChildAt(i);
            if (child.getName().equals(childName)) {
                return child;
            }
        }
        return null;

    }

    /**
     * Returns the tURN_OFF_VALUE_VALIDATION.
     * 
     * @return boolean
     */
    public static boolean isTURN_OFF_VALUE_VALIDATION() {
        return TURN_OFF_VALUE_VALIDATION;
    }

    //------------------------------------------------
    //		XML GATEWAY SPECIFIC METHODS
    //------------------------------------------------

    public int isValidDrop(ITreeNode trg) {
        return 0;
    }

    public String getElementName() {
        StringBuffer sb = new StringBuffer();
        sb.append(_tNode.toString());
        return sb.toString();
    }

    public String getCompletePath() {
        return getCompletePath(Constants.TREE_PATH_DELIMTER);
    }

    public String getCompletePath(String delim) {

        StringBuffer out = new StringBuffer();
        if (getParent() != null) {
            if (getParent() instanceof ValueMutableTreeNode)
                out.append(((ValueMutableTreeNode) getParent()).getCompletePath(delim));
            else
                out.append(((XGTreeNode) getParent()).getElementName());
            out.append(delim);
        }
        out.append(getElementName());
        return out.toString();

    }

    public String getCompletePath(boolean withOccurs) {

        StringBuffer out = new StringBuffer();
        if (getParent() != null) {
            if (getParent() instanceof ValueMutableTreeNode)
                out.append(((ValueMutableTreeNode) getParent()).getCompletePath(withOccurs));
            else
                out.append(((XGTreeNode) getParent()).getElementName());
            out.append(Constants.TREE_PATH_DELIMTER);
        }
        out.append(toString());
        return out.toString();

    }
    
    public void setNodeValue(XGObject value) throws XGException {
        try {
            setValue(value, false, false);
        } catch (Exception ex) {
            throw XGExceptionBuilder.buildXGException(ex, "ValueMutableTreeNode", "setNodeValue", ex.getMessage(),
                    BaseException.SEVERITY_HIGH);
        }
    }

    public ValueMutableTreeNode getLastChildNode(String childName) {
        int childCount = getChildCount() - 1;
        for (int i = childCount; i >= 0; i--) {
            ValueMutableTreeNode child = (ValueMutableTreeNode) getChildAt(i);
            if (child.getName().equals(childName)) {
                return child;
            }
        }
        return null;

    }

    public ITreeModel getModel() {
        // other than Root, all other nodes will return NULL
        return this.schemaModel;
    }

    public void setModel(ITreeModel schemaModel) {
        // Just for the root node
        this.schemaModel = schemaModel;
    }

    // starting at this node all the nodes in the subtree are reset
    public void resetSubTree() {
        _value = null;
        resetBaseNodeProperties();
        int childCount = getChildCount();
        if (childCount > 0) {
            for (int i = 0; i < childCount; i++) {
                ValueMutableTreeNode child = (ValueMutableTreeNode) getChildAt(i);
                child.resetSubTree();
            }
        }
    }

    // only this node is reset
    public void resetValue() {
        _value = null;
    }

    public int getOccrIndex() {
        return occrIndex;
    }

    public void setOccrIndex(int occrIndex) {
        this.occrIndex = occrIndex;
    }

    public boolean isAttribute() {
        return getTNode().isAttribute();
    }

    public int getAttrCount() {
        return getTNode().getAttrCount();
    }

    public boolean hasOnlyAttributes() {
        int attrCount = getTNode().getAttrCount();
        int childCount = getChildCount();

        if ((attrCount == childCount) && (attrCount > 0))
            return true;
        return false;
    }

    public String getStringPath() {
        TreeNode[] paths = getPath();
        String path = "";
        for (int i = 0; i < paths.length; i++) {
            ValueMutableTreeNode vNode = (ValueMutableTreeNode) paths[i];

            path += "/" + vNode.getTNode().getName();
        }
        return path;
    }

	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
