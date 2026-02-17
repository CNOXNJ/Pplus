package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * UnsharedFlyweight.java
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public class UnsharedFlyweight extends FlyweightObject implements Serializable {

	// Intrinsic state

	private static final long serialVersionUID = -4716104822390294593L;

	public UnsharedFlyweight() {
	}

	public UnsharedFlyweight(Map h) {
		super(h);

	}

	/**
	 * return a boolean value
	 * 
	 * @return a false value for this method
	 */
	public boolean isValueWritable() {
		return false;
	}

	/**
	 * Gets the offset
	 * 
	 * @return Returns a int
	 */
	@Override
	public int getOffset() {
		return offset;
	}

	/**
	 * Sets the offset
	 * 
	 * @param offset The offset to set
	 */
	@Override
	public void setOffset(int offset) {
		this.offset = offset;
	}

	/**
	 * @see FlyweightObject#getOffset(HashMap)
	 */
	public int getOffset(int position, int parentOffset) {
		return offset;
	}
}