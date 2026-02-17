package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the PRHI table.
**/
public interface PrhiModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the productOrGroup property.  
	 *  @param value New value for productOrGroup property.
	 *  @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value);
	
	/**
	 *  Returns the current value of the productOrGroup property.
     *
     *
	 *  @return The value of the productOrGroup property.
	 *  @see #setProductOrGroup
	 */
	@MetaData (size=8, required=true, avref="ProductCodes")
	public String getProductOrGroup();
	
	/**
	 *  Sets a new value to the planCode property.  
	 *  @param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value);
	
	/**
	 *  Returns the current value of the planCode property.
     *
     *
	 *  @return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	@MetaData (size=6, required=true, avref="PlanCodes")
	public String getPlanCode();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
     *
     *
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
	/**
	 *  Sets a new value to the prodOrGrpDsc property.  
	 *  @param value New value for prodOrGrpDsc property.
	 *  @see #getProdOrGrpDsc
	 */
	public void setProdOrGrpDsc(String value);
	
	/**
	 *  Returns the current value of the prodOrGrpDsc property.
     *
     *
	 *  @return The value of the prodOrGrpDsc property.
	 *  @see #setProdOrGrpDsc
	 */
	@MetaData (size=30 , required=true, avref="PRHIS1Prod_Group")
	public String getProdOrGrpDsc();
	
	/**
	 *  Sets a new value to the detailGroupInd property.  
	 *  @param value New value for detailGroupInd property.
	 *  @see #getDetailGroupInd
	 */
	public void setDetailGroupInd(String value);
	
	/**
	 *  Returns the current value of the detailGroupInd property.
     *
     *
	 *  @return The value of the detailGroupInd property.
	 *  @see #setDetailGroupInd
	 */
	@MetaData (size=1)
	public String getDetailGroupInd();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
     *
     *
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)
	public Timestamp getTimeStamp();
	

}
