package com.csc.fsg.life.pw.web.actions.rcm.service;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.convert.Converter;

import com.csc.fsg.life.common.util.FixedSizeArrayList;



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
 * Copyright (c) 1994 - 2006 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/* Modifications: T0091 */
 
/**
 *  Copy Object class that represents copybook CVVSXRCM.
 */
public class PWEventCopyObject
    extends CopyObject 
    implements PWEvent 
{
	/** Statndard apache commons logger. **/
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Map of every field in copybook keyed by offset. **/
	protected static Map offsetMap = new HashMap();
  
    /** List to support PWEventRsErrorMessage occurs. **/
    private List<PWEventRsErrorMessageCopyObject> pWEventRsErrorMessage;

    /**
	   Default PWEventCopyObject constructor.  Creates this object and initializes all fields
	   and sub-objects with default values.  
	   @throws CopyObjectException If there is an initialization problem.
	**/
    public PWEventCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[245];
        try {
            setRequestPackageId("");
            setRequestPlanKey("");
            setEnvironmentSwitch("");
            setRequestEnvironment("");
            setRequestStatus("");
            setNoOfErrors(new Long("0"));
            pWEventRsErrorMessage = new FixedSizeArrayList<PWEventRsErrorMessageCopyObject>(10);
            PWEventRsErrorMessageCopyObject pWEventRsErrorMessageCopyObject = new PWEventRsErrorMessageCopyObject();
            for (int i=0; i<10; i++) {
                int start = 81 + (i * 12);
                int end = start + 12;
                replaceBytes(start, end, pWEventRsErrorMessageCopyObject.toBytes());
            }
            setRequestCompany("");
            setRequestFunction("");
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
    }
    
    /**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws CopyObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        try {
            //bypass occursgroup pWEventRsErrorMessage
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	   Initialization method for this copy object.  Additional flag that can be used to 
	   force re-initialization.
	   @param userContext The user context.
	   @param isForced true to force re-initialization.
	   @throws BusinessObjectException If initialization fails.
	**/
    public void init(UserContext userContext, boolean isForced) 
    	throws BusinessObjectException
    {
    	if (isForced)
    		initialized = false;
    		
    	init(userContext);
    }

    /**
	   Create a PWEventCopyObject from the specified byte array.
	   @param userContext The user context.
	   @param copybookData The byte array to initialize to.
	   @throws CopyObjectException If initialization fails.
	**/
    public PWEventCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	   Initialization method for this copy object.  This initialzes the copy object 
	   off of the byte array.
	   @param userContext The user context.
	   @param copybookData The byte array to initialize to.
	   @throws CopyObjectException If initialization fails.
	**/
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 245)
            throw new CopyObjectException("Invalid length for PWEvent copybook, length must be less than 245 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        pWEventRsErrorMessage = new FixedSizeArrayList<PWEventRsErrorMessageCopyObject>(10);
        for (int i=0; i<10; i++) {
            int start = 81 + (i * 12);
            int end = start + 12;
            PWEventRsErrorMessageCopyObject pWEventRsErrorMessageCopyObject = new PWEventRsErrorMessageCopyObject(userContext, getBytes(start, end));
            if (pWEventRsErrorMessageCopyObject.isPWEventRsErrorMessagePopulated())
                pWEventRsErrorMessage.add(pWEventRsErrorMessageCopyObject);
            else
                break;
        }
    }

	/**
	   Returns the copybook name.
	   @return the copybook name.
	**/
	public String getCopybookName()
	{
		return "CVVSXRCM";
	}

	/**
	   Returns a bye array that represents the copybook.  This byte array is
	   already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	   as defined by the converter.
	   @return a bye array that represents the copybook. 
	   @throws CopyObjectException If conversion fails.
	**/
    public byte[] toBytes()
        throws CopyObjectException
    {
        for (int i=0; i<pWEventRsErrorMessage.size(); i++) {
            int start = 81 + (i * 12);
            int end = start + 12;
            replaceBytes(start, end, pWEventRsErrorMessage.get(i).toBytes());
        }
        for (int i=pWEventRsErrorMessage.size(); i<10; i++) {
            int start = 81 + (i * 12);
            int end = start + 12;
            PWEventRsErrorMessageCopyObject pWEventRsErrorMessageCopyObject = new PWEventRsErrorMessageCopyObject();
            replaceBytes(start, end, pWEventRsErrorMessageCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
       Get the value of requestPackageId.
	   @return the value of requestPackageId.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestPackageId
     */
    public String getRequestPackageId()
    {
        return convertFromHost(Converter.ALPHANUM, 16, 0, getBytes(0, 16)).trim();
    }
    	
    /**
       Set the value of requestPackageId.
	   @param value the new value of requestPackageId.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestPackageId
     */
    public void setRequestPackageId(String value)
        throws CopyObjectException
    {
        validateString("requestPackageId", 16, value);
        replaceBytes(0, 16, convertToHost(Converter.ALPHANUM, 16, 0, value));
    }
    
    /**
       Get the value of requestPlanKey.
	   @return the value of requestPlanKey.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestPlanKey
     */
    public String getRequestPlanKey()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(16, 66)).trim();
    }
    	
    /**
       Set the value of requestPlanKey.
	   @param value the new value of requestPlanKey.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestPlanKey
     */
    public void setRequestPlanKey(String value)
        throws CopyObjectException
    {
        validateString("requestPlanKey", 50, value);
        replaceBytes(16, 66, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
       Get the value of environmentSwitch.
	   @return the value of environmentSwitch.
	   @throws CopyObjectException If conversion fails.
	   @see #setEnvironmentSwitch
     */
    public String getEnvironmentSwitch()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(66, 67)).trim();
    }
    	
    /**
       Set the value of environmentSwitch.
	   @param value the new value of environmentSwitch.
	   @throws CopyObjectException If conversion fails.
	   @see #getEnvironmentSwitch
     */
    public void setEnvironmentSwitch(String value)
        throws CopyObjectException
    {
        validateString("environmentSwitch", 1, value);
        replaceBytes(66, 67, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
       Get the value of requestStatus.
	   @return the value of requestStatus.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestStatus
     */
    public String getRequestStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 7, 0, getBytes(67, 74)).trim();
    }
    	
    /**
       Set the value of requestStatus.
	   @param value the new value of requestStatus.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestStatus
     */
    public void setRequestStatus(String value)
        throws CopyObjectException
    {
        validateString("requestStatus", 7, value);
        replaceBytes(67, 74, convertToHost(Converter.ALPHANUM, 7, 0, value));
    }
    
    /**
       Get the value of rsSqlcode.
	   @return the value of rsSqlcode.
	   @throws CopyObjectException If conversion fails.
	   @see #setRsSqlcode
     */
    public Long getRsSqlcode()
    {
    	return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(74, 79)));
    }
    	
    /**
       Set the value of rsSqlcode.
	   @param value the new value of rsSqlcode.
	   @throws CopyObjectException If conversion fails.
	   @see #getRsSqlcode
     */
    public void setRsSqlcode(Long value)
        throws CopyObjectException
    {
    	 if (value == null)
            value = new Long("0");
        else
            validateLong("rsSqlcode", 5, 0, value);
        replaceBytes(74, 79, convertToHost(Converter.NUMERIC,5, 0, value.toString()));
    }
    
    /**
       Get the value of noOfErrors.
	   @return the value of noOfErrors.
	   @throws CopyObjectException If conversion fails.
	   @see #setNoOfErrors
     */
    public Long getNoOfErrors()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(79, 81)));
    }
    	
    /**
       Set the value of noOfErrors.
	   @param value the new value of noOfErrors.
	   @throws CopyObjectException If conversion fails.
	   @see #getNoOfErrors
     */
    public void setNoOfErrors(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long("0");
        else
            validateLong("noOfErrors", 2, 0, value);
        replaceBytes(79, 81, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
       Get List supporting pWEventRsErrorMessage occurs.
	   @return the list supporting pWEventRsErrorMessage occurs.
	*/
    public List<PWEventRsErrorMessageCopyObject> getPWEventRsErrorMessage() {
        return pWEventRsErrorMessage;
    }
    
    /**
       Create an new instance of PWEventRsErrorMessageCopyObject.
	   @return the new instance.
	   @throws CopyObjectException If conversion fails.
	*/
    public PWEventRsErrorMessage createPWEventRsErrorMessage() 
        throws CopyObjectException
    {
        PWEventRsErrorMessageCopyObject obj = new PWEventRsErrorMessageCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PWEventRsErrorMessageCopyObject from List supporting pWEventRsErrorMessage occurs.
     */
    public boolean removePWEventRsErrorMessage(PWEventRsErrorMessage value) {
        return pWEventRsErrorMessage.remove(value);
    }
    
    /**
       Get the value of requestCompany.
	   @return the value of requestCompany.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestCompany
     */
    public String getRequestCompany()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(201, 204)).trim();
    }
    	
    /**
       Set the value of requestCompany.
	   @param value the new value of requestCompany.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestCompany
     */
    public void setRequestCompany(String value)
        throws CopyObjectException
    {
        validateString("requestCompany", 3, value);
        replaceBytes(201, 204, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
       Get the value of requestFunction.
	   @return the value of requestFunction.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestFunction
     */
    public String getRequestFunction()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(204, 212)).trim();
    }
    	

 /**
    Set the value of requestFunction.
	   @param value the new value of requestFunction.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestFunction
  */
 public void setRequestFunction(String value)
     throws CopyObjectException
 {
     validateString("requestFunction", 8, value);
     replaceBytes(204, 212, convertToHost(Converter.ALPHANUM, 8, 0, value));
 }

	/**
	   Returns the name of the field at the given offset.
	   @param offset the offset.
	   @return the name of the field at the given offset.
	 */
	public static String getFieldForOffset(String offset)
	{
		return (String)offsetMap.get(offset);
	}

    /**
    Set the value of requestEnvironment.
	   @param value the new value of requestEnvironment.
	   @throws CopyObjectException If conversion fails.
	   @see #getRequestEnvironment
  */
 public void setRequestEnvironment(String value)
     throws CopyObjectException
 {
     validateString("requestEnvironment", 33, value);
     replaceBytes(212, 245, convertToHost(Converter.ALPHANUM, 33, 0, value));
 }
 
 /**
 Get the value of requestEnvironment.
	   @return the value of requestEnvironment.
	   @throws CopyObjectException If conversion fails.
	   @see #setRequestEnvironment
*/
public String getRequestEnvironment()
{
  return convertFromHost(Converter.ALPHANUM, 33, 0, getBytes(212, 245)).trim();
}
	
    /**
	   Validate this copy object.
	   @throws ServiceValidationException If there is invalid data.
	 **/
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPWEventRsErrorMessage(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	   Returns a list of detail objects.  Each object in the list
	   represents one field in the copybook.
	   @param prefix A string to prefix field names with.
	   @return a list of detail objects.
	 */
    public List toDetailList(String prefix)
    {
	    List detailList = new ArrayList();
        return detailList;
	}

    /**
	 */
    public String toString()
    {
	    StringBuffer buf = new StringBuffer();
        buf.append("\nRequestPackageId = '");
        buf.append(getRequestPackageId());
        buf.append("'");
        buf.append("\nRequestPlanKey = '");
        buf.append(getRequestPlanKey());
        buf.append("'");
        buf.append("\nEnvironmentSwitch = '");
        buf.append(getEnvironmentSwitch());
        buf.append("'");
        buf.append("\nRequestStatus = '");
        buf.append(getRequestStatus());
        buf.append("'");
        buf.append("\nRsSqlcode = '");
        buf.append(getRsSqlcode());
        buf.append("'");
        buf.append("\nNoOfErrors = '");
        buf.append(getNoOfErrors());
        buf.append("'");
        buf.append("\nPWEventRsErrorMessage = '");
        buf.append(getPWEventRsErrorMessage());
        buf.append("'");
        buf.append("\nRequestCompany = '");
        buf.append(getRequestCompany());
        buf.append("'");
        buf.append("\nRequestFunction = '");
        buf.append(getRequestFunction());
        buf.append("'");
        buf.append("\nRequestEnvironment = '");
        buf.append(getRequestEnvironment());
        buf.append("'");
        return buf.toString();
	}
}
