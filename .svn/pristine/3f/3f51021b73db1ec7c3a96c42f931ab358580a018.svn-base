package com.csc.fsg.life.pw.web.utils;
/* Modifications: ENH761 */
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0091 */

/**
 * @author cerickse
 * 
 * UniqueSubsetGenerator
 * 
 * This UniqueSubsetGenerator class generates a unique 16 character subset name.
 * It keeps an internal list of subsets names used since it's instantiation.
 * Therefore, if it is to be used in an iterative process, it should be
 * instantiated high enough up in the process to take advantage of the internal
 * list. The internal list is not cleared at any time, therefore it is expected
 * that the consuming class will discard this instance when processing is
 * complete.
 */
public class UniqueSubsetGenerator {
	private static Log _log = PWServerLogManager
			.getLog(UniqueSubsetGenerator.class.getPackage().getName());

	private ArrayList<String> common = new ArrayList<String>();
	
	private String prefix = null;
	
	public UniqueSubsetGenerator(){
	}
	
	public UniqueSubsetGenerator(String prefix){
		this.prefix = prefix;
	}
	 
/**
 * Method getUniqueSubset generates a unique subset given a passed node id (usually table id).
 * @param nodeId
 * @return
 */
	HashMap<String, Integer> checkDpl = new HashMap<String, Integer>();
	public String getUniqueSubset(String nodeId) {
		String newSubset = null;
		if (prefix!=null && prefix.trim().length()>0){
			if (checkDpl.containsKey(nodeId.trim())){
				int count = checkDpl.get(nodeId.trim()).intValue()+1;
				checkDpl.put(nodeId.trim(), new Integer(count));
				String temp = "000"+count;
				return prefix+temp.substring(temp.length()-3);
			}else{
				checkDpl.put(nodeId.trim(), new Integer(1));
				return prefix+"001";
			}
		}
		else{
			newSubset = System.currentTimeMillis() + nodeId;
			return check(newSubset, nodeId);
		}
	}

	private String check(String newSubset, String nodeId) {
		//System.out.println("SubsetGenerator: Trying " + newSubset);
		_log.debug("SubsetGenerator: Trying " + newSubset);
		if (!common.contains(newSubset)) {
			common.add(newSubset);
		} else {
			long systemPlus1 = System.currentTimeMillis() + 1;
			newSubset = check(systemPlus1 + nodeId, nodeId);
		}
		return newSubset;
	}

/*	public static void main(String[] args) {
		UniqueSubsetGenerator usg = new UniqueSubsetGenerator();
		String generatedName = usg.getUniqueSubset("A19");
		generatedName = usg.getUniqueSubset("A19");
		generatedName = usg.getUniqueSubset("A19");
		generatedName = usg.getUniqueSubset("A19");
		generatedName = usg.getUniqueSubset("A19");
		generatedName = usg.getUniqueSubset("A19");
	}
	*/
}