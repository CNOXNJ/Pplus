package com.csc.fsg.life.avm.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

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
public class AvFieldIndexModelImpl extends BaseBusinessObject 
	implements AvFieldIndexModel
{
	protected String companyKey;
	protected String projectId;
	protected String productKey;
	protected String trxCodeKey;
	protected String searchText;
	protected String searchOption;
	protected String fieldType;
	protected String pageKey;
	protected String pageId;
	protected String applKey;
	protected String applid;
	protected String envrnmntKey;
	protected String envrnmntid;
	protected String fieldKey;
	protected String fieldName;
	protected String fieldDesc;
	protected String fieldStatus;
    protected String listDefault;
    protected Double rangeDefault;
    protected String lstChangedBy;
    protected Date lstChangeDate;
    
    protected List allowableValues = new ArrayList();
    protected List allowableRanges = new ArrayList();
    
	/**
	 * Set the value of companyKey
	 */
	public void setCompanyKey(String value) {
		companyKey = value;
	}

	/**
	 * Get the value of companyKey
	 */
	public String getCompanyKey() {
		return companyKey;
	}

	/**
	 * Set the value of projectId
	 */
	public void setProjectId(String value) {
		projectId = value;
	}

	/**
	 * Get the value of projectId
	 */
	public String getProjectId() {
		return projectId;
	}

	/**
	 * Set the value of productKey
	 */
	public void setProductKey(String value) {
		productKey = value;
	}

	/**
	 * Get the value of productKey
	 */
	public String getProductKey() {
		return productKey;
	}

	/**
	 * Set the value of trxCodeKey
	 */
	public void setTrxCodeKey(String value) {
		trxCodeKey = value;
	}

	/**
	 * Get the value of trxCodeKey
	 */
	public String getTrxCodeKey() {
		return trxCodeKey;
	}

	/**
	 * Set the value of searchText
	 */
	public void setSearchText(String value) {
		searchText = value;
	}

	/**
	 * Get the value of searchText
	 */
	public String getSearchText() {
		return searchText;
	}

	/**
	 * Set the value of searchOption
	 */
	public void setSearchOption(String value) {
		searchOption = value;
	}

	/**
	 * Get the value of searchOption
	 */
	public String getSearchOption() {
		return searchOption;
	}

	/**
	 * Set the value of fieldType
	 */
	public void setFieldType(String value) {
		fieldType = value;
	}

	/**
	 * Get the value of fieldType
	 */
	public String getFieldType() {
		return fieldType;
	}

    /**
     * Get the value of applKey
     */
	public String getApplKey() {
		return applKey;
	}

    /**
     * Set the value of applKey
     */
	public void setApplKey(String applKey) {
		this.applKey = applKey;
	}

    /**
     * Get the value of envrnmntKey
     */
	public String getEnvrnmntKey() {
		return envrnmntKey;
	}

    /**
     * Set the value of envrnmntKey
     */
	public void setEnvrnmntKey(String envrnmntKey) {
		this.envrnmntKey = envrnmntKey;
	}

    /**
     * Get the value of fieldDesc
     */
	public String getFieldDesc() {
		return fieldDesc;
	}

    /**
     * Set the value of fieldDesc
     */
	public void setFieldDesc(String fieldDesc) {
		this.fieldDesc = fieldDesc;
	}

    /**
     * Get the value of fieldName
     */
	public String getFieldName() {
		return fieldName;
	}

    /**
     * Set the value of fieldName
     */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

    /**
     * Get the value of fieldStatus
     */
	public String getFieldStatus() {
		return fieldStatus;
	}

    /**
     * Set the value of fieldStatus
     */
	public void setFieldStatus(String fieldStatus) {
		this.fieldStatus = fieldStatus;
	}

    /**
     * Get the value of pageKey
     */
	public String getPageKey() {
		return pageKey;
	}

    /**
     * Set the value of pageKey
     */
	public void setPageKey(String pageKey) {
		this.pageKey = pageKey;
	}

    /**
     * Get the value of fieldKey
     */
	public String getFieldKey() {
		return fieldKey;
	}

    /**
     * Set the value of fieldKey
     */
	public void setFieldKey(String fieldKey) {
		this.fieldKey = fieldKey;
	}

    /**
     * Get the value of applid
     */
	public String getApplid() {
		return applid;
	}

    /**
     * Set the value of applid
     */
	public void setApplid(String applid) {
		this.applid = applid;
	}

    /**
     * Get the value of envrnmntid
     */
	public String getEnvrnmntid() {
		return envrnmntid;
	}

    /**
     * Set the value of envrnmntid
     */
	public void setEnvrnmntid(String envrnmntid) {
		this.envrnmntid = envrnmntid;
	}

    /**
     * Get the value of pageId
     */
	public String getPageId() {
		return pageId;
	}

    /**
     * Set the value of pageId
     */
	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

    /**
     * Get the value of listDefault
     */
    public String getListDefault()
    {       
        return listDefault;
    }
    
    /**
     * Set the value of listDefault
     */
    public void setListDefault(String listDefault)
    {
        this.listDefault = listDefault;
    }
    
    /**
     * Get the value of listDefault
     */
    public String getListDefaultEncoded()
    {
        if (listDefault != null && listDefault.trim().length() == 0)
            return AvvalModel.SPACE_VALUE;
        
        return this.listDefault;
    }

    /**
     * Set the value of listDefault
     */
    public void setListDefaultEncoded(String listDefault)
    {
        if (listDefault != null && listDefault.equals(AvvalModel.SPACE_VALUE))
            this.listDefault = " ";
        else
            this.listDefault = listDefault;
    }

    public List getAllowableValues()
    {
        return allowableValues;
    }

    public void setAllowableValues(List allowableValues)
    {
        this.allowableValues = allowableValues;
    }

    public Double getRangeDefault()
    {
        return rangeDefault;
    }

    public void setRangeDefault(Double rangeDefault)
    {
        this.rangeDefault = rangeDefault;
    }

    public Date getLstChangeDate()
    {
        return lstChangeDate;
    }

    public void setLstChangeDate(Date lstChangeDate)
    {
        this.lstChangeDate = lstChangeDate;
    }

    public String getLstChangedBy()
    {
        return lstChangedBy;
    }

    public void setLstChangedBy(String lstChangedBy)
    {
        this.lstChangedBy = lstChangedBy;
    }

    public List getAllowableRanges()
    {
        return allowableRanges;
    }

    public void setAllowableRanges(List allowableRanges)
    {
        this.allowableRanges = allowableRanges;
    }
}