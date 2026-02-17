/*
 * Created on Feb 27, 2008
 */
package com.csc.fsg.life.xg.utils.dbm;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.utils.dbm.dao.JoinXGFUNC_XGTLTBL_XGTLCOLDAO;
import com.csc.fsg.life.xg.utils.dbm.dao.XGFUNCDAO;
import com.csc.fsg.life.xg.utils.dbm.dao.XGTLJETDAOExtn;
import com.csc.fsg.life.xg.utils.dbm.model.JoinXGFUNC_XGTLTBL_XGTLCOLModel;
import com.csc.fsg.life.xg.utils.dbm.model.XGFUNCModel;
import com.csc.fsg.life.xg.utils.dbm.model.XGTLJETModel;

public class FuncUtil {

	private String envKey = null;

	public FuncUtil(String envKey) {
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
	public void saveAllTransformations() throws Exception {

		// Get list of map sources from DB.
		XGFUNCDAO dao = new XGFUNCDAO(envKey);
		DAOModelCollection<XGFUNCModel> mapList = dao.getList();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		EnvironmentInitializer envInstance = EnvironmentInitializer
				.getInstance(envKey);
		String transfDir = envInstance.getTransformationsDir();

		Document funcsDom = builder.newDocument();
		Element fRoot = funcsDom.createElement("transformations");
		Element primRoot = funcsDom.createElement("primitive");
		Element complexRoot = funcsDom.createElement("complex");

		for (Iterator<XGFUNCModel> itt = mapList.iterator(); itt.hasNext();) {
			XGFUNCModel model = itt.next();
			Primitive primitive = new Primitive(model.getId(),
					model.getLabel(), model.getType(), model.getComplexInd(),
					model.getHandlerClass(), model.getExpressionClass(), model
							.getDescription());

			if (primitive.getType().equals(Primitive.TRANSLATE_FUNCTION))
				continue;

			if (primitive.isComplex()) {
				Document tDom = builder.newDocument();
				Element pElement = primitive.toXMLElement(tDom, true);
				tDom.appendChild(pElement);
				File rfFile = new File(transfDir, model.getHandlerClass()
						+ ".trf");
				XmlWriter writer = new XmlWriter(tDom);
				FileUtil.writeFile(rfFile, writer.outputString(), false);
			}

			Element rfListElement = primitive.toXMLElement(funcsDom, false);
			if (primitive.isComplex())
				complexRoot.appendChild(rfListElement);
			else
				primRoot.appendChild(rfListElement);

			if (model.getComplexInd().equals("C")) {

				String classFilePath = envInstance.getXmlgDir()
						+ RuleUtil.RULES_FUNCTIONS + File.separator
						+ model.getHandlerClass() + RuleUtil.CLASS_EXT;
				try {
					// System.out.println("Copying transf " + classFilePath +
					// " : ");
					FileUtil.copyTo(classFilePath, envInstance
							.getSrcFunctionsDir());
				} catch (Exception e) {
					System.err.println(e.getMessage());
				}
			}
		}
		funcsDom.appendChild(fRoot);
		fRoot.appendChild(primRoot);
		fRoot.appendChild(complexRoot);

		XmlWriter writer = new XmlWriter(funcsDom);
		File rfFile = new File(transfDir, Constants.LIST_FILENAME + ".trfs");
		FileUtil.writeFile(rfFile, writer.outputString(), false);
	}

	public void saveAllTranslations() throws Exception {
		// Get list of map sources from DB.
		XGFUNCDAO dao = new XGFUNCDAO(envKey);
		DAOModelCollection<XGFUNCModel> mapList = dao.getList();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		EnvironmentInitializer envInstance = EnvironmentInitializer
				.getInstance(envKey);
		String translDir = envInstance.getTranslationsDir();

		// List of translations
		Document funcsDom = builder.newDocument();
		Element fRoot = funcsDom.createElement("translations");

		// list of variations
		Document varsDom = builder.newDocument();
		Element varsroot = varsDom.createElement("variations");
		varsDom.appendChild(varsroot);

		for (Iterator<XGFUNCModel> itt = mapList.iterator(); itt.hasNext();) {
			XGFUNCModel model = itt.next();
			Primitive primitive = new Primitive(model.getId(),
					model.getLabel(), model.getType(), model.getComplexInd(),
					model.getHandlerClass(), model.getExpressionClass(), model
							.getDescription());

			if (primitive.getType().equals(Primitive.TRANSFORM_FUNCTION))
				continue;

			Document tDom = builder.newDocument();
			Element pElement = primitive.toXMLElement(tDom, false);
			tDom.appendChild(pElement);

			Element tableData = tDom.createElement("table");
			pElement.appendChild(tableData);

			// ADD DATA SECTION
			XGTLJETDAOExtn jetDao = new XGTLJETDAOExtn(envKey);
			XGTLJETModel jetModel = new XGTLJETModel(envKey);
			jetModel.setFunctn(primitive.getLabel());
			DAOModelCollection<XGTLJETModel> jetDataList = jetDao
					.getList(jetModel);
			Iterator<XGTLJETModel> iterator = jetDataList.iterator();

			while (iterator.hasNext()) {
				jetModel = iterator.next();
				Element dataElem = jetModel.toXMLElement(tDom);

				tableData.appendChild(dataElem);

				pElement.setAttribute("LastChngDt", ""
						+ jetModel.getLastChngDt());
				pElement.setAttribute("LastChngUser", jetModel
						.getLastChngUser());
			}

			// ADD VARIATIONS & COLUMNS META
			JoinXGFUNC_XGTLTBL_XGTLCOLDAO joinedDao = new JoinXGFUNC_XGTLTBL_XGTLCOLDAO(
					envKey);
			List<String> parms = new ArrayList<String>();
			parms.add(primitive.getLabel());
			DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel> models = joinedDao
					.getList(parms);
			JoinXGFUNC_XGTLTBL_XGTLCOLModel joinedModel = null;
			Iterator<JoinXGFUNC_XGTLTBL_XGTLCOLModel> iter = models.iterator();
			Element variationRoot = tDom.createElement("variations");
			Element colMetaRoot = tDom.createElement("columnsMetaData");
			HashMap<String, Element> varList = new HashMap<String, Element>();
			String linkStatus = null;
			String extSystem = null;
			String extName = null;
			while (iter.hasNext()) {
				joinedModel = iter.next();
				String variation = joinedModel.getVariation();
				if (variation.trim().length() > 0) {
					Element varElem = null;
					if (varList.containsKey(variation)) {
						varElem = varList.get(variation);
					} else {
						varElem = tDom.createElement("variation");
						varElem.setAttribute("handlerClass", joinedModel
								.getXgtltblHandler());
						varList.put(variation, varElem);
						if (joinedModel.getXgtltblHandler() != null) {

							String classFilePath = envInstance.getXmlgDir()
									+ RuleUtil.RULES_FUNCTIONS + File.separator
									+ joinedModel.getXgtltblHandler()
									+ RuleUtil.CLASS_EXT;
							try {
								// System.out.println("Copying transl " +
								// classFilePath + " : ");
								FileUtil.copyTo(classFilePath, envInstance
										.getSrcFunctionsDir());
							} catch (Exception e) {
								System.err.println(e.getMessage());
							}
						}

					}
					if (joinedModel.getXgtlcolType().equals("I")) {
						String attribVal = joinedModel.getColumnName();
						String icAttr = varElem.getAttribute("inputColumns");
						if (icAttr != null && icAttr.trim().length() > 0) {
							attribVal = icAttr + ","
									+ joinedModel.getColumnName();
						}
						varElem.setAttribute("inputColumns", attribVal);

					} else
						varElem.setAttribute("outputColumn", joinedModel
								.getColumnName());
					linkStatus = joinedModel.getLinkStatus();
					if (linkStatus != null && linkStatus.equals("L")) {
						extName = joinedModel.getExternalName();
						extSystem = joinedModel.getExternalSystem();
					}
				} else {
					// COLLECT COLUMN META
					Element colMetaElem = tDom.createElement("column");
					colMetaElem.setAttribute("name", joinedModel
							.getColumnName());
					colMetaElem.setAttribute("displayName", joinedModel
							.getDisplayName());
					colMetaElem.setAttribute("maxLength", ""
							+ joinedModel.getMaxLength());
					colMetaElem.setAttribute("dataType", ""
							+ joinedModel.getDataType());
					colMetaRoot.appendChild(colMetaElem);
				}
			}
			Set<String> keySet = varList.keySet();
			Iterator<String> keyIter = keySet.iterator();
			while (keyIter.hasNext()) {
				String key = keyIter.next();
				Element varElem = varList.get(key);
				variationRoot.appendChild(varElem);

				// seperate variation list
				Element varListElem = varsDom.createElement("variation");
				varListElem.setAttribute("handlerClass", varElem
						.getAttribute("handlerClass"));
				varListElem.setAttribute("translation", pElement
						.getAttribute("label"));
				varsroot.appendChild(varListElem);
			}
			if (!varList.isEmpty())
				pElement.appendChild(variationRoot);
			pElement.appendChild(colMetaRoot);

			// EXTERNAL SYSTEMS
			if (linkStatus != null && linkStatus.trim().length() > 0) {
				pElement.setAttribute("linkStatus", linkStatus);
				if (linkStatus.equals("L")) {
					pElement.setAttribute("extName", extName);
					pElement.setAttribute("extSystem", extSystem);
				}
			}

			// WRITE FILE
			File rfFile = new File(translDir, primitive.getLabel() + ".trl");
			XmlWriter writer = new XmlWriter(tDom);
			FileUtil.writeFile(rfFile, writer.outputString(), false);

			// Prepare list file
			Element rfListElement = primitive.toXMLElement(funcsDom, false);
			fRoot.appendChild(rfListElement);
		}
		funcsDom.appendChild(fRoot);

		XmlWriter writer = new XmlWriter(funcsDom);
		File rfFile = new File(translDir, Constants.LIST_FILENAME + ".trls");
		FileUtil.writeFile(rfFile, writer.outputString(), false);

		XmlWriter writer2 = new XmlWriter(varsDom);
		File varsListFile = new File(translDir, Constants.LIST_FILENAME
				+ ".vars");
		FileUtil.writeFile(varsListFile, writer2.outputString(), false);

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
			FuncUtil util = new FuncUtil("WMA");
			util.saveAllTransformations();
			util.saveAllTranslations();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
