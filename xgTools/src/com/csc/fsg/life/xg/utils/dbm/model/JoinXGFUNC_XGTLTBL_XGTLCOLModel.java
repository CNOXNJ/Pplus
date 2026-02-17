package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.model.DAOModel;

public class JoinXGFUNC_XGTLTBL_XGTLCOLModel extends DAOModel {

	private Integer xgfuncId;
	private String xgfuncLabel;
	private String functionType;
	private String complexInd;
	private String xgfuncHandler;
	private String xgExpressClass;
	private String description;
	private Integer xgtltblId;
	private Integer functionId;
	private String variation;
	private String tableName;
	private String xgtltblHandler;
	private String externalSystem;
	private String externalName;
	private String linkStatus;
	private Integer xgtlcolId;
	private Integer tableNameId;
	private String columnName;
	private String displayName;
	private String xgtlcolType;
	private Integer dataType;
	private Integer maxLength;
	private JoinXGFUNC_XGTLTBL_XGTLCOLModel dbCopy;

	public Integer getXgfuncId() {
		return this.xgfuncId;
	}

	public void setXgfuncId(Integer aInteger) {
		this.xgfuncId = aInteger;
	}

	public String getXgfuncLabel() {
		return this.xgfuncLabel;
	}

	public void setXgfuncLabel(String aString) {
		this.xgfuncLabel = aString;
	}

	public String getFunctionType() {
		return this.functionType;
	}

	public void setFunctionType(String aString) {
		this.functionType = aString;
	}

	public String getComplexInd() {
		return this.complexInd;
	}

	public void setComplexInd(String aString) {
		this.complexInd = aString;
	}

	public String getXgfuncHandler() {
		return this.xgfuncHandler;
	}

	public void setXgfuncHandler(String aString) {
		this.xgfuncHandler = aString;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String aString) {
		this.description = aString;
	}

	public Integer getXgtltblId() {
		return this.xgtltblId;
	}

	public void setXgtltblId(Integer aInteger) {
		this.xgtltblId = aInteger;
	}

	public Integer getFunctionId() {
		return this.functionId;
	}

	public void setFunctionId(Integer aInteger) {
		this.functionId = aInteger;
	}

	public String getVariation() {
		return this.variation;
	}

	public void setVariation(String aString) {
		this.variation = aString;
	}

	public String getTableName() {
		return this.tableName;
	}

	public void setTableName(String aString) {
		this.tableName = aString;
	}

	public String getXgtltblHandler() {
		return this.xgtltblHandler;
	}

	public void setXgtltblHandler(String aString) {
		this.xgtltblHandler = aString;
	}

	public String getExternalSystem() {
		return this.externalSystem;
	}

	public void setExternalSystem(String aString) {
		this.externalSystem = aString;
	}

	public String getExternalName() {
		return this.externalName;
	}

	public void setExternalName(String aString) {
		this.externalName = aString;
	}

	public String getLinkStatus() {
		return this.linkStatus;
	}

	public void setLinkStatus(String aString) {
		this.linkStatus = aString;
	}

	public Integer getXgtlcolId() {
		return this.xgtlcolId;
	}

	public void setXgtlcolId(Integer aInteger) {
		this.xgtlcolId = aInteger;
	}

	public Integer getTableNameId() {
		return this.tableNameId;
	}

	public void setTableNameId(Integer aInteger) {
		this.tableNameId = aInteger;
	}

	public String getColumnName() {
		return this.columnName;
	}

	public void setColumnName(String aString) {
		this.columnName = aString;
	}

	public String getDisplayName() {
		return this.displayName;
	}

	public void setDisplayName(String aString) {
		this.displayName = aString;
	}

	public String getXgtlcolType() {
		return this.xgtlcolType;
	}

	public void setXgtlcolType(String aString) {
		this.xgtlcolType = aString;
	}

	public Integer getDataType() {
		return this.dataType;
	}

	public void setDataType(Integer aInteger) {
		this.dataType = aInteger;
	}

	public Integer getMaxLength() {
		return this.maxLength;
	}

	public void setMaxLength(Integer aInteger) {
		this.maxLength = aInteger;
	}

	public JoinXGFUNC_XGTLTBL_XGTLCOLModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(
			JoinXGFUNC_XGTLTBL_XGTLCOLModel aJoinXGFUNC_XGTLTBL_XGTLCOLModel) {
		this.dbCopy = aJoinXGFUNC_XGTLTBL_XGTLCOLModel;
	}

	public JoinXGFUNC_XGTLTBL_XGTLCOLModel() {
		super();
		dbCopy = null;
	}

	public JoinXGFUNC_XGTLTBL_XGTLCOLModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.JoinXGFUNC_XGTLTBL_XGTLCOLModel";
	}

	public DAOModel createNew() {
		return new JoinXGFUNC_XGTLTBL_XGTLCOLModel();
	}

	public DAOModel createCopy() {
		JoinXGFUNC_XGTLTBL_XGTLCOLModel newModel = new JoinXGFUNC_XGTLTBL_XGTLCOLModel();
		newModel.setXgfuncId(this.getXgfuncId());
		newModel.setXgfuncLabel(this.getXgfuncLabel());
		newModel.setFunctionType(this.getFunctionType());
		newModel.setComplexInd(this.getComplexInd());
		newModel.setXgfuncHandler(this.getXgfuncHandler());
		newModel.setXgExpressClass(this.getXgExpressClass());
		newModel.setDescription(this.getDescription());
		newModel.setXgtltblId(this.getXgtltblId());
		newModel.setFunctionId(this.getFunctionId());
		newModel.setVariation(this.getVariation());
		newModel.setTableName(this.getTableName());
		newModel.setXgtltblHandler(this.getXgtltblHandler());
		newModel.setExternalSystem(this.getExternalSystem());
		newModel.setExternalName(this.getExternalName());
		newModel.setLinkStatus(this.getLinkStatus());
		newModel.setXgtlcolId(this.getXgtlcolId());
		newModel.setTableNameId(this.getTableNameId());
		newModel.setColumnName(this.getColumnName());
		newModel.setDisplayName(this.getDisplayName());
		newModel.setXgtlcolType(this.getXgtlcolType());
		newModel.setDataType(this.getDataType());
		newModel.setMaxLength(this.getMaxLength());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {
		if (dbCopy == null)
			return true;
		if (this.getXgfuncId() != null) {
			if (!this.getXgfuncId().equals(dbCopy.getXgfuncId()))
				return true;
		} else {
			if (dbCopy.getXgfuncId() != null)
				return true;
		}
		if (this.getXgfuncLabel() != null) {
			if (!this.getXgfuncLabel().equals(dbCopy.getXgfuncLabel()))
				return true;
		} else {
			if (dbCopy.getXgfuncLabel() != null)
				return true;
		}
		if (this.getFunctionType() != null) {
			if (!this.getFunctionType().equals(dbCopy.getFunctionType()))
				return true;
		} else {
			if (dbCopy.getFunctionType() != null)
				return true;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(dbCopy.getComplexInd()))
				return true;
		} else {
			if (dbCopy.getComplexInd() != null)
				return true;
		}
		if (this.getXgfuncHandler() != null) {
			if (!this.getXgfuncHandler().equals(dbCopy.getXgfuncHandler()))
				return true;
		} else {
			if (dbCopy.getXgfuncHandler() != null)
				return true;
		}
		if (this.getXgExpressClass() != null) {
			if (!this.getXgExpressClass().equals(dbCopy.getXgExpressClass()))
				return true;
		} else {
			if (dbCopy.getXgExpressClass() != null)
				return true;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(dbCopy.getDescription()))
				return true;
		} else {
			if (dbCopy.getDescription() != null)
				return true;
		}
		if (this.getXgtltblId() != null) {
			if (!this.getXgtltblId().equals(dbCopy.getXgtltblId()))
				return true;
		} else {
			if (dbCopy.getXgtltblId() != null)
				return true;
		}
		if (this.getFunctionId() != null) {
			if (!this.getFunctionId().equals(dbCopy.getFunctionId()))
				return true;
		} else {
			if (dbCopy.getFunctionId() != null)
				return true;
		}
		if (this.getVariation() != null) {
			if (!this.getVariation().equals(dbCopy.getVariation()))
				return true;
		} else {
			if (dbCopy.getVariation() != null)
				return true;
		}
		if (this.getTableName() != null) {
			if (!this.getTableName().equals(dbCopy.getTableName()))
				return true;
		} else {
			if (dbCopy.getTableName() != null)
				return true;
		}
		if (this.getXgtltblHandler() != null) {
			if (!this.getXgtltblHandler().equals(dbCopy.getXgtltblHandler()))
				return true;
		} else {
			if (dbCopy.getXgtltblHandler() != null)
				return true;
		}
		if (this.getExternalSystem() != null) {
			if (!this.getExternalSystem().equals(dbCopy.getExternalSystem()))
				return true;
		} else {
			if (dbCopy.getExternalSystem() != null)
				return true;
		}
		if (this.getExternalName() != null) {
			if (!this.getExternalName().equals(dbCopy.getExternalName()))
				return true;
		} else {
			if (dbCopy.getExternalName() != null)
				return true;
		}
		if (this.getLinkStatus() != null) {
			if (!this.getLinkStatus().equals(dbCopy.getLinkStatus()))
				return true;
		} else {
			if (dbCopy.getLinkStatus() != null)
				return true;
		}
		if (this.getXgtlcolId() != null) {
			if (!this.getXgtlcolId().equals(dbCopy.getXgtlcolId()))
				return true;
		} else {
			if (dbCopy.getXgtlcolId() != null)
				return true;
		}
		if (this.getTableNameId() != null) {
			if (!this.getTableNameId().equals(dbCopy.getTableNameId()))
				return true;
		} else {
			if (dbCopy.getTableNameId() != null)
				return true;
		}
		if (this.getColumnName() != null) {
			if (!this.getColumnName().equals(dbCopy.getColumnName()))
				return true;
		} else {
			if (dbCopy.getColumnName() != null)
				return true;
		}
		if (this.getDisplayName() != null) {
			if (!this.getDisplayName().equals(dbCopy.getDisplayName()))
				return true;
		} else {
			if (dbCopy.getDisplayName() != null)
				return true;
		}
		if (this.getXgtlcolType() != null) {
			if (!this.getXgtlcolType().equals(dbCopy.getXgtlcolType()))
				return true;
		} else {
			if (dbCopy.getXgtlcolType() != null)
				return true;
		}
		if (this.getDataType() != null) {
			if (!this.getDataType().equals(dbCopy.getDataType()))
				return true;
		} else {
			if (dbCopy.getDataType() != null)
				return true;
		}
		if (this.getMaxLength() != null) {
			if (!this.getMaxLength().equals(dbCopy.getMaxLength()))
				return true;
		} else {
			if (dbCopy.getMaxLength() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {
		JoinXGFUNC_XGTLTBL_XGTLCOLModel aJoinXGFUNC_XGTLTBL_XGTLCOLModel = (JoinXGFUNC_XGTLTBL_XGTLCOLModel) aObject;
		if (this.getXgfuncId() != null) {
			if (!this.getXgfuncId().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncId()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncId() != null)
				return false;
		}
		if (this.getXgfuncLabel() != null) {
			if (!this.getXgfuncLabel().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncLabel()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncLabel() != null)
				return false;
		}
		if (this.getFunctionType() != null) {
			if (!this.getFunctionType().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getFunctionType()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getFunctionType() != null)
				return false;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getComplexInd()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getComplexInd() != null)
				return false;
		}
		if (this.getXgfuncHandler() != null) {
			if (!this.getXgfuncHandler().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncHandler()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgfuncHandler() != null)
				return false;
		}
		if (this.getXgExpressClass() != null) {
			if (!this.getXgExpressClass().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgExpressClass()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgExpressClass() != null)
				return false;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDescription()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDescription() != null)
				return false;
		}
		if (this.getXgtltblId() != null) {
			if (!this.getXgtltblId().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtltblId()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtltblId() != null)
				return false;
		}
		if (this.getFunctionId() != null) {
			if (!this.getFunctionId().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getFunctionId()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getFunctionId() != null)
				return false;
		}
		if (this.getVariation() != null) {
			if (!this.getVariation().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getVariation()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getVariation() != null)
				return false;
		}
		if (this.getTableName() != null) {
			if (!this.getTableName().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getTableName()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getTableName() != null)
				return false;
		}
		if (this.getXgtltblHandler() != null) {
			if (!this.getXgtltblHandler().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtltblHandler()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtltblHandler() != null)
				return false;
		}
		if (this.getExternalSystem() != null) {
			if (!this.getExternalSystem().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getExternalSystem()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getExternalSystem() != null)
				return false;
		}
		if (this.getExternalName() != null) {
			if (!this.getExternalName().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getExternalName()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getExternalName() != null)
				return false;
		}
		if (this.getLinkStatus() != null) {
			if (!this.getLinkStatus().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getLinkStatus()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getLinkStatus() != null)
				return false;
		}
		if (this.getXgtlcolId() != null) {
			if (!this.getXgtlcolId().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtlcolId()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtlcolId() != null)
				return false;
		}
		if (this.getTableNameId() != null) {
			if (!this.getTableNameId().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getTableNameId()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getTableNameId() != null)
				return false;
		}
		if (this.getColumnName() != null) {
			if (!this.getColumnName().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getColumnName()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getColumnName() != null)
				return false;
		}
		if (this.getDisplayName() != null) {
			if (!this.getDisplayName().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDisplayName()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDisplayName() != null)
				return false;
		}
		if (this.getXgtlcolType() != null) {
			if (!this.getXgtlcolType().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtlcolType()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getXgtlcolType() != null)
				return false;
		}
		if (this.getDataType() != null) {
			if (!this.getDataType().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDataType()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getDataType() != null)
				return false;
		}
		if (this.getMaxLength() != null) {
			if (!this.getMaxLength().equals(
					aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getMaxLength()))
				return false;
		} else {
			if (aJoinXGFUNC_XGTLTBL_XGTLCOLModel.getMaxLength() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {
		if (dbCopy == null)
			return true;
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {
		JoinXGFUNC_XGTLTBL_XGTLCOLModel aJoinXGFUNC_XGTLTBL_XGTLCOLModel = (JoinXGFUNC_XGTLTBL_XGTLCOLModel) aObject;
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getXgfuncLabel() == null)
			return false;
		if (this.getFunctionType() == null)
			return false;
		if (this.getComplexInd() == null)
			return false;
		if (this.getVariation() == null)
			return false;
		if (this.getTableName() == null)
			return false;
		if (this.getColumnName() == null)
			return false;
		if (this.getDisplayName() == null)
			return false;
		if (this.getXgtlcolType() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {
		return true;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("XgfuncId=" + this.getXgfuncId() + "  ");
		sb.append("XgfuncLabel=" + this.getXgfuncLabel() + "  ");
		sb.append("FunctionType=" + this.getFunctionType() + "  ");
		sb.append("ComplexInd=" + this.getComplexInd() + "  ");
		sb.append("XgfuncHandler=" + this.getXgfuncHandler() + "  ");
		sb.append("XgExpressClass=" + this.getXgExpressClass() + "  ");
		sb.append("Description=" + this.getDescription() + "  ");
		sb.append("XgtltblId=" + this.getXgtltblId() + "  ");
		sb.append("FunctionId=" + this.getFunctionId() + "  ");
		sb.append("Variation=" + this.getVariation() + "  ");
		sb.append("TableName=" + this.getTableName() + "  ");
		sb.append("XgtltblHandler=" + this.getXgtltblHandler() + "  ");
		sb.append("ExternalSystem=" + this.getExternalSystem() + "  ");
		sb.append("ExternalName=" + this.getExternalName() + "  ");
		sb.append("LinkStatus=" + this.getLinkStatus() + "  ");
		sb.append("XgtlcolId=" + this.getXgtlcolId() + "  ");
		sb.append("TableNameId=" + this.getTableNameId() + "  ");
		sb.append("ColumnName=" + this.getColumnName() + "  ");
		sb.append("DisplayName=" + this.getDisplayName() + "  ");
		sb.append("XgtlcolType=" + this.getXgtlcolType() + "  ");
		sb.append("DataType=" + this.getDataType() + "  ");
		sb.append("MaxLength=" + this.getMaxLength() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public String getXgExpressClass() {
		return xgExpressClass;
	}

	public void setXgExpressClass(String xgExpressClass) {
		this.xgExpressClass = xgExpressClass;
	}

}
