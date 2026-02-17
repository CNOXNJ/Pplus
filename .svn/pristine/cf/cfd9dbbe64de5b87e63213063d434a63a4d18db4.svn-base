/*
 * Modifications: Technical Enhancement #T0092,#T0106,#T0120
 * ENH880 :	Webservice Input Data Filter Support
*/
package com.csc.fsg.life.xg.ws;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.xml.rpc.server.ServiceLifecycle;
import javax.xml.soap.Name;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.common.config.EnvDbInfoBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.sm.arch.IInputDataFilter;

/**
 * Simple message-style service sample.
 */
public class LifeWebService extends BaseXMLGEvent implements ServiceLifecycle {

	private static final String WS_INVOCATION_ORIGIN = "W";
	/**
	 * These variables change for each request and thus are stored on a per
	 * thread basis.
	 */
	private static ThreadLocal<Map<String, String>> threadHeaders = new ThreadLocal<Map<String,String>>();
	private static ThreadLocal<Map<String,Object>> inputFields = new ThreadLocal<Map<String,Object>>();
	private void setHeaders(Map<String, String> headers) {

		threadHeaders.set(headers);
	}

	public Map<String, String> getHeaders() {

		return threadHeaders.get();
	}

	private void saveServiceInputFields(Document requestDoc) {
		Map<String,Object> fieldStore = new HashMap<String,Object>();
		// Get namespace data so that it can be sent back in the returned
		// document (if both are xml).
		Element docElem = requestDoc.getDocumentElement();
		NamespaceInfo nsInfo = getNamespaceInfo(docElem);
		fieldStore.put("NamespaceInfo", nsInfo);

		// Get TransRefGuid so that it can be sent back in the returned
		// document.
		Element reqElem = (Element) findChild(docElem, "TXLifeRequest");
		if (reqElem != null) {
			Element guidElem = (Element) findChild(reqElem, "TransRefGUID");
			if (guidElem != null) {
				Node n = guidElem.getFirstChild();
				if (n != null) {
					String transRefGUID = n.getNodeValue();
					if (transRefGUID != null) {
						fieldStore.put("TransRefGUID", transRefGUID);
					}
				}
			}
			Element typeElem = (Element) findChild(reqElem, "TransType");
			if (typeElem != null) {
				String transType = typeElem.getAttribute("tc");
				fieldStore.put("TransType", transType);
			}

			Element subTypeElem = (Element) findChild(reqElem, "TransSubType");
			if (subTypeElem != null) {
				String transSubType = subTypeElem.getAttribute("tc");
				fieldStore.put("TransSubType", transSubType);
			}
		}

		inputFields.set(fieldStore);
	}

	public Object getServiceInputField(String inputField) {
		Map<String,Object> fieldStore = inputFields.get();
		return fieldStore.get(inputField);
	}

	/**
	 * Service initialization.
	 */
	public void init(Object ctx) {

		EnvironmentInitializer.init(this.getClass().getClassLoader());

		// The properties are stored in the config file
		// NOTE: This is AXIS specific - must change if we
		// decide to use another implementation.
		org.apache.axis.MessageContext context = org.apache.axis.MessageContext.getCurrentContext();

		String acordServiceStr = (String) context.getProperty("acord");
		if ((acordServiceStr != null) && acordServiceStr.trim().equals("false"))
			acordService = false;

		controllerBean = new ControllerBean(context);
	}

	/**
	 * This method allows the user to configure the service's error and success
	 * maps. If they wish to use a different map that the standard maps they can
	 * override them in the properties of the service.
	 */
	public String getMap(String mapName) {

		// The properties are stored in the config file
		// NOTE: This is AXIS specific - must change if we
		// decide to use another implementation.
		org.apache.axis.MessageContext context = org.apache.axis.MessageContext.getCurrentContext();
		String overrideMap = (String) context.getProperty(mapName);
		if ((overrideMap != null) && (overrideMap.trim().length() > 0))
			return overrideMap;

		// No override, so use default name.
		return mapName;
	}

	/**
	 * Nothing to do at cleanup time.
	 */
	public void destroy() {

	}

	/**
	 * Main Web Service Driver method. This method uses the literal/document
	 * style.
	 */
	public Document service(Document requestDoc) {

		long startTime = System.currentTimeMillis();
		TimeData data = new TimeData();

		profileLog(data, "Starting Service: " + getClass().getName());

		String guidValue = "";
		String typeValue = "";
		String subTypeValue = "";
		try {
			// SAVE INPUT XML FIELDS FOR RETURNING WITH RESPONSE
			saveServiceInputFields(requestDoc);
			guidValue = (String) getServiceInputField("TransRefGUID");
			typeValue = (String) getServiceInputField("TransType");
			subTypeValue = (String) getServiceInputField("TransSubType");

			// SAVE SERVICE HEADER PARAMETERS
			org.apache.axis.MessageContext context = org.apache.axis.MessageContext.getCurrentContext();
			SOAPMessage message = context.getRequestMessage();
			HashMap<String, String> headers = processHeaders(message);
			setHeaders(headers);

			// BUILD SERVICE PARAM & USER CONTEXT
			ServiceParam serviceParam = initServiceParam();
			UserContext userContext = serviceParam.getUserContext();
			controllerBean.setUserContext(userContext);
			controllerBean.setRequestDocument(requestDoc);
			controllerBean.setSeriviceParam(serviceParam);
			ConfigurationWrapper.getInstance().updateControllerBean(controllerBean);
			
			try {
				IInputDataFilter inputDataFilter = controllerBean.getInputDataFilter();
				if( inputDataFilter != null )
					inputDataFilter.filterData(requestDoc);
			} catch (RuntimeException e) {
				log.error("Invalid Data Filter", e);
			}
			// Apply configuration overrides from the headers
			updateOverrides(headers);
			updateServiceParam(serviceParam);
			log.info("ControllerBean state:" + controllerBean);

			// PERFORM THE SERVICE IN THE DERIVED CLASS.
			ILifeWebService iService = (ILifeWebService) Class.forName(controllerBean.getServiceClassName()).newInstance();
			iService.init(context);
			Document resultDoc = iService.getResponseDoc(this, requestDoc, serviceParam, data);

			// IF THIS IS AN ACORD RESPONSE, ADD IN GUIID, DATE, AND TIME FROM
			// THE INPUT.
			if (acordService)
				updateAcordDoc(resultDoc, guidValue, typeValue, subTypeValue, userContext);

			// DUMP PERFORMANCE HEADER INFORMATION INTO SOAP HEADERS
			long webServiceTime = (System.currentTimeMillis() - startTime);
			log.info("Web service time: " + (webServiceTime / 1000.0));
			log.info("Service time: " + (data.serviceTime / 1000.0));
			org.apache.axis.Message responseMessage = context.getResponseMessage();
			org.apache.axis.message.SOAPEnvelope env = responseMessage.getSOAPEnvelope();
			org.apache.axis.message.SOAPHeaderElement timeHeader = new org.apache.axis.message.SOAPHeaderElement(
					"http://vantage", "webServiceTime",
					Long.valueOf(webServiceTime));
			timeHeader.setActor("LifeWebService");

			env.addHeader(timeHeader);
			timeHeader = new org.apache.axis.message.SOAPHeaderElement(
					"http://vantage", "serviceTime", Long.valueOf(data.serviceTime));
			timeHeader.setActor("LifeWebService");
			env.addHeader(timeHeader);

			// Return the result document.
			profileLog(data, "Service Completed.");
			return resultDoc;
		} catch (XGException xge) {
			log.error("", xge);
			return buildAcordErrorDoc(xge, guidValue, typeValue);
		}
		// TODO: What error in this case.
		catch (Throwable e) {
			profileLog(data, "Error in processing or replying to a message");
			log.error("Error in processing or replying to a message", e);
			return null;
		}
	}

	private void updateOverrides(HashMap<String, String> headers) {
		ApplicationEnvironmentBean envBean = getApplicationEnvironmentBean();
		if (headers.containsKey("mroindicator")) {
			String attr = headers.get("mroindicator");
			if (attr != null && !attr.trim().equals(""))
				controllerBean.setMroIndicator(attr);
		}
		if (headers.containsKey("mrocontrolregion")) {
			String attr = headers.get("mrocontrolregion");
			if (attr != null && !attr.trim().equals(""))
				controllerBean.setMroControlRegion(attr);
		}
		if (headers.containsKey("filecodes")) {
			String filecodes = headers.get("filecodes");
			if (filecodes != null && !filecodes.trim().equals("")) {
				Map envDbInfo = envBean.getEnvDbInfo();
				Iterator itt = envDbInfo.keySet().iterator();
				while (itt.hasNext()) {
					EnvDbInfoBean nextDbInfo = (EnvDbInfoBean) envDbInfo.get(itt.next());
					if (nextDbInfo.getTableType().equals("data")) {
						nextDbInfo.setName("" + filecodes.charAt(0));
					} else {
						nextDbInfo.setName("" + filecodes.charAt(1));
					}
				}
			}
		}

	}

	private ServiceParam initServiceParam() throws XGException {
		UserContext userContext = (UserContext) getBean("userContext");
		ServiceParamBuilder paramBuilder = new ServiceParamBuilder(userContext);
		ApplicationEnvironmentBean envBean = getApplicationEnvironmentBean();
		org.apache.axis.MessageContext context = org.apache.axis.MessageContext.getCurrentContext();

		// Get user name and pwd.
		String user = context.getUsername();
		String pwd = context.getPassword();

// SHK
		if (((user == null) || user.trim().equals("")) && (pwd == null)) {
// SHK
			// GET DEFAULTS, IF DEFINED
			ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
			EnvironmentInitializer mapperEnv = EnvironmentInitializer.getMapperEnv();
			EnvironmentBean xgEnvBean = config.getEnvironmentBean(mapperEnv.getEnvKey());
			user = xgEnvBean.getDefaultUserName();
			pwd = xgEnvBean.getDefaultPassword();
		}
		ServiceParam serviceParam;
		try {
// SHK
			serviceParam = (ServiceParam) logon(envBean, user, pwd, paramBuilder);
// SHK
		} catch (BusinessException e) {
			log.error("", e);
			throw new XGException(e.getMessage());
		}
		return serviceParam;
	}

	private void updateServiceParam(ServiceParam param) {
		if (controllerBean != null) {
			param.setErrorOverrideInd(controllerBean.getOverrideErrors());
			param.setReturnOverriddenErrors(controllerBean.getReturnOverrides().equalsIgnoreCase("Y") ? true
					: false);
			param.setRealtimeInd(controllerBean.getRtdcInd());
			param.setMroControlRegion(controllerBean.getMroControlRegion());
			param.setMroIndicator(controllerBean.getMroIndicator().equalsIgnoreCase("Y") ? true
					: false);
			param.setInvocationOrigin(WS_INVOCATION_ORIGIN);
		}
	}

	/**
	 * Method to build the application environment bean for the current service.
	 */
	public Object getBean(String string) {
		return EnvironmentFactory.getAppContext().getBean(string);
	}

	public ApplicationEnvironmentBean getApplicationEnvironmentBean() {
		// Get the app env bean for the specified environment.
		CommonApplicationConfigBean appContext = (CommonApplicationConfigBean) getBean("AppConfigContext");
		ApplicationEnvironmentBean appEnvBean = appContext.getEnvironment(controllerBean.getSystem());
		ApplicationEnvironmentBean.setEnvironment(appEnvBean);
		controllerBean.setConverter(appEnvBean.getConverter());
		return appEnvBean;
	}

	/**
	 * Process the headers into a hash map. For easier acces by application.
	 */
	private HashMap<String, String> processHeaders(SOAPMessage message) {

		HashMap<String, String> headers = new HashMap<String, String>();
		try {
			SOAPPart sp = message.getSOAPPart();
			SOAPEnvelope se = sp.getEnvelope();
			SOAPHeader header = se.getHeader();
			for (Iterator itt = header.examineHeaderElements("LifeWebService"); itt.hasNext();) {
				SOAPHeaderElement nextHeader = (SOAPHeaderElement) itt.next();
				Name nextHeaderName = nextHeader.getElementName();
				String localName = nextHeaderName.getLocalName();
				String headerValue = nextHeader.getValue();
				if (headerValue != null)
					headers.put(localName, headerValue);
			}
		} catch (SOAPException e) {
			log.error("", e);
		}
		return headers;
	}
// SHK
	public Object logon(ApplicationEnvironmentBean env, String userId, String password, ServiceParamBuilder paramBuilder)  throws BusinessException {
		UserContext userContext = paramBuilder.getUserContext();

		try {
			userContext = new XMLGRuntimeUserContext();
			userContext.setApplicationEnvironmentBean(env);
			userContext.login(userId, password);
		}
		catch(GeneralSecurityException e) {
			throw new SecurityException(e);
		}

		ServiceParam param = new ServiceParam();
		param.setUserContext(userContext);
		return param;
	}
// SHK
}
