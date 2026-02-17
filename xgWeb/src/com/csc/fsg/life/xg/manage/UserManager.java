package com.csc.fsg.life.xg.manage;

import java.sql.SQLException;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;

/**
 * The Class UserManager.
 */
public class UserManager {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private String envKey;

	/**
	 * The Constructor.
	 * 
	 * @param envKey the env key
	 */
	public UserManager(String envKey) {

		this.envKey = envKey;
	}

	/**
	 * Gets the data sources info.
	 * 
	 * @return the data sources info
	 * @throws Exception the exception
	 */
	public List<Object> getUsers() throws Exception {

		// Get list of users from DB.
		//USRMASDAO dao = new USRMASDAO(envKey);
		//DAOModelCollection mapList = dao.getList();

		String[] columns = { "User Id", "First Name", "Last Name", "M I",
				"E-Mail ID" };

		Set<ManagerRow> rows = new TreeSet<ManagerRow>();
		/*
		String[] hiddenColumn = { "Password" };
		for (Iterator<USRMASModel> itt = mapList.iterator(); itt.hasNext();) {
			USRMASModel nextMap = itt.next();
			int index = 0;
			ManagerRow mr = new ManagerRow(columns, hiddenColumn);
			mr.setValue(nextMap.getUserId(), index++);
			mr.setValue(nextMap.getFirstName(), index++);
			mr.setValue(nextMap.getLastName(), index++);
			mr.setValue(nextMap.getMiddleInit(), index++);
			mr.setValue(nextMap.getEmailId(), index++);
			mr.setHiddenValue(nextMap.getPassword(), 0);
			rows.add(mr);
		}*/
		ArrayList<Object> outlist = new ArrayList<Object>();
		outlist.add(columns);
		outlist.add(new Vector<ManagerRow>(rows));
		return outlist;
	}

	/**
	 * Adds the user.
	 * 
	 * @return the array list
	 * @throws SQLException
	 */
	public List<String> manageUser(ManagerRow managerRow) throws SQLException {

		//USRMASModel model = new USRMASModel(envKey);
		//model.setApplicationId(Integer.valueOf(1));
		int index = 0;
		String user = (String) managerRow.getValue(index++);
		/*
		model.setUserId(user.toUpperCase());
		model.setFirstName((String) managerRow.getValue(index++));
		model.setLastName((String) managerRow.getValue(index++));
		model.setMiddleInit((String) managerRow.getValue(index++));
		model.setEmailId((String) managerRow.getValue(index++));
		*/
		List<String> outlist = new ArrayList<String>();
		int dbOperation = managerRow.getDbOperation();
		int successful = 0;
		/*
		USRMASDAO dao = new USRMASDAO(envKey);
		if (dbOperation == DAOModel.CREATED_IN_MEMORY) {

			model.setPassword(EncryptData.encryptString(getDefaultPwd()));
			successful = dao.insert(model);
			if (successful == 0)
				throw new SQLException("Unable to add the user : " + user
						+ ", please retype");

			outlist.add(model.getUserId()
					+ " user has been added successfully.");
		} else if (dbOperation == DAOModel.READ_FROM_DB_UPDATED) {
			successful = dao.update(model);
			if (successful == 0)
				throw new SQLException(user + ", please retype");

			outlist.add(model.getUserId()
					+ " user has been updated successfully.");
		} else if (dbOperation == DAOModel.READ_FROM_DB_DELETED) {
			successful = dao.delete(model);
			if (successful == 0)
				throw new SQLException(user + ", please retype");

			outlist.add(model.getUserId()
					+ " user has been deleted successfully.");
		}
		*/
		if (successful == 0)
			throw new SQLException("Do not recognize password, please retype");

		return outlist;
	}

	private String getDefaultPwd() {

		String password = "password";
		try {

			ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
			password = envMgr.getDefaultPassword();
		} catch (Exception e) {
			log.error("Unable to load default password , using '" + password
					+ "'", e);
		}
		return password;
	}

	public List<String> changePassword(String userId, String currentPassword,
			String newpassword) throws SQLException {
		
		/*USRMASDAOExtn dao = new USRMASDAOExtn(envKey);
		USRMASModel model = new USRMASModel(envKey);
		model.setUserId(userId.toUpperCase() + "&"
				+ EncryptData.encryptString(currentPassword));
		log.debug(" User id and password " + model.getUserId());
		model.setPassword(EncryptData.encryptString(newpassword));
		log.debug(" New password " + model.getPassword());
		int successful = dao.updatePassword(model);
		if (successful == 0)
			throw new SQLException("Do not recognize password, please retype");
		*/
		List<String> outlist = new ArrayList<String>();
		outlist.add("Password has been changed successfully for " + userId);
		return outlist;
	}
}
