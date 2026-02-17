/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.util.*;

/**
 * Interface IBooleanChangeListener
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface IBooleanChangeListener extends EventListener {

	/**
	 * Method booleanPropertyChange
	 * 
	 * @param evt
	 */

	public void booleanPropertyChange(BooleanChangeEvent evt);
}
