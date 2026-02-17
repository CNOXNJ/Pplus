package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * UnsharedGroupFlyweight.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public class UnsharedGroupFlyweight extends UnsharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = 4088887455976028578L;

	public UnsharedGroupFlyweight() {
	}

	public UnsharedGroupFlyweight(Map h) {
		super(h);
		addChildren(h);
	}

	/**
	 * return a boolean value
	 * 
	 * @return a false value for this method
	 */
	@Override
	public boolean isValueWritable() {
		return false;
	}

	/**
	 * get Element type and return a string
	 * 
	 * @return a string value - Group
	 */
	@Override
	public String getElementType() {
		return "Group";
	}
}