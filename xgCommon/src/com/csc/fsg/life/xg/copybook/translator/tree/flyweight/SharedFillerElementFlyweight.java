package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.Serializable;
import java.util.*;

/**
 * SharedFillerElementFlyweight.java This class extends from SharedFlyweight.
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class SharedFillerElementFlyweight extends SharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = -5718643019074897513L;

	public SharedFillerElementFlyweight() {
	}

	public SharedFillerElementFlyweight(Map h) {
		super(h);
	}

	@Override
	public void addChildren(Map h) {
		// THIS A LEAF SO NO CHILDREN\
		// PERF-ADD ABSORB METHOD TO REMOVE IT SELF FROM THE
		// FDEAL
	}

	/**
	 * @return true value for this method
	 */
	@Override
	public boolean isValueWritable() {
		return true;
	}

	/**
	 * @return true value for this method
	 */
	@Override
	public boolean isFiller() {
		return true;
	}

	/**
	 * Gets a string
	 * 
	 * @return a string value "Field"
	 */
	@Override
	public String getElementType() {
		return "Field";
	}

	/**
	 * @return true value for this method
	 */
	@Override
	public boolean isFillerElement() {
		return true;
	}

}