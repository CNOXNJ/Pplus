/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.io.Serializable;

/**
 * Class PromotionLock
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PromotionLock implements Serializable {

	private final static PromotionLock promotion = new PromotionLock();

	/**
	 * Method getInstance
	 * 
	 * @return
	 */

	public static PromotionLock getInstance() {
		return promotion;
	}
}
