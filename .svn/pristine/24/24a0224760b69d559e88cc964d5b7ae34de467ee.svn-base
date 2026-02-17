package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.Serializable;
import java.util.*;

/**
 * SharedFillerGroupFlyweight.java This class extends from SharedFlyweight. Has
 * all the same methods as SharedFillerElementFlyweight Element type is return
 * as Group.
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class SharedFillerGroupFlyweight extends SharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = -8130672314058969299L;

	public SharedFillerGroupFlyweight() {
	}

	public SharedFillerGroupFlyweight(Map h) {
		super(h);
		addChildren(h);
	}

	/**
	 * return a boolean value if Value is Writable
	 * 
	 * @return false value for this method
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
	 * Gets the element type
	 * 
	 * @return Returns a String - Group
	 */
	@Override
	public String getElementType() {
		return "Group";
	}
}