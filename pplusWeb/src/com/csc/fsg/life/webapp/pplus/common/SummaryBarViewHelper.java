/** This is a data store class for the person version of the summary bar
  *
  */
package com.csc.fsg.life.webapp.pplus.common;

public class SummaryBarViewHelper
{
  // Everything that goes in the session should have one of these!
  public static final String SESSION_KEY = "SummaryBarViewHelper_SessionKey";

  public static final int    LABEL_NONE       		= 0;
  public static final int    LABEL_OWNER      		= 1;

  public static final int    MODE_NONE        		= 0;
  public static final int    MODE_PRODUCER    		= 1;
  public static final int    MODE_POLICY      		= 2;
  public static final int    MODE_OFFICE      		= 3;
  public static final int    MODE_TEMPLATE    		= 4;
  public static final int    MODE_GENERAL     		= 5;
  public static final int    MODE_CASE     	  		= 6;
  public static final int	 MODE_TAX		  		= 7;
  public static final int    MODE_PRECALC_HISTORY	= 8;

  // Control Data
  private int     summaryMode;       // controls at the highest level which summary bar is shown.

  // General Data
  private int     nameLabel;         // holds an int value indicating which name label to use.
  private String  companyCode;

  // Producer
  private String producerName;
  private String producerID;
  private String taxID;
  private String npn;
  private String nationalProdNo;
  // Policy
  private String statCompanyCode;
  private String insuredLastName;
  private String policyID;

  //Case
  private String caseId;
  
  //Office
  private String agencyName;
  private String agencyNumber;
  
  //Template
  private String templateName;
  private String templateId;
  
  public SummaryBarViewHelper()
  {
    // Control
    summaryMode        = MODE_NONE;

    // General
    nameLabel          = LABEL_OWNER;
    companyCode		   = "";

    // Producer
    producerName	   = "";
    producerID		   = "";
    taxID			   = "";
    npn				   = "";
    
    // Policy
    statCompanyCode	   = "";
    insuredLastName	   = "";
    policyID		   = "";  
    
    //Case
    caseId 			   = "";
    
    //Office
    agencyName		   = "";
    agencyNumber	   = "";
    
    //Template
    templateName	   = "";
    templateId		   = "";
  }

  // Clear Function
  public void clearAll()
  {
    // Control
    summaryMode        = MODE_NONE;

    // General
    nameLabel          = LABEL_OWNER;
    companyCode		   = "";
    
    // Producer
    producerName	   = "";
    producerID		   = "";
    taxID			   = "";
    npn				   = "";
    
    // Policy
    statCompanyCode	   = "";
    insuredLastName	   = "";
    policyID		   = "";

    //Case
    caseId 			   = "";

    //Office
    agencyName		   = "";
    agencyNumber	   = "";
    
    //Template
    templateName	   = "";
    templateId		   = "";
  }


  // Control Gets ---------------------------------------------------------------
  public int getSummaryMode()
  {
    return summaryMode;
  }

  // General Gets ---------------------------------------------------------------
  public int getNameLabel()
  {
    return nameLabel;
  }



  // ----------------------------------------------------------------------------
  // ----------------------------------------------------------------------------

  // Control Sets ---------------------------------------------------------------
  public void setSummaryMode( int in )
  {
    summaryMode = in;
  }

  // General Sets ---------------------------------------------------------------
  public void setNameLabel( int in )
  {
    nameLabel = in;
  }

/**
 * @return the companyCode
 */
public String getCompanyCode() {
	return companyCode;
}

/**
 * @param companyCode the companyCode to set
 */
public void setCompanyCode(String companyCode) {
	this.companyCode = companyCode;
}

/**
 * @return the producerName
 */
public String getProducerName() {
	return producerName;
}

/**
 * @param producerName the producerName to set
 */
public void setProducerName(String producerName) {
	this.producerName = producerName;
}

/**
 * @return the producerID
 */
public String getProducerID() {
	return producerID;
}

/**
 * @param producerID the producerID to set
 */
public void setProducerID(String producerID) {
	this.producerID = producerID;
}

/**
 * @return the taxID
 */
public String getTaxID() {
	return taxID;
}

/**
 * @param taxID the taxID to set
 */
public void setTaxID(String taxID) {
	this.taxID = taxID;
}

/**
 * @return the npn
 */
public String getNpn() {
	return npn;
}

/**
 * @param npn the npn to set
 */
public void setNpn(String npn) {
	this.npn = npn;
}

/**
 * @return the statCompanyCode
 */
public String getStatCompanyCode() {
	return statCompanyCode;
}

/**
 * @param statCompanyCode the statCompanyCode to set
 */
public void setStatCompanyCode(String statCompanyCode) {
	this.statCompanyCode = statCompanyCode;
}

/**
 * @return the insuredLastName
 */
public String getInsuredLastName() {
	return insuredLastName;
}

/**
 * @param insuredLastName the insuredLastName to set
 */
public void setInsuredLastName(String insuredLastName) {
	this.insuredLastName = insuredLastName;
}

/**
 * @return the policyID
 */
public String getPolicyID() {
	return policyID;
}

/**
 * @param policyID the policyID to set
 */
public void setPolicyID(String policyID) {
	this.policyID = policyID;
}

/**
 * @return the agencyName
 */
public String getAgencyName() {
	return agencyName;
}

/**
 * @param agencyName the agencyName to set
 */
public void setAgencyName(String agencyName) {
	this.agencyName = agencyName;
}

/**
 * @return the agencyNumber
 */
public String getAgencyNumber() {
	return agencyNumber;
}

/**
 * @param agencyNumber the agencyNumber to set
 */
public void setAgencyNumber(String agencyNumber) {
	this.agencyNumber = agencyNumber;
}

/**
 * @return the templateId
 */
public String getTempateId() {
	return templateId;
}

/**
// * @param templateId the templateId to set
 */
public void setTempateId(String templateId) {
	this.templateId = templateId;
}

/**
 * @return the templateName
 */
public String getTempateName() {
	return templateName;
}

/**
// * @param templateId the templateName to set
 */
public void setTempateName(String templateName) {
	this.templateName = templateName;
}

/**
 * @return the caseId
 */
public String getCaseId() {
	return caseId;
}

/**
 * @param caseId the caseId to set
 */
public void setCaseId(String caseId) {
	this.caseId = caseId;
}

public void setNationalProdNo(String nationalProdNo) {
	this.nationalProdNo = nationalProdNo;
}
public String getNationalProdNo() {
	return nationalProdNo;
}


}













