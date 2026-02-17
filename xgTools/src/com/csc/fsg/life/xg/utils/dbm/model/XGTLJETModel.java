package com.csc.fsg.life.xg.utils.dbm.model;

import java.sql.Date;

import org.w3c.dom.*;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.dbtable.TLJets;
import com.csc.fsg.life.xg.utils.dbm.dao.XGTLJETDAO;

public class XGTLJETModel extends DAOModel {

	private Integer id;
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
	private XGTLJETModel dbCopy;

	public Integer getId() {

		return this.id;
	}

	public void setId(Integer aInteger) {

		this.id = aInteger;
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

	public XGTLJETModel getDbCopy() {

		return this.dbCopy;
	}

	public void setDbCopy(XGTLJETModel aXGTLJETModel) {

		this.dbCopy = aXGTLJETModel;
	}

	public XGTLJETModel() {

		super();
		dbCopy = null;
	}

	public XGTLJETModel(int aint) {

		super(aint);
		dbCopy = null;
	}

	public XGTLJETModel(String envKey) {

		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {

		return "com.csc.fsg.life.xg.dao.model.XGTLJETModel";
	}

	public DAOModel createNew() {

		return new XGTLJETModel();
	}

	/**
	 * Copy values from the specified TLJets object to this one.
	 */
	public void setValues(TLJets row) {

		setParmField01(row.getParmField01());
		setParmField02(row.getParmField02());
		setParmField03(row.getParmField03());
		setParmField04(row.getParmField04());
		setParmField05(row.getParmField05());
		setParmField06(row.getParmField06());
		setParmField07(row.getParmField07());
		setParmField08(row.getParmField08());
		setParmField09(row.getParmField09());
		setParmField10(row.getParmField10());
	}

	public DAOModel createCopy() {

		XGTLJETModel newModel = new XGTLJETModel();
		newModel.setId(this.getId());
		newModel.setFunctn(this.getFunctn());
		newModel.setParmField01(this.getParmField01());
		newModel.setParmField02(this.getParmField02());
		newModel.setParmField03(this.getParmField03());
		newModel.setParmField04(this.getParmField04());
		newModel.setParmField05(this.getParmField05());
		newModel.setParmField06(this.getParmField06());
		newModel.setParmField07(this.getParmField07());
		newModel.setParmField08(this.getParmField08());
		newModel.setParmField09(this.getParmField09());
		newModel.setParmField10(this.getParmField10());
		newModel.setLastChngDt(this.getLastChngDt());
		newModel.setLastChngUser(this.getLastChngUser());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {

		if (dbCopy == null)
			return true;
		if (this.getId() != null) {
			if (!this.getId().equals(dbCopy.getId()))
				return true;
		} else {
			if (dbCopy.getId() != null)
				return true;
		}
		if (this.getFunctn() != null) {
			if (!this.getFunctn().equals(dbCopy.getFunctn()))
				return true;
		} else {
			if (dbCopy.getFunctn() != null)
				return true;
		}
		if (this.getParmField01() != null) {
			if (!this.getParmField01().equals(dbCopy.getParmField01()))
				return true;
		} else {
			if (dbCopy.getParmField01() != null)
				return true;
		}
		if (this.getParmField02() != null) {
			if (!this.getParmField02().equals(dbCopy.getParmField02()))
				return true;
		} else {
			if (dbCopy.getParmField02() != null)
				return true;
		}
		if (this.getParmField03() != null) {
			if (!this.getParmField03().equals(dbCopy.getParmField03()))
				return true;
		} else {
			if (dbCopy.getParmField03() != null)
				return true;
		}
		if (this.getParmField04() != null) {
			if (!this.getParmField04().equals(dbCopy.getParmField04()))
				return true;
		} else {
			if (dbCopy.getParmField04() != null)
				return true;
		}
		if (this.getParmField05() != null) {
			if (!this.getParmField05().equals(dbCopy.getParmField05()))
				return true;
		} else {
			if (dbCopy.getParmField05() != null)
				return true;
		}
		if (this.getParmField06() != null) {
			if (!this.getParmField06().equals(dbCopy.getParmField06()))
				return true;
		} else {
			if (dbCopy.getParmField06() != null)
				return true;
		}
		if (this.getParmField07() != null) {
			if (!this.getParmField07().equals(dbCopy.getParmField07()))
				return true;
		} else {
			if (dbCopy.getParmField07() != null)
				return true;
		}
		if (this.getParmField08() != null) {
			if (!this.getParmField08().equals(dbCopy.getParmField08()))
				return true;
		} else {
			if (dbCopy.getParmField08() != null)
				return true;
		}
		if (this.getParmField09() != null) {
			if (!this.getParmField09().equals(dbCopy.getParmField09()))
				return true;
		} else {
			if (dbCopy.getParmField09() != null)
				return true;
		}
		if (this.getParmField10() != null) {
			if (!this.getParmField10().equals(dbCopy.getParmField10()))
				return true;
		} else {
			if (dbCopy.getParmField10() != null)
				return true;
		}
		if (this.getLastChngDt() != null) {
			if (!this.getLastChngDt().equals(dbCopy.getLastChngDt()))
				return true;
		} else {
			if (dbCopy.getLastChngDt() != null)
				return true;
		}
		if (this.getLastChngUser() != null) {
			if (!this.getLastChngUser().equals(dbCopy.getLastChngUser()))
				return true;
		} else {
			if (dbCopy.getLastChngUser() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGTLJETModel.getId()))
				return false;
		} else {
			if (aXGTLJETModel.getId() != null)
				return false;
		}
		if (this.getFunctn() != null) {
			if (!this.getFunctn().equals(aXGTLJETModel.getFunctn()))
				return false;
		} else {
			if (aXGTLJETModel.getFunctn() != null)
				return false;
		}
		if (this.getParmField01() != null) {
			if (!this.getParmField01().equals(aXGTLJETModel.getParmField01()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField01() != null)
				return false;
		}
		if (this.getParmField02() != null) {
			if (!this.getParmField02().equals(aXGTLJETModel.getParmField02()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField02() != null)
				return false;
		}
		if (this.getParmField03() != null) {
			if (!this.getParmField03().equals(aXGTLJETModel.getParmField03()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField03() != null)
				return false;
		}
		if (this.getParmField04() != null) {
			if (!this.getParmField04().equals(aXGTLJETModel.getParmField04()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField04() != null)
				return false;
		}
		if (this.getParmField05() != null) {
			if (!this.getParmField05().equals(aXGTLJETModel.getParmField05()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField05() != null)
				return false;
		}
		if (this.getParmField06() != null) {
			if (!this.getParmField06().equals(aXGTLJETModel.getParmField06()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField06() != null)
				return false;
		}
		if (this.getParmField07() != null) {
			if (!this.getParmField07().equals(aXGTLJETModel.getParmField07()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField07() != null)
				return false;
		}
		if (this.getParmField08() != null) {
			if (!this.getParmField08().equals(aXGTLJETModel.getParmField08()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField08() != null)
				return false;
		}
		if (this.getParmField09() != null) {
			if (!this.getParmField09().equals(aXGTLJETModel.getParmField09()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField09() != null)
				return false;
		}
		if (this.getParmField10() != null) {
			if (!this.getParmField10().equals(aXGTLJETModel.getParmField10()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField10() != null)
				return false;
		}
		if (this.getLastChngDt() != null) {
			if (!this.getLastChngDt().equals(aXGTLJETModel.getLastChngDt()))
				return false;
		} else {
			if (aXGTLJETModel.getLastChngDt() != null)
				return false;
		}
		if (this.getLastChngUser() != null) {
			if (!this.getLastChngUser().equals(aXGTLJETModel.getLastChngUser()))
				return false;
		} else {
			if (aXGTLJETModel.getLastChngUser() != null)
				return false;
		}
		return true;
	}

	public boolean equalsData(Object aObject) {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aObject;

		if (this.getFunctn() != null) {
			if (aXGTLJETModel.getFunctn() != null
					&& !this.getFunctn().trim().equals(
							aXGTLJETModel.getFunctn().trim())) {
				return false;
			}
		} else {
			if (aXGTLJETModel.getFunctn() != null)
				return false;
		}

		if (this.getParmField01() != null) {
			if (aXGTLJETModel.getParmField01() != null
					&& !this.getParmField01().trim().equals(
							aXGTLJETModel.getParmField01().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField01() != null)
				return false;
		}

		if (this.getParmField02() != null) {
			if (aXGTLJETModel.getParmField02() != null
					&& !this.getParmField02().trim().equals(
							aXGTLJETModel.getParmField02().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField02() != null)
				return false;
		}

		if (this.getParmField03() != null) {
			if (aXGTLJETModel.getParmField03() != null
					&& !this.getParmField03().trim().equals(
							aXGTLJETModel.getParmField03().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField03() != null)
				return false;
		}
		if (this.getParmField04() != null) {
			if (aXGTLJETModel.getParmField04() != null
					&& !this.getParmField04().trim().equals(
							aXGTLJETModel.getParmField04().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField04() != null)
				return false;
		}
		if (this.getParmField05() != null) {
			if (aXGTLJETModel.getParmField05() != null
					&& !this.getParmField05().trim().equals(
							aXGTLJETModel.getParmField05().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField05() != null)
				return false;
		}
		if (this.getParmField06() != null) {
			if (aXGTLJETModel.getParmField06() != null
					&& !this.getParmField06().trim().trim().equals(
							aXGTLJETModel.getParmField06().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField06() != null)
				return false;
		}
		if (this.getParmField07() != null) {
			if (aXGTLJETModel.getParmField07() != null
					&& !this.getParmField07().trim().equals(
							aXGTLJETModel.getParmField07().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField07() != null)
				return false;
		}
		if (this.getParmField08() != null) {
			if (aXGTLJETModel.getParmField08() != null
					&& !this.getParmField08().trim().equals(
							aXGTLJETModel.getParmField08().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField08() != null)
				return false;
		}
		if (this.getParmField09() != null) {
			if (aXGTLJETModel.getParmField09() != null
					&& !this.getParmField09().trim().equals(
							aXGTLJETModel.getParmField09().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField09() != null)
				return false;
		}
		if (this.getParmField10() != null) {
			if (aXGTLJETModel.getParmField10() != null
					&& !this.getParmField10().trim().equals(
							aXGTLJETModel.getParmField10().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getParmField10() != null)
				return false;
		}
		if (this.getLastChngDt() != null) {
			if (aXGTLJETModel.getLastChngDt() != null
					&& !this.getLastChngDt().equals(
							aXGTLJETModel.getLastChngDt()))
				return false;
		} else {
			if (aXGTLJETModel.getLastChngDt() != null)
				return false;
		}
		if (this.getLastChngUser() != null) {
			if (aXGTLJETModel.getLastChngUser() != null
					&& !this.getLastChngUser().trim().equals(
							aXGTLJETModel.getLastChngUser().trim()))
				return false;
		} else {
			if (aXGTLJETModel.getLastChngUser() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {

		if (dbCopy == null)
			return true;
		if (this.getId() != null) {
			if (!this.getId().equals(dbCopy.getId()))
				return true;
		} else {
			if (dbCopy.getId() != null)
				return true;
		}
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGTLJETModel.getId()))
				return true;
		} else {
			if (aXGTLJETModel.getId() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {

		if (this.getFunctn() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {

		if (this.getId() == null)
			return false;
		return true;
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

	public DAOModel getOldCopy() {

		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {

		return new XGTLJETDAO(envKey);
	}

	public Element toXMLElement(Document mapDOM) {

		Element dataElement = mapDOM.createElement("data");
		// dataElement.setAttribute("label", functn);
		if (parmField01 != null && (parmField01.length() > 0))
			dataElement.setAttribute("PARM_FIELD_01", parmField01);
		if (parmField02 != null && (parmField02.length() > 0))
			dataElement.setAttribute("PARM_FIELD_02", parmField02);
		if (parmField03 != null && (parmField03.length() > 0))
			dataElement.setAttribute("PARM_FIELD_03", parmField03);
		if (parmField04 != null && (parmField04.length() > 0))
			dataElement.setAttribute("PARM_FIELD_04", parmField04);
		if (parmField05 != null && (parmField05.length() > 0))
			dataElement.setAttribute("PARM_FIELD_05", parmField05);
		if (parmField06 != null && (parmField06.length() > 0))
			dataElement.setAttribute("PARM_FIELD_06", parmField06);
		if (parmField07 != null && (parmField07.length() > 0))
			dataElement.setAttribute("PARM_FIELD_07", parmField07);
		if (parmField08 != null && (parmField08.length() > 0))
			dataElement.setAttribute("PARM_FIELD_08", parmField08);
		if (parmField09 != null && (parmField09.length() > 0))
			dataElement.setAttribute("PARM_FIELD_09", parmField09);
		if (parmField10 != null && (parmField10.length() > 0))
			dataElement.setAttribute("PARM_FIELD_10", parmField10);
		// dataElement.setAttribute("LastChngDt", ""+lastChngDt);
		// dataElement.setAttribute("LastChngUser", lastChngUser);

		return dataElement;
	}
}
