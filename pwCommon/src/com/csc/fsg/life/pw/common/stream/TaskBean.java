package com.csc.fsg.life.pw.common.stream;

/* Modifications: ENH961 */
// ENH961 - added class

public class TaskBean {
	public static final int STATUS_INACTIVE = 1;
	public static final int STATUS_RUNNING = 2;
	public static final int STATUS_COMPLETED = 3;

	public static final int RESULTS_SUCCEEDED = 0;
	public static final int RESULTS_FAILED = 1;

	private int statusCode = STATUS_INACTIVE;
	private String statusMessage = "";
	private int resultsCode = RESULTS_FAILED;
	private String resultsMessage = "";
	private String payload = "";
	private int percentDone = 0;
	
	public TaskBean() {
	}
	
	public int getStatusCode() {
		return statusCode;
	}
	
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	
	public String getStatusMessage() {
		return statusMessage;
	}
	
	public void setStatusMessage(String statusMessage){
		this.statusMessage = statusMessage;
	}
	
	public int getResultsCode() {
		return resultsCode;
	}
	
	public void setResultsCode(int resultsCode) {
		this.resultsCode = resultsCode;
	}
	
	public String getResultsMessage() {
		return resultsMessage;
	}
	
	public void setResultsMessage(String resultsMessage){
		this.resultsMessage = resultsMessage;
	}
	
	public String getPayload() {
		return payload;
	}
	
	public void setPayload(String payload){
		this.payload = payload;
	}
	
	public int getPercentDone() {
		return percentDone;
	}
	
	public void setPercentDone(int percentDone) {
		this.percentDone = percentDone;
	}
	
	public void setStatus(int percentDone, String statusMessage) {
		setPercentDone(percentDone);
		setStatusMessage(statusMessage);
		notifyAll();
	}
}
