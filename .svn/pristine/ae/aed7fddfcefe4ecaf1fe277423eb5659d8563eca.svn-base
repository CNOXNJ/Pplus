package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.Serializable;
import java.util.*;

/**
 * SharedElementFlyweight.java - This class extends from SharedFlyweight. A
 * flyweight is shared object that can be used in multiple contexts
 * simulataneously.
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public class SharedElementFlyweight extends SharedFlyweight implements
		Serializable {

	private static final long serialVersionUID = 3326224952064836787L;

	public SharedElementFlyweight(Map h) {
		super(h);
	}

	public SharedElementFlyweight() {
	}

	@Override
	public void addChildren(Map h) {
		// THIS A LEAF SO NO CHILDREN\
		// PERF-ADD ABSORB METHOD TO REMOVE IT SELF FROM THE
		// FDEAL
	}

	@Override
	public boolean isValueWritable() {
		return true;
	}

	@Override
	public String getElementType() {
		return "Field";
	}
}