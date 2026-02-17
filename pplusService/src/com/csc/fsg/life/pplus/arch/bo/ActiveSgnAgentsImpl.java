package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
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
public class ActiveSgnAgentsImpl extends BaseBusinessObject implements ActiveSgnAgents {

	protected List<ActiveSgnAgents> activeSgnAgents = new ArrayList<ActiveSgnAgents>();
	protected String signingAgent;
	protected String roleCode;
	protected String producer1;
	protected String producer2;
	protected String producer3;
	protected String producer4;
	protected String producer5;
	protected String producer6;
	protected String producer7;
	protected String producer8;
	protected String producer9;
	protected String producer10;

    /**
     *  Set the value of activeSgnAgents
     */
	public void setActiveSgnAgents(List<ActiveSgnAgents> value)
	{
		activeSgnAgents = value;
	}
	
	/**
     *  Get the value of activeSgnAgents
     */
	public List<ActiveSgnAgents> getActiveSgnAgents()
	{
		return activeSgnAgents;
	}
    /**
     *  Set the value of signingAgent
     */
	public void setSigningAgent(String value)
	{
		signingAgent = value;
	}
	
	/**
	 *  Get the value of signingAgent
 	 */
	public String getSigningAgent()
	{
		return signingAgent;
	}
    /**
     *  Set the value of roleCode
     */
	public void setRoleCode(String value)
	{
		roleCode = value;
	}
	
	/**
	 *  Get the value of roleCode
 	 */
	public String getRoleCode()
	{
		return roleCode;
	}
    /**
     *  Set the value of producer1
     */
	public void setProducer1(String value)
	{
		producer1 = value;
	}
	
	/**
	 *  Get the value of producer1
 	 */
	public String getProducer1()
	{
		return producer1;
	}
    /**
     *  Set the value of producer2
     */
	public void setProducer2(String value)
	{
		producer2 = value;
	}
	
	/**
	 *  Get the value of producer2
 	 */
	public String getProducer2()
	{
		return producer2;
	}
    /**
     *  Set the value of producer3
     */
	public void setProducer3(String value)
	{
		producer3 = value;
	}
	
	/**
	 *  Get the value of producer3
 	 */
	public String getProducer3()
	{
		return producer3;
	}
    /**
     *  Set the value of producer4
     */
	public void setProducer4(String value)
	{
		producer4 = value;
	}
	
	/**
	 *  Get the value of producer4
 	 */
	public String getProducer4()
	{
		return producer4;
	}
    /**
     *  Set the value of producer5
     */
	public void setProducer5(String value)
	{
		producer5 = value;
	}
	
	/**
	 *  Get the value of producer5
 	 */
	public String getProducer5()
	{
		return producer5;
	}
    /**
     *  Set the value of producer6
     */
	public void setProducer6(String value)
	{
		producer6 = value;
	}
	
	/**
	 *  Get the value of producer6
 	 */
	public String getProducer6()
	{
		return producer6;
	}
    /**
     *  Set the value of producer7
     */
	public void setProducer7(String value)
	{
		producer7 = value;
	}
	
	/**
	 *  Get the value of producer7
 	 */
	public String getProducer7()
	{
		return producer7;
	}
    /**
     *  Set the value of producer8
     */
	public void setProducer8(String value)
	{
		producer8 = value;
	}
	
	/**
	 *  Get the value of producer8
 	 */
	public String getProducer8()
	{
		return producer8;
	}
    /**
     *  Set the value of producer9
     */
	public void setProducer9(String value)
	{
		producer9 = value;
	}
	
	/**
	 *  Get the value of producer9
 	 */
	public String getProducer9()
	{
		return producer9;
	}
    /**
     *  Set the value of producer10
     */
	public void setProducer10(String value)
	{
		producer10 = value;
	}
	
	/**
	 *  Get the value of producer10
 	 */
	public String getProducer10()
	{
		return producer10;
	}

}