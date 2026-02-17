package com.csc.fsg.life.pw.common.stream;

/* Modifications: ENH961 */
// ENH961 - added class

public class TaskStream implements IPWStream {
	private static final String DELIM = "{";
	private static final String DELIM_REGEX = "\\" + DELIM;
	private static final char NEWLINE_REPLACE = '~';

	TaskBean taskBean = null;
	
	public TaskStream() {
	}
	
	public TaskBean getTaskBean() {
		return taskBean;
	}
	
	public void setTaskBean(TaskBean taskBean) {
		this.taskBean = taskBean;
	}
	
	public synchronized String toStream() {
		String resultsMessage = taskBean.getResultsMessage().replace('\n', NEWLINE_REPLACE);
		String payload = taskBean.getPayload().replace('\n', NEWLINE_REPLACE);
		return taskBean.getStatusCode() + DELIM
			+ taskBean.getStatusMessage() + DELIM
			+ taskBean.getResultsCode() + DELIM
			+ resultsMessage + DELIM
			+ payload + DELIM
			+ taskBean.getPercentDone();
	}
	
	public synchronized void fromStream(String stream) {
		taskBean = new TaskBean();
		String[] tokens = stream.split(DELIM_REGEX);
		taskBean.setStatusCode(Integer.parseInt(tokens[0]));
		taskBean.setStatusMessage(tokens[1]);
		taskBean.setResultsCode(Integer.parseInt(tokens[2]));
		String resultsMessage = tokens[3].replace(NEWLINE_REPLACE, '\n');
		taskBean.setResultsMessage(resultsMessage);
		String payload = tokens[4].replace(NEWLINE_REPLACE, '\n');
		taskBean.setPayload(payload);
		taskBean.setPercentDone(Integer.parseInt(tokens[5]));
	}
}
