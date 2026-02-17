package com.csc.fsg.life.pw.web.controller;

import com.csc.fsg.life.pw.common.stream.TaskBean;
import com.csc.fsg.life.pw.common.stream.TaskStream;
import com.csc.fsg.life.pw.common.util.Utils;

/* Modifications: ENH961, ENH959 */
// ENH961 - added class

/**
 * Represents the status of a long running task.
 */
public class PWTask {

	private IResponse out = null;
	private TaskBean taskBean = null;
	
	public PWTask(IResponse out) {
		this.out = out;
		taskBean = new TaskBean();
		taskBean.setStatusCode(TaskBean.STATUS_RUNNING);
		setStatus(0, "Starting...");
	}
	
	public void setStatus(int percentDone, String statusMessage) {
		taskBean.setPercentDone(percentDone);
		taskBean.setStatusMessage(statusMessage);
		updateResponse();
	}
	
	public void failed(String results) {
		taskBean.setStatusCode(TaskBean.STATUS_COMPLETED);
		taskBean.setStatusMessage("FAILED");
		taskBean.setResultsCode(TaskBean.RESULTS_FAILED);
		taskBean.setResultsMessage(results);
		updateResponse();
	}
	
	public void failed(Throwable t) {
		taskBean.setStatusCode(TaskBean.STATUS_COMPLETED);
		taskBean.setStatusMessage("FAILED");
		taskBean.setResultsCode(TaskBean.RESULTS_FAILED);
		String stackTrace = Utils.getStackTrace(t);
		stackTrace = stackTrace.replaceAll("\\r", "");
		taskBean.setResultsMessage(stackTrace);
		updateResponse();
	}
	
	public void succeeded(String results) {
		taskBean.setStatusCode(TaskBean.STATUS_COMPLETED);
		taskBean.setStatusMessage("SUCCEEDED");
		taskBean.setResultsCode(TaskBean.RESULTS_SUCCEEDED);
		taskBean.setResultsMessage(results);
		updateResponse();
	}
	
	private void updateResponse() {
		TaskStream taskStream = new TaskStream();
		taskStream.setTaskBean(taskBean);
		out.println("TASK:"+taskStream.toStream(), true);
	}
	
	// ENH959
	public boolean isFailed() {
		return taskBean.getStatusCode() == TaskBean.STATUS_COMPLETED
			&& taskBean.getResultsCode() == TaskBean.RESULTS_FAILED;
	}
	
	// ENH959
	public boolean isSucceeded() {
		return taskBean.getStatusCode() == TaskBean.STATUS_COMPLETED
			&& taskBean.getResultsCode() == TaskBean.RESULTS_SUCCEEDED;
	}
	
	public TaskBean getTaskBean() {
		return taskBean;
	}
}
