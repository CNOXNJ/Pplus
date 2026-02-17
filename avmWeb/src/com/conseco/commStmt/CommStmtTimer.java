package com.conseco.commStmt;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class CommStmtTimer extends TimerTask {
	private static boolean timerSet = false;

	public static void setTimer() {
		if (CommStmt.LOCAL_RUN) {
			//CommStmtTimer.timerSet = true;
			CommStmtTimer.timerSet = false;
		}
		if (!CommStmtTimer.timerSet()) {
			CommStmtTimer.startTimer();
			Timer timer = new Timer();
			TimerTask task = new CommStmtTimer();
			int timeAmount = 900000;
			if (!CommStmt.LOCAL_RUN) {
				timeAmount = 9000;  // .15 minutues instead
			}
			timer.scheduleAtFixedRate(task, timeAmount, timeAmount); // wait 15 minutes and then run every 15 minutes
			System.out.println("CommStmt scheduled");
		}
	}

	public void run() {
		System.out.println("CommStmt starting: " + (new Date()).toString() + ".");
		CommStmt.mainProcess();
	}

	public synchronized static boolean timerSet() {
		return CommStmtTimer.timerSet;
	}

	private synchronized static void startTimer() {
		CommStmtTimer.timerSet = true;
	}
}
