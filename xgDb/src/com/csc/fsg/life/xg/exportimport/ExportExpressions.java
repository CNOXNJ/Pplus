/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.exportimport;

import static com.csc.fsg.life.common.Constants.LIST_FILENAME;
import static com.csc.fsg.life.common.Constants.TRANSF_EXTN;
import static com.csc.fsg.life.common.Constants.TRANSL_EXTN;
import static com.csc.fsg.life.common.Constants.TRANSF_LIST_EXTN;
import static com.csc.fsg.life.common.Constants.TRANSL_LIST_EXTN;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;

/**
 * The Class ExportExpressions.
 */
public class ExportExpressions {

	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	static final String CLASSES_CACHE = "Cache" + File.separator + "Classes";
	static final String EXPRESSIONS_DIR = "Expressions" + File.separator + "Rules";
	static final String TRF_EXPRESSIONS_DIR = "Expressions" + File.separator + "Transformations";
	static final String TRL_EXPRESSIONS_DIR = "Expressions" + File.separator + "Translations";

	private Export export;
	private ExportTranslations translations;

	/**
	 * Creates an instance of ExportExpressions.
	 * 
	 * @param export the export
	 */
	public ExportExpressions(Export export) {

		this.export = export;
	}

	/**
	 * Exports rules and functions to ZIP file.
	 * 
	 * @param outputDoc the output doc
	 * @param root the root
	 * @throws Exception
	 */
	public void exportRuleNFuncs(Element root, Document outputDoc) throws Exception {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleListDoc = builder.newDocument();
		Element listRoot = ruleListDoc.createElement(BaseTableObject.ELM_RULE_FUNCTIONS);
		ruleListDoc.appendChild(listRoot);
		Element ruleSubRoot = ruleListDoc.createElement(BaseTableObject.ELM_RULES);
		listRoot.appendChild(ruleSubRoot);
		Element funcSubRoot = ruleListDoc.createElement(BaseTableObject.ELM_FUNCTIONS);
		listRoot.appendChild(funcSubRoot);

		// Collect all the rule/function names to export.
		Set<String> ruleNames = new HashSet<String>();
		NodeList nl = root.getElementsByTagName(RuleFunction.ELM_RULE);
		int len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element e = (Element) nl.item(i);
			Node importNode = ruleListDoc.importNode(e, true);
			ruleSubRoot.appendChild(importNode);
			ruleNames.add(e.getAttribute(BaseTableObject.ATTR_LABEL));
		}
		nl = root.getElementsByTagName(RuleFunction.ELM_FUNCTION);
		len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element e = (Element) nl.item(i);
			// Some old functions have empty value for ruleLevel, set it to 'L'
			e.setAttribute(BaseTableObject.ATTR_RULE_LEVEL, "L");
			Node importNode = ruleListDoc.importNode(e, true);
			funcSubRoot.appendChild(importNode);
			ruleNames.add(e.getAttribute(BaseTableObject.ATTR_LABEL));
		}

		export.reportOut("***Following RULES/FUNCTIONS have been added to export xml.***");
		
		for (String ruleOrFunc : ruleNames) {
		
			String ruleNFuncFile = export.getEnv().getSrcFunctionsDir() + ruleOrFunc + ".class";
			String expressionFile = export.getEnv().getRuleExpressionsDir() + ruleOrFunc + ".xml";
			Document exprDoc = builder.parse(expressionFile);
			Node exprNode = exprDoc.getElementsByTagName(BaseTableObject.ELM_EXPRESSION).item(0);
			StringBuffer nodeAsStr = new StringBuffer();
			XmlWriter writer = new XmlWriter(exprDoc);
			writer.printDOM(exprNode, nodeAsStr);
			try {
				export.addToZip(ruleNFuncFile, CLASSES_CACHE);
				export.addToZip(expressionFile, EXPRESSIONS_DIR);
				export.reportOut(ruleOrFunc);
			} catch (IOException e1) {
				export.errorOut("Error exporting rule/function " + ruleOrFunc, e1);
			}
		}
		export.reportOut("");
		exportServiceRules(root, outputDoc, ruleListDoc);
		exportTransformations();
		exportTranslations();		
	}

	/**
	 * Exports all service rules.
	 * 
	 * @param root the root
	 * @param doc the doc
	 * @param ruleListDoc
	 * 
	 * @throws XGException the XG exception
	 */
	private void exportServiceRules(Element root, Document doc, Document ruleListDoc)
			throws XGException {

		try {
			Element servRuleSubRoot = ruleListDoc.createElement(BaseTableObject.ELM_SERVICE_RULES);
			ruleListDoc.getDocumentElement().appendChild(servRuleSubRoot);

			List<RuleFunction> models = RulesUtil.getInstance(export.getEnv().getEnvKey()).getServiceRules();
			
			export.reportOut("***Following SERVICE RULES have been added to export xml.***");
			for (RuleFunction model : models) {

				Element servRuleElement = model.toXMLElement(ruleListDoc);
				servRuleSubRoot.appendChild(servRuleElement);
				String handlerClass = model.getHandlerClassName();
				String ruleNFuncFile = export.getEnv().getSrcFunctionsDir() + handlerClass + ".class";
				String expressionFile = export.getEnv().getRuleExpressionsDir() + handlerClass + ".xml";
				try {
					export.addToZip(ruleNFuncFile, CLASSES_CACHE);
					export.addToZip(expressionFile, EXPRESSIONS_DIR);
					export.reportOut(handlerClass);
				} catch (IOException e1) {
					export.errorOut("Error exporting service rule " + handlerClass, e1);
				}
			}
			XmlWriter writer = new XmlWriter(ruleListDoc);
			String listString = writer.outputString();
			export.getZipUtils().addEntry(LIST_FILENAME + ".rules", listString, EXPRESSIONS_DIR);

		} catch (Exception e) {
			log.error("", e);
			throw new XGException("Unable to export service rules : " + e.toString());
		}
	}

	/**
	 * Exports all base transformations and the list file.
	 * 
	 * @throws XGException the XG exception
	 */
	private void exportTransformations() throws XGException {
		try {
			FunctionsUtil utilInstance = FunctionsUtil.getInstance(export.envKey);
			List<String> transformations = utilInstance.getComplexTransformationNames();
			for (Iterator<String> it = transformations.iterator(); it.hasNext();) {
				String trfName = it.next();
				String funcFile = export.getEnv().getSrcFunctionsDir() + trfName + ".class";
				String trfFile = export.getEnv().getTransformationsDir() + trfName + TRANSF_EXTN;
				try {
					export.addToZip(funcFile, CLASSES_CACHE);
					export.addToZip(trfFile, TRF_EXPRESSIONS_DIR);
				} catch (IOException e1) {
					export.errorOut("Error exporting transformation " + trfFile, e1);
				}
			}
			export.addToZip(export.getEnv().getTransformationsDir() + LIST_FILENAME + TRANSF_LIST_EXTN, TRF_EXPRESSIONS_DIR);
		} catch (Exception e) {
			log.error("", e);
			throw new XGException("Unable to read transformation : " + e.toString());
		}
	}
	
	/**
	 * Exports all base translations and the list file.
	 * 
	 * @throws XGException the XG exception
	 */
	private void exportTranslations() throws XGException {

		try {
			FunctionsUtil functionsUtil = FunctionsUtil.getInstance(export.getEnv().getEnvKey());
			Map<String, List<String>> translations = functionsUtil.getAllVariations();
			for (Iterator<String> it = translations.keySet().iterator(); it.hasNext();) {
				String trfFile = export.getEnv().getTranslationsDir() + it.next() + TRANSL_EXTN;
				try {
					export.addToZip(trfFile, TRL_EXPRESSIONS_DIR);
				} catch (IOException e1) {
					export.errorOut("Error exporting transformation " + trfFile, e1);
				}
			}
			
			for (Iterator<List<String>> it = translations.values().iterator(); it.hasNext();) {
				List<String> functions = it.next();
				for (Iterator<String> innerIt = functions.iterator(); innerIt.hasNext();) {
					String funcFile = export.getEnv().getSrcFunctionsDir() + innerIt.next() + ".class";
					try {
						export.addToZip(funcFile, CLASSES_CACHE);
					} catch (IOException e1) {
						export.errorOut("Error exporting translation " + funcFile, e1);
					}
				}
			}
			export.addToZip(export.getEnv().getTranslationsDir() + LIST_FILENAME + TRANSL_LIST_EXTN, TRL_EXPRESSIONS_DIR);
			
		} catch (Exception e) {
			log.error("", e);
			throw new XGException("Unable to read translation : " + e.toString());
		}
	}
}
