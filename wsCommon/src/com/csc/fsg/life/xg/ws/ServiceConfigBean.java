/*
 * Modifications: Technical Enhancement #T0120
 */
package com.csc.fsg.life.xg.ws;

import com.csc.fsg.life.xg.sm.arch.IInputDataFilter;
import com.csc.fsg.life.xg.sm.arch.XgCopyobjectService;

/**
 * The Class ServiceConfigBean.
 */
public class ServiceConfigBean {

	private String eventID;
	private String serviceRule;
	private String requestMap;
	private String responseMap;
	private String copybookChange;
	private String mroIndicator;
	private String mroControlRegion;
	private String rtdc;
	private String overrideErrors;
	private String returnOverrides;
	private String hostCode;
	private String forceUpCase;
	private String useResponseAlways;
	private String prequeryMap;
	private String classMetaData;
	private String designerId;
	private IInputDataFilter dataFilter;
	private XgCopyobjectService serviceBean;
	private String serviceClassName;

	/**
	 * Gets the event id.
	 * 
	 * @return the eventID
	 */
	public String getEventID() {
		return eventID;
	}
	
	/**
	 * Sets the event id.
	 * 
	 * @param eventID the eventID to set
	 */
	public void setEventID(String eventID) {
		this.eventID = eventID;
	}
	
	/**
	 * Gets the service rule.
	 * 
	 * @return the serviceRule
	 */
	public String getServiceRule() {
		return serviceRule;
	}
	
	/**
	 * Sets the service rule.
	 * 
	 * @param serviceRule the serviceRule to set
	 */
	public void setServiceRule(String serviceRule) {
		this.serviceRule = serviceRule;
	}
	
	/**
	 * Gets the request map.
	 * 
	 * @return the requestMap
	 */
	public String getRequestMap() {
		return requestMap;
	}
	
	/**
	 * Sets the request map.
	 * 
	 * @param requestMap the requestMap to set
	 */
	public void setRequestMap(String requestMap) {
		this.requestMap = requestMap;
	}
	
	/**
	 * Gets the copybook change.
	 * 
	 * @return the copybookChange
	 */
	public String getCopybookChange() {
		return copybookChange;
	}
	
	/**
	 * Sets the copybook change.
	 * 
	 * @param copybookChange the copybookChange to set
	 */
	public void setCopybookChange(String copybookChange) {
		this.copybookChange = copybookChange;
	}
	
	/**
	 * Gets the service class name.
	 * 
	 * @return the serviceClassName
	 */
	public String getServiceClassName() {
		return serviceClassName;
	}
	
	/**
	 * Sets the service class name.
	 * 
	 * @param serviceClassName the serviceClassName to set
	 */
	public void setServiceClassName(String serviceClassName) {
		this.serviceClassName = serviceClassName;
	}
	
	/**
	 * Gets the mro indicator.
	 * 
	 * @return the mroIndicator
	 */
	public String getMroIndicator() {
		return mroIndicator;
	}
	
	/**
	 * Sets the mro indicator.
	 * 
	 * @param mroIndicator the mroIndicator to set
	 */
	public void setMroIndicator(String mroIndicator) {
		this.mroIndicator = mroIndicator;
	}
	
	/**
	 * Gets the mro control region.
	 * 
	 * @return the mroControlRegion
	 */
	public String getMroControlRegion() {
		return mroControlRegion;
	}
	
	/**
	 * Sets the mro control region.
	 * 
	 * @param mroControlRegion the mroControlRegion to set
	 */
	public void setMroControlRegion(String mroControlRegion) {
		this.mroControlRegion = mroControlRegion;
	}
	
	/**
	 * Gets the rtdc.
	 * 
	 * @return the rtdc
	 */
	public String getRtdc() {
		return rtdc;
	}
	
	/**
	 * Sets the rtdc.
	 * 
	 * @param rtdc the rtdc to set
	 */
	public void setRtdc(String rtdc) {
		this.rtdc = rtdc;
	}
	
	/**
	 * Gets the override errors.
	 * 
	 * @return the overrideErrors
	 */
	public String getOverrideErrors() {
		return overrideErrors;
	}
	
	/**
	 * Sets the override errors.
	 * 
	 * @param overrideErrors the overrideErrors to set
	 */
	public void setOverrideErrors(String overrideErrors) {
		this.overrideErrors = overrideErrors;
	}
	
	/**
	 * Gets the return overrides.
	 * 
	 * @return the returnOverrides
	 */
	public String getReturnOverrides() {
		return returnOverrides;
	}
	
	/**
	 * Sets the return overrides.
	 * 
	 * @param returnOverrides the returnOverrides to set
	 */
	public void setReturnOverrides(String returnOverrides) {
		this.returnOverrides = returnOverrides;
	}
	
	/**
	 * Gets the host code.
	 * 
	 * @return the hostCode
	 */
	public String getHostCode() {
		return hostCode;
	}
	
	/**
	 * Sets the host code.
	 * 
	 * @param hostCode the hostCode to set
	 */
	public void setHostCode(String hostCode) {
		this.hostCode = hostCode;
	}
	
	/**
	 * Gets the force up case.
	 * 
	 * @return the forceUpCase
	 */
	public String getForceUpCase() {
		return forceUpCase;
	}
	
	/**
	 * Sets the force up case.
	 * 
	 * @param forceUpCase the forceUpCase to set
	 */
	public void setForceUpCase(String forceUpCase) {
		this.forceUpCase = forceUpCase;
	}
	
	/**
	 * Gets the response map.
	 * 
	 * @return the responseMap
	 */
	public String getResponseMap() {
		return responseMap;
	}
	
	/**
	 * Sets the response map.
	 * 
	 * @param responseMap the responseMap to set
	 */
	public void setResponseMap(String responseMap) {
		this.responseMap = responseMap;
	}
	
	/**
	 * Gets the use response always.
	 * 
	 * @return the useResponseAlways
	 */
	public String getUseResponseAlways() {
		return useResponseAlways;
	}
	
	/**
	 * Sets the use response always.
	 * 
	 * @param useResponseAlways the useResponseAlways to set
	 */
	public void setUseResponseAlways(String useResponseAlways) {
		this.useResponseAlways = useResponseAlways;
	}
	
	/**
	 * Gets the prequery map.
	 * 
	 * @return the prequeryMap
	 */
	public String getPrequeryMap() {
		return prequeryMap;
	}
	
	/**
	 * Sets the prequery map.
	 * 
	 * @param prequeryMap the prequeryMap to set
	 */
	public void setPrequeryMap(String prequeryMap) {
		this.prequeryMap = prequeryMap;
	}
	
	/**
	 * Gets the class meta data.
	 * 
	 * @return the classMetaData
	 */
	public String getClassMetaData() {
		return classMetaData;
	}
	
	/**
	 * Sets the class meta data.
	 * 
	 * @param classMetaData the classMetaData to set
	 */
	public void setClassMetaData(String classMetaData) {
		this.classMetaData = classMetaData;
	}
	
	/**
	 * Gets the designer id.
	 * 
	 * @return the designerId
	 */
	public String getDesignerId() {
		return designerId;
	}
	
	/**
	 * Sets the designer id.
	 * 
	 * @param designerId the designerId to set
	 */
	public void setDesignerId(String designerId) {
		this.designerId = designerId;
	}
	
	/**
	 * Gets the service bean.
	 * 
	 * @return the serviceBean
	 */
	public XgCopyobjectService getServiceBean() {
		return serviceBean;
	}
	
	/**
	 * Sets the service bean.
	 * 
	 * @param serviceBean the serviceBean to set
	 */
	public void setServiceBean(XgCopyobjectService serviceBean) {
		this.serviceBean = serviceBean;
	}
	
	/**
	 * Gets the data filter.
	 * 
	 * @return the dataFilter
	 */
	public IInputDataFilter getDataFilter() {
		return dataFilter;
	}
	
	/**
	 * Sets the data filter.
	 * 
	 * @param dataFilter the dataFilter to set
	 */
	public void setDataFilter(IInputDataFilter dataFilter) {
		this.dataFilter = dataFilter;
	}
	
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("ServiceConfigBean::[");
		sb.append(" eventID:=").append(eventID);
		sb.append(" serviceRule:=").append(serviceRule);
		sb.append(" requestMap:=").append(requestMap);
		sb.append(" responseMap:=").append(responseMap);
		sb.append(" copybookChange:=").append(copybookChange);
		sb.append(" mroIndicator:=").append(mroIndicator);
		sb.append(" mroControlRegion:=").append(mroControlRegion);
		sb.append(" rtdc:=").append(rtdc);
		sb.append(" overrideErrors:=").append(overrideErrors);
		sb.append(" returnOverrides:=").append(returnOverrides);
		sb.append(" hostCode:=").append(hostCode);
		sb.append(" forceUpCase:=").append(forceUpCase);
		sb.append(" useResponseAlways:=").append(useResponseAlways);
		sb.append(" prequeryMap:=").append(prequeryMap);
		sb.append(" classMetaData:=").append(classMetaData);
		sb.append(" designerId:=").append(designerId);
		sb.append(" dataFilter:=").append(dataFilter);
		sb.append(" serviceBean:=").append(serviceBean);
		sb.append(" serviceClassName:=").append(serviceClassName);
		sb.append("]");
		return sb.toString();
	}
}
