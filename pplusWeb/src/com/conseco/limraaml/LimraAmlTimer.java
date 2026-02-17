package com.conseco.limraaml;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class LimraAmlTimer extends TimerTask {
	private static boolean timerSet = false;

	public static void setTimer() {
		if (LimraAml.LOCAL_RUN) {
			//LimraAmlTimer.timerSet = true;
		}
		if (!LimraAmlTimer.timerSet()) {
			LimraAmlTimer.startTimer();
			Timer timer = new Timer();
			TimerTask task = new LimraAmlTimer();
			int timeAmount = 900000;
			if (LimraAml.LOCAL_RUN) {
				timeAmount = 90000;  // .15 minutues instead
			}
			timer.scheduleAtFixedRate(task, timeAmount, timeAmount); // wait 15 minutes and then run every 15 minutes
			System.out.println("LimraAml scheduled");
		}
	}

	public void run() {
		System.out.println("LimraAml starting: " + (new Date()).toString() + ".");
		LimraAml.mainProcess();
	}

	public synchronized static boolean timerSet() {
		return LimraAmlTimer.timerSet;
	}

	private synchronized static void startTimer() {
		LimraAmlTimer.timerSet = true;
	}
}
