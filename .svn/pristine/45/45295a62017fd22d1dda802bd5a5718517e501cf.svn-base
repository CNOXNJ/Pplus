/*
 * Modifications: Technical Enhancement #T0092,#T0120
 * ENH880 :	Webservice Input Data Filter Support
 */
package com.csc.fsg.life.xg.ws;

import java.util.Iterator;

import javax.xml.soap.Name;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.sm.arch.IInputDataFilter;
import com.csc.fsg.life.xg.sm.arch.XgCopyobjectService;

/**
 * @author ddas5
 */
public class ControllerBean {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	// from server-config.wsdd file
	private String serviceName;
	private String eventId;
	private String system;
	private String className;
	private String allowedMethods;

	// from webServices.xml
	private XgCopyobjectService serviceBean;
	private String requestMap;
	private String responseMap;
	private String prequeryMap;
	private String classMetaData;
	private String copybookChange;
	private String overrideErrors;
	private String returnOverrides;
	private String rtdc;
	private String mroIndicator = "N";
	private String mroControlRegion;
	private String serviceClassName;
	private String hostCode;
	private String forceUpCase;

	private UserContext userContext;
	private ServiceParam serviceParam;
	private Converter converter;
	private String designerId;

	private Document requestDocument;
	private boolean useResponseAlways;
	private IInputDataFilter inputDataFilter;

	/**
	 * Constructor for ControllerBean.
	 */
	public ControllerBean(Object ctx) {
		init(ctx);
	}

	public ControllerBean(XMLGEventRequest context) {
		String serviceName = context.getServiceName();
		String eventId = context.getTransactionType();
		String system = context.getSystem();

		if (serviceName == null || eventId == null || system == null) {
			log.error("Controller Bean not Initialized,Missing required params System, EvnetId, Service");
			return;
		}
		this.serviceName = serviceName;
		this.eventId = eventId;
		this.system = system;
	}

	private void init(Object ctx) {
		org.apache.axis.MessageContext context = (org.apache.axis.MessageContext) ctx;

		String serviceName = (String) context.getTargetService();
		String eventId = (String) context.getProperty("transactionType");
		String system = (String) context.getProperty("system");


		if (serviceName == null || eventId == null || system == null)
			return;
		this.serviceName = serviceName;
		this.eventId = eventId;
		this.system = system;
		this.allowedMethods = (String) context.getProperty("allowedMethods");
		this.className = (String) context.getProperty("className");

		this.serviceClassName = (String) context.getProperty("serviceClassName");
		this.mroIndicator = (String) context.getProperty("mroIndicator");
		this.mroControlRegion = (String) context.getProperty("mroControlRegion");
		this.rtdc = (String) context.getProperty("rtdc");
		this.overrideErrors = (String) context.getProperty("overrideErrors");
		this.returnOverrides = (String) context.getProperty("returnOverrides");
		this.hostCode = (String) context.getProperty("hostCode");
		this.forceUpCase = (String) context.getProperty("forceUpCase");

		processSystemOverride(context);
	}

	private void processSystemOverride(org.apache.axis.MessageContext context) {
		SOAPMessage message = context.getRequestMessage();
		try {
			SOAPPart sp = message.getSOAPPart();
			SOAPEnvelope se = sp.getEnvelope();
			SOAPHeader header = se.getHeader();
			for (Iterator itt = header.examineHeaderElements("LifeWebService"); itt.hasNext();) {
				SOAPHeaderElement nextHeader = (SOAPHeaderElement) itt.next();
				Name nextHeaderName = nextHeader.getElementName();
				String localName = nextHeaderName.getLocalName();
				if (localName.equals("system")) {
					this.system = nextHeader.getValue();
					return;
				}
			}
		} catch (SOAPException e) {
			log.error("", e);
		}
	}

	/**
	 * Returns the eventId.
	 * 
	 * @return String
	 */
	public String getEventId() {
		return eventId;
	}

	/**
	 * Returns the mroControlRegion.
	 * 
	 * @return String
	 */
	public String getMroControlRegion() {
		return mroControlRegion;
	}

	/**
	 * Returns the mroIndicator.
	 * 
	 * @return String
	 */
	public String getMroIndicator() {
		return mroIndicator;
	}

	/**
	 * Returns the overrideErrors.
	 * 
	 * @return String
	 */
	public String getOverrideErrors() {
		return overrideErrors;
	}

	/**
	 * Returns the requestMap.
	 * 
	 * @return String
	 */
	public String getRequestMap() {
		return requestMap;
	}

	/**
	 * Returns the responseMap.
	 * 
	 * @return String
	 */
	public String getResponseMap() {
		return responseMap;
	}

	/**
	 * Returns the prequeryMap.
	 * 
	 * @return String
	 */
	public String getPrequeryMap() {
		return prequeryMap;
	}

	/**
	 * Returns the classMetaData file.
	 * 
	 * @return String
	 */
	public String getClassMetaData() {
		return classMetaData;
	}

	/**
	 * Returns the returnOverrides.
	 * 
	 * @return String
	 */
	public String getReturnOverrides() {
		return returnOverrides;
	}

	/**
	 * Returns the rtdcInd.
	 * 
	 * @return String
	 */
	public String getRtdcInd() {
		return rtdc;
	}

	/**
	 * Returns the serviceName.
	 * 
	 * @return String
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * Returns the system.
	 * 
	 * @return String
	 */
	public String getSystem() {
		return system;
	}

	/**
	 * Returns the serviceClassName.
	 * 
	 * @return String
	 */
	public String getServiceClassName() {
		return serviceClassName;
	}

	/**
	 * Returns the hostCode.
	 * 
	 * @return String
	 */
	public String getHostCode() {
		return hostCode;
	}

	/**
	 * Returns the forceUpCase.
	 * 
	 * @return String
	 */
	public String getForceUpCase() {
		return forceUpCase;
	}

	public String getCopybookChange() {
		return copybookChange;
	}

	/**
	 * Sets the eventId.
	 * 
	 * @param eventId The eventId to set
	 */
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	/**
	 * Sets the mroControlRegion.
	 * 
	 * @param mroControlRegion The mroControlRegion to set
	 */
	public void setMroControlRegion(String mroControlRegion) {
		this.mroControlRegion = mroControlRegion;
	}

	/**
	 * Sets the mroIndicator.
	 * 
	 * @param mroIndicator The mroIndicator to set
	 */
	public void setMroIndicator(String mroIndicator) {
		this.mroIndicator = mroIndicator;
	}

	/**
	 * Sets the overrideErrors.
	 * 
	 * @param overrideErrors The overrideErrors to set
	 */
	public void setOverrideErrors(String overrideErrors) {
		this.overrideErrors = overrideErrors;
	}

	/**
	 * Sets the requestMap.
	 * 
	 * @param requestMap The requestMap to set
	 */
	public void setRequestMap(String requestMap) {
		this.requestMap = requestMap;
	}

	/**
	 * Sets the responseMap.
	 * 
	 * @param responseMap The responseMap to set
	 */
	public void setResponseMap(String responseMap) {
		this.responseMap = responseMap;
	}

	/**
	 * Sets the prequeryMap.
	 * 
	 * @param prequeryMap The prequeryMap to set
	 */
	public void setPrequeryMap(String prequeryMap) {
		this.prequeryMap = prequeryMap;
	}

	/**
	 * Sets the classMetaData file.
	 * 
	 * @param classMetaData The classMetaData to set
	 */
	public void setClassMetaData(String classMetaData) {
		this.classMetaData = classMetaData;
	}

	/**
	 * Sets the returnOverrides.
	 * 
	 * @param returnOverrides The returnOverrides to set
	 */
	public void setReturnOverrides(String returnOverrides) {
		this.returnOverrides = returnOverrides;
	}

	/**
	 * Sets the rtdcInd.
	 * 
	 * @param rtdcInd The rtdcInd to set
	 */
	public void setRtdcInd(String rtdcInd) {
		this.rtdc = rtdcInd;
	}

	/**
	 * Returns the reuqestDocument.
	 * 
	 * @return Document
	 */
	public Document getRequestDocument() {
		return requestDocument;
	}

	/**
	 * Sets the reuqestDocument.
	 * 
	 * @param reuqestDocument The reuqestDocument to set
	 */
	public void setRequestDocument(Document requestDocument) {
		this.requestDocument = requestDocument;
	}

	/**
	 * Sets the serviceClassName.
	 * 
	 * @param serviceClassName The serviceClassName to set
	 */
	public void setServiceClassName(String serviceClassName) {
		this.serviceClassName = serviceClassName;
	}

	/**
	 * Sets the hostCode.
	 * 
	 * @param hostCode The hostCode to set
	 */
	public void setHostCode(String hostCode) {
		this.hostCode = hostCode;
	}

	/**
	 * Sets the forceUpCase.
	 * 
	 * @param forceUpCase The forceUpCase to set
	 */
	public void setForceUpCase(String forceUpCase) {
		this.forceUpCase = forceUpCase;
	}

	public void setCopybookChange(String copybookChange) {
		this.copybookChange = copybookChange;
	}

	/**
	 * @return a <code>String</code> representation of this object.
	 */
	public String toString() {

		final String INDENT = ", ";
		StringBuffer retValue = new StringBuffer();
		retValue.append("ControllerBean [ ");
		retValue.append(super.toString()).append(INDENT);
		retValue.append("allowedMethods = ").append(this.allowedMethods).append(INDENT);
		retValue.append("classMetaData = ").append(this.classMetaData).append(INDENT);
		retValue.append("className = ").append(this.className).append(INDENT);
		retValue.append("converter = ").append(this.converter).append(INDENT);
		retValue.append("copybookChange = ").append(this.copybookChange).append(INDENT);
		retValue.append("designerId = ").append(this.designerId).append(INDENT);
		retValue.append("eventId = ").append(this.eventId).append(INDENT);
		retValue.append("forceUpCase = ").append(this.forceUpCase).append(INDENT);
		retValue.append("hostCode = ").append(this.hostCode).append(INDENT);
		retValue.append("mroControlRegion = ").append(this.mroControlRegion).append(INDENT);
		retValue.append("mroIndicator = ").append(this.mroIndicator).append(INDENT);
		retValue.append("overrideErrors = ").append(this.overrideErrors).append(INDENT);
		retValue.append("prequeryMap = ").append(this.prequeryMap).append(INDENT);
		retValue.append("requestMap = ").append(this.requestMap).append(INDENT);
		retValue.append("responseMap = ").append(this.responseMap).append(INDENT);
		retValue.append("returnOverrides = ").append(this.returnOverrides).append(INDENT);
		retValue.append("rtdcInd = ").append(this.rtdc).append(INDENT);
		retValue.append("serviceBeanId = ").append(this.serviceBean).append(INDENT);
		retValue.append("serviceClassName = ").append(this.serviceClassName).append(INDENT);
		retValue.append("serviceName = ").append(this.serviceName).append(INDENT);
		retValue.append("system = ").append(this.system).append(INDENT);
		retValue.append("useResponseAlways = ").append(this.useResponseAlways);
		retValue.append(" ]");
		return retValue.toString();
	}

	public XgCopyobjectService getServiceBean() {
		return serviceBean;
	}

	public void setServiceBean(XgCopyobjectService copyobjectService) {
		serviceBean = copyobjectService;
	}

	public void setUseResponseAlways(String responseAlways) {
		if (responseAlways == null)
			return;
		if (responseAlways.equalsIgnoreCase("true"))
			this.useResponseAlways = true;
		else
			this.useResponseAlways = false;
	}

	public boolean isUseResponseAlways() {
		return useResponseAlways;
	}

	public void setUseResponseAlways(boolean useResponseAlways) {
		this.useResponseAlways = useResponseAlways;
	}

	public UserContext getUserContext() {
		return userContext;
	}

	public void setUserContext(UserContext userContext) {
		this.userContext = userContext;
	}

	public String getDesignerId() {
		return designerId;
	}

	public void setDesignerId(String designerId) {
		this.designerId = designerId;
	}

	public Converter getConverter() {
		return converter;
	}

	public void setConverter(Converter converter) {
		this.converter = converter;
	}

	public IInputDataFilter getInputDataFilter() {
		return inputDataFilter;
	}

	public void setInputDataFilter(IInputDataFilter inputDataFilter) {
		this.inputDataFilter = inputDataFilter;
	}

	public void setSeriviceParam(ServiceParam serviceParam) {
		this.serviceParam = serviceParam; 
	}
	public ServiceParam getServiceParam(){
		return serviceParam;
	}
}
