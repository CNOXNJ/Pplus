package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.Date;
import java.util.List;

import com.csc.fsg.life.context.UserContextAware;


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
 * Copyright (c) 1994 - 2005 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface AvFieldIndexModel extends UserContextAware {
    
    public final static String TYPE_LIST = "L";
    public final static String TYPE_RANGE = "R";
    
    
    /**
     * Set the value of companyKey
     */
    public void setCompanyKey(String value);

    /**
     * Get the value of companyKey
     */
    public String getCompanyKey();

    /**
     * Set the value of projectId
     */
    public void setProjectId(String value);

    /**
     * Get the value of projectId
     */
    public String getProjectId();

    /**
     * Set the value of productKey
     */
    public void setProductKey(String value);

    /**
     * Get the value of productKey
     */
    public String getProductKey();

    /**
     * Set the value of trxCodeKey
     */
    public void setTrxCodeKey(String value);

    /**
     * Get the value of trxCodeKey
     */
    public String getTrxCodeKey();

    /**
     * Set the value of searchText
     */
    public void setSearchText(String value);

    /**
     * Get the value of searchText
     */
    public String getSearchText();

    /**
     * Set the value of searchOption
     */
    public void setSearchOption(String value);

    /**
     * Get the value of searchOption
     */
    public String getSearchOption();

    /**
     * Set the value of fieldType
     */
    public void setFieldType(String value);

    /**
     * Get the value of fieldType
     */
    public String getFieldType();

    /**
     * Get the value of applKey
     */
    public String getApplKey();

    /**
     * Set the value of applKey
     */
    public void setApplKey(String applKey);

    /**
     * Get the value of envrnmntKey
     */
    public String getEnvrnmntKey();

    /**
     * Set the value of envrnmntKey
     */
    public void setEnvrnmntKey(String envrnmntKey);

    /**
     * Get the value of fieldDesc
     */
    public String getFieldDesc();

    /**
     * Set the value of fieldDesc
     */
    public void setFieldDesc(String fieldDesc);

    /**
     * Get the value of fieldName
     */
    public String getFieldName();

    /**
     * Set the value of fieldName
     */
    public void setFieldName(String fieldName);

    /**
     * Get the value of fieldStatus
     * 
     */
	@MetaData (size=1, required=true, avref="FieldStatus")
    public String getFieldStatus();

    /**
     * Set the value of fieldStatus
     */
    public void setFieldStatus(String fieldStatus);

    /**
     * Get the value of pageKey
     */
    public String getPageKey();

    /**
     * Set the value of pageKey
     */
    public void setPageKey(String pageKey);

    /**
     * Get the value of fieldKey
     */
    public String getFieldKey();

    /**
     * Set the value of fieldKey
     */
    public void setFieldKey(String fieldKey);

    /**
     * Get the value of applid
     */
    public String getApplid();

    /**
     * Set the value of applid
     */
    public void setApplid(String applid);

    /**
     * Get the value of envrnmntid
     */
    public String getEnvrnmntid();

    /**
     * Set the value of envrnmntid
     */
    public void setEnvrnmntid(String envrnmntid);

    /**
     * Get the value of pageId
     */
    public String getPageId();

    /**
     * Set the value of pageId
     */
    public void setPageId(String pageId);
    
    /**
     * Get the value of listDefault
     */
    public String getListDefault();

    /**
     * Get the encoded value of listDefault
     */
    public String getListDefaultEncoded();
    
    /**
     * Set the value of listDefault
     */
    public void setListDefault(String listDefault);
    
    /**
     * Set the encoded value of listDefault
     */
    public void setListDefaultEncoded(String listDefault);
    
    /**
     * Get the value of rangeDefault
     */
    public Double getRangeDefault();

    /**
     * Set the value of rangeDefault
     */
    public void setRangeDefault(Double rangeDefault);
    
    /**
     * Get the value of lstChangeDate
     */
    public Date getLstChangeDate();

    /**
     * Set the value of lstChangeDate
     */
    public void setLstChangeDate(Date lstChangeDate);

    /**
     * Get the value of lstChangedBy
     */
    public String getLstChangedBy();

    /**
     * Set the value of lstChangedBy
     */
    public void setLstChangedBy(String lstChangedBy);
    
    /**
     * Get the list of allowable values for this field.
     */
    public List getAllowableValues();

    /**
     * Set the list of allowable values for this field.
     */
    public void setAllowableValues(List allowableValues);
    
    /**
     * Get the list of allowable ranges for this field.
     */
    public List getAllowableRanges();

    /**
     * Set the list of allowable ranges for this field.
     */
    public void setAllowableRanges(List allowableRanges);
    
    /**
     * If this object has an initialState, then it was retrieved from
     * a datasource, as opposed to instantiated as a new object.
     */
    public boolean isReadFromDB();
    
    /**
     * Returns true if the state of the object has been changed since
     * its original state was created.
     */
    public boolean hasChanged();

}
