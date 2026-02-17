package com.csc.fsg.life.pw.common.stream;

import java.util.*;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091 */

/**
 * Encapsulates data sent by the UAM Wizard during save process
 */
public class UAMSendData implements IPWStream {
	private static final String DELIM = "~";

	private static final String LISTDELIM = "\n";

	private static final String FIELDDELIM = "\t";

	private static final String NULLMARKER = "none";

	// plan key
	private PlanCriteriaTO planCriteria = new PlanCriteriaTO();
	/*
	private String companyCode;

	private String productCode;

	private String planCode;

	private String issueState;

	private String lob;

	private String planEffDate;

	private String planType;
	*/

	// TW64X key
	private String modelCode;

	private String modelName;

	private String modelEffDate;

	// TW66X info
	private ArrayList<FundAllocation> paymentFunds = new ArrayList<FundAllocation>();

	private ArrayList<FundAllocation> assetFunds = new ArrayList<FundAllocation>();

	private ArrayList<FundAllocation> dcaFunds = new ArrayList<FundAllocation>();

	/*
	public 	String	 getCompanyCode() {	return companyCode;}
	public void setCompanyCode(String newCompanyCode) {companyCode = newCompanyCode;}

	public 	String	 getProductCode() {	return productCode;}
	public void setProductCode(String newProductCode) {productCode = newProductCode;}

	public 	String	 getPlanCode() {	return planCode;}
	public void setPlanCode(String newPlanCode) {planCode = newPlanCode;}

	public 	String	 getIssueState() {	return issueState;}
	public void setIssueState(String newIssueState) {issueState = newIssueState;}

	public 	String	 getLob() {	return lob;}
	public void setLob(String newLob) {lob = newLob;}

	public 	String	 getPlanEffDate() {	return planEffDate;}
	public void setPlanEffDate(String newPlanEffDate) {planEffDate = newPlanEffDate;}

	public 	String	 getPlanType() {	return planType;}
	public void setPlanType(String newPlanType) {planType = newPlanType;}
	*/

	public String getModelCode() {
		return modelCode;
	}

	public void setModelCode(String newModelCode) {
		modelCode = newModelCode;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String newModelName) {
		modelName = newModelName;
	}

	public String getModelEffDate() {
		return modelEffDate;
	}

	public void setModelEffDate(String newEffDate) {
		modelEffDate = newEffDate;
	}

	public ArrayList<FundAllocation> getPaymentFunds() {
		return paymentFunds;
	}

	public void addPaymentFund(FundAllocation fa) {
		paymentFunds.add(fa);
	}

	public ArrayList<FundAllocation> getAssetFunds() {
		return assetFunds;
	}

	public void addAssetFund(FundAllocation fa) {
		assetFunds.add(fa);
	}

	public ArrayList<FundAllocation> getDcaFunds() {
		return dcaFunds;
	}

	public void addDcaFund(FundAllocation fa) {
		dcaFunds.add(fa);
	}

	public void clearPayments() {
		paymentFunds.clear();
	}

	public void clearAssets() {
		assetFunds.clear();
	}

	public void clearDcas() {
		dcaFunds.clear();
	}

	public String toStream() {
		StringBuffer sb = new StringBuffer();

		sb.append(planCriteria.getPlanKey(DELIM)).append(DELIM);
		/*
		sb.append(getCompanyCode()).append(DELIM);
		sb.append(getProductCode()).append(DELIM);
		sb.append(getPlanCode()).append(DELIM);
		sb.append(getIssueState()).append(DELIM);
		sb.append(getLob()).append(DELIM);
		sb.append(getPlanEffDate()).append(DELIM);
		sb.append(getPlanType()).append(DELIM);
		*/
		sb.append(getModelCode()).append(DELIM);
		sb.append(getModelName()).append(DELIM);
		sb.append(getModelEffDate()).append(DELIM);

		Iterator<FundAllocation> it = getPaymentFunds().iterator();
		if (it.hasNext()) {
			while (it.hasNext()) {
				FundAllocation fa = it.next();
				sb.append(fa.getFundNumber()).append(FIELDDELIM);
				sb.append(fa.getAllocType()).append(FIELDDELIM);
				sb.append(fa.getAllocPct());
				if (it.hasNext())
					sb.append(LISTDELIM);
			}
		} else {
			sb.append(NULLMARKER);
		}
		sb.append(DELIM);

		it = getAssetFunds().iterator();
		if (it.hasNext()) {
			while (it.hasNext()) {
				FundAllocation fa = it.next();
				sb.append(fa.getFundNumber()).append(FIELDDELIM);
				sb.append(fa.getAllocType()).append(FIELDDELIM);
				sb.append(fa.getAllocPct());
				if (it.hasNext())
					sb.append(LISTDELIM);
			}
		} else {
			sb.append(NULLMARKER);
		}
		sb.append(DELIM);

		it = getDcaFunds().iterator();
		if (it.hasNext()) {
			while (it.hasNext()) {
				FundAllocation fa = it.next();
				sb.append(fa.getFundNumber()).append(FIELDDELIM);
				sb.append(fa.getAllocType()).append(FIELDDELIM);
				sb.append(fa.getAllocPct());
				if (it.hasNext())
					sb.append(LISTDELIM);
			}
		} else {
			sb.append(NULLMARKER);
		}

		return sb.toString();
	}

	public void fromStream(String stream) {
		clearPayments();
		clearAssets();
		clearDcas();

		IOTokenizer tokens = new IOTokenizer(stream, DELIM);

		planCriteria.setCompanyCode( tokens.nextToken() );
		planCriteria.setProductPrefix( tokens.nextToken() );
		planCriteria.setProductSuffix( tokens.nextToken() );
		planCriteria.setProductCode(planCriteria.getProductPrefix()+planCriteria.getProductSuffix());
		planCriteria.setPlanCode( tokens.nextToken() );
		planCriteria.setIssueState( tokens.nextToken() );
		planCriteria.setLineOfBusiness( tokens.nextToken() );
		planCriteria.setEffectiveDate( tokens.nextToken() );
		planCriteria.setPlanType( tokens.nextToken() );

		setModelCode(tokens.nextToken());
		setModelName(tokens.nextToken());
		setModelEffDate(tokens.nextToken());

		IOTokenizer rows;
		String sPayments = tokens.nextToken();
		if (!sPayments.equals(NULLMARKER)) {
			rows = new IOTokenizer(sPayments, LISTDELIM);
			while (rows.hasMoreTokens()) {
				String srow = rows.nextToken();
				IOTokenizer fields = new IOTokenizer(srow, FIELDDELIM);
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(fields.nextToken());
				fa.setAllocType(fields.nextToken());
				fa.setAllocPct(fields.nextToken());
				paymentFunds.add(fa);
			}
		}

		String sAssets = tokens.nextToken();
		if (!sAssets.equals(NULLMARKER)) {
			rows = new IOTokenizer(sAssets, LISTDELIM);
			while (rows.hasMoreTokens()) {
				String srow = rows.nextToken();
				IOTokenizer fields = new IOTokenizer(srow, FIELDDELIM);
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(fields.nextToken());
				fa.setAllocType(fields.nextToken());
				fa.setAllocPct(fields.nextToken());
				assetFunds.add(fa);
			}
		}

		String sDcas = tokens.nextToken();
		if (!sDcas.equals(NULLMARKER)) {
			rows = new IOTokenizer(sDcas, LISTDELIM);
			while (rows.hasMoreTokens()) {
				String srow = rows.nextToken();
				IOTokenizer fields = new IOTokenizer(srow, FIELDDELIM);
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(fields.nextToken());
				fa.setAllocType(fields.nextToken());
				fa.setAllocPct(fields.nextToken());
				dcaFunds.add(fa);
			}
		}
	}
	public PlanCriteriaTO getPlanCriteria() {
		return planCriteria;
	}
	public void setPlanCriteria(PlanCriteriaTO planCriteria) {
		this.planCriteria = planCriteria;
	}

}
