package com.csc.fsg.life.webapp.pplus.hierarchy;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyNodeData.NodeFaceType.AGENT;

import java.io.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * This class serves as a wrapper for data associated with Hierarchy Change. It
 * facilitates display of the Move History panel in the Hierarchy Management
 * page.
 */
public class HierarchyChangeHistoryView
	implements Serializable
{
	private static final long serialVersionUID = 7549020383635455227L;

	private final static String NULL_DISPLAY = "******";

	private HieruplModel from = null;
	private HieruplModel to = null;

	/**
	 * Constructor.
	 */
	HierarchyChangeHistoryView(HierarchyChange move)
	{
		if (move == null)
		{
			this.from = buildDefaultModel();
			this.to = buildDefaultModel();
		}
		else
		{
			HierarchyNodeData sourceParentData = move.getSourceParentData();

			if (sourceParentData != null && sourceParentData.getNodeFace() == AGENT)
				this.from = sourceParentData.getModel();
			else
				this.from = buildDefaultModel();

			HierarchyNodeData targetParentData = move.getTargetParentData();

			if (targetParentData != null && targetParentData.getNodeFace() == AGENT)
				this.to = targetParentData.getModel();
			else
				this.to = buildDefaultModel();
		}
	}

	/**
	 * @return Data model to be used to indicate that either before, or after
	 *         the move, the producer represented by the moved node had no
	 *         superior producer. Normally this happens for top-level producers.
	 */
	private HieruplModel buildDefaultModel()
	{
		HieruplModel model = new HieruplModelImpl();

		model.setFirstName(NULL_DISPLAY);
		model.setLastName(NULL_DISPLAY);
		model.setCorporateName(NULL_DISPLAY);
		model.setAgentId(NULL_DISPLAY);
		model.setAgentProfile(NULL_DISPLAY);

		return model;
	}

	/**
	 * @return Current value of the property <em>from<em>.
	 */
	public HieruplModel getFrom()
	{
		return from;
	}

	/**
	 * @return Current value of the property <em>to<em>.
	 */
	public HieruplModel getTo()
	{
		return to;
	}

	/**
	 * Since level normally has an integer value, but in special cases needs to
	 * be displayed as an alphanumeric string, this methods is used to wrap the
	 * level accessor in the model, and provide the required flexibility.
	 */
	public String getFromLevel()
	{
		Integer level = from.getHierarchyLevel();

		if (level == null || level.intValue() < 1)
			return NULL_DISPLAY;
		else
			return level.toString();
	}

	/**
	 * Since level normally has an integer value, but in special cases needs to
	 * be displayed as an alphanumeric string, this methods is used to wrap the
	 * level accessor in the model, and provide the required flexibility.
	 */
	public String getToLevel()
	{
		Integer level = to.getHierarchyLevel();

		if (level == null || level.intValue() < 1)
			return NULL_DISPLAY;
		else
			return level.toString();
	}
}
