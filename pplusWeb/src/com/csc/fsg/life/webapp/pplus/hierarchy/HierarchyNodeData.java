package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.io.*;
import java.text.*;
import java.util.*;

import org.springframework.util.*;

import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * A wrapper class for data associated with a tree in Hierarchy Management page.
 */
public class HierarchyNodeData
	implements Serializable
{
	private static final long serialVersionUID = -7046805988268683234L;
	private static final String DATE_NINES = "99999999";

	public enum NodeFaceType
	{
		COMPANY, AGENT
	};

	private HierarchyNodeKey nodeKey = null;
	private HieruplModel model = null;
	private NodeFaceType nodeFace = null;
	private boolean isChecked = false;

	/**
	 * The property <em>isLocated</em> is used to keep track of whether the
	 * corresponding node has been identified as an outcome of the
	 * <em>Locate</em> operation.
	 */
	private boolean isLocated = false;

	/**
	 * The property <em>isMoved</em> designates a node, which was a direct
	 * target of the drag-and-drop, or copy-and-paste operation.
	 */
	private boolean isMoved = false;

	/**
	 * The property <em>isMovedOrDescendantOfMoved</em> is used to mark a node,
	 * which either was a direct target of the drag-and-drop or copy-and-paste
	 * operation, or is a direct or indirect descendant of such node.
	 */
	private boolean isMovedOrDescendantOfMoved = false;

	/**
	 * Constructor.
	 */
	HierarchyNodeData(HierarchyNodeKey nodeKey, HieruplModel model, NodeFaceType nodeFace)
	{
		this.nodeKey = nodeKey;
		this.model = model;
		this.nodeFace = nodeFace;
	}

	/**
	 * Copy Constructor.<br>
	 * Note that this constructor creates a deep copy of the original, i.e. a
	 * separate copy of the underlying instance of HieruplModel is created.
	 */
	HierarchyNodeData(HierarchyNodeKey nodeKey, HierarchyNodeData source)
	{
		this.nodeKey = new HierarchyNodeKey(nodeKey);

		model = source.getModel().clone();
		nodeFace = source.getNodeFace();
		isChecked = source.isChecked();
		isLocated = source.isLocated();
		isMoved = source.isMoved();
		isMovedOrDescendantOfMoved = source.isMovedOrDescendantOfMoved();
	}

	/**
	 * @return Node key corresponding to data currently wrapped in this object.
	 */
	HierarchyNodeKey getNodeKey()
	{
		return nodeKey;
	}

	/**
	 * @return A String representation of this node's key.
	 */
	public String getNodeId()
	{
		return getNodeKey().toString();
	}

	/**
	 * @return Current value of the property <em>model</em>.
	 */
	public HieruplModel getModel()
	{
		return model;
	}

	/**
	 * @return Current value of the property <em>nodeFace</em>.
	 */
	public NodeFaceType getNodeFace()
	{
		return nodeFace;
	}

	/**
	 * @return Text label to be used to decorate the corresponding node in the
	 *         tree.
	 */
	public String getNodeLabel()
	{
		StringBuffer buf = new StringBuffer();

		if (nodeFace == NodeFaceType.COMPANY)
		{
			buf.append(model.getCompanyCode());
		}
		else if (nodeFace == NodeFaceType.AGENT)
		{
			buf.append(model.getAgentId());
			buf.append(" - ");
			buf.append(model.getAgentProfile());
			buf.append(" - ");
			buf.append(getNodeAgentName());
			buf.append(" - Level ");
			buf.append(model.getHierarchyLevel());
		}

		return buf.toString();
	}

	/**
	 * @return If corporate name is found in <em>model</em>, then return
	 *         corporate name. Otherwise return a string constructed by
	 *         concatenating agent first and last name.
	 */
	public String getNodeAgentName()
	{
		if (nodeFace != NodeFaceType.AGENT)
			return null;

		String corpName = model.getCorporateName();
		if (StringUtils.hasText(corpName))
		{
			return corpName;
		}
		else
		{
			StringBuffer buf = new StringBuffer();
			buf.append(model.getFirstName());
			buf.append(' ');
			buf.append(model.getLastName());
			return buf.toString();
		}
	}

	/**
	 * @return A flag indicating whether the Agreement this node represents has
	 *         been terminated.
	 */
	public boolean isTerminated()
	{
		int dateNum = 1;
		try {
			dateNum = model.getAcrTermDte().compareTo(DateHelper.parseDate9s(DATE_NINES, DateHelper.ISO_SHORT));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dateNum != 0;
	}

	/**
	 * @return Value of the node data model's property <em>acrTermDte</em>,
	 *         formatted for display using format in current user's locale.
	 */
	public String getNodeFormattedAcrTermDte()
	{
		if (nodeFace != NodeFaceType.AGENT)
			return null;

		String formattedDate = "";
		if (model == null)
			return formattedDate;

		if (model.getAcrTermDte() == null)
			return formattedDate;
		
		Integer dateNum = 0;
		// TODO: Implement this formatting using a custom type handler.
		try {
			if (model.getAcrTermDte().compareTo(DateHelper.parseDate9s(DATE_NINES, DateHelper.ISO_SHORT))==0)
				dateNum = new Integer(99991231);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try
		{
			Date acrTermDate = new SimpleDateFormat("yyyyMMdd").parse(dateNum.toString());
			DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
			formattedDate = df.format(acrTermDate);
		}
		catch (ParseException e)
		{
			formattedDate = dateNum.toString();
		}

		return formattedDate;
	}

	/**
	 * @return Current value of the property <em>isChecked</em>.
	 */
	public boolean isChecked()
	{
		return isChecked;
	}

	/**
	 * @param isChecked
	 *        New value of the property <em>isChecked</em>.
	 */
	public void setChecked(boolean isChecked)
	{
		this.isChecked = isChecked;
	}

	/**
	 * @return Current value of the property <em>isLocated</em>.
	 */
	public boolean isLocated()
	{
		return isLocated;
	}

	/**
	 * @param isMoved
	 *        Current value of the property <em>isLocated</em>.
	 */
	public void setLocated(boolean isLocated)
	{
		this.isLocated = isLocated;
	}

	/**
	 * @return Current value of the property <em>isMoved</em>.
	 */
	public boolean isMoved()
	{
		return isMoved;
	}

	/**
	 * @param isMoved
	 *        Current value of the property <em>isMoved</em>.
	 */
	public void setMoved(boolean isMoved)
	{
		this.isMoved = isMoved;
	}

	/**
	 * @return Current value of the property <em>isMovedOrDescendantOfMoved</em>
	 */
	public boolean isMovedOrDescendantOfMoved()
	{
		return isMovedOrDescendantOfMoved;
	}

	/**
	 * @param isDescendantOfMoved
	 *        New value of the property <em>isMovedOrDescendantOfMoved</em>.
	 */
	public void setMovedOrDescendantOfMoved(boolean isMovedOrDescendantOfMoved)
	{
		this.isMovedOrDescendantOfMoved = isMovedOrDescendantOfMoved;
	}

	/**
	 * @return A flag indicating whether the checkbox corresponding to this node
	 *         should be rendered.<br>
	 *         The returned value is determined only at the local level, i.e.
	 *         without taking into consideration higher-level questions, such as
	 *         whether the tree, whos node is representated by this data at all
	 *         supports checkboxes.
	 */
	public boolean isCheckboxRendered()
	{
		return !isMoved && !isMovedOrDescendantOfMoved && !isTerminated();
	}
}
