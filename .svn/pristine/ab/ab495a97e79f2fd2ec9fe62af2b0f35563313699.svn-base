/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.io.Serializable;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;
import com.lowagie.text.Document;
import com.csc.fsg.life.pw.common.AssertionException;

/* Modifications: T0103, T0091, CCCV-E806 */

/**
 * Class BrccRequestManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccRequestManager implements IBrccRequest {

	private Environment _environment;

	// refactor plan key.
	private PlanCriteriaTO planCriteria;
	/*
	private String _company;

	private String _product;

	private String _plan;

	private String _lob;

	private String _issuestate;

	private String _eff_date;
	*/

	private String[] spl_class;

	private String[] prm_class;

	private String[] trx_code;

	private String[] sex;

	private String[] pol_type;

	private String[] calc_type;

	private String polFaceAmt;

	private String polEffDate;

	private String start_age;

	private String end_age;

	private String start_duration;

	private String start_dur_month;

	private String end_duration;

	private String end_dur_month;

	private String filterVals;

	private TreeMap<String, Serializable> travPathTreeMap;

	private ArrayList<String> travPathList;

	private static Properties brccProp;

	private String checkboxVals = "";

	private BrccRtf brccRtf = null;

	private boolean successFlag = true;

	private boolean faceAmtHVFlag = false;

	private String tableZeroVar = null;

	private boolean durWritten97 = false;

	private String categorySelected = null;

	static {
		try {
			brccProp = new ExtProperties("brccpath.properties");
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		}
	}

	/**
	 * Constructor BrccRequestManager
	 * 
	 * @param req
	 * @param servletContext
	 * @param highAuthority
	 * @param out
	 * @throws AssertionException
	 */

	public BrccRequestManager(HashMap req, int highAuthority)
	        {

		// refactor plan key.
		String planCriteriaStream = BaseAction.getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		_environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		/*
		String envId = BaseAction.getRequestParam(req, "environment");
		_environment = EnvironmentManager.getInstance().getEnvironment(envId);
		_company = BaseAction.getRequestParam(req, "company");
		_product = BaseAction.getRequestParam(req, "product");
		_plan = BaseAction.getRequestParam(req, "plan_code");
		_lob = BaseAction.getRequestParam(req, "lob");
		_issuestate = BaseAction.getRequestParam(req, "issue_state");
		_eff_date = BaseAction.getRequestParam(req, "eff_date");
		*/

		polFaceAmt = BaseAction.getRequestParam(req, "polFaceAmt");

		if (polFaceAmt.indexOf("*") != -1) {
			faceAmtHVFlag = true;
		}

		polEffDate = BaseAction.getRequestParam(req, "polEffDate");

		filterVals = BaseAction.getRequestParam(req, "selected_filters");
		checkboxVals = BaseAction.getRequestParam(req, "checkbox_selected");

		start_age = BaseAction.getRequestParam(req, "start_age");
		end_age = BaseAction.getRequestParam(req, "end_age");
		start_duration = BaseAction.getRequestParam(req, "start_duration");
		start_dur_month = BaseAction.getRequestParam(req, "start_dur_month");
		end_duration = BaseAction.getRequestParam(req, "end_duration");
		end_dur_month = BaseAction.getRequestParam(req, "end_dur_month");

		if (BaseAction.getRequestParam(req, BrccConstants.SPL_CLASS) != null)
			spl_class = returnArray(BaseAction.getRequestParam(req,
			        BrccConstants.SPL_CLASS));

		if (BaseAction.getRequestParam(req, BrccConstants.PRM_CLASS) != null)
			prm_class = returnArray(BaseAction.getRequestParam(req,
			        BrccConstants.PRM_CLASS));

		if (BaseAction.getRequestParam(req, BrccConstants.TRX_CODE) != null)
			trx_code = returnArray(BaseAction.getRequestParam(req,
			        BrccConstants.TRX_CODE));

		if (BaseAction.getRequestParam(req, BrccConstants.POL_TYPE) != null)
			pol_type = returnArray(BaseAction.getRequestParam(req,
			        BrccConstants.POL_TYPE));

		if (BaseAction.getRequestParam(req, BrccConstants.SEX) != null)
			sex = returnArray(BaseAction
			        .getRequestParam(req, BrccConstants.SEX));

		if (BaseAction.getRequestParam(req, BrccConstants.CALC_TYPE) != null)
			calc_type = returnArray(BaseAction.getRequestParam(req,
			        BrccConstants.CALC_TYPE));

		// if (HighValueHandler.isAllAsterisks(_lob))
		// _lob = HighValueHandler.convertAsteriskToHV(_lob);
		//			
		// if (HighValueHandler.isAllAsterisks(_issuestate))
		// _issuestate = HighValueHandler.convertAsteriskToHV(_issuestate);
	}

	/**
	 * Method getEnvironment
	 * 
	 * @return
	 */

	public Environment getEnvironment() {
		return _environment;
	}

	/*
	public String getCompanyCode() {
		return _company;
	}
	public String getProduct() {
		return _product;
	}
	public String getPlanCode() {
		return _plan;
	}
	public String getLob() {
		return _lob;
	}
	public String getIssueState() {
		return _issuestate;
	}
	public String getEffectiveDate() {
		return _eff_date;
	}
	*/

	/**
	 * Method getCategorySelection
	 * 
	 * @return
	 */

	public String getCategorySelection() {
		return categorySelected;
	}

	/**
	 * Method getRTFDocument
	 * 
	 * @return
	 */

	public synchronized Document getRTFDocument() {
		return null;
	}

	/**
	 * Method getFaceAmtHVCheck
	 * 
	 * @return
	 */

	public boolean getFaceAmtHVCheck() {
		return faceAmtHVFlag;
	}

	/**
	 * Method triggerContinuityCheckProcess
	 * 
	 * @throws Exception
	 */

	public void triggerContinuityCheckProcess() throws Exception {

		travPathList = new ArrayList<String>();
		travPathTreeMap = getTraversalPathAsHash();

		Object obj[] = travPathList.toArray();

		travPathList.clear();

		brccRtf = new BrccRtf(this);

		for (int i = 0; i < obj.length; i++) {
			String cbname = getCheckboxName((String) obj[i]);

			String path = obj[i].toString();

			String pathInit = "";
			String pathFinal = "";

			int index = path.indexOf(',');

			if (index > 0) {
				pathInit = path.substring(0, index);
				pathFinal = path.substring(index + 1);
				pathFinal = cbname + Constants.SPIPE
				        + getTraversalPathWithVariance(cbname) + "*"
				        + pathFinal;
				travPathList.add(pathInit);
				travPathList.add(pathFinal);
				obj = travPathList.toArray();
				for (Object element : obj) {
					setTableZeroVariance(cbname);
					setCategorySelection(cbname);
					new BrccUnit((String) element, cbname, this);

				}
			} else {
				setTableZeroVariance(cbname);
				setCategorySelection(cbname);
				new BrccUnit((String) obj[i], cbname, this);

			}

		}

		brccRtf.getReportTable(successFlag);
		brccRtf.generateDocument();
	}

	/**
	 * Method getTraversalPathAsHash
	 * 
	 * @return
	 * @throws Exception
	 */

	public TreeMap<String, Serializable> getTraversalPathAsHash() throws Exception {

		TreeMap<String, Serializable> travPathTMap = new TreeMap<String, Serializable>();
		StringTokenizer filterTokens = null;
		StringTokenizer cbnameTokens = null;

	

			filterTokens = new StringTokenizer(filterVals, Constants.STAB);
			cbnameTokens = new StringTokenizer(checkboxVals, Constants.STAB);

			ArrayList al = new ArrayList();
			int hasSubLevel = -1;

			while (filterTokens.hasMoreElements()) {

				String categType = filterTokens.nextElement().toString();

				if (categType.equals(BrccConstants.U_TG_TAMRA)) {
					boolean basePlan = checkIfPlanBaseOrRider();

					if (!basePlan) {
						categType = BrccConstants.U_TG_TAMRA_RIDER;
					}
				}
				String cbname = cbnameTokens.nextElement().toString();
				String value = brccProp.getProperty(categType);

				hasSubLevel = value.indexOf(Constants.STILDE);

				if (hasSubLevel != -1) {

					TreeMap<String, Serializable> treeMapTemp = constructTreeMap(value, cbname, al);

					travPathTMap.put(categType, treeMapTemp);

				} else {

					travPathTMap.put(categType, value);
					String variance = getTraversalPathWithVariance(cbname);
					String tempValue = value;

					if (cbname.equals(BrccConstants.Loads_RISK)) {

						value = BrccConstants.Loads_RISK_ADMIN
						        + Constants.SPIPE + "A" + "*" + tempValue;
						travPathList.add(value);

						value = BrccConstants.Loads_RISK_SALES
						        + Constants.SPIPE + "S" + "*" + tempValue;
						travPathList.add(value);

						value = BrccConstants.Loads_RISK_PER_GUAR_COI
						        + Constants.SPIPE + "J" + "*" + tempValue;
						travPathList.add(value);

						value = BrccConstants.Loads_RISK_CONTAGION_FACTOR
						        + Constants.SPIPE + "Q" + "*" + tempValue;
						travPathList.add(value);

					} else {
						value = cbname + Constants.SPIPE + variance + "*"
						        + value;
						travPathList.add(value);
					}

				}
			}
		

		return travPathTMap;
	}

	private TreeMap<String, Serializable> constructTreeMap(String value, String cbname, ArrayList al)
	        throws UnsupportedOperationException, ClassCastException,
	        IllegalArgumentException, Exception {

		TreeMap<String, Serializable> treeMap = new TreeMap<String, Serializable>();
		StringTokenizer categType = new StringTokenizer(value, Constants.STILDE);
		// StringTokenizer cbnameTokens = new
		// StringTokenizer(checkboxVals,Constants.STAB);
		int hasSubLevel = -1;
		boolean valuesFor31Added = false;

		while (categType.hasMoreElements()) {
			String key = categType.nextElement().toString();
			String travPath = brccProp.getProperty(key.trim());

			hasSubLevel = travPath.indexOf(Constants.STILDE);
			// String cbname = cbnameTokens.nextElement().toString();
			if (hasSubLevel == -1) {
				treeMap.put(key, travPath);
				String variance = getTraversalPathWithVariance(cbname);

				if (cbname.equals(BrccConstants.Projection_Guideline_TAMRA_MPT)
				        && !valuesFor31Added) {
					valuesFor31Added = true;
					value = BrccConstants.Projection_Guideline_TAMRA_MPT
					        + Constants.SPIPE + "3" + "*" + "000|097|031";
					travPathList.add(value);
					value = BrccConstants.Projection_Guideline_TAMRA_MPT
					        + Constants.SPIPE + "4" + "*" + "000|097|031";
					travPathList.add(value);
				}

				travPath = cbname + Constants.SPIPE + variance + "*" + travPath;
				travPathList.add(travPath);

			} else {

				TreeMap<String, Serializable> treeMapTemp = constructTreeMap(travPath, cbname, al);

				treeMap.put(key, treeMapTemp);

			}
		}

		return treeMap;
	}

	/**
	 * Method getFilterParameter
	 * 
	 * @param filterName
	 * @return
	 */

	public String[] getFilterParameter(String filterName) {

		if (filterName.equalsIgnoreCase(BrccConstants.SPL_CLASS)) {
			return spl_class;
		} else if (filterName.equalsIgnoreCase(BrccConstants.PRM_CLASS)) {
			return prm_class;
		} else if (filterName.equalsIgnoreCase(BrccConstants.TRX_CODE)) {
			return trx_code;
		} else if (filterName.equalsIgnoreCase(BrccConstants.POL_TYPE)) {
			return pol_type;
		} else if (filterName.equalsIgnoreCase(BrccConstants.SEX)) {
			return sex;
		} else if (filterName.equalsIgnoreCase(BrccConstants.CALC_TYPE)) {
			return calc_type;
		} else if (filterName.equalsIgnoreCase(BrccConstants.AGE)) {
			String age[] = { start_age, end_age };

			return age;
		} else if (filterName.equalsIgnoreCase(BrccConstants.DURATION)) {
			String dur[] = { start_duration, end_duration, start_dur_month,
			        end_dur_month };

			return dur;

		} else if (filterName
		        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
			String[] pol_EffDate = { polEffDate };

			return pol_EffDate;
		} else if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {

			String[] pol_FaceAmt = new String[1];
			String pol_Amt = "";

			if (!faceAmtHVFlag) {
				if ((polFaceAmt != null) && !polFaceAmt.trim().equals("")) {
					pol_Amt = (Double.parseDouble(polFaceAmt) / 1000) + "";

				}
				pol_FaceAmt[0] = pol_Amt;
			} else {
				pol_FaceAmt[0] = polFaceAmt;
			}

			return pol_FaceAmt;

		}

		return null;
	}

	private String[] returnArray(String temp) {

		String tempArr[];

		if (temp.indexOf("*") == -1) {
			StringTokenizer st = new StringTokenizer(temp, "\t");
			ArrayList<Object> al = new ArrayList<Object>();

			while (st.hasMoreElements()) {
				al.add(st.nextElement());
			}
			tempArr = new String[al.size()];
			for (int i = 0; i < al.size(); i++) {
				tempArr[i] = (String) al.get(i);
			}
		} else {
			tempArr = new String[1];
			tempArr[0] = "*";
		}
		return tempArr;
	}

	private String getTraversalPathWithVariance(String checkbox_name) {

		String variance = "";

		if (checkbox_name.equalsIgnoreCase(BrccConstants.Dividends_Declared)) {

			variance = "2";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Dividends_Paid_up_additions)) {

			variance = "1";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Dividends_Paid_up_additions_terminal)) {

			variance = "5";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Dividends_Separate_Loan)) {

			variance = "4";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Dividends_Terminal)) {

			variance = "3";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Loads_RISK_SALES)
		        || checkbox_name
		                .equalsIgnoreCase(BrccConstants.Loads_ANNIVERSARY_SALES)
		        || checkbox_name
		                .equalsIgnoreCase(BrccConstants.Loads_INCREASE_SALES) // ||

		) {
			variance = "S";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Loads_RISK_ADMIN)
		        || checkbox_name
		                .equalsIgnoreCase(BrccConstants.Loads_ANNIVERSARY_ADMIN)
		        || checkbox_name
		                .equalsIgnoreCase(BrccConstants.Loads_INCREASE_ADMIN) // ||

		) {
			variance = "A";

		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Projection_Guideline_TAMRA_MPT_ADMIN)) {
			variance = "1";
		} else if (checkbox_name
		        .equalsIgnoreCase(BrccConstants.Projection_Guideline_TAMRA_MPT_SALES)) {
			variance = "2";
		}

		return variance;

	}

	/**
	 * Method getTableZeroVariance
	 * 
	 * @return
	 */

	public String getTableZeroVariance() {
		return tableZeroVar;
	}

	private void setTableZeroVariance(String cbName) {

		// Fix for SPR - 08/23
		tableZeroVar = null;
		if (cbName.equalsIgnoreCase(BrccConstants.CashValue)) {
			tableZeroVar = "T";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_RISK_ADMIN)) {
			tableZeroVar = "'A','C'";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_RISK_SALES)) {
			tableZeroVar = "'S','U'";
		} else if (cbName
		        .equalsIgnoreCase(BrccConstants.Loads_RISK_CONTAGION_FACTOR)) {
			tableZeroVar = "Q";
		} else if (cbName
		        .equalsIgnoreCase(BrccConstants.Loads_RISK_PER_GUAR_COI)) {
			tableZeroVar = "J";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_RISK)) {
			tableZeroVar = "'S','U','A','C','Q','J'";
		} else if (cbName
		        .equalsIgnoreCase(BrccConstants.Loads_ANNIVERSARY_ADMIN)) {
			tableZeroVar = "'A','U'";
		} else if (cbName
		        .equalsIgnoreCase(BrccConstants.Loads_ANNIVERSARY_SALES)) {
			tableZeroVar = "'S','C'";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_INCREASE_ADMIN)) {
			tableZeroVar = "'A','C'";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_INCREASE_SALES)) {
			tableZeroVar = "'U','S'";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Loads_INCREASE)
		        || cbName.equalsIgnoreCase(BrccConstants.Loads_ANNIVERSARY)) {
			tableZeroVar = "'A','C','U','S'";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Surrenders_ADMIN)) {
			tableZeroVar = "A";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Surrenders_SALES)) {
			tableZeroVar = "S";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Targets_COMMISSION)) {
			tableZeroVar = "N";
		} else if (cbName
		        .equalsIgnoreCase(BrccConstants.Targets_MINIMUM_PAYMENTS)) {
			tableZeroVar = "M";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Targets_PAYMENT_LOADS)) {
			tableZeroVar = "P";
		} else if (cbName.equalsIgnoreCase(BrccConstants.Targets_SURRENDER)) {
			tableZeroVar = "O";
		}

	}

	private String getCheckboxName(String travPath) {

		String cbname = travPath
		        .substring(0, travPath.indexOf(Constants.SPIPE));

		return cbname;
	}

	/**
	 * Method getBrccRtf
	 * 
	 * @return
	 */

	public BrccRtf getBrccRtf() {
		return brccRtf;
	}

	/**
	 * Method setSuccessFlag
	 * 
	 * @param successFlag
	 */

	public void setSuccessFlag(boolean successFlag) {
		this.successFlag = successFlag;
	}

	private boolean checkIfPlanBaseOrRider() throws Exception {

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		boolean basePlan = true;

		try {

			conn = DBConnMgr.getInstance().getConnection(getEnvironment().getId(),DBConnMgr.APPL);

			// refactor plan sql.
			String query = new SQLBuilderT000X(planCriteria).buildSelectColumnStatement(PlanCriteriaTO.PLAN_TYPE_NAME);
			/*
			String query = "Select PLAN_TYPE from " + getEnvironment().getApplSchema()
			        + ".T000X" + " where COMPANY_CODE='" + _company + "'"
			        + " and PRODUCT_PREFIX='" + _product.substring(0, 1) + "'"
			        + " and PLAN_CODE= '" + _plan + "'";
			*/
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();
			while (rs.next()) {
				if (rs.getString(PlanCriteriaTO.PLAN_TYPE_NAME).equals("R")) {
					basePlan = false;
				}
			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		return basePlan;
	}

	/**
	 * Method get97DurWritten
	 * 
	 * @return
	 */

	public boolean get97DurWritten() {
		return durWritten97;
	}

	/**
	 * Method set97DurWritten
	 * 
	 * @param durWritten97
	 */

	public void set97DurWritten(boolean durWritten97) {
		this.durWritten97 = durWritten97;
	}

	/*
	 * public boolean get24DurWritten(){return durWritten24;} public void
	 * set24DurWritten(boolean durWritten24) { this.durWritten24= durWritten24;}
	 */

	/**
	 * Method getPolFaceAmt
	 * 
	 * @return
	 */

	public String getPolFaceAmt() {
		return polFaceAmt;
	}

	private void setCategorySelection(String categorySelected) {

		this.categorySelected = categorySelected;
	}

	public PlanCriteriaTO getPlanCriteria() {
		return planCriteria;
	}

}
