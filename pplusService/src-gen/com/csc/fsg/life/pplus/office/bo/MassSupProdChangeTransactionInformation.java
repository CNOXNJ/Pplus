package com.csc.fsg.life.pplus.office.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for MassSupProdChangeTransactionInformation object.
 */
public interface MassSupProdChangeTransactionInformation
	extends UserContextAware
{
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=0, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCode.
     * @return the value of regionCode.
	 * @see #setRegionCode
     */
    @MetaData (size=2, scale=0, offset=6, required=false, avref="RegionCode")
    public String getRegionCode();
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractType.
     * @return the value of contractType.
	 * @see #setContractType
     */
    @MetaData (size=6, scale=0, offset=8, required=false, avref="ContractTypeCode")
    public String getContractType();
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractType
     */
    public void setContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of profileSelect.
     * @return the value of profileSelect.
	 * @see #setProfileSelect
     */
    @MetaData (size=3, scale=0, offset=14, required=false)
    public String getProfileSelect();
    	
    /**
     * Set the value of profileSelect.
	 * @param value the new value of profileSelect.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProfileSelect
     */
    public void setProfileSelect(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldSuperiorId.
     * @return the value of oldSuperiorId.
	 * @see #setOldSuperiorId
     */
    @MetaData (size=10, scale=0, offset=17, required=true)
    public String getOldSuperiorId();
    	
    /**
     * Set the value of oldSuperiorId.
	 * @param value the new value of oldSuperiorId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldSuperiorId
     */
    public void setOldSuperiorId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldSuperiorProfile.
     * @return the value of oldSuperiorProfile.
	 * @see #setOldSuperiorProfile
     */
    @MetaData (size=3, scale=0, offset=27, required=true)
    public String getOldSuperiorProfile();
    	
    /**
     * Set the value of oldSuperiorProfile.
	 * @param value the new value of oldSuperiorProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldSuperiorProfile
     */
    public void setOldSuperiorProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newSuperiorId.
     * @return the value of newSuperiorId.
	 * @see #setNewSuperiorId
     */
    @MetaData (size=10, scale=0, offset=30, required=true)
    public String getNewSuperiorId();
    	
    /**
     * Set the value of newSuperiorId.
	 * @param value the new value of newSuperiorId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewSuperiorId
     */
    public void setNewSuperiorId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newSuperiorProfile.
     * @return the value of newSuperiorProfile.
	 * @see #setNewSuperiorProfile
     */
    @MetaData (size=3, scale=0, offset=40, required=true)
    public String getNewSuperiorProfile();
    	
    /**
     * Set the value of newSuperiorProfile.
	 * @param value the new value of newSuperiorProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewSuperiorProfile
     */
    public void setNewSuperiorProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of replacementInd.
     * @return the value of replacementInd.
	 * @see #setReplacementInd
     */
    @MetaData (size=1, scale=0, offset=43, required=false, avref="ReplacementInd")
    public String getReplacementInd();
    	
    /**
     * Set the value of replacementInd.
	 * @param value the new value of replacementInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplacementInd
     */
    public void setReplacementInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=44, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of comment.
     * @return the value of comment.
	 * @see #setComment
     */
    @MetaData (size=50, scale=0, offset=52, required=false)
    public String getComment();
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getComment
     */
    public void setComment(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subordinateId.
     * @return the value of subordinateId.
	 * @see #setSubordinateId
     */
    @MetaData (size=10, scale=0, offset=102, required=false)
    public String getSubordinateId();
    	
    /**
     * Set the value of subordinateId.
	 * @param value the new value of subordinateId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubordinateId
     */
    public void setSubordinateId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of subordinateProfile.
     * @return the value of subordinateProfile.
	 * @see #setSubordinateProfile
     */
    @MetaData (size=3, scale=0, offset=112, required=false)
    public String getSubordinateProfile();
    	
    /**
     * Set the value of subordinateProfile.
	 * @param value the new value of subordinateProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubordinateProfile
     */
    public void setSubordinateProfile(String value) throws BusinessObjectException;
}
