package com.csc.fsg.life.xg.copybook.translator.tree.flyweight;

import java.io.*;
import java.util.*;

/**
 * SharedFlyweight.java - This class extends from super class Flyweightobject
 * and provided 2 boolean methods isValueWritable() and isOccurs() to verify
 * whether is a writable value or if it is an occur.
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public class SharedFlyweight extends FlyweightObject implements Serializable {

	// offset is calculted depending on offset,position and length

	private static final long serialVersionUID = -998878706050854101L;

	public SharedFlyweight(Map h) {
		super(h);
	}

	public SharedFlyweight() {

	}

	public boolean isValueWritable() {
		return false;
	}

	@Override
	public boolean isOccurs() {
		return true;
	}
}