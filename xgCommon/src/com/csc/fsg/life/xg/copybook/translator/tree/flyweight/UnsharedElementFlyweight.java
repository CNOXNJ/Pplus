package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * UnsharedElementFlyweight.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class UnsharedElementFlyweight extends UnsharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = 5014943570949134820L;

	public UnsharedElementFlyweight() {
	}

	public UnsharedElementFlyweight(Map h) {
		super(h);

	}

	@Override
	public void addChildren(Map h) {
		// THIS A LEAF SO NO CHILDREN\
		// PERF-ADD ABSORB METHOD TO REMOVE IT SELF FROM THE
		// FDEAL
	}

	/**
	 * @return Returns a boolean value - true
	 */
	@Override
	public boolean isValueWritable() {
		return true;
	}

	/**
	 * Gets the elementType
	 * 
	 * @return Returns a String - Field
	 */
	@Override
	public String getElementType() {
		return "Field";
	}
}