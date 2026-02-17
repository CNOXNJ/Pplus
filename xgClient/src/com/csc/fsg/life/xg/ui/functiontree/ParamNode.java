package com.csc.fsg.life.xg.ui.functiontree;

import javax.swing.tree.DefaultMutableTreeNode;

public class ParamNode extends DefaultMutableTreeNode {

	private static final long serialVersionUID = -1875617824064148081L;
	private boolean isInsertAllowed;
	private String type;
	private String fullPath;
	private int dataType;
	boolean isGeneric;
	private String defaultValue;
	private boolean isTransformation;
	private boolean isSelected;
	private boolean isConstant;
	

	public ParamNode() {
		super();
	}

	public ParamNode(Object userObject) {
		super(userObject);
	}

	public ParamNode(Object userObject, boolean allowsChildren) {
		super(userObject, allowsChildren);
	}

	public boolean isInsertAllowed() {
		return isInsertAllowed;
	}

	public void setInsertAllowed(boolean b) {
		isInsertAllowed = b;
	}

	public String getType() {
		return type;
	}

	public void setType(String t) {
		type = t;
	}

	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String path) {
		fullPath = path;
	}

	public int getDataType() {
		return dataType;
	}

	public void setDataType(int dataType) {
		this.dataType = dataType;
	}

	public boolean isGeneric() {
		return isGeneric;
	}

	public void setGeneric(boolean generic) {
		isGeneric = generic;
	}
	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public void setTransFormation(boolean t) {
		isTransformation = t;
	}

	public boolean isTransformation() {
		return isTransformation;
	}

	public boolean isSelected() {
		return isSelected;
	}

	public void setSelected(boolean isSelected) {
		this.isSelected = isSelected;
	}

	public boolean isConstant() {
		return isConstant;
	}

	public void setConstant(boolean isConstant) {
		this.isConstant = isConstant;
	}
}
