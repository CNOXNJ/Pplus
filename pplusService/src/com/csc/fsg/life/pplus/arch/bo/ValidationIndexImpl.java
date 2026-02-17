package com.csc.fsg.life.pplus.arch.bo;

import java.io.*;
import java.util.*;


import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;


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
public class ValidationIndexImpl extends BaseBusinessObject implements ValidationIndex {

	protected List<ValidationIndex> validationIndex = new ArrayList<ValidationIndex>();
	protected String producerGrp;
	protected String covSeq;
	protected String planCode;
	protected String waProducerID;
	protected String profile;
	protected String level;
	protected String producerID;
	protected String producerProfile;
	protected String validationInd;

    /**
     *  Set the value of validationIndex
     */
	public void setValidationIndex(List<ValidationIndex> value)
	{
		validationIndex = value;
	}
	
	/**
     *  Get the value of validationIndex
     */
	public List<ValidationIndex> getValidationIndex()
	{
		return validationIndex;
	}
    /**
     *  Set the value of producerGrp
     */
	public void setProducerGrp(String value)
	{
		producerGrp = value;
	}
	
	/**
	 *  Get the value of producerGrp
 	 */
	public String getProducerGrp()
	{
		return producerGrp;
	}
    /**
     *  Set the value of covSeq
     */
	public void setCovSeq(String value)
	{
		covSeq = value;
	}
	
	/**
	 *  Get the value of covSeq
 	 */
	public String getCovSeq()
	{
		return covSeq;
	}
    /**
     *  Set the value of planCode
     */
	public void setPlanCode(String value)
	{
		planCode = value;
	}
	
	/**
	 *  Get the value of planCode
 	 */
	public String getPlanCode()
	{
		return planCode;
	}
    /**
     *  Set the value of waProducerID
     */
	public void setWaProducerID(String value)
	{
		waProducerID = value;
	}
	
	/**
	 *  Get the value of waProducerID
 	 */
	public String getWaProducerID()
	{
		return waProducerID;
	}
    /**
     *  Set the value of profile
     */
	public void setProfile(String value)
	{
		profile = value;
	}
	
	/**
	 *  Get the value of profile
 	 */
	public String getProfile()
	{
		return profile;
	}
    /**
     *  Set the value of level
     */
	public void setLevel(String value)
	{
		level = value;
	}
	
	/**
	 *  Get the value of level
 	 */
	public String getLevel()
	{
		return level;
	}
    /**
     *  Set the value of producerID
     */
	public void setProducerID(String value)
	{
		producerID = value;
	}
	
	/**
	 *  Get the value of producerID
 	 */
	public String getProducerID()
	{
		return producerID;
	}
    /**
     *  Set the value of producerProfile
     */
	public void setProducerProfile(String value)
	{
		producerProfile = value;
	}
	
	/**
	 *  Get the value of producerProfile
 	 */
	public String getProducerProfile()
	{
		return producerProfile;
	}
    /**
     *  Set the value of validationInd
     */
	public void setValidationInd(String value)
	{
		validationInd = value;
	}
	
	/**
	 *  Get the value of validationInd
 	 */
	public String getValidationInd()
	{
		return validationInd;
	}

}