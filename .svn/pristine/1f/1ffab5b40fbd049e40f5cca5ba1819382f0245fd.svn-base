package com.csc.fsg.life.biz.service;

import org.springframework.util.ResponseTimeMonitorImpl;
import org.springframework.util.StopWatch;
import org.springframework.util.StopWatch.TaskInfo;

/* Modifications: P0157 */

public class ServiceManagerResponseTimeMonitor
{
	ResponseTimeMonitorImpl responseTimeMonitorImpl;
	StopWatch stopWatch;
	public ServiceManagerResponseTimeMonitor(
			ResponseTimeMonitorImpl responseTimeMonitorImpl, StopWatch stopWatch) {
		this.responseTimeMonitorImpl = responseTimeMonitorImpl;
		this.stopWatch = stopWatch;
	}

	public ResponseTimeMonitorImpl getResponseTimeMonitor() {
		return responseTimeMonitorImpl;
	}

	public StopWatch getStopwatch() {
		return stopWatch;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();		
		TaskInfo[] tasks = stopWatch.getTaskInfo();
		for (int i = 0; i < tasks.length; i++) {
			sb.append("\t"+tasks[i].getTaskName() + "\n");
			sb.append("\t"+responseTimeMonitorImpl.toString());
			break;
		}	
		return sb.toString();
	}

}

