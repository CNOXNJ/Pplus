package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public final class RulesUtil {
    private String envKey = null;
    private static Hashtable<String, RulesUtil> utilsHash = new Hashtable<String, RulesUtil>();

    private RulesUtil(String envKey) {
        this.envKey = envKey;
    }

    public static RulesUtil getInstance(String envKey) {
    	RulesUtil ruleUtil = utilsHash.get(envKey);
        if (ruleUtil == null) {
            ruleUtil = new RulesUtil(envKey);
            utilsHash.put(envKey, ruleUtil);
        }
        return ruleUtil;
    }
    
	public Element getFullRuleFunctionElement(String label) throws ParserConfigurationException, SAXException, IOException{
		String rulesDir = EnvironmentInitializer.getInstance(envKey).getRuleExpressionsDir();
		File ruleFile = new File(rulesDir, label+".xml");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleDoc = builder.parse(ruleFile);
		return ruleDoc.getDocumentElement();
	}

	public List<RuleFunction> getServiceRules() throws SAXException, IOException, ParserConfigurationException {
		String rulesDir = EnvironmentInitializer.getInstance(envKey).getRuleExpressionsDir();
		File ruleFile = new File(rulesDir, "list.rules");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleDoc = builder.parse(ruleFile);
		Element root = ruleDoc.getDocumentElement();

		Element servRoot = (Element)root.getElementsByTagName("serviceRules").item(0);
		NodeList servRules = servRoot.getElementsByTagName("rule");
		List<RuleFunction> list = new ArrayList<RuleFunction>();
		for (int i = 0; i < servRules.getLength(); i++) {
			Element ruleElem = (Element) servRules.item(i);
			String ruleClass = ruleElem.getAttribute("handlerClass");
			Element ruleFunctionElement = getFullRuleFunctionElement(ruleClass);
			RuleFunction ruleObj = RuleFunction.buildFromXMLElement(ruleFunctionElement,true);
			list.add(ruleObj);
		}
		return list;
	}

	private Element getRuleListRoot() throws SAXException,ParserConfigurationException, IOException {
		String rulesDir = EnvironmentInitializer.getInstance(envKey).getRuleExpressionsDir();
		File ruleFile = new File(rulesDir, "list.rules");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleDoc = builder.parse(ruleFile);
		Element root = ruleDoc.getDocumentElement();
		return root;
	}
	public List<RuleFunction> getAllRulesAndFunctions(boolean withExpression) throws SAXException, IOException, ParserConfigurationException {
		Element root = getRuleListRoot();
		List<RuleFunction> list = new ArrayList<RuleFunction>();
		list.addAll(getAllRules(root,withExpression));
		list.addAll(getAllFunctions(root,withExpression));
		return list;
	}
	private List<RuleFunction> getAllRules(Element listRoot,boolean withExpression) throws ParserConfigurationException, SAXException, IOException{
		NodeList servRules = listRoot.getElementsByTagName("rule");
		List<RuleFunction> list = new ArrayList<RuleFunction>();
		for (int i = 0; i < servRules.getLength(); i++) {
			Element ruleFunctionElement = (Element) servRules.item(i);
			String ruleClass = ruleFunctionElement.getAttribute("handlerClass");
			if( withExpression )
				ruleFunctionElement = getFullRuleFunctionElement(ruleClass);
			RuleFunction ruleObj = RuleFunction.buildFromXMLElement(ruleFunctionElement,withExpression);
			list.add(ruleObj);
		}
		return list;
	}
	private List<RuleFunction> getAllFunctions(Element listRoot,boolean withExpression) throws ParserConfigurationException, SAXException, IOException{
		NodeList servRules = listRoot.getElementsByTagName("function");
		List<RuleFunction> list = new ArrayList<RuleFunction>();
		for (int i = 0; i < servRules.getLength(); i++) {
			Element ruleFunctionElement = (Element) servRules.item(i);
			String ruleClass = ruleFunctionElement.getAttribute("handlerClass");
			if( withExpression )
				ruleFunctionElement = getFullRuleFunctionElement(ruleClass);
			RuleFunction ruleObj = RuleFunction.buildFromXMLElement(ruleFunctionElement,withExpression);
			list.add(ruleObj);
		}
		return list;
	}
	public List<RuleFunction> getRuleFunctions(List<String> labelList) throws ParserConfigurationException, SAXException, IOException {

		Iterator<String> iter = labelList.iterator();
		List<RuleFunction> list = new ArrayList<RuleFunction>();
		while (iter.hasNext()) {
			String handlerClass = iter.next();
			Element ruleElem = getFullRuleFunctionElement(handlerClass);
			RuleFunction rf = RuleFunction.buildFromXMLElement(ruleElem,true);
			list.add(rf);
		}
		return list;
	}

	public synchronized void updateRuleList(RuleFunction ruleModel, boolean saveExpression) throws ParserConfigurationException, SAXException, IOException {
		String rulesDir = EnvironmentInitializer.getInstance(envKey).getRuleExpressionsDir();
		File ruleFile = new File(rulesDir, "list.rules");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleDoc = builder.parse(ruleFile);
		Element root = ruleDoc.getDocumentElement();		
		Element servRoot = null;
		if( ruleModel.getRuleLevel().equals("W") )
			servRoot = (Element)root.getElementsByTagName("serviceRules").item(0);
		else if( ruleModel.getRuleLevel().equals("E") )
			servRoot = (Element)root.getElementsByTagName("errorRules").item(0);
		else if( ruleModel.getType().equals("F") )
			servRoot = (Element)root.getElementsByTagName("functions").item(0);
		else servRoot = (Element)root.getElementsByTagName("rules").item(0);		
		boolean docUpdated = update(ruleModel, ruleDoc, servRoot);
		if( docUpdated ){
			XmlWriter writer = new XmlWriter(ruleDoc);
			FileUtil.writeFile(ruleFile, writer.outputString(), false);
		}
			
		if(saveExpression)
			saveRuleExpression(ruleModel);
	}
	public void saveRuleExpression(RuleFunction ruleFunction) throws ParserConfigurationException, IOException {
		String ruleExpDir = EnvironmentInitializer.getInstance(envKey).getRuleExpressionsDir();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document expressionDOM = builder.newDocument();
		
		Element rfElement = ruleFunction.toXMLElement(expressionDOM, true);
		expressionDOM.appendChild(rfElement);

		File rfFile = new File(ruleExpDir, ruleFunction.getHandlerClassName() + ".xml");
		XmlWriter writer = new XmlWriter(expressionDOM);
		FileUtil.writeFile(rfFile, writer.outputString(), false);
	}
	
	private boolean update(RuleFunction ruleModel,Document ruleListDoc, Element ruleSubRoot ){
		String ruleFuncTag = (ruleModel.getType().equals("R")) ? "rule" : "function"; 
		NodeList ruleFuncs = ruleSubRoot.getElementsByTagName(ruleFuncTag); 
		boolean foundMatch = false;
		for (int i = 0; i < ruleFuncs.getLength(); i++) {
			Element ruleElem = (Element) ruleFuncs.item(i);
			String ruleClass = ruleElem.getAttribute("handlerClass");
			if( ruleClass.equals(ruleModel.getHandlerClassName())){
				// ALREADY EXISTS
				foundMatch = true;
				break;
			}
		}
		if( !foundMatch ){
			Element ruleFunctionElement = ruleModel.toXMLElement(ruleListDoc,false);
			ruleSubRoot.appendChild(ruleFunctionElement);
			return true;
		}
		return false;
	}
	
	public RuleFunction getFullRuleFunction(String label) throws ParserConfigurationException, SAXException, IOException {
		Element fullRuleFunctionElement = getFullRuleFunctionElement(label);
		RuleFunction ruleFunction = RuleFunction.buildFromXMLElement(fullRuleFunctionElement, true);
		return ruleFunction;		
	}

	public List<String> getRuleLabelsList() throws ParserConfigurationException, SAXException, IOException {
		return getLabelsList(getAllRules(getRuleListRoot(), false));
	}

	public List<String> getFunctionLabelsList() throws ParserConfigurationException, SAXException, IOException {
		return getLabelsList(getAllFunctions(getRuleListRoot(), false));
	}

	private List<String> getLabelsList(List<RuleFunction> rulesNfunctions) {
		List<String> retList = new ArrayList<String>();
		Iterator<RuleFunction> iterator = rulesNfunctions.iterator();
		while (iterator.hasNext()) {
			RuleFunction ruleFunction = iterator.next();
			retList.add(ruleFunction.getName());
		}
		return retList;		
	}
	public List<String> getAllLabelsList() throws ParserConfigurationException, SAXException, IOException {
		List<String> retList = getRuleLabelsList();
		retList.addAll(getFunctionLabelsList());
		return retList;		
	}
}
