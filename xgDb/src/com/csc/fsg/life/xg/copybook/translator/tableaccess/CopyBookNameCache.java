package com.csc.fsg.life.xg.copybook.translator.tableaccess;

import java.util.Hashtable;
import java.util.Map;

public final class CopyBookNameCache extends Hashtable<String, String> {

	private static final long serialVersionUID = 3609214794011006113L;

	/**
	 * Constructor for CopyBookNameCache
	 */
	public CopyBookNameCache(int arg0, float arg1) {

		super(arg0, arg1);
	}

	/**
	 * Constructor for CopyBookNameCache
	 */
	public CopyBookNameCache(int arg0) {

		super(arg0);
	}

	/**
	 * Constructor for CopyBookNameCache
	 */
	public CopyBookNameCache() {

		super();
	}

	/**
	 * Constructor for CopyBookNameCache
	 */
	public CopyBookNameCache(Map arg0) {

		super(arg0);
	}

	public String get(String pCode, String sName) {

		return get(getKey(pCode, sName));
	}

	public Object put(String pCode, String sName, String cbName) {

		return put(getKey(pCode, sName), cbName);

	}

	public boolean containsKey(String pCode, String sName) {

		return containsKey(getKey(pCode, sName));
	}

	private String getKey(String pCode, String sName) {

		StringBuffer sb = new StringBuffer();
		sb.append(pCode);
		sb.append("\t");
		sb.append(sName);
		return sb.toString();
	}
}
