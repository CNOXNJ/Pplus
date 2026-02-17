/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

/**
 * Class DndRules
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public abstract class DndRules {

	// Class variables

	public static final int LOG_INDEX = 12;

	public static final String LOG_PROPERTY = "log.tree.dnd.trace";

	public final static int MASK_DISPLAY = 0x00000001;

	public final static int MASK_PACKAGE = 0x00000002;

	public final static int MASK_PROJECT = 0x00000004;

	public final static int MASK_COMPANY = 0x00000008;

	public final static int MASK_ANNUITIY_FOLDER = 0x00000010;

	public final static int MASK_UNIV_LIFE_FOLDER = 0x00000020;

	public final static int MASK_TRADITIONAL_FOLDER = 0x00000040;

	public final static int MASK_COMMON_TABLE_FOLDER = 0x00000080;

	public final static int MASK_PLAN_FOLDER = 0x00000100;

	public final static int MASK_RIDER_FOLDER = 0x00000200;

	public final static int MASK_PLAN = 0x00000400;

	public final static int MASK_RIDER = 0x00000800;

	public final static int MASK_TABLE = 0x00001000;

	public final static int MASK_COMMON_TABLE = 0x00002000;

	public final static int MASK_TABLE_SUBSET = 0x00004000;
	
	public final static int MASK_ORPHAN_TABLE_SUBSET = 0x00008000;
	
	public final static int MASK_POINTED_BY_ORPHAN = 0x00010000;

	public final static int[] BITMASK = { MASK_DISPLAY, MASK_PACKAGE,
	        MASK_PROJECT, MASK_COMPANY, MASK_ANNUITIY_FOLDER,
	        MASK_UNIV_LIFE_FOLDER, MASK_TRADITIONAL_FOLDER,
	        MASK_COMMON_TABLE_FOLDER, MASK_PLAN_FOLDER, MASK_RIDER_FOLDER,
	        MASK_PLAN, MASK_RIDER, MASK_TABLE, MASK_COMMON_TABLE,
	        MASK_TABLE_SUBSET,0,0,0,MASK_ORPHAN_TABLE_SUBSET,MASK_POINTED_BY_ORPHAN };

	// public static DataFlavor[] getAllDataFlavors() { return
	// DndDragSourceRules.getAllDataFlavors(); }

	/**
	 * Constructor DndRules
	 */

	protected DndRules() { /* this class cannot be instantiated */
	}
}
