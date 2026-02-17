package com.csc.fsg.life.pplus.arch.bo;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public class AdvancesRecordImpl extends BaseBusinessObject implements AdvancesRecord {

	protected List<AdvancesRecord> advancesRecord = new ArrayList<AdvancesRecord>();
	protected String agentNumber;
	protected String level1AgentNumber;
	protected String hierarchyLevel;
	protected String level1AgentRoleCode;
	protected String coverageSequenceNo;
	protected String producerGroupCode;
	protected String initialAdvanceAmount;
	protected Date advanceToDate;
	protected Date advanceEffectiveDate;

    /**
     *  Set the value of advancesRecord
     */
	public void setAdvancesRecord(List<AdvancesRecord> value)
	{
		advancesRecord = value;
	}
	
	/**
     *  Get the value of advancesRecord
     */
	public List<AdvancesRecord> getAdvancesRecord()
	{
		return advancesRecord;
	}
    /**
     *  Set the value of agentNumber
     */
	public void setAgentNumber(String value)
	{
		agentNumber = value;
	}
	
	/**
	 *  Get the value of agentNumber
 	 */
	public String getAgentNumber()
	{
		return agentNumber;
	}
    /**
     *  Set the value of level1AgentNumber
     */
	public void setLevel1AgentNumber(String value)
	{
		level1AgentNumber = value;
	}
	
	/**
	 *  Get the value of level1AgentNumber
 	 */
	public String getLevel1AgentNumber()
	{
		return level1AgentNumber;
	}
    /**
     *  Set the value of hierarchyLevel
     */
	public void setHierarchyLevel(String value)
	{
		hierarchyLevel = value;
	}
	
	/**
	 *  Get the value of hierarchyLevel
 	 */
	public String getHierarchyLevel()
	{
		return hierarchyLevel;
	}
    /**
     *  Set the value of level1AgentRoleCode
     */
	public void setLevel1AgentRoleCode(String value)
	{
		level1AgentRoleCode = value;
	}
	
	/**
	 *  Get the value of level1AgentRoleCode
 	 */
	public String getLevel1AgentRoleCode()
	{
		return level1AgentRoleCode;
	}
    /**
     *  Set the value of coverageSequenceNo
     */
	public void setCoverageSequenceNo(String value)
	{
		coverageSequenceNo = value;
	}
	
	/**
	 *  Get the value of coverageSequenceNo
 	 */
	public String getCoverageSequenceNo()
	{
		return coverageSequenceNo;
	}
    /**
     *  Set the value of producerGroupCode
     */
	public void setProducerGroupCode(String value)
	{
		producerGroupCode = value;
	}
	
	/**
	 *  Get the value of producerGroupCode
 	 */
	public String getProducerGroupCode()
	{
		return producerGroupCode;
	}
    /**
     *  Set the value of initialAdvanceAmount
     */
	public void setInitialAdvanceAmount(String value)
	{
		initialAdvanceAmount = value;
	}
	
	/**
	 *  Get the value of initialAdvanceAmount
 	 */
	public String getInitialAdvanceAmount()
	{
		return initialAdvanceAmount;
	}
    /**
     *  Set the value of advanceToDate
     */
	public void setAdvanceToDate(Date value)
	{
		advanceToDate = value;
	}
	
	/**
	 *  Get the value of advanceToDate
 	 */
	public Date getAdvanceToDate()
	{
		return advanceToDate;
	}
    /**
     *  Set the value of advanceEffectiveDate
     */
	public void setAdvanceEffectiveDate(Date value)
	{
		advanceEffectiveDate = value;
	}
	
	/**
	 *  Get the value of advanceEffectiveDate
 	 */
	public Date getAdvanceEffectiveDate()
	{
		return advanceEffectiveDate;
	}

}