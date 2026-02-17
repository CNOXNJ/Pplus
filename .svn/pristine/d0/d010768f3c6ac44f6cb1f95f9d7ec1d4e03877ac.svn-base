package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.api.IXGMapping;

/**
 * The Class Mapping.
 */
public class Mapping implements IXGMapping {

	private String sourceNode = null;
	private String targetnode = null;
	private Rule targetRule = null;
	private Function targetFunction = null;
	private Rule sourceRule = null;
	private Function sourceFunction = null;
	private String mapElementType = null;
	private boolean required = false;
	private String primary = null;
	private boolean occurSpecific = false;

	// CAC: Below values are only used by old runtime
	// algorithm - get rid of when removing old code: 01/20/04
	private int sourceIndex = 0;
	private int targetIndex = 0;
	private boolean targetProcessed = false;
	private boolean processed = false;
	private String errorMessage = null;
	private String infoMessage = null;
	private boolean status = false;

	/**
	 * The Constructor.
	 */
	public Mapping() {
		super();
	}

	/**
	 * Gets the map element type.
	 * 
	 * @return the map element type
	 */
	public String getMapElementType() {
		return mapElementType;
	}

	/**
	 * Gets the source node.
	 * 
	 * @return the source node
	 */
	public String getSourceNode() {
		return sourceNode;
	}

	/**
	 * Gets the source function.
	 * 
	 * @return the source function
	 */
	public Function getSourceFunction() {
		return sourceFunction;
	}

	/**
	 * Gets the source rule.
	 * 
	 * @return the source rule
	 */
	public Rule getSourceRule() {
		return sourceRule;
	}

	/**
	 * Gets the target node.
	 * 
	 * @return the target node
	 */
	public String getTargetNode() {
		return targetnode;
	}

	/**
	 * Gets the target function.
	 * 
	 * @return the target function
	 */
	public Function getTargetFunction() {
		return targetFunction;
	}

	/**
	 * Gets the target rule.
	 * 
	 * @return the target rule
	 */
	public Rule getTargetRule() {
		return targetRule;
	}

	/**
	 * Sets the map element type.
	 * 
	 * @param mapElementTyp the map element type
	 */
	public void setMapElementType(String mapElementTyp) {
		this.mapElementType = mapElementTyp;
	}

	/**
	 * Sets the source node.
	 * 
	 * @param srcNode the source node
	 */
	public void setSourceNode(String srcNode) {
		this.sourceNode = srcNode;
	}

	/**
	 * Sets the source function.
	 * 
	 * @param srcFunction the source function
	 */
	public void setSourceFunction(Function srcFunction) {
		this.sourceFunction = srcFunction;
	}

	/**
	 * Sets the source rule.
	 * 
	 * @param srcRule the source rule
	 */
	public void setSourceRule(Rule srcRule) {
		this.sourceRule = srcRule;
	}

	/**
	 * Sets the target node.
	 * 
	 * @param tgtNode the targetnode
	 */
	public void setTargetNode(String tgtNode) {
		this.targetnode = tgtNode;
	}

	/**
	 * Sets the target function.
	 * 
	 * @param targetfunction the targetfunction
	 */
	public void setTargetFunction(Function targetfunction) {
		this.targetFunction = targetfunction;
	}

	/**
	 * Sets the target rule.
	 * 
	 * @param targetrule the targetrule
	 */
	public void setTargetRule(Rule targetrule) {
		this.targetRule = targetrule;
	}

	/**
	 * Gets the source index.
	 * 
	 * @return the source index
	 */
	public int getSourceIndex() {
		return sourceIndex;
	}

	/**
	 * Sets the source index.
	 * 
	 * @param index the index
	 */
	public void setSourceIndex(int index) {
		this.sourceIndex = index;
	}

	/**
	 * Gets the status.
	 * 
	 * @return the status
	 */
	public boolean getStatus() {
		return status;
	}

	/**
	 * Sets the status.
	 * 
	 * @param status the status
	 */
	public void setStatus(boolean status) {
		if (!isRequired())
			this.status = true;
		this.status = status;
	}

	/**
	 * Checks if is required.
	 * 
	 * @return true, if is required
	 */
	public boolean isRequired() {
		return required;
	}

	/**
	 * Sets the required.
	 * 
	 * @param required the required
	 */
	public void setRequired(String required) {
		if (required.trim().equalsIgnoreCase("N"))
			this.required = false;
		this.required = true;
	}

	/**
	 * Sets the required.
	 * 
	 * @param val the val
	 */
	public void setRequired(boolean val) {
		required = val;
	}

	/**
	 * Gets the target index.
	 * 
	 * @return the target index
	 */
	public int getTargetIndex() {
		return targetIndex;
	}

	/**
	 * Sets the target index.
	 * 
	 * @param tgtIndex the target index
	 */
	public void setTargetIndex(int tgtIndex) {
		this.targetIndex = tgtIndex;
	}

	/**
	 * Checks if is processed.
	 * 
	 * @return true, if is processed
	 */
	public boolean isProcessed() {
		return processed;
	}

	/**
	 * Sets the processed.
	 * 
	 * @param processed the processed
	 */
	public void setProcessed(boolean processed) {
		this.processed = processed;
	}

	/**
	 * Gets the error message.
	 * 
	 * @return the error message
	 */
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * Gets the info message.
	 * 
	 * @return the info message
	 */
	public String getInfoMessage() {
		return infoMessage;
	}

	/**
	 * Gets the primary.
	 * 
	 * @return the primary
	 */
	public String getPrimary() {
		return primary;
	}

	/**
	 * Sets the primary.
	 * 
	 * @param p the p
	 */
	public void setPrimary(String p) {
		primary = p;
	}

	/**
	 * Sets the error message.
	 * 
	 * @param errMessage the error message
	 */
	public void setErrorMessage(String errMessage) {
		this.errorMessage = errMessage;
	}

	/**
	 * Sets the info message.
	 * 
	 * @param message the info message
	 */
	public void setInfoMessage(String message) {
		this.infoMessage = message;
	}

	/**
	 * Short to string.
	 * 
	 * @return the string
	 */
	public String shortToString() {
		StringBuffer buffer = new StringBuffer(100);
		buffer.append(sourceNode);
		buffer.append(" -> ");
		buffer.append(targetnode);
		buffer.append("    ");
		if ((sourceRule != null) && (!sourceRule.isDefault()))
			buffer.append("Source Rule: " + sourceRule.getHandlerClassName());
		if ((sourceFunction != null) && (!sourceFunction.isDefault()))
			buffer.append("Source Function: "
					+ sourceFunction.getHandlerClassName());
		if ((targetRule != null) && (!targetRule.isDefault()))
			buffer.append("Target Rule: " + targetRule.getHandlerClassName());
		if ((targetFunction != null) && (!targetFunction.isDefault()))
			buffer.append("Target Function: "
					+ targetFunction.getHandlerClassName());
		return buffer.toString();
	}

	/**
	 * To string.
	 * 
	 * @return the string
	 */
	public String toString() {
		StringBuffer buffer = new StringBuffer(100);
		buffer.append("Src element ").append(sourceNode).append("\n");
		buffer.append("tgt element ").append(targetnode).append("\n");
		buffer.append("src rule ").append(sourceRule).append(" ");
		buffer.append("src func ").append(sourceFunction).append(" ");
		buffer.append("tgt rule ").append(targetRule).append(" ");
		buffer.append("tgt func ").append(targetFunction).append(" ");
		buffer.append("src Index ").append(sourceIndex).append(" ");
		buffer.append("tgt Index ").append(targetIndex).append(" ");

		if (primary != null) {
			buffer.append("primary ");
			buffer.append(primary);
		}

		if (infoMessage != null)
			buffer.append("Process info: ").append(infoMessage).append("\n");
		if (errorMessage != null)
			buffer.append("Error info: ").append(errorMessage).append("\n");
		buffer.append("Mapping ").append(getStatus() ? "success" : "failed").append("\n");

		return buffer.toString();
	}

	/**
	 * Checks if is copybook root.
	 * 
	 * @return true, if is copybook root
	 */
	public boolean isCopybookRoot() {
		if (targetnode.indexOf("/") != -1)
			return false;
		if (targetnode.indexOf("(") == -1)
			return false;
		return true;
	}

	/**
	 * Target starts with.
	 * 
	 * @param list the list
	 * @return true, if target starts with
	 */
	public boolean targetStartsWith(List<String> list) {
		if (list == null || list.isEmpty())
			return false;
		for (String listItem : list) {
			if (targetnode.startsWith(listItem))
				return true;
		}
		return false;
	}

	/**
	 * Checks if is group.
	 * 
	 * @return true, if is group
	 */
	public boolean isGroup() {
		return mapElementType.equalsIgnoreCase(MapElementSourcePath.GROUP);
	}

	/**
	 * Checks if is path.
	 * 
	 * @return true, if is path
	 */
	public boolean isPath() {
		return mapElementType.equalsIgnoreCase(MapElementSourcePath.PATH);
	}

	/**
	 * Checks if is target processed.
	 * 
	 * @return true, if is target processed
	 */
	public boolean isTargetProcessed() {
		return targetProcessed;
	}

	/**
	 * Sets the target processed.
	 * 
	 * @param targetProcessed the target processed
	 */
	public void setTargetProcessed(boolean targetProcessed) {
		this.targetProcessed = targetProcessed;
	}

	/**
	 * Gets the occur specific.
	 * 
	 * @return the occur specific
	 */
	public boolean getOccurSpecific() {
		return occurSpecific;
	}

	/**
	 * Sets the occur specific.
	 * 
	 * @param val the val
	 */
	public void setOccurSpecific(boolean val) {
		occurSpecific = val;
	}
}
