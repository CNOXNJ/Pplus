package com.csc.fsg.life.xg.exportimport;

import java.io.IOException;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.dbtable.BaseTableObject;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.serverutils.FunctionsUtil;

/**
 * The Class ExportTranslations.
 */
public class ExportTranslations {

	private Export export;

	/**
	 * The Constructor.
	 * 
	 * @param export the export
	 */
	public ExportTranslations(Export export) {

		this.export = export;
	}

	/**
	 * Exports transformations and translations to ZIP file.
	 * 
	 * @param root the root
	 * @param outputDoc the output doc
	 * @param variationNames the transl names
	 * @throws Exception
	 */
	public void exportTranslations(Set<String> variationNames) throws Exception {

		FunctionsUtil functionsUtil = FunctionsUtil.getInstance(export.getEnv().getEnvKey());
		List<Primitive> primTranslations = functionsUtil.getTranslationsByVariations(variationNames);

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document trlListDoc = builder.newDocument();
		Element trlListRoot = trlListDoc.createElement(BaseTableObject.ELM_TRANSLATIONS);
		trlListDoc.appendChild(trlListRoot);

		// Read the translations from the database and add them to the
		// export output document.
		export.reportOut("***Following TRANSLATIONS have been added to export xml.***");
		
		for (Primitive trl : primTranslations) {

			Element primElem = trl.toXMLElement(trlListDoc, false);
			trlListRoot.appendChild(primElem);

			String translName = trl.getLabel();
			String translExp = export.getEnv().getTranslationsDir() + translName + Constants.TRANSL_EXTN;
			try {
				export.addToZip(translExp, ExportExpressions.TRL_EXPRESSIONS_DIR);
				export.reportOut(translName);
			} catch (IOException e1) {
				export.errorOut("Error exporting translation " + translName, e1);
			}
		}
		export.reportOut("");
		XmlWriter writer = new XmlWriter(trlListDoc);
		String listString = writer.outputString();
		export.getZipUtils().addEntry(Constants.LIST_FILENAME + Constants.TRANSL_LIST_EXTN, listString,
				ExportExpressions.TRL_EXPRESSIONS_DIR);
		export.reportOut("");
		export.reportOut("***Following VARIATIONS have been added to export xml.***");
		for (String variationName : variationNames) {
			String variationFile = export.getEnv().getSrcFunctionsDir() + variationName + ".class";
			try {
				export.addToZip(variationFile, ExportExpressions.CLASSES_CACHE);
				export.reportOut(variationName);
			} catch (IOException e1) {
				export.errorOut("Error exporting variation " + variationName, e1);
			}
		}
		export.reportOut("");
	}
}
