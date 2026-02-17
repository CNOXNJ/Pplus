package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for WritingAgentChangeTransactionNewProducerCtr object.
 */
public interface WritingAgentChangeTransactionNewProducerCtr
	extends UserContextAware
{
    
    /**
     * Get the value of newAgentRoleCode.
     * @return the value of newAgentRoleCode.
	 * @see #setNewAgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public String getNewAgentRoleCode();
    	
    /**
     * Set the value of newAgentRoleCode.
	 * @param value the new value of newAgentRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentRoleCode
     */
    public void setNewAgentRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentId.
     * @return the value of newAgentId.
	 * @see #setNewAgentId
     */
    @MetaData (size=10, scale=0, offset=2, required=false)
    public String getNewAgentId();
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentProfile.
     * @return the value of newAgentProfile.
	 * @see #setNewAgentProfile
     */
    @MetaData (size=3, scale=0, offset=12, required=false)
    public String getNewAgentProfile();
    	
    /**
     * Set the value of newAgentProfile.
	 * @param value the new value of newAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentProfile
     */
    public void setNewAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgent1stComm.
     * @return the value of newAgent1stComm.
	 * @see #setNewAgent1stComm
     */
    @MetaData (size=5, scale=2, offset=15, required=false)
    public Double getNewAgent1stComm();
    	
    /**
     * Set the value of newAgent1stComm.
	 * @param value the new value of newAgent1stComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgent1stComm
     */
    public void setNewAgent1stComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgent1stCommR.
     * @return the value of newAgent1stCommR.
	 * @see #setNewAgent1stCommR
     */
    @MetaData (size=5, scale=4, offset=15, required=false)
    public Double getNewAgent1stCommR();
    	
    /**
     * Set the value of newAgent1stCommR.
	 * @param value the new value of newAgent1stCommR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgent1stCommR
     */
    public void setNewAgent1stCommR(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgent1stProd.
     * @return the value of newAgent1stProd.
	 * @see #setNewAgent1stProd
     */
    @MetaData (size=5, scale=2, offset=18, required=false)
    public Double getNewAgent1stProd();
    	
    /**
     * Set the value of newAgent1stProd.
	 * @param value the new value of newAgent1stProd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgent1stProd
     */
    public void setNewAgent1stProd(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgent1stProdR.
     * @return the value of newAgent1stProdR.
	 * @see #setNewAgent1stProdR
     */
    @MetaData (size=5, scale=4, offset=18, required=false)
    public Double getNewAgent1stProdR();
    	
    /**
     * Set the value of newAgent1stProdR.
	 * @param value the new value of newAgent1stProdR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgent1stProdR
     */
    public void setNewAgent1stProdR(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentRnlComm.
     * @return the value of newAgentRnlComm.
	 * @see #setNewAgentRnlComm
     */
    @MetaData (size=5, scale=2, offset=21, required=false)
    public Double getNewAgentRnlComm();
    	
    /**
     * Set the value of newAgentRnlComm.
	 * @param value the new value of newAgentRnlComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentRnlComm
     */
    public void setNewAgentRnlComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentRnlCommR.
     * @return the value of newAgentRnlCommR.
	 * @see #setNewAgentRnlCommR
     */
    @MetaData (size=5, scale=4, offset=21, required=false)
    public Double getNewAgentRnlCommR();
    	
    /**
     * Set the value of newAgentRnlCommR.
	 * @param value the new value of newAgentRnlCommR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentRnlCommR
     */
    public void setNewAgentRnlCommR(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentRnlProd.
     * @return the value of newAgentRnlProd.
	 * @see #setNewAgentRnlProd
     */
    @MetaData (size=5, scale=2, offset=24, required=false)
    public Double getNewAgentRnlProd();
    	
    /**
     * Set the value of newAgentRnlProd.
	 * @param value the new value of newAgentRnlProd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentRnlProd
     */
    public void setNewAgentRnlProd(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of newAgentRnlProdR.
     * @return the value of newAgentRnlProdR.
	 * @see #setNewAgentRnlProdR
     */
    @MetaData (size=5, scale=4, offset=24, required=false)
    public Double getNewAgentRnlProdR();
    	
    /**
     * Set the value of newAgentRnlProdR.
	 * @param value the new value of newAgentRnlProdR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewAgentRnlProdR
     */
    public void setNewAgentRnlProdR(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyIndicator.
     * @return the value of hierarchyIndicator.
	 * @see #setHierarchyIndicator
     */
    @MetaData (size=1, scale=0, offset=27, required=false)
    public String getHierarchyIndicator();
    	
    /**
     * Set the value of hierarchyIndicator.
	 * @param value the new value of hierarchyIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyIndicator
     */
    public void setHierarchyIndicator(String value) throws BusinessObjectException;
}
