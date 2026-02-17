/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

// Decompiled by Jad v1.5.7g. Copyright 2000 Pavel Kouznetsov.
// Jad home page: http://www.geocities.com/SiliconValley/Bridge/8617/jad.html
// Decompiler options: packimports(3)
// Source File Name: WizCache.java
package com.csc.fsg.life.pw.web.io;

import java.util.Hashtable;

// Referenced classes of package com.csc.fsg.life.pw.web.io:
// WizObject, EnvironmentAgent

/**
 * Class WizCache
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WizCache extends WizObject {

	/**
	 * Constructor WizCache
	 */

	public WizCache() {
	}

	
	/**
	 * Method getCache
	 * 
	 * @return
	 */

	public Hashtable getCache() {
		return cache;
	}

	
	public void initialize() {

		super.initialize();
		initializeFields();
	}

	/**
	 * Method initializeFields
	 */

	public void initializeFields() {
		setCache(new Hashtable());
	}

	/**
	 * Method setCache
	 * 
	 * @param newCache
	 */

	public void setCache(Hashtable newCache) {
		cache = newCache;
	}


	public Hashtable cache;


}
