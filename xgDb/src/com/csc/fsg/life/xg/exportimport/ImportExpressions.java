package com.csc.fsg.life.xg.exportimport;

import java.io.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;

/**
 * The Class ImportExpressions.
 */
public class ImportExpressions {

	private static final String NO_RULE = "NO RULE";
	private Import imprt;

	/**
	 * Creates a new instance of MapImport.
	 * 
	 * @param imprt the imprt
	 */
	public ImportExpressions(Import imprt) {

		this.imprt = imprt;
	}

	/**
	 * Imports rules and functions info to database.
	 * 
	 * @param root Root of the Importable Maps XML file
	 * 
	 * @throws XGException the XG exception
	 * @throws IOException
	 * @throws SAXException
	 * @throws ParserConfigurationException
	 */
	public void importRulesNFuncs(String extractDir) throws XGException, SAXException, IOException, ParserConfigurationException {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleListDoc = builder.parse(extractDir + File.separator + ExportExpressions.EXPRESSIONS_DIR + File.separator
				+ Constants.LIST_FILENAME + ".rules");

		NodeList ruleElems = ruleListDoc.getElementsByTagName(RuleFunction.ELM_RULE);
		for (int i = 0, size = ruleElems.getLength(); i < size; i++) {
			Element rE = (Element) ruleElems.item(i);
			String name = rE.getAttribute(RuleFunction.ATTR_HANDLER_CLASS);
			boolean goodImport = importRule(name, rE);
			if (goodImport) {
				imprt.reportOut("Rule " + name + " imported.");
			} else {
				imprt.errorOut("Rule " + name + " is a duplicate on the database.", null);
			}
		}
		NodeList functionElems = ruleListDoc.getElementsByTagName(RuleFunction.ELM_FUNCTION);
		for (int i = 0, size = functionElems.getLength(); i < size; i++) {
			Element fE = (Element) functionElems.item(i);
			String name = fE.getAttribute(RuleFunction.ATTR_HANDLER_CLASS);
			boolean goodImport = importRule(name, fE);
			if (goodImport) {
				imprt.reportOut("function " + name + " imported.");
			} else {
				imprt.errorOut("function " + name + " is a duplicate on the database.", null);
			}
		}
		imprt.reportOut(" ");
	}

	/**
	 * Imports a rule or a function.
	 * 
	 * @param rule the rule
	 * @param name the name
	 * 
	 * @return true, if import rule
	 * 
	 * @throws XGException the XG exception
	 */
	private boolean importRule(String name, Element rule) throws XGException {

		try {
			RulesUtil utilInstance = RulesUtil.getInstance(imprt.getEnv().getEnvKey());
			RuleFunction ruleModel = new RuleFunction();
			ruleModel.setName(rule.getAttribute(RuleFunction.ATTR_LABEL));
			ruleModel.setHandlerClassName(rule.getAttribute(RuleFunction.ATTR_HANDLER_CLASS));
			ruleModel.setType(rule.getAttribute(RuleFunction.ATTR_TYPE));
			ruleModel.setRuleLevel(rule.getAttribute(RuleFunction.ATTR_RULE_LEVEL));
			ruleModel.setIsComplex(rule.getAttribute(RuleFunction.ATTR_IS_COMPLEX).equals("C"));
			ruleModel.setDescription(rule.getAttribute("description"));
			if (!name.equals(NO_RULE)) {
				ruleModel.setExpression(imprt.buildExpression(rule));
				utilInstance.updateRuleList(ruleModel, false);
			}
			return true;
		} catch (Exception ex) {
			throw new XGException("Unable to write rule/function " + name + " to the database: " + ex.toString());
		}
	}

	/**
	 * Copies rules and functions to rulesNfunctions folder.
	 * 
	 * @param archiveName the archive name
	 * @param extractDir the extract dir
	 * 
	 * @throws XGException the XG exception
	 */
	public void copyRulesNFuncs(String extractDir, String archiveName) throws XGException {

		File extrRfDir = new File(extractDir + File.separator + ExportExpressions.CLASSES_CACHE);
		if (!extrRfDir.exists()) {
			imprt.errorOut("RulesNFunctions directory does not exist.", null);
			return;
		}
		File[] rfs = extrRfDir.listFiles();
		File rfBackupDir = new File(imprt.getEnv().getSrcFunctionsDir() + archiveName);
		// if backup folder already exists, create another one by adding 1 to it
		while (rfBackupDir.exists()) {
			rfBackupDir = new File(rfBackupDir.getAbsolutePath() + "1");
		}
		for (File rfFile : rfs) {
			
			// check if rule/function exists in rulesNfunctions folder, if so
			// take a back up
			File existingRf = new File(imprt.getEnv().getSrcFunctionsDir() + rfFile.getName());
			if (existingRf.exists()) {
				// Copy the file to back up folder
				FileUtil.moveTo(existingRf, rfBackupDir);
				imprt.reportOut(existingRf + " is moved to back up dir " + rfBackupDir);
			}
			FileUtil.copyTo(rfFile, imprt.getEnv().getSrcFunctionsDir());
			imprt.reportOut(rfFile + " is copied to " + imprt.getEnv().getSrcFunctionsDir());
		}
		imprt.reportOut(" ");
	}

	public void copyExpressions(String extractDir, String archiveName) throws XGException {

		File extrRfDir = new File(extractDir + File.separator + ExportExpressions.EXPRESSIONS_DIR);
		if (!extrRfDir.exists()) {
			imprt.errorOut("Expressions directory does not exist.", null);
			return;
		}
		File[] rfs = extrRfDir.listFiles();
		String ruleExpressionsDir = imprt.getEnv().getRuleExpressionsDir();
		File rfBackupDir = new File(ruleExpressionsDir + archiveName);
		// if backup folder already exists, create another one by adding 1 to it
		while (rfBackupDir.exists()) {
			rfBackupDir = new File(rfBackupDir.getAbsolutePath() + "1");
		}
		boolean listExists = new File(ruleExpressionsDir, "list.rules").exists();
		
		for (File rfFile : rfs) {

			// check if rule/function exists in rulesNfunctions folder, if so
			// take a back up
			File existingRf = new File(ruleExpressionsDir + rfFile.getName());
			boolean isListFile = rfFile.getName().endsWith("list.rules");
			if (existingRf.exists()) {
				if (isListFile)
					FileUtil.copyTo(existingRf, rfBackupDir);
				// move the file to back up folder
				else
					FileUtil.moveTo(existingRf, rfBackupDir);
				imprt.reportOut(existingRf + " is moved to back up dir " + rfBackupDir);
			}
			if ((isListFile && !listExists) || (!isListFile))
				FileUtil.copyTo(rfFile, ruleExpressionsDir);
			imprt.reportOut(rfFile + " is copied to " + ruleExpressionsDir);
		}
		imprt.reportOut(" ");
	}

	/**
	 * 
	 * @param extractDir location where the ZIP is extracted
	 * 
	 * @throws XGException the XG exception
	 * @throws IOException
	 * @throws SAXException
	 * @throws ParserConfigurationException
	 */
	public void importTransformations(String extractDir) throws XGException, SAXException, IOException,
			ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		String trfListFile = File.separator + ExportExpressions.TRF_EXPRESSIONS_DIR + File.separator + Constants.LIST_FILENAME
				+ Constants.TRANSF_LIST_EXTN;

		Document trfListDoc = builder.parse(extractDir + trfListFile);

		NodeList trfElems = trfListDoc.getElementsByTagName(Primitive.ELM_TRANSFORMATION);
		int len = trfElems.getLength();
		for (int i = 0; i < len; i++) {
			Element elem = (Element) trfElems.item(i);
			Primitive trfPrimitive = Primitive.buildFromXMLElement(elem, false);
			boolean goodImport = importTransformation(trfPrimitive);
			if (goodImport) {
				imprt.reportOut("Transformation " + trfPrimitive.getHandlerClassPath() + " imported.");
			} else {
				imprt
						.errorOut("Transformation " + trfPrimitive.getHandlerClassPath() + " is a duplicate in the list file.",
								null);
			}
		}
		imprt.reportOut(" ");
	}

	public void importTranslations(String extractDir) throws XGException, SAXException, IOException, ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		String trlListFile = File.separator + ExportExpressions.TRL_EXPRESSIONS_DIR + File.separator + Constants.LIST_FILENAME
				+ Constants.TRANSL_LIST_EXTN;

		Document trlListDoc = builder.parse(extractDir + trlListFile);

		NodeList trlElems = trlListDoc.getElementsByTagName(Primitive.ELM_TRANSLATION);
		int len = trlElems.getLength();
		for (int i = 0; i < len; i++) {
			Element elem = (Element) trlElems.item(i);
			Primitive trlPrimitive = Primitive.buildFromXMLElement(elem, false);
			boolean goodImport = importTranslation(trlPrimitive);
			if (goodImport) {
				imprt.reportOut("Translation " + trlPrimitive.getHandlerClassPath() + " imported.");
			} else {
				imprt.errorOut("Translation " + trlPrimitive.getHandlerClassPath() + " is a duplicate in the list file.", null);
			}
		}
		imprt.reportOut(" ");
	}

	/**
	 * Imports transformations and translations.
	 * 
	 * @param name the name
	 * @param trans the trans
	 * 
	 * @return true, if import transf to db
	 * 
	 * @throws XGException the XG exception
	 */
	private boolean importTransformation(Primitive trfPrimitive) throws XGException {
		try {
			FunctionsUtil utilInstance = FunctionsUtil.getInstance(imprt.getEnv().getEnvKey());
			utilInstance.updateTranformation(trfPrimitive, false);
			return true;
		} catch (Exception ex) {
			throw new XGException("Unable to write transformation " + trfPrimitive.getHandlerClassPath() + " to the list file: "
					+ ex.toString());
		}
	}

	private boolean importTranslation(Primitive trlPrimitive) throws XGException {
		try {
			FunctionsUtil utilInstance = FunctionsUtil.getInstance(imprt.getEnv().getEnvKey());
			utilInstance.updateTranslation(trlPrimitive, false);
			return true;
		} catch (Exception ex) {
			throw new XGException("Unable to write translation " + trlPrimitive.getHandlerClassPath() + " to the list file: "
					+ ex.toString());
		}
	}

	public void copyTransformationExpressions(String extractDir, String archiveName) throws XGException {
		File extrTrfDir = new File(extractDir + File.separator + ExportExpressions.TRF_EXPRESSIONS_DIR);
		if (!extrTrfDir.exists()) {
			imprt.errorOut("Expressions directory does not exist.", null);
			return;
		}
		File[] trfs = extrTrfDir.listFiles();
		String trfExpressionsDir = imprt.getEnv().getTransformationsDir();
		File trfBackupDir = new File(trfExpressionsDir + archiveName);
		// if backup folder already exists, create another one by adding 1 to it
		while (trfBackupDir.exists()) {
			trfBackupDir = new File(trfBackupDir.getAbsolutePath() + "1");
		}
		String listFileName = Constants.LIST_FILENAME + Constants.TRANSF_LIST_EXTN;
		boolean listExists = new File(trfExpressionsDir, listFileName).exists();
		
		for (File trfFile : trfs) {

			// check if rule/function exists in rulesNfunctions folder, if so
			// take a back up
			File existingTrf = new File(trfExpressionsDir + trfFile.getName());
			boolean isListFile = trfFile.getName().endsWith(listFileName);
			if (existingTrf.exists()) {
				if (isListFile)
					FileUtil.copyTo(existingTrf, trfBackupDir);
				// move the file to back up folder
				else
					FileUtil.moveTo(existingTrf, trfBackupDir);
				imprt.reportOut(existingTrf + " is moved to back up dir " + trfBackupDir);
			}
			if ((isListFile && !listExists) || (!isListFile))
				FileUtil.copyTo(trfFile, trfExpressionsDir);
			imprt.reportOut(trfFile + " is copied to " + trfExpressionsDir);
		}
		imprt.reportOut(" ");
	}

	public void copyTranslationExpressions(String extractDir, String archiveName) throws XGException {
		File extrTrlDir = new File(extractDir + File.separator + ExportExpressions.TRL_EXPRESSIONS_DIR);
		if (!extrTrlDir.exists()) {
			imprt.errorOut("Expressions directory does not exist.", null);
			return;
		}
		File[] trls = extrTrlDir.listFiles();
		String trlExpressionsDir = imprt.getEnv().getTranslationsDir();
		File trlBackupDir = new File(trlExpressionsDir + archiveName);
		// if backup folder already exists, create another one by adding 1 to it
		while (trlBackupDir.exists()) {
			trlBackupDir = new File(trlBackupDir.getAbsolutePath() + "1");
		}
		String listFileName = Constants.LIST_FILENAME + Constants.TRANSL_LIST_EXTN;
		boolean listExists = new File(trlExpressionsDir, listFileName).exists();
		
		for (File trlFile : trls) {

			// check if rule/function exists in rulesNfunctions folder, if so
			// take a back up
			File existingTrl = new File(trlExpressionsDir + trlFile.getName());
			boolean isListFile = trlFile.getName().endsWith(listFileName);
			if (existingTrl.exists()) {
				if (isListFile)
					FileUtil.copyTo(existingTrl, trlBackupDir);
				// move the file to back up folder
				else
					FileUtil.moveTo(existingTrl, trlBackupDir);
				imprt.reportOut(existingTrl + " is moved to back up dir " + trlBackupDir);
			}
			if ((isListFile && !listExists) || (!isListFile))
				FileUtil.copyTo(trlFile, trlExpressionsDir);
			imprt.reportOut(trlFile + " is copied to " + trlExpressionsDir);
		}
		imprt.reportOut(" ");
	}
}
