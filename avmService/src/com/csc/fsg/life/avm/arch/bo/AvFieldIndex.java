package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;

import com.csc.fsg.life.context.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.avm.arch.bo.*;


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
public interface AvFieldIndex extends UserContextAware{
	
    /**
     *  Set the value of name
     */
	public void setName(String value);

    /**
     *  Get the value of name
     *
	 */
	@MetaData(size=80,required=true)
	public String getName();
	
    /**
     *  Set the value of applid
     */
	public void setApplid(String value);

    /**
     *  Get the value of applid
     *
	 */
	@MetaData(size=15,required=true)
	public String getApplid();
	
    /**
     *  Set the value of envrnmntid
     */
	public void setEnvrnmntid(String value);

    /**
     *  Get the value of envrnmntid
     *
	 */
	@MetaData(size=33,required=true)
	public String getEnvrnmntid();
	
    /**
     *  Set the value of companyKey
     */
	public void setCompanyKey(String value);

    /**
     *  Get the value of companyKey
     *
	 */
	@MetaData(size=10,required=true)
	public String getCompanyKey();
	
    /**
     *  Set the value of productKey
     */
	public void setProductKey(String value);

    /**
     *  Get the value of productKey
     *
	 */
	@MetaData(size=10,required=true)
	public String getProductKey();
	
    /**
     *  Set the value of trxCode
     */
	public void setTrxCode(String value);

    /**
     *  Get the value of trxCode
     *
	 */
	@MetaData(size=10,required=true)
	public String getTrxCode();
	
    /**
     *  Set the value of pageId
     */
	public void setPageId(String value);

    /**
     *  Get the value of pageId
     *
	 */
	@MetaData(size=100,required=true)
	public String getPageId();
	
    /**
     *  Set the value of status
     */
	public void setStatus(String value);

    /**
     *  Get the value of status
     *
	 */
	@MetaData(size=1,required=true,avref="FieldStatus")
	public String getStatus();
	
    /**
     *  Set the value of pageKey
     */
	public void setPageKey(String value);

    /**
     *  Get the value of pageKey
     *
	 */
	@MetaData(size=25,required=true)
	public String getPageKey();
	
    /**
     *  Set the value of fieldKey
     */
	public void setFieldKey(String value);

    /**
     *  Get the value of fieldKey
     *
	 */
	@MetaData(size=25,required=true)
	public String getFieldKey();
	
    /**
     *  Set the value of fieldType
     */
	public void setFieldType(String value);

    /**
     *  Get the value of fieldType
     *
	 */
	@MetaData(size=1,required=true)
	public String getFieldType();
	

}
