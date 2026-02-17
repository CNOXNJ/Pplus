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

import com.csc.fsg.life.pplus.policy.bo.PolicyAdvanceCommissionTransactionTransactionInformation;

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
 *  Copy Object class that represents copybook CIUAOAA1.
 */
public class PolicyAdvanceCommissionTransactionTransactionInformationCopyObject
    extends CopyObject 
    implements PolicyAdvanceCommissionTransactionTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyAdvanceCommissionTransactionTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyAdvanceCommissionTransactionTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[117];
        try {
            setGeneratingTrxCode("");
            setBillOptionCode("");
            setPremiumBasisForAdvance(new Double(0.0));
            setTotalPolicyAdvances(new Double(0.0));
            setTotalPolicyRecoupments(new Double(0.0));
            setCoverageQualifier("");
            setTargetBasisForAdvance(new Double(0.0));
            setMipBasisForAdvance(new Double(0.0));
            setAdvanceBasis(new Double(0.0));
            setCvgType("");
            setCvgEffDte(null);
            setCvgAppSignDte(null);
            setCvgPlanCode("");
            setCvgPiece("");
            setLastFinActivityDate(null);
            replaceBytes(114, 117, convertToHost(Converter.ALPHANUM, 3, 0, ""));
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyAdvanceCommissionTransactionTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyAdvanceCommissionTransactionTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 117)
            throw new CopyObjectException("Invalid length for PolicyAdvanceCommissionTransactionTransactionInformation copybook, length must be less than 117 but length is " + copybookData.length);
               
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
		return "CIUAOAA1";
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
     * Get the value of generatingTrxCode.
	 * @return the value of generatingTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGeneratingTrxCode
     */
    public String getGeneratingTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(0, 4)).trim();
    }
    	
    /**
     * Set the value of generatingTrxCode.
	 * @param value the new value of generatingTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGeneratingTrxCode
     */
    public void setGeneratingTrxCode(String value)
        throws CopyObjectException
    {
        validateString("generatingTrxCode", 4, value);
        replaceBytes(0, 4, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of billOptionCode.
	 * @return the value of billOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillOptionCode
     */
    public String getBillOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(4, 5)).trim();
    }
    	
    /**
     * Set the value of billOptionCode.
	 * @param value the new value of billOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillOptionCode
     */
    public void setBillOptionCode(String value)
        throws CopyObjectException
    {
        validateString("billOptionCode", 1, value);
        replaceBytes(4, 5, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumBasisForAdvance.
	 * @return the value of premiumBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumBasisForAdvance
     */
    public Double getPremiumBasisForAdvance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(5, 11)));
    }
    	
    /**
     * Set the value of premiumBasisForAdvance.
	 * @param value the new value of premiumBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumBasisForAdvance
     */
    public void setPremiumBasisForAdvance(Double value)
        throws CopyObjectException
    {
        validateDouble("premiumBasisForAdvance", 6, 2, value);
        replaceBytes(5, 11, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalPolicyAdvances.
	 * @return the value of totalPolicyAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPolicyAdvances
     */
    public Double getTotalPolicyAdvances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(11, 17)));
    }
    	
    /**
     * Set the value of totalPolicyAdvances.
	 * @param value the new value of totalPolicyAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPolicyAdvances
     */
    public void setTotalPolicyAdvances(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPolicyAdvances", 6, 2, value);
        replaceBytes(11, 17, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalPolicyRecoupments.
	 * @return the value of totalPolicyRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPolicyRecoupments
     */
    public Double getTotalPolicyRecoupments()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(17, 23)));
    }
    	
    /**
     * Set the value of totalPolicyRecoupments.
	 * @param value the new value of totalPolicyRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPolicyRecoupments
     */
    public void setTotalPolicyRecoupments(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPolicyRecoupments", 6, 2, value);
        replaceBytes(17, 23, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(23, 63)).trim();
    }
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value)
        throws CopyObjectException
    {
        validateString("coverageQualifier", 40, value);
        replaceBytes(23, 63, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of cqFormatMethod.
	 * @return the value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCqFormatMethod
     */
    public String getCqFormatMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(62, 63)).trim();
    }
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value)
        throws CopyObjectException
    {
        validateString("cqFormatMethod", 1, value);
        replaceBytes(62, 63, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of targetBasisForAdvance.
	 * @return the value of targetBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTargetBasisForAdvance
     */
    public Double getTargetBasisForAdvance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(63, 69)));
    }
    	
    /**
     * Set the value of targetBasisForAdvance.
	 * @param value the new value of targetBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTargetBasisForAdvance
     */
    public void setTargetBasisForAdvance(Double value)
        throws CopyObjectException
    {
        validateDouble("targetBasisForAdvance", 6, 2, value);
        replaceBytes(63, 69, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of mipBasisForAdvance.
	 * @return the value of mipBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMipBasisForAdvance
     */
    public Double getMipBasisForAdvance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(69, 75)));
    }
    	
    /**
     * Set the value of mipBasisForAdvance.
	 * @param value the new value of mipBasisForAdvance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMipBasisForAdvance
     */
    public void setMipBasisForAdvance(Double value)
        throws CopyObjectException
    {
        validateDouble("mipBasisForAdvance", 6, 2, value);
        replaceBytes(69, 75, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceBasis.
	 * @return the value of advanceBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBasis
     */
    public Double getAdvanceBasis()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(75, 81)));
    }
    	
    /**
     * Set the value of advanceBasis.
	 * @param value the new value of advanceBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBasis
     */
    public void setAdvanceBasis(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceBasis", 6, 2, value);
        replaceBytes(75, 81, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cvgType.
	 * @return the value of cvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgType
     */
    public String getCvgType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(81, 83)).trim();
    }
    	
    /**
     * Set the value of cvgType.
	 * @param value the new value of cvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgType
     */
    public void setCvgType(String value)
        throws CopyObjectException
    {
        validateString("cvgType", 2, value);
        replaceBytes(81, 83, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of cvgEffDte.
	 * @return the value of cvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgEffDte
     */
    public Date getCvgEffDte()
    {
        return getDate(83, 91);
    }
    	
    /**
     * Set the value of cvgEffDte.
	 * @param value the new value of cvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgEffDte
     */
    public void setCvgEffDte(Date value)
        throws CopyObjectException
    {
        setDate("cvgEffDte", 83, 91, value);
    }
    
    /**
     * Get the value of cvgAppSignDte.
	 * @return the value of cvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgAppSignDte
     */
    public Date getCvgAppSignDte()
    {
        return getDate(91, 99);
    }
    	
    /**
     * Set the value of cvgAppSignDte.
	 * @param value the new value of cvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgAppSignDte
     */
    public void setCvgAppSignDte(Date value)
        throws CopyObjectException
    {
        setDate("cvgAppSignDte", 91, 99, value);
    }
    
    /**
     * Get the value of cvgPlanCode.
	 * @return the value of cvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgPlanCode
     */
    public String getCvgPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(99, 105)).trim();
    }
    	
    /**
     * Set the value of cvgPlanCode.
	 * @param value the new value of cvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgPlanCode
     */
    public void setCvgPlanCode(String value)
        throws CopyObjectException
    {
        validateString("cvgPlanCode", 6, value);
        replaceBytes(99, 105, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of cvgPiece.
	 * @return the value of cvgPiece.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCvgPiece
     */
    public String getCvgPiece()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(105, 106)).trim();
    }
    	
    /**
     * Set the value of cvgPiece.
	 * @param value the new value of cvgPiece.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCvgPiece
     */
    public void setCvgPiece(String value)
        throws CopyObjectException
    {
        validateString("cvgPiece", 1, value);
        replaceBytes(105, 106, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(106, 114);
    }
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastFinActivityDate", 106, 114, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "GeneratingTrxCode", detailList);
        addDetail(prefix, "BillOptionCode", detailList);
        addDetail(prefix, "PremiumBasisForAdvance", detailList);
        addDetail(prefix, "TotalPolicyAdvances", detailList);
        addDetail(prefix, "TotalPolicyRecoupments", detailList);
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "TargetBasisForAdvance", detailList);
        addDetail(prefix, "MipBasisForAdvance", detailList);
        addDetail(prefix, "AdvanceBasis", detailList);
        addDetail(prefix, "CvgType", detailList);
        addDetail(prefix, "CvgEffDte", detailList);
        addDetail(prefix, "CvgAppSignDte", detailList);
        addDetail(prefix, "CvgPlanCode", detailList);
        addDetail(prefix, "CvgPiece", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("GeneratingTrxCode", getGeneratingTrxCode());
        builder.append("BillOptionCode", getBillOptionCode());
        builder.append("PremiumBasisForAdvance", getPremiumBasisForAdvance());
        builder.append("TotalPolicyAdvances", getTotalPolicyAdvances());
        builder.append("TotalPolicyRecoupments", getTotalPolicyRecoupments());
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("CqFormatMethod", getCqFormatMethod());
        builder.append("TargetBasisForAdvance", getTargetBasisForAdvance());
        builder.append("MipBasisForAdvance", getMipBasisForAdvance());
        builder.append("AdvanceBasis", getAdvanceBasis());
        builder.append("CvgType", getCvgType());
        builder.append("CvgEffDte", getCvgEffDte());
        builder.append("CvgAppSignDte", getCvgAppSignDte());
        builder.append("CvgPlanCode", getCvgPlanCode());
        builder.append("CvgPiece", getCvgPiece());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        return builder.toString();
	}
}
