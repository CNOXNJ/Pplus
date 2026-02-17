package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * SharedGroupFlyweight.java - This class extends SharedFlyweight object
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class SharedGroupFlyweight extends SharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = 7102671579533098653L;

	public SharedGroupFlyweight() {
	}

	public SharedGroupFlyweight(Map h) {
		super(h);
		addChildren(h);
	}

	/**
	 * return a boolean value
	 * 
	 * @return false value for this method
	 */
	@Override
	public boolean isValueWritable() {
		return false;
	}

	/**
	 * Gets the ElementType
	 * 
	 * @return Returns a "Group" string
	 */
	@Override
	public String getElementType() {
		return "Group";
	}

}