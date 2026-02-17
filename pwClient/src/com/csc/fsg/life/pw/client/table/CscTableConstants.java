package com.csc.fsg.life.pw.client.table;

/* Modifications: WMABASEIXI-3501 */

public final class CscTableConstants {

	public static final String LOG_PROPERTY = "log.table.trace";

	public static final int LOG_INDEX = 8;

	public final static int ATTR_INSERT = 0x0001;

	public final static int ATTR_UPDATE = 0x0002;

	public final static int ATTR_DELETE = 0x0004;

	public final static int ATTR_ERROR = 0x0008;

	public final static int ATTR_READ_ONLY = 0x0010;

	public final static int ATTR_IS_BOUNDED = 0x0020;

	public final static int ATTR_HAS_VALUES = 0x0040;

	public final static int ATTR_HAS_AUDIT_INFO = 0x0080;

	public final static int ATTR_HAS_HELP_URL = 0x0100;

	public final static int ATTR_HIDDEN = 0x0200;

	public final static int ATTR_REQUIRED = 0x0400;

	public final static int ATTR_EXCLUDE = 0x0800;

	public final static int ATTR_ORIGINFO = 0x1000;

	public final static int ATTR_UNLOCK = 0x2000;

	public final static int ATTR_PROMOTION = 0x4000;

	public final static int ATTR_TARGET_INSERT = 0x8000;

	public final static int ATTR_TARGET_UPDATE = 0x10000;

	public final static int ATTR_TARGET_DELETE = 0x20000;

	public final static int ATTR_DO_POINTER_MAINTENANCE = 0x40000;

	public final static int ATTR_KEY = 0x80000;

	public final static int ATTR_SHARED = 0x100000;

	public final static int ATTR_BUS_RULE_VIEW = 0x200000;

	// WMABASEIXI-3501 - change WIZAUTOCOMPLETE to NOAUTOCOMPLETE
	public final static int ATTR_NOAUTOCOMPLETE = 0x400000;

	public final static int ATTR_MIXED_CASE = 0x800000; // WMA TT SPR# 536

}
