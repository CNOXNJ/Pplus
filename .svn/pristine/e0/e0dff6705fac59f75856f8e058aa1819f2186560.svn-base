package com.csc.fsg.life.xg;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.core.*;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

/**
 * Utility used to export a map.
 */
public class MapExporter {

	private static final Log log = LogFactory.getLog(MapExporter.class);

	private static final String COMPLEX = "complex";
	private static final String LEVEL = "level";
	private static final String HANDLER = "handler";
	private static final String ID = "id";
	private static final String REQUIRED = "required";
	private static final String SOURCE_FUNCTION = "sourcefunction";
	private static final String FUNCTION = "function";
	private static final String SOURCE_RULE = "sourcerule";
	private static final String MAPPING = "mapping";
	private static final String MAPPINGS = "mappings";
	private static final String OCCUR_SPECIFIC = "occurSpecific";
	private static final String FILTER = "filter";
	private static final String RULE = "rule";
	private static final String PRIMARY = "primary";
	private static final String DESCRIPTION = "description";
	private static final String ERROR_RULE = "ErrorRule";
	private static final String SYSTEM = "system";
	private static final String ROOT = "root";
	private static final String ALIAS = "alias";
	private static final String LABEL = "label";
	private static final String TYPE = "type";
	private static final String SEQUENCE = "sequence";
	private static final String TARGET = "target";
	private static final String SOURCE = "source";
	private static final String VIRTUAL_ROOT = "virtual-root";
	private static final String NAME = "name";
	private static final String FUNCTIONS = "functions";
	private static final String RULES = "rules";
	private static final String MAPPING_TREE = "mapping_tree";
	private static final String TARGETS = "targets";
	private static final String SOURCES = "sources";
	private static final String MAP = "map";

	private String map;
	private Set<String> builtRules = new HashSet<String>();
	private int nextMappingId = 1;

	/**
	 * The Constructor.
	 * 
	 * @param mapname the mapname
	 */
	public MapExporter(String mapname) {

		map = mapname;

		// Clean the cache? Necessary for repetetive performance testing.
		// DatabaseCache.removeMapFromCache(mapname);
	}

	/**
	 * Exports the map information.
	 * 
	 * @return the document in Xml format
	 * @throws Exception the exception
	 */
	public Document export() throws Exception {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.newDocument();
		Element root = doc.createElement(MAP);
		doc.appendChild(root);

		// Create top level containers
		Element sourcesE = doc.createElement(SOURCES);
		root.appendChild(sourcesE);
		Element targetsE = doc.createElement(TARGETS);
		root.appendChild(targetsE);
		Element mappingsE = doc.createElement(MAPPING_TREE);
		root.appendChild(mappingsE);
		Element rulesE = doc.createElement(RULES);
		root.appendChild(rulesE);
		Element funcsE = doc.createElement(FUNCTIONS);
		root.appendChild(funcsE);

		// First get map meta-data.
		XGEngineInput engineInput = new XGEngineInput();
		engineInput.setMap(map);
		GatewayInput input = new GatewayInput(engineInput);
		List<MapSourceRecord> mapSources = DatabaseCache.getMapSources(input);

		// Iterate over the source(s) and target(s).
		int sourceCount = 0;
		Schema targetSchema = null;
		for (MapSourceRecord nextDsrc : mapSources) {

			// First time through add top-level data.
			if (sourceCount == 0) {
				root.setAttribute(NAME, nextDsrc.getMapLabel());
				root.setAttribute(VIRTUAL_ROOT, nextDsrc.getVirtualRoot());
			}

			// It is a source
			Element sourceRoot;
			Element thisSource;
			if ("S".equals(nextDsrc.getMsrcType())) {
				sourceRoot = sourcesE;
				thisSource = doc.createElement(SOURCE);
			} else {
				sourceRoot = targetsE;
				thisSource = doc.createElement(TARGET);

				if ("X".equals(nextDsrc.getDsrcType())) {
					targetSchema = new Schema();
					targetSchema.setName(nextDsrc.getDataSource());
					targetSchema.setRoot(nextDsrc.getSchemaRoot());
					targetSchema.setSystem(nextDsrc.getDataSourceObj().getSystem());
				}
			}

			thisSource.setAttribute(SEQUENCE, nextDsrc.getSequence());
			// thisSource.setAttribute("id", "" + nextDsrc.getDsrcId());
			thisSource.setAttribute(TYPE, nextDsrc.getDsrcType());
			thisSource.setAttribute(LABEL, nextDsrc.getDsrcLabel());
			thisSource.setAttribute(NAME, nextDsrc.getDataSource());
			thisSource.setAttribute(ALIAS, nextDsrc.getAliasPath());
			thisSource.setAttribute(ROOT, nextDsrc.getSchemaRoot());
			thisSource.setAttribute(SYSTEM, nextDsrc.getSrcSystem());
			thisSource.setAttribute(ERROR_RULE, ""
					+ nextDsrc.getErrorRuleName());
			thisSource.setAttribute(DESCRIPTION, nextDsrc.getDescription());

			sourceRoot.appendChild(thisSource);
			sourceCount++;
			// log.info(nextDsrc);
		}

		// Get the mappings
		MapTreeBuilder mtnBuilder = new MapTreeBuilder(engineInput.getEnvKey());
		List<Mapping> allMappings = mtnBuilder.buildMappings(map, targetSchema);

		// Build the Mapping Tree.
		MapTreeNode rootMTN = mtnBuilder.build(allMappings);

		// Recursively exprot mapping tree.
		log.info(allMappings.size() + " mappings ...");
		log.info("Exporting");

		export(rootMTN, doc, mappingsE, rulesE, funcsE);
		return doc;
	}

	/**
	 * Exports the map information.
	 * 
	 * @param node the map tree node
	 * @param doc the document
	 * @param mappingsE the mappings Element
	 * @param rulesE the rules Element
	 * @param funcsE the funcs Element
	 * @throws Exception the exception
	 */
	private void export(MapTreeNode node, Document doc, Element mappingsE,
			Element rulesE, Element funcsE) throws Exception {

		Element nextMappingsE = doc.createElement("MapTreeNode");
		mappingsE.appendChild(nextMappingsE);
		nextMappingsE.setAttribute(NAME, node.getName());
		Mapping groupMapping = node.getGroupMapping();
		if (groupMapping != null) {
			String primary = groupMapping.getPrimary();
			if (primary != null) {
				nextMappingsE.setAttribute(PRIMARY, primary);
			}
			if (groupMapping.getTargetRule() != null) {
				if (!groupMapping.getTargetRule().isDefault()) {
					nextMappingsE.setAttribute(FILTER, groupMapping.getTargetRule().getHandlerClassName());
					addRule(doc, rulesE, RULE, groupMapping.getTargetRule());
				}
			}

			if (groupMapping.getOccurSpecific()) {
				nextMappingsE.setAttribute(OCCUR_SPECIFIC, "true");
			}
		}

		// Add all of the mappings on this MTN.
		List<Mapping> mtnMappings = node.getMappings();
		if (mtnMappings.size() > 0) {
			Element mappingsHolder = doc.createElement(MAPPINGS);
			nextMappingsE.appendChild(mappingsHolder);
			for (Mapping mapping : mtnMappings) {

				Element nextMapping = doc.createElement(MAPPING);
				mappingsHolder.appendChild(nextMapping);

				RuleFunction rule = mapping.getTargetRule();
				RuleFunction sourceRule = mapping.getSourceRule();
				RuleFunction func = mapping.getTargetFunction();
				RuleFunction sourceFunc = mapping.getSourceFunction();

				nextMapping.setAttribute(TARGET, mapping.getTargetNode());
				nextMapping.setAttribute(SOURCE, mapping.getSourceNode());

				// Rule 1 is the NO Rule rule, so don't add an attribute for
				// that.
				if (isValidExpr(rule)) {
					nextMapping.setAttribute(RULE, rule.getHandlerClassName());
				}
				if (isValidExpr(sourceRule)) {
					nextMapping.setAttribute(SOURCE_RULE, sourceRule.getHandlerClassName());
				}
				if (isValidExpr(func)) {
					nextMapping.setAttribute(FUNCTION, func.getHandlerClassName());
				}
				if (isValidExpr(sourceFunc)) {
					nextMapping.setAttribute(SOURCE_FUNCTION, sourceFunc.getHandlerClassName());
				}
				nextMapping.setAttribute(REQUIRED, "" + mapping.isRequired());

				nextMapping.setAttribute(ID, "" + nextMappingId);
				nextMappingId++;

				// Get rule if available.
				if (isValidExpr(rule)) {
					addRule(doc, rulesE, RULE, rule);
				}
				if (isValidExpr(sourceRule)) {
					addRule(doc, rulesE, RULE, sourceRule);
				}

				// Get function if available.
				if (isValidExpr(func)) {
					addRule(doc, funcsE, FUNCTION, func);
				}
				if (isValidExpr(sourceFunc)) {
					addRule(doc, funcsE, FUNCTION, sourceFunc);
				}
			}
		}

		// Recurse on children MTN.
		for (MapTreeNode nextChild : node.getChildren()) {
			export(nextChild, doc, nextMappingsE, rulesE, funcsE);
		}
	}

	/**
	 * Checks if Expression is valid.
	 * 
	 * @param rf the rule or function
	 * @return true, if expression is valid
	 */
	private boolean isValidExpr(RuleFunction rf) {

		if (rf == null) {
			return false;
		}
		if (rf.isDefault()) {
			return false;
		}
		return true;
	}

	/**
	 * Adds the rule to the map being exported.
	 * 
	 * @param doc the document
	 * @param parent the parent element
	 * @param name the name
	 * @param expr the rule or function expression
	 * @throws Exception the exception
	 */
	private void addRule(Document doc, Element parent, String name,
			RuleFunction expr) throws Exception {

		// Check to see if we already built the rule.
		if (builtRules.contains(expr.getHandlerClassName())) {
			return;
		}

		// Don't add rule 1
		if (expr.isDefault()) {
			return;
		}

		// Add it to the built rules set and add the element
		builtRules.add(expr.getHandlerClassName());

		Element ruleE = doc.createElement(name);
		parent.appendChild(ruleE);
		ruleE.setAttribute(LABEL, expr.getName());
		ruleE.setAttribute(HANDLER, expr.getHandlerClassName());
		ruleE.setAttribute(LEVEL, expr.getRuleLevel());
		ruleE.setAttribute(COMPLEX, (expr.isComplex() ? "Y" : "N"));
	}

	public static void main(String argv[]) throws Exception {

		if (argv.length < 4) {
			log.info("Usage: sys-config-file user pwd map-name output-file");
			System.exit(1);
		}

		int perfCount = 1;

		EnvironmentInitializer.init(MapExporter.class.getClassLoader());
		// DatabaseCache.setUser(argv[1], argv[2]);

		log.info("Exporting map '" + argv[3] + "' ...");
		long totalTime = 0;
		Document doc = null;
		for (int i = 0; i < perfCount; i++) {
			MapExporter tool = new MapExporter(argv[3]);
			long startTime = System.currentTimeMillis();
			doc = tool.export();
			long endTime = System.currentTimeMillis();

			log.info("Export Time: " + ((endTime - startTime) / 1000.0));
			totalTime += (endTime - startTime);
		}

		log.info("Average time: " + (((double)totalTime / perfCount) / 1000.0));

		// Bail here if testing peformance.
		if (perfCount > 1) {
			return;
		}
		StringBuffer sb = DOMUtil.getDocumentAsBuffer(doc);

		if (argv.length > 4) {
			String outputFile = argv[4];
			String contents = sb.toString();
			BufferedWriter bwriter = null;
			try {
				bwriter = new BufferedWriter(new FileWriter(outputFile));
				bwriter.write(contents, 0, contents.length());
			} finally {
				FileUtil.safeClose(bwriter);
			}
		} else {
			log.info(sb.toString());
		}
		System.exit(0);
	}
}
