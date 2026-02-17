/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common;

import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Constants;
import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.common.log.PWCommonLogManager;

/* Modifications: T0091 */

/**
 * Class BusRuleRecord
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BusRuleRecord extends Object implements Cloneable {

	private static Log _log = PWCommonLogManager.getLog();

	private String authority = null;

	private String parents = null;

	private String children = null;

	private String ddlName = null;

	private String tableId = null;

	private String translation = null;

	private String productPrefix = null;

	/**
	 * Method setDDLName
	 * 
	 * @param ddlName
	 */

	public void setDDLName(String ddlName) {
		this.ddlName = ddlName;
	}

	/**
	 * Method setTableId
	 * 
	 * @param tableId
	 */

	public void setTableId(String tableId) {
		this.tableId = tableId;
	}

	/**
	 * Method setChildTableIds
	 * 
	 * @param children
	 */

	public void setChildTableIds(ArrayList<String> children) {

		if (children == null) {
			return;
		}
		this.children = toPSV(children);
	}

	/**
	 * Method setParentTableIds
	 * 
	 * @param parents
	 */

	public void setParentTableIds(ArrayList<String> parents) {

		if (parents == null) {
			return;
		}
		this.parents = toPSV(parents);
	}

	/**
	 * Method setAuthority
	 * 
	 * @param authority
	 */

	public void setAuthority(String authority) {
		this.authority = authority;
	}

	/**
	 * Method setTranslatedText
	 * 
	 * @param translation
	 */

	public void setTranslatedText(String translation) {
		this.translation = translation;
	}

	/**
	 * Method setProductPrefix
	 * 
	 * @param productPrefix
	 */

	public void setProductPrefix(String productPrefix) {
		this.productPrefix = productPrefix;
	}

	/**
	 * Method getProductPrefix
	 * 
	 * @return
	 */

	public String getProductPrefix() {
		return productPrefix;
	}

	/**
	 * Method getTranslatedText
	 * 
	 * @return
	 */

	public String getTranslatedText() {
		return translation;
	}

	/**
	 * Method getDDLName
	 * 
	 * @return
	 */

	public String getDDLName() {
		return ddlName;
	}

	/**
	 * Method getTableId
	 * 
	 * @return
	 */

	public String getTableId() {
		return tableId;
	}

	/**
	 * Method getChildTableIds
	 * 
	 * @return
	 */

	public String getChildTableIds() {
		return children;
	}

	/**
	 * Method getParentTableIds
	 * 
	 * @return
	 */

	public String getParentTableIds() {
		return parents;
	}

	/**
	 * Method getAuthority
	 * 
	 * @return
	 */

	public String getAuthority() {
		return authority;
	}

	/**
	 * Method getAuthorityId
	 * 
	 * @return
	 */

	// public int getAuthorityId() {
	//
	// if (authority.equals("U")) {
	// return UserAuthority.UPDATE_ID;
	// }
	// return UserAuthority.INQUIRY_ID;
	// }
	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		StringBuffer stringValue = new StringBuffer();

		stringValue.append(tableId).append(Constants.STAB);
		stringValue.append(ddlName).append(Constants.STAB);
		stringValue.append(translation).append(Constants.STAB);
		stringValue.append(authority).append(Constants.STAB);
		stringValue.append(productPrefix);
		stringValue.append(Constants.SEOL);

		stringValue.append(children);
		stringValue.append(Constants.SEOL);

		stringValue.append(parents);
		return stringValue.toString();
	}

	/**
	 * Method getAuthoritiesObject
	 * 
	 * @param objString
	 * @return
	 */

	public static BusRuleRecord getAuthoritiesObject(String objString) {

		BusRuleRecord newObj = new BusRuleRecord();

		StringTokenizer st = new StringTokenizer(objString, Constants.SEOL);
		String descriptorLine = st.nextToken();

		StringTokenizer st1 = new StringTokenizer(descriptorLine,
		        Constants.STAB);

		newObj.setTableId(st1.nextToken());
		newObj.setDDLName(st1.nextToken());
		newObj.setTranslatedText(st1.nextToken());
		newObj.setAuthority(st1.nextToken());
		newObj.setProductPrefix(st1.nextToken());

		newObj.setChildTableIds(toALFromPSV(st.nextToken()));
		newObj.setParentTableIds(toALFromPSV(st.nextToken()));

		return newObj;
	}

	/**
	 * Method toALFromPSV
	 * 
	 * @param s
	 * @return
	 */

	public static final ArrayList<String> toALFromPSV(String s) {

		ArrayList<String> al = new ArrayList<String>();
		StringTokenizer st = new StringTokenizer(s, "|");

		while (st.hasMoreTokens()) {
			al.add(st.nextToken());
		}
		return al;
	}

	/**
	 * Method toPSV
	 * 
	 * @param al
	 * @return
	 */

	public static final String toPSV(ArrayList<String> al) {

		Iterator<String> it = al.iterator();
		StringBuffer sb = new StringBuffer();

		while (it.hasNext()) {
			sb.append(it.next());
			sb.append("|");
		}
		return sb.toString();
	}

	/**
	 * Method getTableIdGivenDDL
	 * 
	 * @param ddlName
	 * @return
	 */

	public static final String getTableIdGivenDDL(String ddlName) {

		String tableId = null;

		if ((ddlName != null) && (ddlName.length() > 0)) {
			int length = ddlName.length();
			if ((length - 4) > -1) {
				tableId = ddlName.substring((length - 4), (length - 1));
			} else {
				_log.error("BusRuleRecord.getTableIdGivenDDL: ddlName < 4:"
				        + ddlName);
			}

		}
		return tableId;
	}

	/**
	 * Method cloneAuthorities
	 * 
	 * @param list
	 * @return
	 */

	public static ArrayList<BusRuleRecord> cloneAuthorities(ArrayList list) {

		ArrayList<BusRuleRecord> al = new ArrayList<BusRuleRecord>();

		try {
			Iterator it = list.iterator();
			BusRuleRecord temp = null;

			while (it.hasNext()) {
				temp = (BusRuleRecord) it.next();
				al.add((BusRuleRecord) temp.clone());
			}
		} catch (Exception ex) {
			throw WrapperException.wrap(ex);
		}
		return al;
	}
}
