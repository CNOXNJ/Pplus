package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;

import com.csc.fsg.life.context.*;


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
public interface ProjectIndexModel
	extends UserContextAware
{
	/**
	 * Set the value of applId
	 */
	public void setApplId(String value);

	/**
	 * Get the value of applId
	 * 
	 */
	@MetaData (size=25, required=true)
	public String getApplId();

	/**
	 * Set the value of applKey
	 */
	public void setApplKey(String value);

	/**
	 * Get the value of applKey
	 */
	public String getApplKey();

	/**
	 * Set the value of projectId
	 */
	public void setProjectId(String value);

	/**
	 * Get the value of projectId
	 * 
	 */
	@MetaData (size=15, required=true)
	public String getProjectId();

	/**
	 * Set the value of projectDesc
	 */
	public void setProjectDesc(String value);

	/**
	 * Get the value of projectDesc
	 * 
	 */
	@MetaData (size=60, required=true)
	public String getProjectDesc();

	/**
	 * Set the value of statusInd
	 */
	public void setStatusInd(String value);

	/**
	 * Get the value of statusInd
	 * 
	 */
	@MetaData (size=1, required=true, avref="ProjectStatus")
	public String getStatusInd();

	/**
	 * Set the value of lstChangedBy
	 */
	public void setLstChangedBy(String value);

	/**
	 * Get the value of lstChangedBy
	 * 
	 */
	@MetaData (size=10, required=true)
	public String getLstChangedBy();

	/**
	 * Set the value of lstChangeDate
	 */
	public void setLstChangeDate(Date value);

	/**
	 * Get the value of lstChangeDate
	 * 
	 */
	@MetaData (size=10, required=true)
	public Date getLstChangeDate();
}
