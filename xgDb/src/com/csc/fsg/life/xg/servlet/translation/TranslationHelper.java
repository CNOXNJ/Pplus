package com.csc.fsg.life.xg.servlet.translation;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.utils.Converter;

/**
 * This class provides various methods which get translation function info
 *
 * @author CT07492
 */
public class TranslationHelper {

	private static final Log log = LogFactory.getLog(TranslationHelper.class);
	private static HashMap<String, Map<String, String>> functionTable = new HashMap<String, Map<String, String>>();
	private String envKey;

	public TranslationHelper(String envKey) {
		this.envKey = envKey;
	}

	/**
	 * getPrimitiveFunction returns the primitive object representing the
	 * translation function with all applicable child nodes
	 *
	 * @param String functionName
	 * @return Primitive
	 */
	public Primitive getPrimitiveFunction(String functionName) throws Exception {
		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		Primitive primitive = utilInstance.getTranslation(functionName);
		TranslationModel translModel = utilInstance.getTranslationExpression(primitive);
		primitive.setTranslationModel(translModel);
		List<Variation> variations = translModel.getVariations();
		for (Variation variation : variations) {
			FunctionObject obj = CreateFunctionObject.getObject(variation.getHandlerClass(), envKey);
			variation.setHandlerClassObject(obj);
		}
		return primitive;
	}

	private static synchronized Map<String, String> getVariationTable(String funcName,
			List<String> inputCols, String outputCol) throws XGException {

		StringBuffer key = new StringBuffer(125).append(funcName);
		key.append("_").append(Converter.list2StrBufferWithTrim(inputCols, "_").toString());
		key.append("_").append(outputCol);
		String keyString = new String(key);

		Map<String, String> varTable;
		if (functionTable.get(keyString) != null) {
			varTable = functionTable.get(keyString);
		} else {
			try {
				FunctionsUtil utilInstance = FunctionsUtil.getInstance(EnvironmentInitializer.getMapperEnv().getEnvKey());
				Primitive translation = utilInstance.getTranslation(funcName);
				TranslationModel translationExpression = utilInstance.getTranslationExpression(translation);
				String externalSystemName = translationExpression.getExternalSystemName();
				if (externalSystemName != null
						&& externalSystemName.trim().length() != 0
						&& translationExpression.isLinked())
					buildExternalTranslation(externalSystemName, translationExpression.getExternalFunctionName(), keyString, inputCols, outputCol, functionTable);
				else {
					EnvironmentBean env = EnvironmentFactory.getEnvironment(EnvironmentInitializer.getMapperEnv().getEnvKey());
					buildTranslation(translationExpression, env.getDbSchema(), funcName, keyString, inputCols, outputCol, functionTable);
				}
			} catch (Exception e) {
				throw new XGException(e.toString());
			}
			varTable = functionTable.get(keyString);
		}
		return varTable;
	}

	public static XGObject getTranslatedValue(String functionName,
			ArrayList inputColumns, String outputColumn, ArrayList parameters)
			throws XGException {

		Map<String, String> varTable = getVariationTable(functionName, inputColumns, outputColumn);
		if (varTable == null) {
			log.info("Error " + functionName + " OutputCol " + outputColumn);
			return null;
		}
		StringBuffer key = new StringBuffer(125);

		if (parameters.get(parameters.size() - 1) instanceof XGTreeModel)
			parameters.remove(parameters.size() - 1);
		StringBuffer tBuf = Converter.list2StrBufferWithTrim(parameters, "~");
		key.append(tBuf.toString());
		String newKey = new String(key);
		String valString = varTable.get(newKey);
		// log.info("TranslationHelper: Key '" + newKey + "' Value '" + valString + "'" );

		if (valString == null) {
			if (parameters.size() > 1) {
				//return null;
				return new XGObject(parameters.toString());
			} else {
				return new XGObject(parameters.get(0));
			}
		}
		XGString retValue = new XGString(valString);
		return retValue;
	}

	public List<Primitive> getAllPrimitiveFunctions() throws Exception {

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		List<String> translNames = utilInstance.getTranslationNames();

		List<Primitive> translPrimitivesList = new ArrayList<Primitive>();
		for (String name : translNames) {
			Primitive primitive = utilInstance.getTranslation(name);
			TranslationModel translModel = utilInstance.getTranslationExpression(primitive);
			primitive.setTranslationModel(translModel);
			List<Variation> variations = translModel.getVariations();
			for (Variation variation : variations) {
				FunctionObject obj = CreateFunctionObject.getObject(variation.getHandlerClass(), envKey);
				variation.setHandlerClassObject(obj);
			}
			translPrimitivesList.add(primitive);
		}
		return translPrimitivesList;
	}

	public static void buildTranslation(TranslationModel translationExpression,
			String schema, String justFunc, String functionName,
			List<String> inputColumns, String outputColumn,
			HashMap<String, Map<String, String>> map) throws Exception {

		Iterator<TLJets> jetTableData = translationExpression.getData().iterator();
		HashMap<String, String> dataMap = new HashMap<String, String>();

		while (jetTableData.hasNext()) {
			TLJets tlJets = jetTableData.next();
			String value = tlJets.getColumnValue(outputColumn);
			StringBuffer key = new StringBuffer();

			Iterator<String> inputIter = inputColumns.iterator();
			while (inputIter.hasNext()) {
				String inputCol = inputIter.next();
				String inputColVal = tlJets.getColumnValue(inputCol);
				if (inputColVal == null)
					inputColVal = " ";
				key.append(inputColVal.trim());

				if (inputIter.hasNext())
					key.append("~");
			}
			dataMap.put(new String(key), value);
		}
		map.put(functionName, dataMap);
	}

	public static void buildExternalTranslation(String externalSystem,
			String externalName, String functionName,
			List<String> inputColumns, String outputColumn,
			HashMap<String, Map<String, String>> map) throws Exception {

		// Find the external system implementation
		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
		Properties adapters = envMgr.getExternalTranslationAdapters();

		String impl = adapters.getProperty(externalSystem);
		ClassLoader cl = TranslationHelper.class.getClassLoader();
		ITranslationSystem its = (ITranslationSystem) cl.loadClass(impl).newInstance();
		// Get the translation data for this function
		ITranslationModel itm = its.getTranslation(externalName);
		List<ITranslationDataRow> list = itm.getInitialData();
		Map<String, String> dataMap = new HashMap<String, String>();
		// Produce a map entry for each data row

		for (int i = 0; i < list.size(); i++) {
			ITranslationDataRow itdr = list.get(i);
			// The presumption is that PARM_FIELD_01 will track to column 0;
			// PARM_FIELD_02, 1; etc.
			// Therefore, the column index will be determined by taking the last
			// two positions of
			// the column name, treating them as a number, and subtracting one
			// Put together the key
			StringBuffer key = new StringBuffer();
			String colName;
			int ix;
			for (int j = 0; j < inputColumns.size(); j++) {
				colName = inputColumns.get(j);
				ix = Integer.parseInt(colName.substring(colName.length() - 2)) - 1;
				if (j > 0)
					key.append("~");
				key.append(itdr.getValueAt(ix));
			}
			// Get the result
			ix = Integer.parseInt(outputColumn.substring(outputColumn.length() - 2)) - 1;
			String value = itdr.getValueAt(ix);
			dataMap.put(new String(key), value);
		}
		// Put the map in the passed map, using the passed key value
		map.put(functionName, dataMap);
	}

	public static void clearTranslation() {
		
		functionTable.clear();
	}
}
