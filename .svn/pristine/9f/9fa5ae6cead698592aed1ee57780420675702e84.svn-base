/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Point;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.*;
import java.util.Timer;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;
import com.csc.fsg.life.pw.common.stream.TaskBean;
import com.csc.fsg.life.pw.common.stream.TaskStream;

/* Modifications: ENH961, ENH959 */
// ENH961 - added class

/**
 * Implements the task progress dialog
 */
public class TaskFrame {
	private JTextArea statusTextArea = null;
	private JProgressBar progressBar = null;
	private JLabel staticLabel = null;

	int BUFFER_SIZE = 32768;
	BufferedReader br = null;
	protected HttpComm _httpComm = null;
	private HttpComm httpComm = null;
	private HttpURLConnection huc = null;

	private ProductWizardApplet parent;
	private EnvironmentFrame ef;
	private Timer timer = null;
	private String operation = null;
	private boolean successful = false;
	private boolean showResultsDialog = true;
	private boolean resultsDialogShown = false;
	private boolean indeterminateLength = false;
	private String results = null;
	private StringBuffer payload = new StringBuffer();
	private TaskBean previousTask = new TaskBean();

	private ModalInternalFrame modalFrame = null;
	
	// synch point between threads
	private List<String> linesFromBuffer = new ArrayList<String>();
	
	private static Log _log = PWClientLogManager.getLog();
	
	public TaskFrame(ProductWizardApplet parent, String operation, HttpComm httpComm) {
		this(parent, operation, httpComm, false);
	}
	
	public TaskFrame(ProductWizardApplet parent, String operation, HttpComm httpComm, boolean indeterminateLength) {
		this.parent = parent;
		this.httpComm = httpComm;
		ef = parent.getCurrentFrame();
		this.operation = operation;
		this.indeterminateLength = indeterminateLength;
		
		buildComponents();

		final DoEventQueueTask doEvQTask = new DoEventQueueTask();
		TimerTask timerTask = new TimerTask() {
		    public void run() {
		    	doWorkerTask();
		    	EventQueue.invokeLater(doEvQTask);
		    }
		};

		timer = new Timer();
		timer.schedule(timerTask, 10, 10);
	}

	/**
	 * Construct GUI components
	 */
	private void buildComponents()
	{
		statusTextArea = new JTextArea();
		statusTextArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(statusTextArea,
		        ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER,
		        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setPreferredSize(new Dimension(100, 200));
		
		progressBar = new JProgressBar(0, 100);
		//progressBar.setValue(0);
		progressBar.setStringPainted(true);
		
		staticLabel = new JLabel("Please wait...");

		// use PanelBuilderFactory to construct panel
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("staticLabel", staticLabel);
		compMap.put("statusTextArea", scrollPane);
		if ( !indeterminateLength )
			compMap.put("progressBar", progressBar);

		String template = (indeterminateLength) ? "TaskDialogIndeterminate.pls.txt" : "TaskDialog.pls.txt";
		JPanel panel = PanelBuilderFactory.createPanel(
				getClass().getResource(template), compMap);
		
        modalFrame = new ModalInternalFrame(operation + " Progress", 
            parent.getRootPane(), parent.getDesktopPane(), panel);
        modalFrame.setResizable(false);
	}
	
	public void setVisible(boolean visible) {
		modalFrame.setVisible(visible);
	}
	
	/**
	 * Close this dialog.
	 */
	void close() {
		setVisible(false);
	}
	
	private synchronized void setLine(String line) {
		linesFromBuffer.add(line);
	}
	
	private synchronized List<String> getLines() {
		List<String> tmp = linesFromBuffer;
		linesFromBuffer = new ArrayList<String>();
		return tmp;
	}
	
	private void doWorkerTask() {
		try {
			if ( huc == null ) {
				huc = httpComm.postFormIncremental();
				if ( huc != null ) {
					int rc = huc.getResponseCode();
					if ( rc == 200 ) {
						InputStreamReader isr = new InputStreamReader(huc.getInputStream());
						br = new BufferedReader(isr, BUFFER_SIZE);
					} else {
						if ((rc == 500) && httpComm.getMessage().equals(HttpComm.SESSION_EXPIRED_ERROR_HEADER)) {
							displayLater("Session expired. Please login again.");
							parent.sendtoLogin();
						} else {
							displayLater(httpComm.getMessage());
						}
					}
				} else {
					displayLater(httpComm.getMessage());
				}
			}
			
			String line = null;
			if ( br != null ) {
				if ((line = br.readLine()) != null)
					setLine(line);
			}
		} catch (Exception ex) {
			displayLater(ex.getMessage());
		}
	}
	
	private void doEventQueueTask() {
		TaskStream taskStream = new TaskStream();
		List<String> lines = getLines();
		for ( String line : lines ) {
			if ( line.startsWith("TASK:") ) {
				line = line.substring(5);
				taskStream.fromStream(line);
				TaskBean task = taskStream.getTaskBean();
				if ( task.getStatusCode() == TaskBean.STATUS_COMPLETED ) {
					if ( task.getResultsCode() == TaskBean.RESULTS_SUCCEEDED ) {
						successful = true;
						payload = new StringBuffer(task.getPayload());
					}
					displayResults(task.getResultsMessage());
					break;
				} else {
					if ( statusTextArea.getText().trim().length() > 0 )
						statusTextArea.append("\n");
					statusTextArea.append(task.getStatusMessage());
					statusTextArea.setCaretPosition(statusTextArea.getDocument().getLength());
					progressBar.setValue(task.getPercentDone());
					previousTask = task;
				}
			} else {
				displayResults(line);
				break;
			}
		}
	}
	
	class DoEventQueueTask implements Runnable {
	    public void run() {
	    	doEventQueueTask();
	    }
	};
	
	class DoDisplayLater implements Runnable {
	    private String msg = null;
	    
	    public DoDisplayLater(String msg) {
	    	this.msg = msg;
		}
	    
	    public void run() {
	    	if ( msg != null )
	    		displayResults(msg);
	    }
	};
	
	private void displayLater(String msg) {
		DoDisplayLater doDisplayLater = new DoDisplayLater(msg);
		EventQueue.invokeLater(doDisplayLater);
	}
	
	private synchronized void displayResults(String msg) {
		if ( resultsDialogShown )
			return;
		timer.cancel();
		resultsDialogShown = true;
		try {
			if (br != null) {
				br.close();
				br = null;
			}
			if ( huc != null ) {
				huc.disconnect();
				huc = null;
			}
		} catch (Exception e) {
			// IGNORE
		}
		setVisible(false);
		results = msg;
		if ( showResultsDialog ) {
			// ENH959 - use CscResultsDialog
			CscResultsDialog resultsDlg = new CscResultsDialog(operation + " Result(s)",
					msg, statusTextArea.getText(), parent);
			Point center = modalFrame.getLocation();
			Dimension parentSize = modalFrame.getSize();
			center.x = center.x + (parentSize.width / 2);
			center.y = center.y + (parentSize.height / 2);
			Dimension size = resultsDlg.getPreferredSize();
			if ( size.width > 600 )
				size.width = 600;
			if ( size.height > 400 )
				size.height = 400;
			resultsDlg.setBounds(center.x - (size.width/2),
					center.y - (size.height/2), size.width, size.height);
			resultsDlg.show();
		}
		close();
	}
		
	public boolean isSuccessful() {
		return successful;
	}
	
	public String getResults() {
		return results;
	}
	
	public void setShowResultsDialog(boolean show) {
		showResultsDialog = show;
	}
	
	public StringBuffer getPayload() {
		return payload;
	}
}