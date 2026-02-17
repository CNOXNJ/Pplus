package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * UnsharedFillerElementFlyweight.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class UnsharedFillerElementFlyweight extends UnsharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = 8080859083805645907L;

	public UnsharedFillerElementFlyweight() {
	}

	public UnsharedFillerElementFlyweight(Map h) {
		super(h);
	}

	@Override
	public void addChildren(Map h) {
		// THIS A LEAF SO NO CHILDREN\
		// PERF-ADD ABSORB METHOD TO REMOVE IT SELF FROM THE
		// FDEAL
	}

	/**
	 * return a boolean value if Value is Writable
	 * 
	 * @return true value for this method
	 */

	@Override
	public boolean isValueWritable() {
		return true;
	}

	/**
	 * return a boolean value if Value is Writable
	 * 
	 * @return true value for this method
	 */
	@Override
	public boolean isFiller() {
		return true;
	}

	/**
	 * this method getElement typpe
	 * 
	 * @return a string value - Field
	 */
	@Override
	public String getElementType() {
		return "Field";
	}

	/**
	 * return a boolean value
	 * 
	 * @return true value for this method
	 */
	@Override
	public boolean isFillerElement() {
		return true;
	}
}