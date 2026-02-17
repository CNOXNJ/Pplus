package com.csc.fsg.life.xg.function;

import java.util.*;

/**
 * The Class BaseFunction.
 */
public abstract class BaseFunction {

	/** The Constant TRANSLATE. */
	public static final int TRANSLATE = 0;
	
	/** The Constant TRANSFORM. */
	public static final int TRANSFORM = 1;

	/** The Constant MATH_FUNCTION. */
	public static final int MATH_FUNCTION = 0;
	
	/** The Constant STRING_FUNCTION. */
	public static final int STRING_FUNCTION = 1;
	
	/** The Constant DATE_FUNCTION. */
	public static final int DATE_FUNCTION = 2;
	
	/** The Constant LOGICAL_FUNCTION. */
	public static final int LOGICAL_FUNCTION = 3;
	
	/** The Constant CUSTOM_FUNCTION. */
	public static final int CUSTOM_FUNCTION = 4;
	
	/** The Constant DEFAULT_VALUE. */
	public static final String DEFAULT_VALUE = "NIL";

	/**
	 * Delete nil params.
	 * 
	 * @param list the list
	 * 
	 * @return the list< t>
	 */
	public static <T> List<T> deleteNilParams(List<T> list) {
		if (list == null)
			return list;

		List<T> finalList = new ArrayList<T>();
		for (int i = 0; i < list.size(); i++) {
			T obj = list.get(i);
			if (!obj.toString().equals(DEFAULT_VALUE))
				finalList.add(obj);
		}
		return finalList;
	}

	/**
	 * Gets the control values.
	 * 
	 * @return the control values
	 */
	public abstract String[] getControlValues();

	/**
	 * Gets the function type.
	 * 
	 * @return the function type
	 */
	public abstract int getFunctionType();

	/**
	 * Gets the default value.
	 * 
	 * @return the default value
	 */
	public abstract String getDefaultValue();

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public abstract String getName();

	/**
	 * Gets the parameter count.
	 * 
	 * @return the parameter count
	 */
	public abstract int getParameterCount();

	/**
	 * Gets the return type.
	 * 
	 * @return the return type
	 */
	public abstract String getReturnType();

	/**
	 * Gets the return type as int.
	 * 
	 * @return the return type as int
	 */
	public abstract int getReturnTypeAsInt();

	/**
	 * Gets the param types as int.
	 * 
	 * @return the param types as int
	 */
	public abstract int[] getParamTypesAsInt();

	/**
	 * Gets the parameter types.
	 * 
	 * @return the parameter types
	 */
	public abstract String[] getParameterTypes();

	/**
	 * Gets the parameter names.
	 * 
	 * @return the parameter names
	 */
	public abstract String[] getParameterNames();

	/**
	 * Gets the minimum parameter count.
	 * 
	 * @return the minimum parameter count
	 */
	public abstract int getMinParameterCount();

	/**
	 * Gets the maximum parameter count.
	 * 
	 * @return the maximum parameter count
	 */
	public abstract int getMaxParameterCount();
}
