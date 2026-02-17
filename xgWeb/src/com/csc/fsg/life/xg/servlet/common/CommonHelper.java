package com.csc.fsg.life.xg.servlet.common;

import java.io.IOException;
import java.io.Serializable;
import java.util.*;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.utils.StringSortComparator;

/**
 * This class provides common methods which get function info
 */
public class CommonHelper {

	private static Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private String envKey;

	public CommonHelper(String envKey) {
		this.envKey = envKey;
	}

	public List<String> getVariationNames() throws Exception {

		List<String> variations = new ArrayList<String>();
		Map<String, List<String>> functions = getVariationList();
		for (Iterator<List<String>> it = functions.values().iterator(); it.hasNext();) {
			List<String> al = it.next();
			for (Iterator<String> innerIt = al.iterator(); innerIt.hasNext();) {
				variations.add(innerIt.next());
			}
		}
		Collections.sort(variations, new StringSortComparator());
		return variations;
	}

	public static class PrimitiveLabelComparator implements
			Comparator<Primitive> , Serializable{

		private static final long serialVersionUID = -6682653234188125705L;

		public int compare(Primitive prim1, Primitive prim2) {
			
			String prim1Label = prim1.getHandlerClassPath();
			String prim2Label = prim2.getHandlerClassPath();
			
			if(!prim1.isComplex()) {
				int lastIndexOfDot = prim1Label.lastIndexOf('.');
				if(lastIndexOfDot != -1) {
					prim1Label = prim1Label.substring(lastIndexOfDot + 1);
				}
			}
			if(!prim2.isComplex()) {
				int lastIndexOfDot = prim2Label.lastIndexOf('.');
				if(lastIndexOfDot != -1) {
					prim2Label = prim2Label.substring(lastIndexOfDot + 1);
				}
			}
			
			return prim1Label.compareTo(prim2Label);
		}
	}

	/**
	 * getFunctionLists returns a list of lists containing Primitives for Tx and
	 * Tl functions
	 * 
	 * @return List
	 */
	public List<Object> getFunctionLists() throws Exception {
		
		List<Object> functions = new ArrayList<Object>(2);
		List<Primitive> transformations = getFunctions(Primitive.TRANSFORM_FUNCTION);
		Map<String, List<String>> translations = getVariationList();

		// Sort translations and functions so they are alphabetical.
		PrimitiveLabelComparator c = new PrimitiveLabelComparator();
		Collections.sort(transformations, c);

		functions.add(transformations);
		functions.add(translations);
		return functions;
	}

	/**
	 * Get a list of all distinct variations.
	 */
	private Map<String, List<String>> getVariationList() throws Exception {
		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		return utilInstance.getAllVariations();
	}

	/**
	 * updateFunction puts new or updated primitive functions to the database
	 * 
	 * @return boolean successFlag
	 * @throws Exception
	 */
	public boolean updateFunction(Primitive func) throws Exception {
		boolean success = false;
		if (func.getType().equals(Primitive.TRANSFORM_FUNCTION)) {
			success = handleTransformation(func);
		} else {
			success = handleTranslation(func);
		}
		return success;
	}

	/**
	 * getFunctions returns an List of Primitive objects representing functions
	 * 
	 * @param String function type specifies eitherTransformation or Translation
	 *            functions
	 * @return List
	 */
	private List<Primitive> getFunctions(String functionType) throws Exception {
		List<Primitive> functions = null;

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		List<Primitive> models = utilInstance.getPrimitiveFunctions(functionType);

		functions = new ArrayList<Primitive>(models.size());

		for (Primitive model : models) {
			try {
				if (functionType.equals(Primitive.TRANSFORM_FUNCTION)) {
					if (model.getHandlerClassPath() != null) {
						Object obj = CreateFunctionObject.getObject(model.getHandlerClassPath(), envKey);
						model.setHandlerClass(obj);
					}
				}
				functions.add(model);
			} catch (Exception e) {
				log.error("Error creating function class: "
						+ model.getHandlerClass(), e);
				log.warn("Skipping function " + model.getLabel() + "...");
				continue;
			}
		}
		return functions;
	}

	private boolean handleTransformation(Primitive func) throws ParserConfigurationException, SAXException, IOException {

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		utilInstance.updateTranformation(func, true);
		return true;
	}

	/**
	 * Method handleTranslation puts this transformation to the DB tables. Two
	 * paths are possible: 1) New Translation (day2) inserts to the Primitive
	 * (XGFUNC), TableName (XGTLTBL) as "BASE", ColumnName (XGTLCOL) and
	 * Translation Data (XGTLJETS) tables 2) New Translation Variation inserts a
	 * variation to the TableName (XGTLTBL) table, and data columns used for
	 * input & output to the ColumnName (XGTLCOL) table
	 * 
	 * @param Connection conn
	 * @param Primitive func
	 * @return boolean success
	 */
	private boolean handleTranslation(Primitive func) throws Exception {
		boolean success = true;
		try {
			FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
			utilInstance.updateTranslation(func, true);
		} catch (Exception e) {
			success = false;
			log.error("", e);
			throw e;
		}
		return success;
	}
}
