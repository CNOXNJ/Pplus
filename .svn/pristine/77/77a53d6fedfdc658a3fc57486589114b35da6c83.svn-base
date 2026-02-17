package com.csc.fsg.life.om.extractor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.om.OMConfigBean;
import com.csc.fsg.life.om.dao.model.IXmIndex;
import com.csc.fsg.life.om.dao.model.XMIndxMainModel;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.ConnUtils;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;

/**
 * The Class FileCodesExtractor.
 */
public class FileCodesExtractor implements IDataExtractor {

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.extractor.IDataExtractor#getRecords(com.csc.fsg.life.om.dao.model.IXmIndex)
	 */
	public List<XMIndxMainModel> getRecords(IXmIndex iXmIndex) throws DataExtractorException {

		// For a given company code and master id, file code should be same.
		// Use company code, master id and file code to get its sub elements
		Connection aConnection = null;
		PreparedStatement prepStmt = null;
		ResultSet rs = null;
		List<XMIndxMainModel> list = null;
		try {
			ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
			OMConfigBean omConfigBean = OMConfigBean.getBean();
			EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());

			aConnection = envBean.getJndiDataSource().getConnection();

			list = new ArrayList<XMIndxMainModel>();

			prepStmt = aConnection.prepareStatement(getSQL(iXmIndex));
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				XMIndxMainModel model = new XMIndxMainModel();

				model.setCompanyCode(DAOUtils.getString(rs.getString("COMPANY_CODE")));
				model.setMasterId(DAOUtils.getString(rs.getString("MASTER_ID")));
				model.setProductCode(DAOUtils.getString(rs.getString("PRODUCT_CODE")));
				model.setStatCompany(DAOUtils.getString(rs.getString("STAT_COMPANY")));
				model.setPlanCode(DAOUtils.getString(rs.getString("PLAN_CODE")));
				model.setTransactionCode(DAOUtils.getString(rs.getString("TRANSACTION_CODE")));
				model.setTrxErrorInd(DAOUtils.getString(rs.getString("TRX_ERROR_IND")));
				model.setTimeStamp(rs.getTimestamp("TIME_STAMP"));
				model.setDataId(DAOUtils.getString(rs.getString("DATA_ID")));
				model.setSequenceNo(DAOUtils.getInteger(rs.getInt("SEQUENCE_NO")));
				model.setSubSeqNo(DAOUtils.getInteger(rs.getInt("SUB_SEQ_NO")));
				model.setCopybookName(DAOUtils.getString(rs.getString("COPYBOOK_NAME")));
				model.setDataArea(rs.getBytes("DATA_AREA"));
				model.setModelState(DAOModel.READ_FROM_DB);
				list.add(model);
			}
		} catch (Throwable e) {
			throw new DataExtractorException(e);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
			ConnUtils.releaseConnection(aConnection);
		}
		return list;
	}

	/**
	 * Prepares SQL join on XMINDX and XMMAIN.
	 * 
	 * @param iXmIndex the i xm index
	 * 
	 * @return the SQL
	 */
	private String getSQL(IXmIndex iXmIndex) {

		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		OMConfigBean omConfigBean = OMConfigBean.getBean();
		EnvironmentBean envBean = config.getEnvironmentBean(omConfigBean.getEnvironment());
		String connSchema = envBean.getDbSchema();

		StringBuffer sql = new StringBuffer();
		sql.append("SELECT XMI.COMPANY_CODE, XMI.MASTER_ID, XMI.PRODUCT_CODE, XMI.STAT_COMPANY, XMI.PLAN_CODE, XMI.TRANSACTION_CODE, XMI.TRX_ERROR_IND, XMI.TIME_STAMP, XMM.DATA_ID, XMM.SEQUENCE_NO, XMM.SUB_SEQ_NO, XMM.COPYBOOK_NAME, XMM.DATA_AREA FROM ");
		sql.append(connSchema).append(".XMINDX AS XMI, ");
		sql.append(connSchema).append(".XMMAIN AS XMM WHERE XMI.FILE_CODE=XMM.FILE_CODE AND XMI.TIME_STAMP=XMM.TIME_STAMP ");
		setValues(sql, iXmIndex);
		System.out.println(sql);
		return sql.toString();

	}

	/**
	 * Appends where clause to SQL.
	 * 
	 * @param sql the sql
	 * @param iXmIndex the i xm index
	 */
	private void setValues(StringBuffer sql, IXmIndex iXmIndex) {

		String temp = null;

		temp = iXmIndex.getCompanyCode();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append(" AND XMI.COMPANY_CODE ='").append(temp).append("'");
		}
		temp = iXmIndex.getMasterId();
		if (temp != null && temp.trim().length() > 0 && !temp.startsWith("*")) {
			sql.append(" AND LTRIM(RTRIM(XMI.MASTER_ID)) ='");
			sql.append(temp).append("'");
		}
		//Double tempDouble = iXmIndex.getFileCode();
		String tempDouble = iXmIndex.getFileCode();
		if (tempDouble != null) {
			//sql.append(" AND XMI.FILE_CODE =").append(tempDouble.doubleValue());
			//sql.append(" AND XMI.FILE_CODE =").append(tempDouble.intValue());
			sql.append(" AND XMI.FILE_CODE =").append(tempDouble);
		}
	}
}
