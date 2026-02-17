/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class StopWatch {

	private transient static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private static final Map<String, Calendar> startTime = new Hashtable<String, Calendar>();

	public static void start(String id) {
		startTime.put(id, Calendar.getInstance());
	}

	public static long stop(String id) {
		return Calendar.getInstance().getTime().getTime()
				- startTime.remove(id).getTime().getTime();
	}

	// Example of use :
	public static void main(String[] args) {
		
		// Start a global stopwatch
		final String GLOBAL = "GLOBAL";
		StopWatch.start(GLOBAL);

		// evaluate time used by task 1
		final String TASK1 = "TASK1";
		StopWatch.start(TASK1);
		executeTask1();
		log.info("Time elapsed for task 1 : " + StopWatch.stop(TASK1) + "ms");

		// evaluate time used by task 2
		final String TASK2 = "TASK2";
		StopWatch.start(TASK2);
		executeTask2();
		log.info("Time elapsed for task 2 : " + StopWatch.stop(TASK2) + "ms");

		// Display time elapsed for full processing
		log.info("Total processing time : " + StopWatch.stop(GLOBAL) + "ms");
	}

	private static void executeTask2() {
		try {
			Thread.sleep(1500);
		} catch (InterruptedException e) {
			log.error("", e);
		}
	}

	private static void executeTask1() {
		try {
			Thread.sleep(2500);
		} catch (InterruptedException e) {
			log.error("", e);
		}
	}
}
