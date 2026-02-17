package com.csc.fsg.life.pplus.producer.bo;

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
 * Interface for PreCalculatedAdjustment object.
 */
public interface PreCalculatedAdjustment
	extends UserContextAware
{
    
    /**
     * Get the value of rdwLength.
     * @return the value of rdwLength.
	 * @see #setRdwLength
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public Long getRdwLength();
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of PreCalculatedAdjustmentTrxCommonAreaKey.
     * @return the value of PreCalculatedAdjustmentTrxCommonAreaKey.
	 * @see #setPreCalculatedAdjustmentTrxCommonAreaKey
     */
    @MetaData (size=62, offset=4)
    public PreCalculatedAdjustmentTrxCommonAreaKey getPreCalculatedAdjustmentTrxCommonAreaKey();

    /**
	 * Sets the value of PreCalculatedAdjustmentTrxCommonAreaKey.
	 * @param value the new value of PreCalculatedAdjustmentTrxCommonAreaKey.
	 * @see #getPreCalculatedAdjustmentTrxCommonAreaKey
	 */
    public void setPreCalculatedAdjustmentTrxCommonAreaKey(PreCalculatedAdjustmentTrxCommonAreaKey value);
    
    /**
     * Get the value of PreCalculatedAdjustmentHeaderInfo.
     * @return the value of PreCalculatedAdjustmentHeaderInfo.
	 * @see #setPreCalculatedAdjustmentHeaderInfo
     */
    @MetaData (size=258, offset=66)
    public PreCalculatedAdjustmentHeaderInfo getPreCalculatedAdjustmentHeaderInfo();

    /**
	 * Sets the value of PreCalculatedAdjustmentHeaderInfo.
	 * @param value the new value of PreCalculatedAdjustmentHeaderInfo.
	 * @see #getPreCalculatedAdjustmentHeaderInfo
	 */
    public void setPreCalculatedAdjustmentHeaderInfo(PreCalculatedAdjustmentHeaderInfo value);
    
    /**
     * Get the value of PreCalculatedAdjustmentBrokerDealerInfo.
     * @return the value of PreCalculatedAdjustmentBrokerDealerInfo.
	 * @see #setPreCalculatedAdjustmentBrokerDealerInfo
     */
    @MetaData (size=258, offset=324)
    public PreCalculatedAdjustmentBrokerDealerInfo getPreCalculatedAdjustmentBrokerDealerInfo();

    /**
	 * Sets the value of PreCalculatedAdjustmentBrokerDealerInfo.
	 * @param value the new value of PreCalculatedAdjustmentBrokerDealerInfo.
	 * @see #getPreCalculatedAdjustmentBrokerDealerInfo
	 */
    public void setPreCalculatedAdjustmentBrokerDealerInfo(PreCalculatedAdjustmentBrokerDealerInfo value);
    
    /**
     * Get the value of PreCalculatedAdjustmentTransactionData.
     * @return the value of PreCalculatedAdjustmentTransactionData.
	 * @see #setPreCalculatedAdjustmentTransactionData
     */
    @MetaData (size=314, offset=582)
    public PreCalculatedAdjustmentTransactionData getPreCalculatedAdjustmentTransactionData();

    /**
	 * Sets the value of PreCalculatedAdjustmentTransactionData.
	 * @param value the new value of PreCalculatedAdjustmentTransactionData.
	 * @see #getPreCalculatedAdjustmentTransactionData
	 */
    public void setPreCalculatedAdjustmentTransactionData(PreCalculatedAdjustmentTransactionData value);
}
