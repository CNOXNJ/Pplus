/*
 * Created on Oct 9, 2006
 */
package com.csc.fsg.life.om;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;

import org.w3c.dom.Document;

import com.csc.fsg.life.om.dao.model.IXmIndex;
import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.core.MapElementHandler2;
import com.csc.fsg.life.xg.engine.core.RuleHandler2;
import com.csc.fsg.life.xg.engine.core.SelectorHandler;
import com.csc.fsg.life.xg.engine.core.XGContext;
import com.csc.fsg.life.xg.engine.utils.DatabaseCache;
import com.csc.fsg.life.xg.treemodels.schema.XMLTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;

/**
 * @author mgandham
 */
public class OMRequestObject {

	private IXmIndex iXmIndx = null;
	private Document requestDoc = null;
	private OMConfigBean omConfigBean = null;

	public OMRequestObject(IXmIndex iXmIndx) throws Exception {

		this.iXmIndx = iXmIndx;
		requestDoc = OMUtils.createRequestDocument(iXmIndx);
		omConfigBean = OMConfigBean.getBean();
	}

	public Document getRequestDoc() {

		return requestDoc;
	}

	public List<MapConfigBean> getMapConfigs() {

		Map<String, Map<String, MapConfigBean>> allEvents = omConfigBean.getEvents();
		List<MapConfigBean> filteredMaps = new ArrayList<MapConfigBean>();
		Map<String, MapConfigBean> mapProps = allEvents.get(iXmIndx.getTransactionCode().trim());

		if (mapProps == null) {
			return filteredMaps;
		}
		Set<Entry<String, MapConfigBean>> entries = mapProps.entrySet();
		for (Entry<String, MapConfigBean> entry : entries) {
			String rule = entry.getKey();

			if (processRule(rule)) {
				MapConfigBean mapConfigBean = entry.getValue();
				filteredMaps.add(mapConfigBean);
			}
		}
		return filteredMaps;
	}

	private boolean processRule(String rule) {

		if (rule == null)
			return false;

		try {
			RuleFunction model = DatabaseCache.getServiceRuleModel(rule);

			if (model != null) {
				System.out.println("Evaluating rule..." + rule);
				XGEngineInput input = new XGEngineInput();
				input.setInput(requestDoc);

				MapElementHandler2 maphandler = new MapElementHandler2(new GatewayInput(input), null, null);

				RuleHandler2 rulehandler = new RuleHandler2(maphandler);

				XMLNode xmlRootNode = new XMLNode(requestDoc.getDocumentElement());
				XMLTreeModel docModel = new XMLTreeModel(xmlRootNode);
				TreeNode root = (TreeNode) ((TreeModel) docModel).getRoot();
				List<TreeNode> prim = new ArrayList<TreeNode>();
				prim.add(root);

				XGContext context = new XGContext(new SelectorHandler(maphandler, null));
				context.reuse(null, null, prim, root, null);

				Rule r = (Rule) model;

				boolean result = rulehandler.evaluate(context, r);
				System.out.println(result ? "Passed " + rule : rule + " Failed ");
				return result;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
