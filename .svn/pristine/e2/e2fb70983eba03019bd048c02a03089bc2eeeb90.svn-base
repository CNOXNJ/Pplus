package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.util.*;

/**
 * UnsharedFillerGroupElementFlyweight.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class UnsharedFillerGroupFlyweight extends UnsharedFlyweight implements
		java.io.Serializable {

	private static final long serialVersionUID = 3106712394084776410L;

	public UnsharedFillerGroupFlyweight() {
	}

	public UnsharedFillerGroupFlyweight(Map h) {
		super(h);
		addChildren(h);
	}

	/**
	 * return a boolean value if Value is Writable
	 * 
	 * @return true value for this method
	 */
	@Override
	public boolean isValueWritable() {
		return false;
	}

	/**
	 * return a boolean value
	 * 
	 * @return true value for this method
	 */
	@Override
	public boolean isFiller() {
		return true;
	}

	/**
	 * This method get element type
	 * 
	 * @return a string value = Group
	 */
	@Override
	public String getElementType() {
		return "Group";
	}
}