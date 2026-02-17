/*
 * Created on Feb 27, 2008
 */
package com.csc.fsg.life.xg.utils.dbm;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.utils.dbm.dao.XGMAPDAO;
import com.csc.fsg.life.xg.utils.dbm.dao.XGRULEDAO;
import com.csc.fsg.life.xg.utils.dbm.model.XGMAPModel;
import com.csc.fsg.life.xg.utils.dbm.model.XGRULEModel;

public class RuleUtil {

	public static final String CLASS_EXT = ".class";
	public static final String RULES_FUNCTIONS = "RulesNFunctions";

	private String envKey = null;

	public RuleUtil(String envKey) {
		this.envKey = envKey;
	}

	/**
	 * Gets the data sources info.
	 * 
	 * @param envKey the env key
	 * 
	 * @return the data sources info
	 * 
	 * @throws Exception the exception
	 */
	public void saveAllRules() throws Exception {

		// Get list of map sources from DB.
		XGRULEDAO dao = new XGRULEDAO(envKey);
		DAOModelCollection<XGRULEModel> mapList = dao.getList();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		EnvironmentInitializer envInstance = EnvironmentInitializer
				.getInstance(envKey);
		String ruleExpDir = envInstance.getRuleExpressionsDir();

		Document rulesDom = builder.newDocument();
		Element rfRoot = rulesDom.createElement("rule-functions");
		Element rulesRoot = rulesDom.createElement("rules");
		Element funcRoot = rulesDom.createElement("functions");
		Element servRuleRoot = rulesDom.createElement("serviceRules");
		Element errRuleRoot = rulesDom.createElement("errorRules");

		for (Iterator<XGRULEModel> itt = mapList.iterator(); itt.hasNext();) {
			XGRULEModel model = itt.next();
			RuleFunction rf = new Rule(model.getId(), model.getLabel(), model
					.getHandlerClass(), model.getExpressClass(), model
					.getType(), model.getRuleLevel(), (model.getComplexInd()
					.equals(RuleFunction.COMPLEX)));

			// to XML
			Document tDom = builder.newDocument();
			try {
				Element rfElement = rf.toXMLElement(tDom, true);
				tDom.appendChild(rfElement);
			} catch (Throwable e) {
				System.err.println(e.getMessage() + " : " + rf);
			}
			// to XML
			String fileExtn = ".xml";
			// if (model.getType().equals("R")) {
			// if (model.getRuleLevel().equals("W"))
			// fileExtn = SERVICE_RULE_EXTN;
			// else if (model.getRuleLevel().equals("E"))
			// fileExtn = ERROR_RULE_EXTN;
			// else
			// fileExtn = RULE_EXTN;
			// }
			//            
			File rfFile = new File(ruleExpDir, model.getHandlerClass()
					+ fileExtn);
			FileWriter fw = new FileWriter(rfFile, false);

			XmlWriter writer = new XmlWriter(tDom);
			fw.write(writer.outputString());
			fw.flush();
			fw.close();

			Element rfListElement = rf.toXMLElement(rulesDom, false);
			if (rf.getType().equals("R")) {
				if (rf.getRuleLevel().equals("W"))
					servRuleRoot.appendChild(rfListElement);
				else if (rf.getRuleLevel().equals("E"))
					errRuleRoot.appendChild(rfListElement);
				else
					rulesRoot.appendChild(rfListElement);
			} else
				funcRoot.appendChild(rfListElement);

			String classFilePath = envInstance.getXmlgDir() + RULES_FUNCTIONS
					+ File.separator + model.getHandlerClass() + CLASS_EXT;
			try {
				// System.out.println("Copying rule " + classFilePath + " : ");
				FileUtil
						.copyTo(classFilePath, envInstance.getSrcFunctionsDir());
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
		rulesDom.appendChild(rfRoot);
		rfRoot.appendChild(rulesRoot);
		rfRoot.appendChild(funcRoot);
		rfRoot.appendChild(servRuleRoot);
		rfRoot.appendChild(errRuleRoot);

		XmlWriter writer = new XmlWriter(rulesDom);
		File rfFile = new File(ruleExpDir, Constants.LIST_FILENAME + ".rules");
		FileUtil.writeFile(rfFile, writer.outputString(), false);
	}

	public void saveAllMaps() throws Exception {

		// Get list of map sources from DB.
		XGMAPDAO dao = new XGMAPDAO(envKey);
		DAOModelCollection<XGMAPModel> mapList = dao.getList2();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		String mapsDir = EnvironmentInitializer.getInstance(envKey)
				.getMapsLocation();

		Document tDom = builder.newDocument();
		Element root = tDom.createElement("maps");
		tDom.appendChild(root);
		for (Iterator<XGMAPModel> itt = mapList.iterator(); itt.hasNext();) {
			XGMAPModel model = itt.next();
			// to XML
			Element mapElem = tDom.createElement("map");
			mapElem.setAttribute("name", model.getLabel());
			mapElem.setAttribute("virtualRoot", model.getVirtualRoot());
			mapElem.setAttribute("lastChangeUser", model.getLastChangeUser());
			mapElem.setAttribute("lastChangeTime", ""
					+ model.getLastChangeTime());
			mapElem.setAttribute("description", model.getDescription());
			root.appendChild(mapElem);
			// mapElem.setAttribute("errorRule", model.getErrorRuleId());
			// to XML
		}
		File rfFile = new File(mapsDir, Constants.LIST_FILENAME
				+ Constants.MAP_LIST_EXTN);
		FileWriter fw = new FileWriter(rfFile, false);

		XmlWriter writer = new XmlWriter(tDom);
		fw.write(writer.outputString());
		fw.flush();
		fw.close();
	}

	public Element getExistingNode(String handlerClass) throws SAXException,
			ParserConfigurationException, IOException {
		if (rl == null)
			rl = getRuleListRoot();
		// NodeList list = XPathAPI.selectNodeList(rl,
		// "//rule[@handlerClass='"+handlerClass.trim()+"']");
		NodeList list = rl.getElementsByTagName("rule");
		int size = list.getLength();
		for (int i = 0; i < size; i++) {
			Element n = (Element) list.item(i);
			if (n.getAttribute("handlerClass").equals(handlerClass))
				return n;
		}
		if (list.getLength() > 0)
			return (Element) list.item(0);
		return null;
	}

	Element rl = null;

	private Element getRuleListRoot() throws SAXException,
			ParserConfigurationException, IOException {
		String rulesDir = EnvironmentInitializer.getInstance(envKey)
				.getRuleExpressionsDir();
		File ruleFile = new File(rulesDir, "list.rules");
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document ruleDoc = builder.parse(ruleFile);
		Element root = ruleDoc.getDocumentElement();
		return root;
	}

	public static void main(String[] args) {

		ClassPathXmlApplicationContext appContext = new ClassPathXmlApplicationContext(
				new String[] { "config/xmlg-config.xml",
						"config/jndi-config.xml" });
		EnvironmentFactory.setAppContext(appContext);
		EnvironmentFactory.setApplicationConfig((ApplicationConfig) appContext
				.getBean("xmlgConfig"));
		EnvironmentInitializer.init(null);

		try {
			// RuleUtil util = new RuleUtil("WMA");
			// util.saveAllRules();
			// util.saveAllMaps();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
