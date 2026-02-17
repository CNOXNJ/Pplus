/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treenodes.schema;

import java.io.IOException;

import javax.swing.ImageIcon;

import org.apache.commons.logging.*;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.Text;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

/**
 * @author mgandham
 */
public class XMLTreeNode extends XGTreeNode implements ITreeNode {

	private static final long serialVersionUID = -1646720973876325163L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	private String userObjValue = "";
	public boolean isElement = false;

	private Node object = null;

	public XMLTreeNode(Element elem) {
		super();
		userObjValue = elem.getTagName();
		isElement = true;
		object = elem;
	}

	public XMLTreeNode(Attr attr) {
		super();
		userObjValue = "@" + attr.getName();
		isElement = false;
		object = attr;
	}

	public String toString() {
		return userObjValue;
	}

	public Node getNode() {
		return object;
	}

	public String getCompletePath() {
		return getCompletePath(Constants.TREE_PATH_DELIMTER);
	}

	public String getCompletePath(String delimter) {
		StringBuffer out = new StringBuffer();
		if (getParent() != null) {
			out.append(((XMLTreeNode) getParent()).getCompletePath(delimter));
			out.append(delimter);
		}
		out.append(toString());
		return out.toString();
	}

	public int getDataType() {
		return 0;
	}

	public String getElementName() {
		return userObjValue;
	}

	public ITreeModel getModel() {
		return null;
	}

	public String getNodeType() {
		return null;
	}

	public XGObject getNodeValue() {

		if (isElement) {
			Element thisElem = ((Element) object);
			if (thisElem.getChildNodes().getLength() == 1)
				return new XGString(
						((Text) (thisElem.getFirstChild())).getData());
			log.info("child count is not == 1 for "	+ thisElem.getTagName());
		} else {
			Attr thisAttr = ((Attr) object);
			return new XGString(thisAttr.getValue());
		}
		return null;
	}

	public boolean isRequired() {
		return false;
	}

	public void setNodeValue(XGObject value) {
		if (isElement) {
			Element thisElem = ((Element) object);
			Text textValue = thisElem.getOwnerDocument().createTextNode(value.toString());
			thisElem.appendChild(textValue);
		} else {
			Attr thisAttr = ((Attr) object);
			thisAttr.setValue(value.toString());
		}
	}

	// following methods are not required as these nodes are
	// not used for display

	public ImageIcon getDraggedIcon() {
		return null;
	}

	public ImageIcon getDraggedNDroppedIcon() {
		return null;
	}

	public ImageIcon getDroppedIcon() {
		return null;
	}

	public ImageIcon getInitialIcon() {
		return null;
	}

	public String getTooltipText() {
		return null;
	}

	public boolean isDraggable() {
		return false;
	}

	public boolean isDroppable() {
		return false;
	}

	public boolean isEditable() {
		return false;
	}

	public int isValidDrop(ITreeNode srcNode) {
		return 0;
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
