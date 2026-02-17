package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.api.ITranslationSystem;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.translation.TranslationHelper;

public final class FunctionsUtil {
	
	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	// Used in list.vars file
	public static final String ATTR_TRANSLATION = "translation";
	
	private static Hashtable<String, FunctionsUtil> utilsHash = new Hashtable<String, FunctionsUtil>();
	private String envKey = null;

	private DocumentBuilderFactory factory = null;
	private DocumentBuilder builder = null;

	private HashMap<String, Primitive> transformationCache = new HashMap<String, Primitive>();

	private FunctionsUtil(String envKey) throws ParserConfigurationException {
		this.envKey = envKey;
		this.factory = DocumentBuilderFactory.newInstance();
		this.builder = factory.newDocumentBuilder();
	}

	public static FunctionsUtil getInstance(String envKey) throws ParserConfigurationException {
		FunctionsUtil funcUtil = utilsHash.get(envKey);
		if (funcUtil == null) {
			funcUtil = new FunctionsUtil(envKey);
			utilsHash.put(envKey, funcUtil);
		}
		return funcUtil;
	}

	public Primitive getFullTransformationFromCache(String label) throws SAXException, IOException {
		Primitive fromCache = transformationCache.get(label);
		if (fromCache == null) {
			fromCache = getTransformation(label, true);
			if (fromCache != null)
				transformationCache.put(label, fromCache);
		}
		return fromCache;
	}
	public Primitive getTransformation(String label, boolean withExpression) throws SAXException,
			IOException {
		String trfsDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();
		File trfListFile = new File(trfsDir, Constants.LIST_FILENAME + Constants.TRANSF_LIST_EXTN);
		Document listDoc = builder.parse(trfListFile);
		NodeList trfs = listDoc.getElementsByTagName(Primitive.ELM_TRANSFORMATION);

		boolean foundMatch = false;
		Element trf = null;
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			if (trf.getAttribute(BaseTableObject.ATTR_LABEL).equalsIgnoreCase(label)) {
				foundMatch = true;
				break;
			}
		}
		if (!foundMatch)
			return null;

		if (trf.getAttribute("isComplex").equals("N"))
			return Primitive.buildFromXMLElement(trf, false);

		String trfFileName = trf.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS);
		File trfFile = new File(trfsDir, trfFileName + Constants.TRANSF_EXTN);

		Document trfDoc = builder.parse(trfFile);
		Element trfRoot = trfDoc.getDocumentElement();
		return Primitive.buildFromXMLElement(trfRoot, withExpression);
	}

	public Primitive getPrimitiveFunction(String label, boolean withExpression) throws SAXException, IOException {
		
		NodeList trfs = getTransformationsList();

		boolean foundMatch = false;
		Element trf = null;
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			if (trf.getAttribute(BaseTableObject.ATTR_LABEL).equalsIgnoreCase(label)) {
				foundMatch = true;
				break;
			}
		}
		if (!foundMatch) {
			// May be it is a translation
			NodeList trls = getTranslationsList();
			Element trl = null;
			for (int i = 0, size = trls.getLength(); i < size; i++) {
				trl = (Element) trls.item(i);
				if (trl.getAttribute(BaseTableObject.ATTR_LABEL).equalsIgnoreCase(label)) {
					foundMatch = true;
					break;
				}
			}
			if (!foundMatch)
				return null;
			return Primitive.buildFromXMLElement(trl, false);
		}
		if (trf.getAttribute("isComplex").equals("N"))
			return Primitive.buildFromXMLElement(trf, false);

		String trfFileName = trf.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS);
		return getComplexTransformation(trfFileName);
	}

	public List<Primitive> getPrimitiveFunctions(String type) throws SAXException, IOException {

		List<Primitive> primList = new ArrayList<Primitive>();
		if (type == null || type.equals(Primitive.TRANSFORM_FUNCTION)) {
			NodeList trfs = getTransformationsList();
			Element trf = null;
			for (int i = 0, size = trfs.getLength(); i < size; i++) {
				trf = (Element) trfs.item(i);
				if (trf.getAttribute("isComplex").equals("N")) {
					primList.add(Primitive.buildFromXMLElement(trf, false));
					continue;
				}

				String trfFileName = trf.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS);
				primList.add(getComplexTransformation(trfFileName));
			}
		}
		if (type == null || type.equals(Primitive.TRANSLATE_FUNCTION)) {
			NodeList trls = getTranslationsList();
			Element trl = null;
			for (int i = 0, size = trls.getLength(); i < size; i++) {
				trl = (Element) trls.item(i);
				primList.add(Primitive.buildFromXMLElement(trl, false));
			}
		}
		return primList;
	}

	public Primitive getTranslation(String label) throws SAXException, IOException {
		NodeList trls = getTranslationsList();
		Element trl = null;
		for (int i = 0, size = trls.getLength(); i < size; i++) {
			trl = (Element) trls.item(i);
			if (trl.getAttribute(BaseTableObject.ATTR_LABEL).equalsIgnoreCase(label)) {
				return Primitive.buildFromXMLElement(trl, false);
			}
		}
		return null;
	}

	public List<Primitive> getTranslations(Set<String> labels) throws SAXException,
			IOException {
		
		NodeList trls = getTranslationsList();
		Element trl = null;
		ArrayList<Primitive> list = new ArrayList<Primitive>();
		for (int i = 0, size = trls.getLength(); i < size; i++) {
			trl = (Element) trls.item(i);
			if (labels.contains(trl.getAttribute(BaseTableObject.ATTR_LABEL))) {
				list.add(Primitive.buildFromXMLElement(trl, false));
			}
		}
		return list;
	}

	public final Primitive getComplexTransformation(String handlerClass) throws SAXException, IOException {
		
		String trfsDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();

		File trfFile = new File(trfsDir, handlerClass + Constants.TRANSF_EXTN);

		Document trfDoc = builder.parse(trfFile);
		Element trfRoot = trfDoc.getDocumentElement();
		return Primitive.buildFromXMLElement(trfRoot, true);
	}

	public String getTranslationLabelByVariation(String variationName) throws Exception {
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File varListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.VARS_LIST_EXTN);

		if (!varListFile.exists()) {
			initializeVariationsList(varListFile);
		}
		Document listDoc = builder.parse(varListFile);
		NodeList vars = listDoc.getElementsByTagName(Variation.ELM_VARIATION);

		Element var = null;
		for (int i = 0, size = vars.getLength(); i < size; i++) {
			var = (Element) vars.item(i);
			if (var.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS).equalsIgnoreCase(variationName)) {
				return var.getAttribute(ATTR_TRANSLATION);
			}
		}
		return null;
	}

	public List<Primitive> getTranslationsByVariations(Set<String> variationNames) throws Exception {
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File varListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.VARS_LIST_EXTN);

		if (varListFile.exists()) {
			varListFile.delete();
		}
		// always initialize
		//if (!varListFile.exists()) {
		initializeVariationsList(varListFile);
		//}
		Document listDoc = builder.parse(varListFile);
		NodeList vars = listDoc.getElementsByTagName(Variation.ELM_VARIATION);
		Element var = null;
		Map<String, String> varToTransl = new HashMap<String, String>();
		for (int i = 0, size = vars.getLength(); i < size; i++) {

			var = (Element) vars.item(i);
			
			String variationHC = var.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS);
			String translation = var.getAttribute(ATTR_TRANSLATION);
			varToTransl.put(variationHC, translation);
		}
		
		Set<String> trlLabels = new HashSet<String>();
		for (String variationName : variationNames) {
			if (varToTransl.containsKey(variationName)) {
				trlLabels.add(varToTransl.get(variationName));
			} else {
				log.info("Missing Variation : " + variationName);
			}
		}
		return getTranslations(trlLabels);
	}
	private void initializeVariationsList(File varListFile) throws ParserConfigurationException, SAXException, IOException,
			Exception {
		Document newVarDoc = builder.newDocument();
		Element varRoot = newVarDoc.createElement(BaseTableObject.ELM_VARIATIONS);
		newVarDoc.appendChild(varRoot);

		List<String> translationNames = getTranslationNames();
		for (String trlName : translationNames) {
			Primitive primFunction = getTranslation(trlName);
			TranslationModel translationExpression = getTranslationExpression(primFunction);
			List<Variation> variations = translationExpression.getVariations();
			for (Variation variation : variations) {
				Element varElem = newVarDoc.createElement(Variation.ELM_VARIATION);
				varElem.setAttribute(ATTR_TRANSLATION, trlName);
				varElem.setAttribute(BaseTableObject.ATTR_HANDLER_CLASS, variation.getHandlerClass());
				varRoot.appendChild(varElem);
			}
		}
		XmlWriter writer = new XmlWriter(newVarDoc);
		FileUtil.writeFile(varListFile, writer.outputString(), false);
	}

	public Map<String, List<String>> getAllVariations() throws Exception {
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File varListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.VARS_LIST_EXTN);
		if (!varListFile.exists()) {
			initializeVariationsList(varListFile);
		}

		Document listDoc = builder.parse(varListFile);
		NodeList vars = listDoc.getElementsByTagName(Variation.ELM_VARIATION);

		Element var = null;
		Map<String, List<String>> listMap = new HashMap<String, List<String>>();
		for (int i = 0, size = vars.getLength(); i < size; i++) {
			var = (Element) vars.item(i);
			String funcName = var.getAttribute(ATTR_TRANSLATION);
			String varName = var.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS);
			List<String> list = null;
			if (listMap.containsKey(funcName)) {
				list = listMap.get(funcName);
			} else {
				list = new ArrayList<String>();
				listMap.put(funcName, list);
			}
			list.add(varName);
		}
		return listMap;
	}

	private final NodeList getTranslationsList() throws SAXException, IOException {
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File trlListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.TRANSL_LIST_EXTN);

		Document listDoc = builder.parse(trlListFile);
		NodeList trls = listDoc.getElementsByTagName(Primitive.ELM_TRANSLATION);
		return trls;
	}

	private final NodeList getTransformationsList() throws SAXException, IOException {
		String trfsDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();
		File trfListFile = new File(trfsDir, Constants.LIST_FILENAME + Constants.TRANSF_LIST_EXTN);

		Document listDoc = builder.parse(trfListFile);
		NodeList trfs = listDoc.getElementsByTagName(Primitive.ELM_TRANSFORMATION);
		return trfs;
	}

	public final List<String> getTransformationNames() throws SAXException, IOException {
		NodeList trfs = getTransformationsList();
		Element trf = null;
		List<String> namesList = new ArrayList<String>();
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			namesList.add(trf.getAttribute(BaseTableObject.ATTR_LABEL));
		}
		return namesList;
	}

	public final List<String> getComplexTransformationNames() throws SAXException, IOException {
		NodeList trfs = getTransformationsList();
		Element trf = null;
		List<String> namesList = new ArrayList<String>();
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			if (trf.getAttribute("isComplex").equals("Y"))
				namesList.add(trf.getAttribute(BaseTableObject.ATTR_LABEL));
		}
		return namesList;
	}

	public final List<String> getTranslationNames() throws SAXException, IOException {
		NodeList trfs = getTranslationsList();
		Element trf = null;
		List<String> namesList = new ArrayList<String>();
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			namesList.add(trf.getAttribute(BaseTableObject.ATTR_LABEL));
		}
		return namesList;
	}

	public synchronized final void updateTranslation(Primitive primitive, boolean saveExpression) throws IOException,
			SAXException {
		
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File trlListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.TRANSL_LIST_EXTN);
		Document listDoc = null;
		Element listRoot = null;
		if (trlListFile.exists()) {
			listDoc = builder.parse(trlListFile);
			listRoot = listDoc.getDocumentElement();
		} else {
			listDoc = builder.newDocument();
			listRoot = listDoc.createElement(BaseTableObject.ELM_TRANSLATIONS);
			listDoc.appendChild(listRoot);
		}

		NodeList trls = listDoc.getElementsByTagName(Primitive.ELM_TRANSLATION);
		Element trl = null;
		boolean foundMatch = false;
		for (int i = 0, size = trls.getLength(); i < size; i++) {
			trl = (Element) trls.item(i);
			if (trl.getAttribute(BaseTableObject.ATTR_LABEL).equalsIgnoreCase(primitive.getLabel())) {
				// Translation already exists
				foundMatch = true;
			}
		}
		if (!foundMatch) {
			trl = primitive.toXMLElement(listDoc, false);
			listRoot.appendChild(trl);
		}
		trl.setAttribute(BaseTableObject.ATTR_DESCRIPTION, primitive.getDescription());
		XmlWriter writer = new XmlWriter(listDoc);
		FileUtil.writeFile(trlListFile, writer.outputString(), false);
		if (saveExpression)
			saveTranslationExpression(primitive);
	}

	public void saveTransformationExpression(Primitive trfPrimitive) throws IOException {
		String tfExpDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();

		Document expressionDOM = builder.newDocument();
		
		Element rfElement = trfPrimitive.toXMLElement(expressionDOM, true);
		expressionDOM.appendChild(rfElement);

		File rfFile = new File(tfExpDir, trfPrimitive.getHandlerClassPath() + Constants.TRANSF_EXTN);
		XmlWriter writer = new XmlWriter(expressionDOM);
		FileUtil.writeFile(rfFile, writer.outputString(), false);
	}
	
	public synchronized void saveTranslationExpression(Primitive primFunction) throws IOException {
		TranslationModel model = primFunction.getTranslationModel();
		if (model == null)
			return;
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File trlFile = new File(trlsDir, primFunction.getLabel() + Constants.TRANSL_EXTN);

		Document trlDoc = builder.newDocument();

		Element trlElem = model.toXMLElement(trlDoc);
		trlDoc.appendChild(trlElem);
		XmlWriter writer = new XmlWriter(trlDoc);
		FileUtil.writeFile(trlFile, writer.outputString(), false);
		
		// RE-INITIALIZE VARIATIONS FILE
		File varListFile = new File(trlsDir, Constants.LIST_FILENAME + Constants.VARS_LIST_EXTN);
		if(varListFile.exists()) varListFile.delete();
	}

	public TranslationModel getTranslationExpression(Primitive primFunction) throws Exception {
		
		String trlsDir = EnvironmentInitializer.getInstance(envKey).getTranslationsDir();
		File trlFile = new File(trlsDir, primFunction.getLabel() + Constants.TRANSL_EXTN);

		Document trlDoc = null;
		boolean existingTransl = getTranslation(primFunction.getLabel()) != null;
		if (existingTransl)
			trlDoc = builder.parse(trlFile);
		else
			return null;

		Element trlElem = trlDoc.getDocumentElement();

		TranslationModel trlModelObject = TranslationModel.buildFromXMLElement(trlElem);
		if (trlModelObject.isLinked()) {
			ITranslationSystem externalSystemObj = findExternalSystem(trlModelObject.getExternalSystemName());
			trlModelObject.setModifiable(externalSystemObj.isModifiable());
		}
		return trlModelObject;
	}

	public void updateTranformation(Primitive primitive, boolean saveExpression) throws SAXException, IOException {
		String trfsDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();
		File trfListFile = new File(trfsDir, Constants.LIST_FILENAME + Constants.TRANSF_LIST_EXTN);

		Document listDoc = null;
		Element listRoot = null;
		Element primRoot = null;
		Element complexRoot = null;

		if (trfListFile.exists()) {
			listDoc = builder.parse(trfListFile);
			listRoot = listDoc.getDocumentElement();
			primRoot = (Element) listRoot.getElementsByTagName(BaseTableObject.ELM_PRIMITIVE).item(0);
			complexRoot = (Element) listRoot.getElementsByTagName(BaseTableObject.ELM_COMPLEX).item(0);
		} else {
			listDoc = builder.newDocument();
			listRoot = listDoc.createElement(BaseTableObject.ELM_TRANSFORMATIONS);
			listDoc.appendChild(listRoot);
			primRoot = listDoc.createElement(BaseTableObject.ELM_PRIMITIVE);
			listRoot.appendChild(primRoot);
			complexRoot = listDoc.createElement(BaseTableObject.ELM_COMPLEX);
			listRoot.appendChild(complexRoot);
		}
		NodeList trfs = listDoc.getElementsByTagName(Primitive.ELM_TRANSFORMATION);

		boolean foundMatch = false;
		Element trf = null;
		for (int i = 0, size = trfs.getLength(); i < size; i++) {
			trf = (Element) trfs.item(i);
			if (trf.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS).equalsIgnoreCase(primitive.getHandlerClassPath())) {
				foundMatch = true;
				break;
			}
		}
		if (!foundMatch) {
			trf = primitive.toXMLElement(listDoc, false);
			if (primitive.isComplex())
				complexRoot.appendChild(trf);
			else
				primRoot.appendChild(trf);
		} else
			trf.setAttribute(BaseTableObject.ATTR_DESCRIPTION, primitive.getDescription());
		if (saveExpression && primitive.isComplex()) {
			File trfExpFile = new File(trfsDir, primitive.getHandlerClassPath() + Constants.TRANSF_EXTN);
			Document trfDoc = builder.newDocument();
			trfDoc.appendChild(primitive.toXMLElement(trfDoc, true));

			XmlWriter writer = new XmlWriter(trfDoc);
			FileUtil.writeFile(trfExpFile, writer.outputString(), false);
		}
		XmlWriter writer = new XmlWriter(listDoc);
		FileUtil.writeFile(trfListFile, writer.outputString(), false);
	}

	public Document getTransformationListDoc() throws SAXException, IOException {
		String trfsDir = EnvironmentInitializer.getInstance(envKey).getTransformationsDir();
		File trfListFile = new File(trfsDir, Constants.LIST_FILENAME + Constants.TRANSF_LIST_EXTN);

		return builder.parse(trfListFile);
	}

	public static final ITranslationSystem findExternalSystem(String extSystemName) throws Exception {
		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
		String impl = envMgr.getExternalTranslationAdapters().getProperty(extSystemName);
		ClassLoader cl = TranslationHelper.class.getClassLoader();
		return (ITranslationSystem) cl.loadClass(impl).newInstance();
	}
}
