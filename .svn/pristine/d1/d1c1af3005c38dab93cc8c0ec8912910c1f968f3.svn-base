package com.csc.fsg.life.xg.servlet.translation;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.common.CommonHelper;

public class VariationInfo {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private String envKey;

	public VariationInfo(String envKey) {
		this.envKey = envKey;
	}

	public List<String> getOnlyNames(List<List<Primitive>> allPrimitives) {
		List<String> names = new ArrayList<String>();

		List<Primitive> trs = allPrimitives.get(0);
		List<Primitive> trx = allPrimitives.get(1);

		for (int i = 0; i < trs.size(); i++) {
			Primitive func = trs.get(i);
			names.add(func.getLabel());
		}
		for (int j = 0; j < trx.size(); j++) {
			Primitive func = trx.get(j);
			names.add(func.getLabel());
		}
		return names;
	}

	/**
	 * getAllFunctions returns a list of Translation & Transformation Functions
	 * as Primitives with no child nodes
	 * 
	 * @return List
	 */
	public List<Object> getAllFunctions() throws Exception {
		CommonHelper helper = new CommonHelper(envKey);
		return helper.getFunctionLists();
	}

	/**
	 * getAllFunctionNames returns a list of Translation Function names as
	 * Strings
	 * 
	 * @return List
	 */
	public List<String> getAllTranslationNames() throws Exception {
		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		return utilInstance.getTranslationNames();
	}

	public List<String> getAllVariationNames() throws Exception {
		CommonHelper helper = new CommonHelper(envKey);
		return helper.getVariationNames();
	}

	/**
	 * getTranslationFunction returns the primitive object representing the
	 * translation function with all applicable child nodes
	 * 
	 * @param String functionName
	 * @return Primitive
	 */
	public Primitive getTranslationFunction(String functionName) throws Exception {
		TranslationHelper helper = new TranslationHelper(envKey);
		return helper.getPrimitiveFunction(functionName);
	}

	/**
	 * Get the list of existing rules or functions.
	 * 
	 * @param rule True for list of rules, false for list of functions.
	 */
	public List<String> getExistingRuleFunctions(boolean rule) throws Exception {
		RulesUtil utilInstance = RulesUtil.getInstance(envKey);
		List<String> coll = rule ? utilInstance.getRuleLabelsList() : utilInstance.getFunctionLabelsList();
		return coll;
	}

	public static void main(String argv[]) throws Exception {
		ClassLoader loader = CommonHelper.class.getClassLoader();
		EnvironmentInitializer.init(loader);

		VariationInfo helper = new VariationInfo("DB2");
		List<String> functions = helper.getExistingRuleFunctions(false);
		log.info("Functions: " + functions.size());
		long total = 0;
		for (int i = 0; i < 5; i++) {
			String nextRF = functions.get(i);
			long start = System.currentTimeMillis();
			RuleFunction rf = RulesUtil.getInstance(helper.envKey).getFullRuleFunction(nextRF);
			log.info(rf);
			long end = System.currentTimeMillis();
			total += (end - start);
		}
		double ts = total / 1000.0;
		log.info("Func fetch (" + 20 + ") " + ts + " Avg: " + (ts / 20));

		String nextRF = "AdvanceIndYesrule";
		RuleFunction rf = RulesUtil.getInstance(helper.envKey).getFullRuleFunction(nextRF);
		log.info(rf);
		/*
		 * List rules = helper.getExistingRuleFunctions(true);
		 * System.out.println("Rules: " + rules.size()); for(int i = 0; i < 5; i
		 * ++) { String nextRF = (String)rules.get(i); RuleFunction rf =
		 * helper.getRuleFunction(nextRF, true); }
		 */

		System.exit(0);
	}

}
