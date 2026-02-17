package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;


/**
   This interface defines fields common to all vantage transactions.
**/
public interface PPlusTransaction
{

    /**
     *  Get the value of companyCode
     *    
     */
	@MetaData (size=3,scale=0,required=false)
    public String getCompanyCode();
    	
    /**
     *  Set the value of companyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;


    /**
     *  Get the value of effectiveDate
     *    
     */
	@MetaData (size=8,scale=0,required=false)
    public Date getEffectiveDate();
    	
    /**
     *  Set the value of effectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;


}
