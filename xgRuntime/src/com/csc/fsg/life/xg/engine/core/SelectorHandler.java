package com.csc.fsg.life.xg.engine.core;

import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.Selector;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * The Class SelectorHandler.
 */
public class SelectorHandler {

	private static final Log log = LogFactory.getLog(SelectorHandler.class);
	private MapElementHandler2 handler;

	/** Selectors for the data sources passed in. */
	protected List<Selector> selectors = new ArrayList<Selector>();

	/**
	 * The Constructor.
	 *
	 * @param mapElementHandler the MapElementHandler2
	 * @param dataSourceIds the data source ids
	 */
	public SelectorHandler(MapElementHandler2 mapElementHandler,
	        List<DataSource> dataSources) {

		this.handler = mapElementHandler;
		// Get the selectors for this sourcePath.
		try {
			if (dataSources != null && (!dataSources.isEmpty())) {
				// only ever one source for XML source and that is
				// what selectors are for.
				DataSource dataSource = dataSources.get(0);
				selectors.addAll(dataSource.getSelectorList());
			}
			// System.out.println("" + i + " selectors found.");
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Finds a matchins selector for the given starting node, and desired target
	 * node.
	 *
	 * @param primary the primary
	 * @param desiredSource the desired source
	 * @return the XGSELECTOR model
	 */
	public Selector findMatchingSelector(TreeNode primary,
	        String desiredSource) {

		for (Iterator<Selector> ittA = selectors.iterator(); ittA.hasNext();) {
			Selector nextSelector = ittA.next();

			// Check the selector source for a match.
			if (NodeSelector.isSubPath(primary, nextSelector.getSourcePath())) {
				// Selector source matches, now check the target.
				if (NodeSelector.isSubPath(nextSelector.getTargetPath(), desiredSource)) {
					return nextSelector;
				}
			}
		}

		// Selector not foound, so return null.
		return null;
	}

	/**
	 * Find selector results in cache.
	 *
	 * @param selectorCache the selector cache
	 * @param desiredSource the desired source
	 * @return the list of selectors
	 */
	static public List<TreeNode> findSelectorResultsInCache(Map<String, List<TreeNode>> selectorCache,
	        String desiredSource) {

		Set<Entry<String, List<TreeNode>>> entries = selectorCache.entrySet();
		for (Iterator<Entry<String, List<TreeNode>>> itt = entries.iterator(); itt.hasNext();) {
			Entry<String, List<TreeNode>> nextEntry = itt.next();
			String selectorTarget = nextEntry.getKey();

			if (NodeSelector.isSubPath(selectorTarget, desiredSource)) {
				return nextEntry.getValue();
			}
		}
		return null;
	}

	/**
	 * Process a selector.
	 *
	 * @param primary the primary
	 * @param selector the selector
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<TreeNode> select(TreeNode primary, Selector selector)
	        throws XGException {

		// Select nodes from primary that match the selector
		// source path.
		List<TreeNode> selectorSource = NodeSelector.selectNodes(primary, selector.getSourcePath());
		handler.dlog("Selector source: "
		        + handler.dumpNodeList(selectorSource, true));

		if (selectorSource == null || selectorSource.size() == 0) {
			return new ArrayList<TreeNode>();
		}

		// If more than one matches, throw an error.
		if (selectorSource.size() > 1) {
			throw new XGException("Document contains multiple selector sources '"
			        + selector.getSourcePath() + "'for primary.");
		}

		TreeNode selectorSourceNode = selectorSource.get(0);

		// Create an instance of the selector class.
		IXGSelector selectorObj = null;
		try {
			URLClassLoader xgClassLoader = EnvironmentInitializer.getInstance(handler.getGatewayInput().getEnvKey()).getXgClassLoader();
			Class<?> clazz = Class.forName("com.csc.fsg.life.xg.engine.selectors."
			        + selector.getSelectorFunctn(), false, xgClassLoader);

			selectorObj = (IXGSelector) clazz.newInstance();
		} catch (Exception ex) {
			throw new XGException("Error creating selector class: "
			        + selector.getSelectorFunctn() + " "
			        + ex.getClass().getName() + " " + ex.getMessage());
		}

		// Execute the selector.
		return selectorObj.select(selectorSourceNode);
	}
}
