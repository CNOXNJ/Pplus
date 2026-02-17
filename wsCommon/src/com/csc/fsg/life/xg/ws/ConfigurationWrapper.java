/*
 * Modifications: Technical Enhancement #T0092,#T0120
 * ENH880 :	Webservice Input Data Filter Support
 */
package com.csc.fsg.life.xg.ws;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.core.MapElementHandler2;
import com.csc.fsg.life.xg.engine.core.RuleHandler2;
import com.csc.fsg.life.xg.engine.core.SelectorHandler;
import com.csc.fsg.life.xg.engine.core.XGContext;
import com.csc.fsg.life.xg.engine.utils.DatabaseCache;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.schema.XMLTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;

public class ConfigurationWrapper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private static ConfigurationWrapper wrapperInstance = null;
	private Map<String, List<String>> serviceNames = new HashMap<String, List<String>>();

	/**
	 * Constructor for ConfigurationWrapper.
	 * 
	 * @throws XGException
	 */
	private ConfigurationWrapper() throws XGException {
		initialize();
	}

	public static synchronized ConfigurationWrapper getInstance()
			throws XGException {
		if (wrapperInstance == null)
			wrapperInstance = new ConfigurationWrapper();
		return wrapperInstance;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	protected ConfigurationWrapper clone() throws CloneNotSupportedException {
		// SINGLETON CLASS NO CLONING
		throw new CloneNotSupportedException();
	}

	/**
	 * @throws XGException
	 */
	private void initialize() throws XGException {
		
		String[] serviceBeanNames = EnvironmentFactory.getAppContext().getBeanNamesForType(ServiceConfigBean.class);
		for (String sBeanName : serviceBeanNames) {
			ServiceConfigBean serviceBean = (ServiceConfigBean)EnvironmentFactory.getAppContext().getBean(sBeanName);
			String serviceEventID = serviceBean.getEventID();
			List<String> serviceList = serviceNames.get(serviceEventID);
			if( serviceList == null){
				serviceList = new ArrayList<String>();
				serviceNames.put(serviceEventID, serviceList);				
			}
			serviceList.add(sBeanName);			
		}
	}

	/**
	 * @param controllerBean
	 * @throws XGException
	 */
	public void updateControllerBean(ControllerBean controllerBean)
			throws XGException {
		
		if ( controllerBean.getEventId().equals("Mapper")){
			// NO UPDATE NEEDED
			return;
		}
		List<String> servicesList = serviceNames.get(controllerBean.getEventId());
		log.info("Number of Services Loaded" + servicesList.size());
		Iterator<String> servicesIter = servicesList.iterator();
		ServiceConfigBean service = null;
		boolean servRulePassed = false;
		while (servicesIter.hasNext()) {
			String beanName = servicesIter.next();
			service = (ServiceConfigBean)EnvironmentFactory.getAppContext().getBean(beanName);
			servRulePassed = processRule(controllerBean, service.getServiceRule());
			if( servRulePassed ) break;
		}
		if( servRulePassed && service != null ){
			// SET DEFAULTS
			setDefaults(controllerBean,service);
		}
		else{
			throw new XGException("Failed to identify the service: All service rules failed");
		}
	}

	private void setDefaults(ControllerBean controllerBean, ServiceConfigBean service) {
		controllerBean.setRequestMap(service.getRequestMap());
		controllerBean.setResponseMap(service.getResponseMap());
		controllerBean.setCopybookChange(service.getCopybookChange());
		controllerBean.setServiceBean(service.getServiceBean());
		controllerBean.setPrequeryMap(service.getPrequeryMap());
		controllerBean.setClassMetaData(service.getClassMetaData());
		controllerBean.setInputDataFilter(service.getDataFilter());
		controllerBean.setDesignerId(service.getDesignerId());

		
		if( service.getRtdc() != null ) controllerBean.setRtdcInd(service.getRtdc());
		if( service.getOverrideErrors() != null ) controllerBean.setOverrideErrors(service.getOverrideErrors());
		if( service.getReturnOverrides() != null ) controllerBean.setReturnOverrides(service.getReturnOverrides());
		if( service.getServiceClassName() != null ) controllerBean.setServiceClassName(service.getServiceClassName());
		if( service.getMroControlRegion() != null ) controllerBean.setMroControlRegion(service.getMroControlRegion());
		if( service.getMroIndicator() != null ) controllerBean.setMroIndicator(service.getMroIndicator());
		if( service.getHostCode() != null ) controllerBean.setHostCode(service.getHostCode());
		if( service.getForceUpCase() != null ) controllerBean.setForceUpCase(service.getForceUpCase());
		if( service.getUseResponseAlways() != null ) controllerBean.setUseResponseAlways(service.getUseResponseAlways());
	}

	private boolean processRule(ControllerBean bean, String rule)
			throws XGException {
		if (rule == null)
			return false;

		try {
			RuleFunction model = DatabaseCache.getServiceRuleModel(rule);

			if (model != null) {
				log.info("Evaluating rule..." + rule);
				Document doc = bean.getRequestDocument();
				XGEngineInput input = new XGEngineInput();
				input.setInput(doc);

				MapElementHandler2 maphandler = new MapElementHandler2(
						new GatewayInput(input), null, null);

				RuleHandler2 rulehandler = new RuleHandler2(maphandler);

				XMLNode xmlRootNode = new XMLNode(doc.getDocumentElement());
				XMLTreeModel docModel = new XMLTreeModel(xmlRootNode);
				TreeNode root = (TreeNode) ((TreeModel) docModel).getRoot();
				ArrayList prim = new ArrayList();
				prim.add(root);

				XGContext context = new XGContext(new SelectorHandler(
						maphandler, null));
				context.setUserContext(bean.getUserContext());
				context.setSeriviceParam(bean.getServiceParam());
				context.reuse(null, null, prim, root, null);

				Rule r = (Rule) model;

				boolean result = rulehandler.evaluate(context, r);
				log.info(result ? "Passed " + rule : rule + " Failed ");
				return result;
			}
		} catch (Exception e) {
			log.error("Failed to evaluate rules to identify the requested service.", e);
			throw new XGException(
					"Failed to evaluate rules to identify the requested service." + e.getMessage());
		}

		return false;
	}
}
