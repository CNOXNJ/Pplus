/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * @author mgandham
 */
public class Dumper {
	
	private Dumper() {

	}

	public static void dumpHashMap(Map<String, Object> hashMap) {
		
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

		Set<Entry<String, Object>> entries = hashMap.entrySet();
		for (Entry<String, Object> entry : entries) {
			log.info(entry.getKey() + " = " + entry.getValue());
		}
	}
}
