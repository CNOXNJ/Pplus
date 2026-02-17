/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.sql.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import org.w3c.dom.*;

public class TLJets extends BaseTableObject {

	private static final long serialVersionUID = 5305155359083117582L;
	private Object id;
	private String functn;
	private String parmField01;
	private String parmField02;
	private String parmField03;
	private String parmField04;
	private String parmField05;
	private String parmField06;
	private String parmField07;
	private String parmField08;
	private String parmField09;
	private String parmField10;
	private Date lastChngDt;
	private String lastChngUser;

	public TLJets() {

		super();
	}

	public TLJets(boolean createFromDB) {

		super(createFromDB);
	}

	public Object getId() {

		return this.id;
	}

	public void setId(Object aObject) {

		this.id = aObject;
	}

	public String getFunctn() {

		return this.functn;
	}

	public void setFunctn(String aString) {

		this.functn = aString;
	}

	public String getParmField01() {

		return this.parmField01;
	}

	public void setParmField01(String aString) {

		this.parmField01 = aString;
	}

	public String getParmField02() {

		return this.parmField02;
	}

	public void setParmField02(String aString) {

		this.parmField02 = aString;
	}

	public String getParmField03() {

		return this.parmField03;
	}

	public void setParmField03(String aString) {

		this.parmField03 = aString;
	}

	public String getParmField04() {

		return this.parmField04;
	}

	public void setParmField04(String aString) {

		this.parmField04 = aString;
	}

	public String getParmField05() {

		return this.parmField05;
	}

	public void setParmField05(String aString) {

		this.parmField05 = aString;
	}

	public String getParmField06() {

		return this.parmField06;
	}

	public void setParmField06(String aString) {

		this.parmField06 = aString;
	}

	public String getParmField07() {

		return this.parmField07;
	}

	public void setParmField07(String aString) {

		this.parmField07 = aString;
	}

	public String getParmField08() {

		return this.parmField08;
	}

	public void setParmField08(String aString) {

		this.parmField08 = aString;
	}

	public String getParmField09() {

		return this.parmField09;
	}

	public void setParmField09(String aString) {

		this.parmField09 = aString;
	}

	public String getParmField10() {

		return this.parmField10;
	}

	public void setParmField10(String aString) {

		this.parmField10 = aString;
	}

	public Date getLastChngDt() {

		return this.lastChngDt;
	}

	public void setLastChngDt(Date aDate) {

		this.lastChngDt = aDate;
	}

	public String getLastChngUser() {

		return this.lastChngUser;
	}

	public void setLastChngUser(String aString) {

		this.lastChngUser = aString;
	}

	/**
	 * Set the values of this row from a map. The map can either be: column-name ->
	 * value - where this method uses TLColumn.getColumnNumber() to decode the
	 * name into a param number. OR column-num -> value
	 */
	public void setValues(Map values) {

		Set<Entry<Object, String>> valueSet = values.entrySet();
		for (Iterator<Entry<Object, String>> itt = valueSet.iterator(); itt.hasNext();) {
			Entry<Object, String> nextEntry = itt.next();
			Object columnKey = nextEntry.getKey();
			String value = nextEntry.getValue();

			// Get the column number
			int columnNumber = -1;
			if (columnKey instanceof Integer)
				columnNumber = ((Integer) columnKey).intValue();
			else
				columnNumber = TLColumn.getColumnNumber(columnKey.toString());

			switch (columnNumber) {
				case 1 :
					setParmField01(value);
					break;
				case 2 :
					setParmField02(value);
					break;
				case 3 :
					setParmField03(value);
					break;
				case 4 :
					setParmField04(value);
					break;
				case 5 :
					setParmField05(value);
					break;
				case 6 :
					setParmField06(value);
					break;
				case 7 :
					setParmField07(value);
					break;
				case 8 :
					setParmField08(value);
					break;
				case 9 :
					setParmField09(value);
					break;
				case 10 :
					setParmField10(value);
					break;
			}
		}
	}

	/**
	 * Get the values of this row as a map. The map is column-name -> value. It
	 * uses TLColumn.getColumnName() to encode the param into a column name.
	 */
	public Map<String, String> getValues() {

		Map<String, String> values = new HashMap<String, String>();
		values.put(TLColumn.getColumnName(1), getParmField01());
		values.put(TLColumn.getColumnName(2), getParmField02());
		values.put(TLColumn.getColumnName(3), getParmField03());
		values.put(TLColumn.getColumnName(4), getParmField04());
		values.put(TLColumn.getColumnName(5), getParmField05());
		values.put(TLColumn.getColumnName(6), getParmField06());
		values.put(TLColumn.getColumnName(7), getParmField07());
		values.put(TLColumn.getColumnName(8), getParmField08());
		values.put(TLColumn.getColumnName(9), getParmField09());
		values.put(TLColumn.getColumnName(10), getParmField10());
		return values;
	}

	public String toString() {

		StringBuffer sb = new StringBuffer();
		sb.append("Id=" + this.getId() + "  ");
		sb.append("Functn=" + this.getFunctn() + "  ");
		sb.append("ParmField01=" + this.getParmField01() + "  ");
		sb.append("ParmField02=" + this.getParmField02() + "  ");
		sb.append("ParmField03=" + this.getParmField03() + "  ");
		sb.append("ParmField04=" + this.getParmField04() + "  ");
		sb.append("ParmField05=" + this.getParmField05() + "  ");
		sb.append("ParmField06=" + this.getParmField06() + "  ");
		sb.append("ParmField07=" + this.getParmField07() + "  ");
		sb.append("ParmField08=" + this.getParmField08() + "  ");
		sb.append("ParmField09=" + this.getParmField09() + "  ");
		sb.append("ParmField10=" + this.getParmField10() + "  ");
		sb.append("LastChngDt=" + this.getLastChngDt() + "  ");
		sb.append("LastChngUser=" + this.getLastChngUser() + "  ");
		return new String(sb);
	}

	public String dump(String indent) {

		StringBuffer buf = new StringBuffer();

		buf.append(indent);
		buf.append(getParmField01() + "|");
		buf.append(getParmField02() + "|");
		buf.append(getParmField03() + "|");
		buf.append(getParmField04() + "|");
		buf.append(getParmField05() + "\n");

		return buf.toString();
	}

	public boolean hasChanged() {

		if (getParmField01() != null) {
			return true;
		}
		if (this.getParmField02() != null) {
			return true;
		}
		if (this.getParmField03() != null) {
			return true;
		}
		if (this.getParmField04() != null) {
			return true;
		}
		if (this.getParmField05() != null) {
			return true;
		}
		if (this.getParmField06() != null) {
			return true;
		}
		if (this.getParmField07() != null) {
			return true;
		}
		if (this.getParmField08() != null) {
			return true;
		}
		if (this.getParmField09() != null) {
			return true;
		}
		if (this.getParmField10() != null) {
			return true;
		}
		// if (this.getLastChngDt() != null) {
		// return true;
		// }
		// if (this.getLastChngUser() != null) {
		// return true;
		// }
		return false;
	}
	public Element toXMLElement(Document mapDOM) {

		Element dataElement = mapDOM.createElement("data");
//		dataElement.setAttribute("label", functn);
		if(parmField01 != null && (parmField01.length() > 0)) dataElement.setAttribute("PARM_FIELD_01", parmField01);
		if(parmField02 != null && (parmField02.length() > 0)) dataElement.setAttribute("PARM_FIELD_02", parmField02);
		if(parmField03 != null && (parmField03.length() > 0)) dataElement.setAttribute("PARM_FIELD_03", parmField03);
		if(parmField04 != null && (parmField04.length() > 0)) dataElement.setAttribute("PARM_FIELD_04", parmField04);
		if(parmField05 != null && (parmField05.length() > 0)) dataElement.setAttribute("PARM_FIELD_05", parmField05);
		if(parmField06 != null && (parmField06.length() > 0)) dataElement.setAttribute("PARM_FIELD_06", parmField06);
		if(parmField07 != null && (parmField07.length() > 0)) dataElement.setAttribute("PARM_FIELD_07", parmField07);
		if(parmField08 != null && (parmField08.length() > 0)) dataElement.setAttribute("PARM_FIELD_08", parmField08);
		if(parmField09 != null && (parmField09.length() > 0)) dataElement.setAttribute("PARM_FIELD_09", parmField09);
		if(parmField10 != null && (parmField10.length() > 0)) dataElement.setAttribute("PARM_FIELD_10", parmField10);
//		dataElement.setAttribute("LastChngDt", ""+lastChngDt);
//		dataElement.setAttribute("LastChngUser", lastChngUser);

		return dataElement;
	}	
	public static TLJets buildFromXMLElement(Element dataElement) {

		TLJets jetsObj = new TLJets();
		String dataVal =""; 
		dataVal = dataElement.getAttribute("PARM_FIELD_01" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField01(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_02" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField02(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_03" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField03(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_04" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField04(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_05" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField05(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_06" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField06(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_07" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField07(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_08" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField08(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_09" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField09(dataVal);
		dataVal = dataElement.getAttribute("PARM_FIELD_10" );
		if(dataVal != null && (dataVal.length() > 0)) 
			jetsObj.setParmField10(dataVal);

		return jetsObj;
	}	
	public String getColumnValue(String columnName) throws IllegalArgumentException {

		if( columnName.equals("PARM_FIELD_01" ))
			return getParmField01();
		else if( columnName.equals("PARM_FIELD_02" ))
			return getParmField02();
		else if( columnName.equals("PARM_FIELD_03" ))
			return getParmField03();
		else if( columnName.equals("PARM_FIELD_04" ))
			return getParmField04();
		else if( columnName.equals("PARM_FIELD_05" ))
			return getParmField05();
		else if( columnName.equals("PARM_FIELD_06" ))
			return getParmField06();
		else if( columnName.equals("PARM_FIELD_07" ))
			return getParmField07();
		else if( columnName.equals("PARM_FIELD_08" ))
			return getParmField08();
		else if( columnName.equals("PARM_FIELD_09" ))
			return getParmField09();
		else if( columnName.equals("PARM_FIELD_10" ))
			return getParmField10();

		throw new IllegalArgumentException("INVALID COLUMN NAME");
	}	
}
