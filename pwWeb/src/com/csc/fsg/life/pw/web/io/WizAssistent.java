package com.csc.fsg.life.pw.web.io;

import com.csc.fsg.life.pw.common.util.*;

public class WizAssistent extends WizObject {

	public StringBuffer buffer;

	
	public WizAssistent() {
	}

	public void initialize() {
		setBuffer(new StringBuffer());
	}

	public void setBuffer(StringBuffer newBuffer) {
		buffer = newBuffer;
	}

//	public void setTraversalFilter(TraversalFilter newTraversalFilter) {
//		traversalFilter = newTraversalFilter;
//	}

	public String toString() {
		return buffer.toString();
	}

	public void write(String s) {
		buffer.append(s);
	}

	public void write(byte newByte) {
		buffer.append(newByte);

	}

	public void write(int newInt) {
		buffer.append(newInt);
	}

	public void write(Object object) {
		if (object == null) {
			buffer.append("null");
		} else {
			buffer.append(object.toString());
		}
	}

	public void writeCR() {
		buffer.append("\n");

	}

	public void writeHTAB() {
		buffer.append(Constants.HTAB);
	}

	
}
