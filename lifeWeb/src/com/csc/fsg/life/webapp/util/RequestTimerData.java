package com.csc.fsg.life.webapp.util;

import java.io.Serializable;

/* Modifications: ENHT0085 */

/**
   A POJO used to hold time data in order to record time data on 
   a single web application request.
 **/
public class RequestTimerData implements Serializable
{
	private long requestStartTime;
	private long currentRequestId;
	private long lastRequestId;
	private long lastRequestTime;

	/**
	   What time did the current request start on the client.
	   This is time taken in Javascript on the client and posted to the server.
	**/
	public long getRequestStartTime() 
	{
		return requestStartTime;
	}
	/**
	   What time did the current request start on the client.
	   This is time taken in Javascript on the client and posted to the server.
	**/
	public void setRequestStartTime(long v)
	{
		requestStartTime = v;
	}

	/**
	   What is the unique identifier for this request.
	**/
	public long getCurrentRequestId()
	{
		return currentRequestId;
	}
	/**
	   What is the unique identifier for this request.
	**/
	public void setCurrentRequestId(long v)
	{
		currentRequestId = v;
	}

	/**
	   What was the unique identifier for the last request.
	**/
	public long getLastRequestId()
	{
		return lastRequestId;
	}
	/**
	   What was the unique identifier for the last request.
	**/
	public void setLastRequestId(long v)
	{
		lastRequestId = v;
	}

	/**
	   What was the total time taken for the last request.
	**/
	public long getLastRequestTime()
	{
		return lastRequestTime;
	}
	/**
	   What was the total time taken for the last request.
	**/
	public void setLastRequestTime(long v)
	{
		lastRequestTime = v;
	}

	/**
	   Returns debug information on this class.
	**/
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("  requestStartTime: ");
		buf.append(requestStartTime);
		buf.append("\n  currentRequestId: ");
		buf.append(currentRequestId);
		buf.append("\n  lastRequestId: ");
		buf.append(lastRequestId);
		buf.append("\n  lastRequestTime: ");
		buf.append(lastRequestTime);
		return buf.toString();
	}
}
