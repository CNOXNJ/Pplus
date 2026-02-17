package com.csc.fsg.life.pplus.policy.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.policy.bo.RoleTestRoleInfo;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 *  Copy Object class that represents copybook ROLETEST.
 */
public class RoleTestRoleInfoCopyObject
    extends CopyObject 
    implements RoleTestRoleInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default RoleTestRoleInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public RoleTestRoleInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1025];
        try {
            setCompanyCode("");
            setPlanId("");
            setSigningAgent("");
            setRoleCode("");
            try {
            	setRoleTermDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setRoleEffDte(null);
            setRoleLastChgDte(null);
            setRoleLastChgOperator("");
            setNumberOfAgentSplits(new Long(0));
            setTermReasonCode("");
            setRoleUsedByPcr("");
            setRoleTermNextInd("");
            setRoleDelPrevInd("");
            setAgentId1("");
            setAgentProfile1("");
            setAgentName1("");
            setCommissionPercentSplit1st1(new Double(0.0));
            setCommissionPercentSplitRnl1(new Double(0.0));
            setProductionPercentSplit1st1(new Double(0.0));
            setProductionPercentSplitRnl1(new Double(0.0));
            setAgentId2("");
            setAgentProfile2("");
            setAgentName2("");
            setCommissionPercentSplit1st2(new Double(0.0));
            setCommissionPercentSplitRnl2(new Double(0.0));
            setProductionPercentSplit1st2(new Double(0.0));
            setProductionPercentSplitRnl2(new Double(0.0));
            setAgentId3("");
            setAgentProfile3("");
            setAgentName3("");
            setCommissionPercentSplit1st3(new Double(0.0));
            setCommissionPercentSplitRnl3(new Double(0.0));
            setProductionPercentSplit1st3(new Double(0.0));
            setProductionPercentSplitRnl3(new Double(0.0));
            setAgentId4("");
            setAgentProfile4("");
            setAgentName4("");
            setCommissionPercentSplit1st4(new Double(0.0));
            setCommissionPercentSplitRnl4(new Double(0.0));
            setProductionPercentSplit1st4(new Double(0.0));
            setProductionPercentSplitRnl4(new Double(0.0));
            setAgentId5("");
            setAgentProfile5("");
            setAgentName5("");
            setCommissionPercentSplit1st5(new Double(0.0));
            setCommissionPercentSplitRnl5(new Double(0.0));
            setProductionPercentSplit1st5(new Double(0.0));
            setProductionPercentSplitRnl5(new Double(0.0));
            setAgentId6("");
            setAgentProfile6("");
            setAgentName6("");
            setCommissionPercentSplit1st6(new Double(0.0));
            setCommissionPercentSplitRnl6(new Double(0.0));
            setProductionPercentSplit1st6(new Double(0.0));
            setProductionPercentSplitRnl6(new Double(0.0));
            setAgentId7("");
            setAgentProfile7("");
            setAgentName7("");
            setCommissionPercentSplit1st7(new Double(0.0));
            setCommissionPercentSplitRnl7(new Double(0.0));
            setProductionPercentSplit1st7(new Double(0.0));
            setProductionPercentSplitRnl7(new Double(0.0));
            setAgentId8("");
            setAgentProfile8("");
            setAgentName8("");
            setCommissionPercentSplit1st8(new Double(0.0));
            setCommissionPercentSplitRnl8(new Double(0.0));
            setProductionPercentSplit1st8(new Double(0.0));
            setProductionPercentSplitRnl8(new Double(0.0));
            setAgentId9("");
            setAgentProfile9("");
            setAgentName9("");
            setCommissionPercentSplit1st9(new Double(0.0));
            setCommissionPercentSplitRnl9(new Double(0.0));
            setProductionPercentSplit1st9(new Double(0.0));
            setProductionPercentSplitRnl9(new Double(0.0));
            setAgentId10("");
            setAgentProfile10("");
            setAgentName10("");
            setCommissionPercentSplit1st10(new Double(0.0));
            setCommissionPercentSplitRnl10(new Double(0.0));
            setProductionPercentSplit1st10(new Double(0.0));
            setProductionPercentSplitRnl10(new Double(0.0));
            setTimeStamp("");
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        try {
            setRoleCode(getDefaultString("roleCode", RoleTestRoleInfo.class));
            setTermReasonCode(getDefaultString("termReasonCode", RoleTestRoleInfo.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a RoleTestRoleInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public RoleTestRoleInfoCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 1025)
            throw new CopyObjectException("Invalid length for RoleTestRoleInfo copybook, length must be less than 1025 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "ROLETEST";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isRoleTestRoleInfoPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPlanId().trim().length() != 0)
            return true;
        if (getSigningAgent().trim().length() != 0)
            return true;
        if (getRoleCode().trim().length() != 0)
            return true;
        try {
            if (getRoleTermDte() == null || 
        		    !getRoleTermDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
        	    return true;
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        if (getRoleEffDte() != null)
            return true;
        if (getRoleLastChgDte() != null)
            return true;
        if (getRoleLastChgOperator().trim().length() != 0)
            return true;
        if (getNumberOfAgentSplits().longValue() != 0)
            return true;
        if (getTermReasonCode().trim().length() != 0)
            return true;
        if (getRoleUsedByPcr().trim().length() != 0)
            return true;
        if (getRoleTermNextInd().trim().length() != 0)
            return true;
        if (getRoleDelPrevInd().trim().length() != 0)
            return true;
        if (getAgentId1().trim().length() != 0)
            return true;
        if (getAgentProfile1().trim().length() != 0)
            return true;
        if (getAgentName1().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st1().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl1().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st1().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl1().doubleValue() != 0.0)
            return true;
        if (getAgentId2().trim().length() != 0)
            return true;
        if (getAgentProfile2().trim().length() != 0)
            return true;
        if (getAgentName2().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st2().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl2().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st2().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl2().doubleValue() != 0.0)
            return true;
        if (getAgentId3().trim().length() != 0)
            return true;
        if (getAgentProfile3().trim().length() != 0)
            return true;
        if (getAgentName3().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st3().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl3().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st3().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl3().doubleValue() != 0.0)
            return true;
        if (getAgentId4().trim().length() != 0)
            return true;
        if (getAgentProfile4().trim().length() != 0)
            return true;
        if (getAgentName4().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st4().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl4().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st4().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl4().doubleValue() != 0.0)
            return true;
        if (getAgentId5().trim().length() != 0)
            return true;
        if (getAgentProfile5().trim().length() != 0)
            return true;
        if (getAgentName5().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st5().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl5().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st5().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl5().doubleValue() != 0.0)
            return true;
        if (getAgentId6().trim().length() != 0)
            return true;
        if (getAgentProfile6().trim().length() != 0)
            return true;
        if (getAgentName6().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st6().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl6().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st6().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl6().doubleValue() != 0.0)
            return true;
        if (getAgentId7().trim().length() != 0)
            return true;
        if (getAgentProfile7().trim().length() != 0)
            return true;
        if (getAgentName7().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st7().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl7().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st7().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl7().doubleValue() != 0.0)
            return true;
        if (getAgentId8().trim().length() != 0)
            return true;
        if (getAgentProfile8().trim().length() != 0)
            return true;
        if (getAgentName8().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st8().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl8().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st8().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl8().doubleValue() != 0.0)
            return true;
        if (getAgentId9().trim().length() != 0)
            return true;
        if (getAgentProfile9().trim().length() != 0)
            return true;
        if (getAgentName9().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st9().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl9().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st9().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl9().doubleValue() != 0.0)
            return true;
        if (getAgentId10().trim().length() != 0)
            return true;
        if (getAgentProfile10().trim().length() != 0)
            return true;
        if (getAgentName10().trim().length() != 0)
            return true;
        if (getCommissionPercentSplit1st10().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentSplitRnl10().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplit1st10().doubleValue() != 0.0)
            return true;
        if (getProductionPercentSplitRnl10().doubleValue() != 0.0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanId
     */
    public void setPlanId(String value)
        throws CopyObjectException
    {
        validateString("planId", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of signingAgent.
	 * @return the value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSigningAgent
     */
    public String getSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(18, 28)).trim();
    }
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("signingAgent", 10, value);
        replaceBytes(18, 28, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of roleCode.
	 * @return the value of roleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleCode
     */
    public String getRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(28, 30)).trim();
    }
    	
    /**
     * Set the value of roleCode.
	 * @param value the new value of roleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleCode
     */
    public void setRoleCode(String value)
        throws CopyObjectException
    {
        validateString("roleCode", 2, value);
        replaceBytes(28, 30, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of roleTermDte.
	 * @return the value of roleTermDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleTermDte
     */
    public Date getRoleTermDte()
    {
        return getDate(30, 38);
    }
    	
    /**
     * Set the value of roleTermDte.
	 * @param value the new value of roleTermDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleTermDte
     */
    public void setRoleTermDte(Date value)
        throws CopyObjectException
    {
        setDate("roleTermDte", 30, 38, value);
    }
    
    /**
     * Get the value of roleEffDte.
	 * @return the value of roleEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleEffDte
     */
    public Date getRoleEffDte()
    {
        return getDate(38, 46);
    }
    	
    /**
     * Set the value of roleEffDte.
	 * @param value the new value of roleEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleEffDte
     */
    public void setRoleEffDte(Date value)
        throws CopyObjectException
    {
        setDate("roleEffDte", 38, 46, value);
    }
    
    /**
     * Get the value of roleLastChgDte.
	 * @return the value of roleLastChgDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleLastChgDte
     */
    public Date getRoleLastChgDte()
    {
        return getDate(46, 54);
    }
    	
    /**
     * Set the value of roleLastChgDte.
	 * @param value the new value of roleLastChgDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleLastChgDte
     */
    public void setRoleLastChgDte(Date value)
        throws CopyObjectException
    {
        setDate("roleLastChgDte", 46, 54, value);
    }
    
    /**
     * Get the value of roleLastChgOperator.
	 * @return the value of roleLastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleLastChgOperator
     */
    public String getRoleLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(54, 62)).trim();
    }
    	
    /**
     * Set the value of roleLastChgOperator.
	 * @param value the new value of roleLastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleLastChgOperator
     */
    public void setRoleLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("roleLastChgOperator", 8, value);
        replaceBytes(54, 62, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of numberOfAgentSplits.
	 * @return the value of numberOfAgentSplits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfAgentSplits
     */
    public Long getNumberOfAgentSplits()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(62, 64)));
    }
    	
    /**
     * Set the value of numberOfAgentSplits.
	 * @param value the new value of numberOfAgentSplits.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfAgentSplits
     */
    public void setNumberOfAgentSplits(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfAgentSplits", 2, 0, value);
        replaceBytes(62, 64, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of termReasonCode.
	 * @return the value of termReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReasonCode
     */
    public String getTermReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(64, 66)).trim();
    }
    	
    /**
     * Set the value of termReasonCode.
	 * @param value the new value of termReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReasonCode
     */
    public void setTermReasonCode(String value)
        throws CopyObjectException
    {
        validateString("termReasonCode", 2, value);
        replaceBytes(64, 66, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of roleUsedByPcr.
	 * @return the value of roleUsedByPcr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleUsedByPcr
     */
    public String getRoleUsedByPcr()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(66, 67)).trim();
    }
    	
    /**
     * Set the value of roleUsedByPcr.
	 * @param value the new value of roleUsedByPcr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleUsedByPcr
     */
    public void setRoleUsedByPcr(String value)
        throws CopyObjectException
    {
        validateString("roleUsedByPcr", 1, value);
        replaceBytes(66, 67, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of roleTermNextInd.
	 * @return the value of roleTermNextInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleTermNextInd
     */
    public String getRoleTermNextInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(67, 68)).trim();
    }
    	
    /**
     * Set the value of roleTermNextInd.
	 * @param value the new value of roleTermNextInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleTermNextInd
     */
    public void setRoleTermNextInd(String value)
        throws CopyObjectException
    {
        validateString("roleTermNextInd", 1, value);
        replaceBytes(67, 68, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of roleDelPrevInd.
	 * @return the value of roleDelPrevInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRoleDelPrevInd
     */
    public String getRoleDelPrevInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(68, 69)).trim();
    }
    	
    /**
     * Set the value of roleDelPrevInd.
	 * @param value the new value of roleDelPrevInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRoleDelPrevInd
     */
    public void setRoleDelPrevInd(String value)
        throws CopyObjectException
    {
        validateString("roleDelPrevInd", 1, value);
        replaceBytes(68, 69, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentId1.
	 * @return the value of agentId1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId1
     */
    public String getAgentId1()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(69, 79)).trim();
    }
    	
    /**
     * Set the value of agentId1.
	 * @param value the new value of agentId1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId1
     */
    public void setAgentId1(String value)
        throws CopyObjectException
    {
        validateString("agentId1", 10, value);
        replaceBytes(69, 79, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile1.
	 * @return the value of agentProfile1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile1
     */
    public String getAgentProfile1()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(79, 82)).trim();
    }
    	
    /**
     * Set the value of agentProfile1.
	 * @param value the new value of agentProfile1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile1
     */
    public void setAgentProfile1(String value)
        throws CopyObjectException
    {
        validateString("agentProfile1", 3, value);
        replaceBytes(79, 82, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName1.
	 * @return the value of agentName1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName1
     */
    public String getAgentName1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(82, 142)).trim();
    }
    	
    /**
     * Set the value of agentName1.
	 * @param value the new value of agentName1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName1
     */
    public void setAgentName1(String value)
        throws CopyObjectException
    {
        validateString("agentName1", 60, value);
        replaceBytes(82, 142, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st1.
	 * @return the value of commissionPercentSplit1st1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st1
     */
    public Double getCommissionPercentSplit1st1()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(142, 147)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st1.
	 * @param value the new value of commissionPercentSplit1st1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st1
     */
    public void setCommissionPercentSplit1st1(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st1", 5, 2, value);
        replaceBytes(142, 147, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl1.
	 * @return the value of commissionPercentSplitRnl1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl1
     */
    public Double getCommissionPercentSplitRnl1()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(147, 152)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl1.
	 * @param value the new value of commissionPercentSplitRnl1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl1
     */
    public void setCommissionPercentSplitRnl1(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl1", 5, 2, value);
        replaceBytes(147, 152, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st1.
	 * @return the value of productionPercentSplit1st1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st1
     */
    public Double getProductionPercentSplit1st1()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(152, 157)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st1.
	 * @param value the new value of productionPercentSplit1st1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st1
     */
    public void setProductionPercentSplit1st1(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st1", 5, 2, value);
        replaceBytes(152, 157, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl1.
	 * @return the value of productionPercentSplitRnl1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl1
     */
    public Double getProductionPercentSplitRnl1()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(157, 162)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl1.
	 * @param value the new value of productionPercentSplitRnl1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl1
     */
    public void setProductionPercentSplitRnl1(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl1", 5, 2, value);
        replaceBytes(157, 162, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId2.
	 * @return the value of agentId2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId2
     */
    public String getAgentId2()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(162, 172)).trim();
    }
    	
    /**
     * Set the value of agentId2.
	 * @param value the new value of agentId2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId2
     */
    public void setAgentId2(String value)
        throws CopyObjectException
    {
        validateString("agentId2", 10, value);
        replaceBytes(162, 172, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile2.
	 * @return the value of agentProfile2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile2
     */
    public String getAgentProfile2()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(172, 175)).trim();
    }
    	
    /**
     * Set the value of agentProfile2.
	 * @param value the new value of agentProfile2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile2
     */
    public void setAgentProfile2(String value)
        throws CopyObjectException
    {
        validateString("agentProfile2", 3, value);
        replaceBytes(172, 175, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName2.
	 * @return the value of agentName2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName2
     */
    public String getAgentName2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(175, 235)).trim();
    }
    	
    /**
     * Set the value of agentName2.
	 * @param value the new value of agentName2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName2
     */
    public void setAgentName2(String value)
        throws CopyObjectException
    {
        validateString("agentName2", 60, value);
        replaceBytes(175, 235, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st2.
	 * @return the value of commissionPercentSplit1st2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st2
     */
    public Double getCommissionPercentSplit1st2()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(235, 240)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st2.
	 * @param value the new value of commissionPercentSplit1st2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st2
     */
    public void setCommissionPercentSplit1st2(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st2", 5, 2, value);
        replaceBytes(235, 240, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl2.
	 * @return the value of commissionPercentSplitRnl2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl2
     */
    public Double getCommissionPercentSplitRnl2()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(240, 245)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl2.
	 * @param value the new value of commissionPercentSplitRnl2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl2
     */
    public void setCommissionPercentSplitRnl2(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl2", 5, 2, value);
        replaceBytes(240, 245, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st2.
	 * @return the value of productionPercentSplit1st2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st2
     */
    public Double getProductionPercentSplit1st2()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(245, 250)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st2.
	 * @param value the new value of productionPercentSplit1st2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st2
     */
    public void setProductionPercentSplit1st2(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st2", 5, 2, value);
        replaceBytes(245, 250, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl2.
	 * @return the value of productionPercentSplitRnl2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl2
     */
    public Double getProductionPercentSplitRnl2()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(250, 255)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl2.
	 * @param value the new value of productionPercentSplitRnl2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl2
     */
    public void setProductionPercentSplitRnl2(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl2", 5, 2, value);
        replaceBytes(250, 255, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId3.
	 * @return the value of agentId3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId3
     */
    public String getAgentId3()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(255, 265)).trim();
    }
    	
    /**
     * Set the value of agentId3.
	 * @param value the new value of agentId3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId3
     */
    public void setAgentId3(String value)
        throws CopyObjectException
    {
        validateString("agentId3", 10, value);
        replaceBytes(255, 265, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile3.
	 * @return the value of agentProfile3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile3
     */
    public String getAgentProfile3()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(265, 268)).trim();
    }
    	
    /**
     * Set the value of agentProfile3.
	 * @param value the new value of agentProfile3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile3
     */
    public void setAgentProfile3(String value)
        throws CopyObjectException
    {
        validateString("agentProfile3", 3, value);
        replaceBytes(265, 268, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName3.
	 * @return the value of agentName3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName3
     */
    public String getAgentName3()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(268, 328)).trim();
    }
    	
    /**
     * Set the value of agentName3.
	 * @param value the new value of agentName3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName3
     */
    public void setAgentName3(String value)
        throws CopyObjectException
    {
        validateString("agentName3", 60, value);
        replaceBytes(268, 328, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st3.
	 * @return the value of commissionPercentSplit1st3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st3
     */
    public Double getCommissionPercentSplit1st3()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(328, 333)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st3.
	 * @param value the new value of commissionPercentSplit1st3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st3
     */
    public void setCommissionPercentSplit1st3(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st3", 5, 2, value);
        replaceBytes(328, 333, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl3.
	 * @return the value of commissionPercentSplitRnl3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl3
     */
    public Double getCommissionPercentSplitRnl3()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(333, 338)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl3.
	 * @param value the new value of commissionPercentSplitRnl3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl3
     */
    public void setCommissionPercentSplitRnl3(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl3", 5, 2, value);
        replaceBytes(333, 338, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st3.
	 * @return the value of productionPercentSplit1st3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st3
     */
    public Double getProductionPercentSplit1st3()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(338, 343)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st3.
	 * @param value the new value of productionPercentSplit1st3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st3
     */
    public void setProductionPercentSplit1st3(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st3", 5, 2, value);
        replaceBytes(338, 343, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl3.
	 * @return the value of productionPercentSplitRnl3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl3
     */
    public Double getProductionPercentSplitRnl3()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(343, 348)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl3.
	 * @param value the new value of productionPercentSplitRnl3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl3
     */
    public void setProductionPercentSplitRnl3(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl3", 5, 2, value);
        replaceBytes(343, 348, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId4.
	 * @return the value of agentId4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId4
     */
    public String getAgentId4()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(348, 358)).trim();
    }
    	
    /**
     * Set the value of agentId4.
	 * @param value the new value of agentId4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId4
     */
    public void setAgentId4(String value)
        throws CopyObjectException
    {
        validateString("agentId4", 10, value);
        replaceBytes(348, 358, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile4.
	 * @return the value of agentProfile4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile4
     */
    public String getAgentProfile4()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(358, 361)).trim();
    }
    	
    /**
     * Set the value of agentProfile4.
	 * @param value the new value of agentProfile4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile4
     */
    public void setAgentProfile4(String value)
        throws CopyObjectException
    {
        validateString("agentProfile4", 3, value);
        replaceBytes(358, 361, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName4.
	 * @return the value of agentName4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName4
     */
    public String getAgentName4()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(361, 421)).trim();
    }
    	
    /**
     * Set the value of agentName4.
	 * @param value the new value of agentName4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName4
     */
    public void setAgentName4(String value)
        throws CopyObjectException
    {
        validateString("agentName4", 60, value);
        replaceBytes(361, 421, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st4.
	 * @return the value of commissionPercentSplit1st4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st4
     */
    public Double getCommissionPercentSplit1st4()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(421, 426)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st4.
	 * @param value the new value of commissionPercentSplit1st4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st4
     */
    public void setCommissionPercentSplit1st4(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st4", 5, 2, value);
        replaceBytes(421, 426, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl4.
	 * @return the value of commissionPercentSplitRnl4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl4
     */
    public Double getCommissionPercentSplitRnl4()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(426, 431)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl4.
	 * @param value the new value of commissionPercentSplitRnl4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl4
     */
    public void setCommissionPercentSplitRnl4(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl4", 5, 2, value);
        replaceBytes(426, 431, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st4.
	 * @return the value of productionPercentSplit1st4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st4
     */
    public Double getProductionPercentSplit1st4()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(431, 436)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st4.
	 * @param value the new value of productionPercentSplit1st4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st4
     */
    public void setProductionPercentSplit1st4(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st4", 5, 2, value);
        replaceBytes(431, 436, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl4.
	 * @return the value of productionPercentSplitRnl4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl4
     */
    public Double getProductionPercentSplitRnl4()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(436, 441)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl4.
	 * @param value the new value of productionPercentSplitRnl4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl4
     */
    public void setProductionPercentSplitRnl4(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl4", 5, 2, value);
        replaceBytes(436, 441, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId5.
	 * @return the value of agentId5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId5
     */
    public String getAgentId5()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(441, 451)).trim();
    }
    	
    /**
     * Set the value of agentId5.
	 * @param value the new value of agentId5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId5
     */
    public void setAgentId5(String value)
        throws CopyObjectException
    {
        validateString("agentId5", 10, value);
        replaceBytes(441, 451, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile5.
	 * @return the value of agentProfile5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile5
     */
    public String getAgentProfile5()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(451, 454)).trim();
    }
    	
    /**
     * Set the value of agentProfile5.
	 * @param value the new value of agentProfile5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile5
     */
    public void setAgentProfile5(String value)
        throws CopyObjectException
    {
        validateString("agentProfile5", 3, value);
        replaceBytes(451, 454, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName5.
	 * @return the value of agentName5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName5
     */
    public String getAgentName5()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(454, 514)).trim();
    }
    	
    /**
     * Set the value of agentName5.
	 * @param value the new value of agentName5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName5
     */
    public void setAgentName5(String value)
        throws CopyObjectException
    {
        validateString("agentName5", 60, value);
        replaceBytes(454, 514, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st5.
	 * @return the value of commissionPercentSplit1st5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st5
     */
    public Double getCommissionPercentSplit1st5()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(514, 519)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st5.
	 * @param value the new value of commissionPercentSplit1st5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st5
     */
    public void setCommissionPercentSplit1st5(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st5", 5, 2, value);
        replaceBytes(514, 519, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl5.
	 * @return the value of commissionPercentSplitRnl5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl5
     */
    public Double getCommissionPercentSplitRnl5()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(519, 524)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl5.
	 * @param value the new value of commissionPercentSplitRnl5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl5
     */
    public void setCommissionPercentSplitRnl5(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl5", 5, 2, value);
        replaceBytes(519, 524, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st5.
	 * @return the value of productionPercentSplit1st5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st5
     */
    public Double getProductionPercentSplit1st5()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(524, 529)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st5.
	 * @param value the new value of productionPercentSplit1st5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st5
     */
    public void setProductionPercentSplit1st5(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st5", 5, 2, value);
        replaceBytes(524, 529, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl5.
	 * @return the value of productionPercentSplitRnl5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl5
     */
    public Double getProductionPercentSplitRnl5()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(529, 534)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl5.
	 * @param value the new value of productionPercentSplitRnl5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl5
     */
    public void setProductionPercentSplitRnl5(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl5", 5, 2, value);
        replaceBytes(529, 534, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId6.
	 * @return the value of agentId6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId6
     */
    public String getAgentId6()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(534, 544)).trim();
    }
    	
    /**
     * Set the value of agentId6.
	 * @param value the new value of agentId6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId6
     */
    public void setAgentId6(String value)
        throws CopyObjectException
    {
        validateString("agentId6", 10, value);
        replaceBytes(534, 544, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile6.
	 * @return the value of agentProfile6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile6
     */
    public String getAgentProfile6()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(544, 547)).trim();
    }
    	
    /**
     * Set the value of agentProfile6.
	 * @param value the new value of agentProfile6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile6
     */
    public void setAgentProfile6(String value)
        throws CopyObjectException
    {
        validateString("agentProfile6", 3, value);
        replaceBytes(544, 547, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName6.
	 * @return the value of agentName6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName6
     */
    public String getAgentName6()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(547, 607)).trim();
    }
    	
    /**
     * Set the value of agentName6.
	 * @param value the new value of agentName6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName6
     */
    public void setAgentName6(String value)
        throws CopyObjectException
    {
        validateString("agentName6", 60, value);
        replaceBytes(547, 607, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st6.
	 * @return the value of commissionPercentSplit1st6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st6
     */
    public Double getCommissionPercentSplit1st6()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(607, 612)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st6.
	 * @param value the new value of commissionPercentSplit1st6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st6
     */
    public void setCommissionPercentSplit1st6(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st6", 5, 2, value);
        replaceBytes(607, 612, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl6.
	 * @return the value of commissionPercentSplitRnl6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl6
     */
    public Double getCommissionPercentSplitRnl6()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(612, 617)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl6.
	 * @param value the new value of commissionPercentSplitRnl6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl6
     */
    public void setCommissionPercentSplitRnl6(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl6", 5, 2, value);
        replaceBytes(612, 617, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st6.
	 * @return the value of productionPercentSplit1st6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st6
     */
    public Double getProductionPercentSplit1st6()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(617, 622)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st6.
	 * @param value the new value of productionPercentSplit1st6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st6
     */
    public void setProductionPercentSplit1st6(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st6", 5, 2, value);
        replaceBytes(617, 622, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl6.
	 * @return the value of productionPercentSplitRnl6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl6
     */
    public Double getProductionPercentSplitRnl6()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(622, 627)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl6.
	 * @param value the new value of productionPercentSplitRnl6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl6
     */
    public void setProductionPercentSplitRnl6(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl6", 5, 2, value);
        replaceBytes(622, 627, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId7.
	 * @return the value of agentId7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId7
     */
    public String getAgentId7()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(627, 637)).trim();
    }
    	
    /**
     * Set the value of agentId7.
	 * @param value the new value of agentId7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId7
     */
    public void setAgentId7(String value)
        throws CopyObjectException
    {
        validateString("agentId7", 10, value);
        replaceBytes(627, 637, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile7.
	 * @return the value of agentProfile7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile7
     */
    public String getAgentProfile7()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(637, 640)).trim();
    }
    	
    /**
     * Set the value of agentProfile7.
	 * @param value the new value of agentProfile7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile7
     */
    public void setAgentProfile7(String value)
        throws CopyObjectException
    {
        validateString("agentProfile7", 3, value);
        replaceBytes(637, 640, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName7.
	 * @return the value of agentName7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName7
     */
    public String getAgentName7()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(640, 700)).trim();
    }
    	
    /**
     * Set the value of agentName7.
	 * @param value the new value of agentName7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName7
     */
    public void setAgentName7(String value)
        throws CopyObjectException
    {
        validateString("agentName7", 60, value);
        replaceBytes(640, 700, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st7.
	 * @return the value of commissionPercentSplit1st7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st7
     */
    public Double getCommissionPercentSplit1st7()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(700, 705)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st7.
	 * @param value the new value of commissionPercentSplit1st7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st7
     */
    public void setCommissionPercentSplit1st7(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st7", 5, 2, value);
        replaceBytes(700, 705, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl7.
	 * @return the value of commissionPercentSplitRnl7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl7
     */
    public Double getCommissionPercentSplitRnl7()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(705, 710)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl7.
	 * @param value the new value of commissionPercentSplitRnl7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl7
     */
    public void setCommissionPercentSplitRnl7(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl7", 5, 2, value);
        replaceBytes(705, 710, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st7.
	 * @return the value of productionPercentSplit1st7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st7
     */
    public Double getProductionPercentSplit1st7()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(710, 715)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st7.
	 * @param value the new value of productionPercentSplit1st7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st7
     */
    public void setProductionPercentSplit1st7(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st7", 5, 2, value);
        replaceBytes(710, 715, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl7.
	 * @return the value of productionPercentSplitRnl7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl7
     */
    public Double getProductionPercentSplitRnl7()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(715, 720)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl7.
	 * @param value the new value of productionPercentSplitRnl7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl7
     */
    public void setProductionPercentSplitRnl7(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl7", 5, 2, value);
        replaceBytes(715, 720, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId8.
	 * @return the value of agentId8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId8
     */
    public String getAgentId8()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(720, 730)).trim();
    }
    	
    /**
     * Set the value of agentId8.
	 * @param value the new value of agentId8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId8
     */
    public void setAgentId8(String value)
        throws CopyObjectException
    {
        validateString("agentId8", 10, value);
        replaceBytes(720, 730, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile8.
	 * @return the value of agentProfile8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile8
     */
    public String getAgentProfile8()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(730, 733)).trim();
    }
    	
    /**
     * Set the value of agentProfile8.
	 * @param value the new value of agentProfile8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile8
     */
    public void setAgentProfile8(String value)
        throws CopyObjectException
    {
        validateString("agentProfile8", 3, value);
        replaceBytes(730, 733, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName8.
	 * @return the value of agentName8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName8
     */
    public String getAgentName8()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(733, 793)).trim();
    }
    	
    /**
     * Set the value of agentName8.
	 * @param value the new value of agentName8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName8
     */
    public void setAgentName8(String value)
        throws CopyObjectException
    {
        validateString("agentName8", 60, value);
        replaceBytes(733, 793, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st8.
	 * @return the value of commissionPercentSplit1st8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st8
     */
    public Double getCommissionPercentSplit1st8()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(793, 798)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st8.
	 * @param value the new value of commissionPercentSplit1st8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st8
     */
    public void setCommissionPercentSplit1st8(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st8", 5, 2, value);
        replaceBytes(793, 798, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl8.
	 * @return the value of commissionPercentSplitRnl8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl8
     */
    public Double getCommissionPercentSplitRnl8()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(798, 803)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl8.
	 * @param value the new value of commissionPercentSplitRnl8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl8
     */
    public void setCommissionPercentSplitRnl8(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl8", 5, 2, value);
        replaceBytes(798, 803, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st8.
	 * @return the value of productionPercentSplit1st8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st8
     */
    public Double getProductionPercentSplit1st8()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(803, 808)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st8.
	 * @param value the new value of productionPercentSplit1st8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st8
     */
    public void setProductionPercentSplit1st8(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st8", 5, 2, value);
        replaceBytes(803, 808, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl8.
	 * @return the value of productionPercentSplitRnl8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl8
     */
    public Double getProductionPercentSplitRnl8()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(808, 813)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl8.
	 * @param value the new value of productionPercentSplitRnl8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl8
     */
    public void setProductionPercentSplitRnl8(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl8", 5, 2, value);
        replaceBytes(808, 813, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId9.
	 * @return the value of agentId9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId9
     */
    public String getAgentId9()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(813, 823)).trim();
    }
    	
    /**
     * Set the value of agentId9.
	 * @param value the new value of agentId9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId9
     */
    public void setAgentId9(String value)
        throws CopyObjectException
    {
        validateString("agentId9", 10, value);
        replaceBytes(813, 823, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile9.
	 * @return the value of agentProfile9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile9
     */
    public String getAgentProfile9()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(823, 826)).trim();
    }
    	
    /**
     * Set the value of agentProfile9.
	 * @param value the new value of agentProfile9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile9
     */
    public void setAgentProfile9(String value)
        throws CopyObjectException
    {
        validateString("agentProfile9", 3, value);
        replaceBytes(823, 826, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName9.
	 * @return the value of agentName9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName9
     */
    public String getAgentName9()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(826, 886)).trim();
    }
    	
    /**
     * Set the value of agentName9.
	 * @param value the new value of agentName9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName9
     */
    public void setAgentName9(String value)
        throws CopyObjectException
    {
        validateString("agentName9", 60, value);
        replaceBytes(826, 886, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st9.
	 * @return the value of commissionPercentSplit1st9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st9
     */
    public Double getCommissionPercentSplit1st9()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(886, 891)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st9.
	 * @param value the new value of commissionPercentSplit1st9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st9
     */
    public void setCommissionPercentSplit1st9(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st9", 5, 2, value);
        replaceBytes(886, 891, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl9.
	 * @return the value of commissionPercentSplitRnl9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl9
     */
    public Double getCommissionPercentSplitRnl9()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(891, 896)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl9.
	 * @param value the new value of commissionPercentSplitRnl9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl9
     */
    public void setCommissionPercentSplitRnl9(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl9", 5, 2, value);
        replaceBytes(891, 896, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st9.
	 * @return the value of productionPercentSplit1st9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st9
     */
    public Double getProductionPercentSplit1st9()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(896, 901)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st9.
	 * @param value the new value of productionPercentSplit1st9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st9
     */
    public void setProductionPercentSplit1st9(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st9", 5, 2, value);
        replaceBytes(896, 901, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl9.
	 * @return the value of productionPercentSplitRnl9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl9
     */
    public Double getProductionPercentSplitRnl9()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(901, 906)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl9.
	 * @param value the new value of productionPercentSplitRnl9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl9
     */
    public void setProductionPercentSplitRnl9(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl9", 5, 2, value);
        replaceBytes(901, 906, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of agentId10.
	 * @return the value of agentId10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId10
     */
    public String getAgentId10()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(906, 916)).trim();
    }
    	
    /**
     * Set the value of agentId10.
	 * @param value the new value of agentId10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId10
     */
    public void setAgentId10(String value)
        throws CopyObjectException
    {
        validateString("agentId10", 10, value);
        replaceBytes(906, 916, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile10.
	 * @return the value of agentProfile10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile10
     */
    public String getAgentProfile10()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(916, 919)).trim();
    }
    	
    /**
     * Set the value of agentProfile10.
	 * @param value the new value of agentProfile10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile10
     */
    public void setAgentProfile10(String value)
        throws CopyObjectException
    {
        validateString("agentProfile10", 3, value);
        replaceBytes(916, 919, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentName10.
	 * @return the value of agentName10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentName10
     */
    public String getAgentName10()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(919, 979)).trim();
    }
    	
    /**
     * Set the value of agentName10.
	 * @param value the new value of agentName10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentName10
     */
    public void setAgentName10(String value)
        throws CopyObjectException
    {
        validateString("agentName10", 60, value);
        replaceBytes(919, 979, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of commissionPercentSplit1st10.
	 * @return the value of commissionPercentSplit1st10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplit1st10
     */
    public Double getCommissionPercentSplit1st10()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(979, 984)));
    }
    	
    /**
     * Set the value of commissionPercentSplit1st10.
	 * @param value the new value of commissionPercentSplit1st10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplit1st10
     */
    public void setCommissionPercentSplit1st10(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplit1st10", 5, 2, value);
        replaceBytes(979, 984, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentSplitRnl10.
	 * @return the value of commissionPercentSplitRnl10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentSplitRnl10
     */
    public Double getCommissionPercentSplitRnl10()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(984, 989)));
    }
    	
    /**
     * Set the value of commissionPercentSplitRnl10.
	 * @param value the new value of commissionPercentSplitRnl10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentSplitRnl10
     */
    public void setCommissionPercentSplitRnl10(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentSplitRnl10", 5, 2, value);
        replaceBytes(984, 989, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplit1st10.
	 * @return the value of productionPercentSplit1st10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplit1st10
     */
    public Double getProductionPercentSplit1st10()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(989, 994)));
    }
    	
    /**
     * Set the value of productionPercentSplit1st10.
	 * @param value the new value of productionPercentSplit1st10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplit1st10
     */
    public void setProductionPercentSplit1st10(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplit1st10", 5, 2, value);
        replaceBytes(989, 994, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentSplitRnl10.
	 * @return the value of productionPercentSplitRnl10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentSplitRnl10
     */
    public Double getProductionPercentSplitRnl10()
    {
        return new Double(convertFromHost(Converter.NUMERIC, 5, 2, getBytes(994, 999)));
    }
    	
    /**
     * Set the value of productionPercentSplitRnl10.
	 * @param value the new value of productionPercentSplitRnl10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentSplitRnl10
     */
    public void setProductionPercentSplitRnl10(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentSplitRnl10", 5, 2, value);
        replaceBytes(994, 999, convertToHost(Converter.NUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(999, 1025)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(999, 1025, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("roleCode", getRoleCode(), e);
		validateField("termReasonCode", getTermReasonCode(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "SigningAgent", detailList);
        addDetail(prefix, "RoleCode", detailList);
        addDetail(prefix, "RoleTermDte", detailList);
        addDetail(prefix, "RoleEffDte", detailList);
        addDetail(prefix, "RoleLastChgDte", detailList);
        addDetail(prefix, "RoleLastChgOperator", detailList);
        addDetail(prefix, "NumberOfAgentSplits", detailList);
        addDetail(prefix, "TermReasonCode", detailList);
        addDetail(prefix, "RoleUsedByPcr", detailList);
        addDetail(prefix, "RoleTermNextInd", detailList);
        addDetail(prefix, "RoleDelPrevInd", detailList);
        addDetail(prefix, "AgentId1", detailList);
        addDetail(prefix, "AgentProfile1", detailList);
        addDetail(prefix, "AgentName1", detailList);
        addDetail(prefix, "CommissionPercentSplit1st1", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl1", detailList);
        addDetail(prefix, "ProductionPercentSplit1st1", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl1", detailList);
        addDetail(prefix, "AgentId2", detailList);
        addDetail(prefix, "AgentProfile2", detailList);
        addDetail(prefix, "AgentName2", detailList);
        addDetail(prefix, "CommissionPercentSplit1st2", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl2", detailList);
        addDetail(prefix, "ProductionPercentSplit1st2", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl2", detailList);
        addDetail(prefix, "AgentId3", detailList);
        addDetail(prefix, "AgentProfile3", detailList);
        addDetail(prefix, "AgentName3", detailList);
        addDetail(prefix, "CommissionPercentSplit1st3", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl3", detailList);
        addDetail(prefix, "ProductionPercentSplit1st3", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl3", detailList);
        addDetail(prefix, "AgentId4", detailList);
        addDetail(prefix, "AgentProfile4", detailList);
        addDetail(prefix, "AgentName4", detailList);
        addDetail(prefix, "CommissionPercentSplit1st4", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl4", detailList);
        addDetail(prefix, "ProductionPercentSplit1st4", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl4", detailList);
        addDetail(prefix, "AgentId5", detailList);
        addDetail(prefix, "AgentProfile5", detailList);
        addDetail(prefix, "AgentName5", detailList);
        addDetail(prefix, "CommissionPercentSplit1st5", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl5", detailList);
        addDetail(prefix, "ProductionPercentSplit1st5", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl5", detailList);
        addDetail(prefix, "AgentId6", detailList);
        addDetail(prefix, "AgentProfile6", detailList);
        addDetail(prefix, "AgentName6", detailList);
        addDetail(prefix, "CommissionPercentSplit1st6", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl6", detailList);
        addDetail(prefix, "ProductionPercentSplit1st6", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl6", detailList);
        addDetail(prefix, "AgentId7", detailList);
        addDetail(prefix, "AgentProfile7", detailList);
        addDetail(prefix, "AgentName7", detailList);
        addDetail(prefix, "CommissionPercentSplit1st7", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl7", detailList);
        addDetail(prefix, "ProductionPercentSplit1st7", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl7", detailList);
        addDetail(prefix, "AgentId8", detailList);
        addDetail(prefix, "AgentProfile8", detailList);
        addDetail(prefix, "AgentName8", detailList);
        addDetail(prefix, "CommissionPercentSplit1st8", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl8", detailList);
        addDetail(prefix, "ProductionPercentSplit1st8", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl8", detailList);
        addDetail(prefix, "AgentId9", detailList);
        addDetail(prefix, "AgentProfile9", detailList);
        addDetail(prefix, "AgentName9", detailList);
        addDetail(prefix, "CommissionPercentSplit1st9", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl9", detailList);
        addDetail(prefix, "ProductionPercentSplit1st9", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl9", detailList);
        addDetail(prefix, "AgentId10", detailList);
        addDetail(prefix, "AgentProfile10", detailList);
        addDetail(prefix, "AgentName10", detailList);
        addDetail(prefix, "CommissionPercentSplit1st10", detailList);
        addDetail(prefix, "CommissionPercentSplitRnl10", detailList);
        addDetail(prefix, "ProductionPercentSplit1st10", detailList);
        addDetail(prefix, "ProductionPercentSplitRnl10", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PlanId", getPlanId());
        builder.append("SigningAgent", getSigningAgent());
        builder.append("RoleCode", getRoleCode());
        builder.append("RoleTermDte", getRoleTermDte());
        builder.append("RoleEffDte", getRoleEffDte());
        builder.append("RoleLastChgDte", getRoleLastChgDte());
        builder.append("RoleLastChgOperator", getRoleLastChgOperator());
        builder.append("NumberOfAgentSplits", getNumberOfAgentSplits());
        builder.append("TermReasonCode", getTermReasonCode());
        builder.append("RoleUsedByPcr", getRoleUsedByPcr());
        builder.append("RoleTermNextInd", getRoleTermNextInd());
        builder.append("RoleDelPrevInd", getRoleDelPrevInd());
        builder.append("AgentId1", getAgentId1());
        builder.append("AgentProfile1", getAgentProfile1());
        builder.append("AgentName1", getAgentName1());
        builder.append("CommissionPercentSplit1st1", getCommissionPercentSplit1st1());
        builder.append("CommissionPercentSplitRnl1", getCommissionPercentSplitRnl1());
        builder.append("ProductionPercentSplit1st1", getProductionPercentSplit1st1());
        builder.append("ProductionPercentSplitRnl1", getProductionPercentSplitRnl1());
        builder.append("AgentId2", getAgentId2());
        builder.append("AgentProfile2", getAgentProfile2());
        builder.append("AgentName2", getAgentName2());
        builder.append("CommissionPercentSplit1st2", getCommissionPercentSplit1st2());
        builder.append("CommissionPercentSplitRnl2", getCommissionPercentSplitRnl2());
        builder.append("ProductionPercentSplit1st2", getProductionPercentSplit1st2());
        builder.append("ProductionPercentSplitRnl2", getProductionPercentSplitRnl2());
        builder.append("AgentId3", getAgentId3());
        builder.append("AgentProfile3", getAgentProfile3());
        builder.append("AgentName3", getAgentName3());
        builder.append("CommissionPercentSplit1st3", getCommissionPercentSplit1st3());
        builder.append("CommissionPercentSplitRnl3", getCommissionPercentSplitRnl3());
        builder.append("ProductionPercentSplit1st3", getProductionPercentSplit1st3());
        builder.append("ProductionPercentSplitRnl3", getProductionPercentSplitRnl3());
        builder.append("AgentId4", getAgentId4());
        builder.append("AgentProfile4", getAgentProfile4());
        builder.append("AgentName4", getAgentName4());
        builder.append("CommissionPercentSplit1st4", getCommissionPercentSplit1st4());
        builder.append("CommissionPercentSplitRnl4", getCommissionPercentSplitRnl4());
        builder.append("ProductionPercentSplit1st4", getProductionPercentSplit1st4());
        builder.append("ProductionPercentSplitRnl4", getProductionPercentSplitRnl4());
        builder.append("AgentId5", getAgentId5());
        builder.append("AgentProfile5", getAgentProfile5());
        builder.append("AgentName5", getAgentName5());
        builder.append("CommissionPercentSplit1st5", getCommissionPercentSplit1st5());
        builder.append("CommissionPercentSplitRnl5", getCommissionPercentSplitRnl5());
        builder.append("ProductionPercentSplit1st5", getProductionPercentSplit1st5());
        builder.append("ProductionPercentSplitRnl5", getProductionPercentSplitRnl5());
        builder.append("AgentId6", getAgentId6());
        builder.append("AgentProfile6", getAgentProfile6());
        builder.append("AgentName6", getAgentName6());
        builder.append("CommissionPercentSplit1st6", getCommissionPercentSplit1st6());
        builder.append("CommissionPercentSplitRnl6", getCommissionPercentSplitRnl6());
        builder.append("ProductionPercentSplit1st6", getProductionPercentSplit1st6());
        builder.append("ProductionPercentSplitRnl6", getProductionPercentSplitRnl6());
        builder.append("AgentId7", getAgentId7());
        builder.append("AgentProfile7", getAgentProfile7());
        builder.append("AgentName7", getAgentName7());
        builder.append("CommissionPercentSplit1st7", getCommissionPercentSplit1st7());
        builder.append("CommissionPercentSplitRnl7", getCommissionPercentSplitRnl7());
        builder.append("ProductionPercentSplit1st7", getProductionPercentSplit1st7());
        builder.append("ProductionPercentSplitRnl7", getProductionPercentSplitRnl7());
        builder.append("AgentId8", getAgentId8());
        builder.append("AgentProfile8", getAgentProfile8());
        builder.append("AgentName8", getAgentName8());
        builder.append("CommissionPercentSplit1st8", getCommissionPercentSplit1st8());
        builder.append("CommissionPercentSplitRnl8", getCommissionPercentSplitRnl8());
        builder.append("ProductionPercentSplit1st8", getProductionPercentSplit1st8());
        builder.append("ProductionPercentSplitRnl8", getProductionPercentSplitRnl8());
        builder.append("AgentId9", getAgentId9());
        builder.append("AgentProfile9", getAgentProfile9());
        builder.append("AgentName9", getAgentName9());
        builder.append("CommissionPercentSplit1st9", getCommissionPercentSplit1st9());
        builder.append("CommissionPercentSplitRnl9", getCommissionPercentSplitRnl9());
        builder.append("ProductionPercentSplit1st9", getProductionPercentSplit1st9());
        builder.append("ProductionPercentSplitRnl9", getProductionPercentSplitRnl9());
        builder.append("AgentId10", getAgentId10());
        builder.append("AgentProfile10", getAgentProfile10());
        builder.append("AgentName10", getAgentName10());
        builder.append("CommissionPercentSplit1st10", getCommissionPercentSplit1st10());
        builder.append("CommissionPercentSplitRnl10", getCommissionPercentSplitRnl10());
        builder.append("ProductionPercentSplit1st10", getProductionPercentSplit1st10());
        builder.append("ProductionPercentSplitRnl10", getProductionPercentSplitRnl10());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
