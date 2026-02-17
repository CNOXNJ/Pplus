package com.csc.fsg.life.xg.function;

import java.io.Serializable;

public class FunctionObject implements Serializable {

	private static final long serialVersionUID = -646247573383522834L;
	private String[] controlValues;
	private int functionType;
	private String defaultValue;
	private String name;
	private int parameterCount;
	private int maxParameterCount;
	private int minParameterCount;
	private int returnTypeAsInt;
	private String returnType;
	private String[] paramNames;
	private String[] paramTypes;
	private int[] paramTypesAsInt;
	private boolean isPathType;

	public FunctionObject() {
		super();
	}

	public String[] getControlValues() {
		return controlValues;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public int getFunctionType() {
		return functionType;
	}

	public int getMaxParameterCount() {
		return maxParameterCount;
	}

	public int getMinParameterCount() {
		return minParameterCount;
	}

	public String getName() {
		return name;
	}

	public int getParameterCount() {
		return parameterCount;
	}

	public String[] getParameterNames() {
		return paramNames;
	}

	public String[] getParamTypes() {
		return paramTypes;
	}

	public int[] getParamTypesAsInt() {
		return paramTypesAsInt;
	}

	public String getReturnType() {
		return returnType;
	}

	public int getReturnTypeAsInt() {
		return returnTypeAsInt;
	}

	public void setControlValues(String[] controlValues) {
		this.controlValues = controlValues;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public void setFunctionType(int functionType) {
		this.functionType = functionType;
	}

	public void setMaxParameterCount(int maxParameterCount) {
		this.maxParameterCount = maxParameterCount;
	}

	public void setMinParameterCount(int minParameterCount) {
		this.minParameterCount = minParameterCount;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setParameterCount(int parameterCount) {
		this.parameterCount = parameterCount;
	}

	public void setParamNames(String[] paramNames) {
		this.paramNames = paramNames;
	}

	public void setParamTypes(String[] paramTypes) {
		this.paramTypes = paramTypes;
	}

	public void setParamTypesAsInt(int[] paramTypesAsInt) {
		this.paramTypesAsInt = paramTypesAsInt;
	}

	public void setReturnType(String returnType) {
		this.returnType = returnType;
	}

	public void setReturnTypeAsInt(int returnTypeAsInt) {
		this.returnTypeAsInt = returnTypeAsInt;
	}

	public boolean isPathType() {
		return isPathType;
	}

	public void setIsPathType(boolean isPathType) {
		this.isPathType = isPathType;
	}

}
