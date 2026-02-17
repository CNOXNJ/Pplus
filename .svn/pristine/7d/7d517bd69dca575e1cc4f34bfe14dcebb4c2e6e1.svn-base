package com.csc.fsg.life.security.authorization;

import java.util.HashMap;

//import org.apache.commons.logging.Log;
//import org.apache.commons.logging.LogFactory;

import com.sun.xacml.PDPConfig;
import com.sun.xacml.ParsingException;
import com.sun.xacml.attr.AttributeFactory;
import com.sun.xacml.combine.CombiningAlgFactory;
import com.sun.xacml.cond.FunctionFactoryProxy;

/**
 * This class represents the PDP configuration data loaded at runtime. It loads
 * the configurations from an XML file based on springfarmework configuration.
 * The xml file specify the default data required by Sun's XACML PDP to evaluate
 * xacml requests.
 */
public class BasePDPConfiguration {

	/**  pdp elements **/
	private PDPConfig defaultPDPConfig;

	private HashMap pdpConfigMap;

	/** attribute factory elements **/
	private AttributeFactory defaultAttributeFactory;

	private HashMap attributeMap;

	/**  combining algorithm factory elements **/
	private CombiningAlgFactory defaultCombiningFactory;

	private HashMap combiningMap;

	/** function factory elements **/
	private FunctionFactoryProxy defaultFunctionFactoryProxy;

	private HashMap functionMap;
	
	//private static Log logger = LogFactory.getLog(BasePDPConfiguration.class);

	/**
	 * creates an empty object.
	 * 
	 * @throws ParsingException
	 *             if anything goes wrong during the parsing of the
	 *             configuration file, the class loading, or the factory and pdp
	 *             setup
	 */
	public BasePDPConfiguration() throws ParsingException {

	}

	/**
	   Returns the AttributeMap.
	   @return the AttributeMap value.
	   @see #setAttributeMap
	**/
	public HashMap getAttributeMap() {
		return attributeMap;
	}

	/**
	   Sets the AttributeMap.
	   @param attributeMap the new AttributeMap value.
	   @see #getAttributeMap
	**/
	public void setAttributeMap(HashMap attributeMap) {
		this.attributeMap = attributeMap;
	}

	/**
	   Returns the CombiningMap.
	   @return the CombiningMap value.
	   @see #setCombiningMap
	**/
	public HashMap getCombiningMap() {
		return combiningMap;
	}

	/**
	   Sets the CombiningMap.
	   @param combiningMap the new CombiningMap value.
	   @see #getCombiningMap
	**/
	public void setCombiningMap(HashMap combiningMap) {
		this.combiningMap = combiningMap;
	}

	/**
	   Returns the FunctionMap.
	   @return the FunctionMap value.
	   @see #setFunctionMap
	**/
	public HashMap getFunctionMap() {
		return functionMap;
	}

	/**
	   Sets the FunctionMap.
	   @param functionMap the new FunctionMap value.
	   @see #getFunctionMap
	**/
	public void setFunctionMap(HashMap functionMap) {
		this.functionMap = functionMap;
	}

	/**
	   Returns the PdpConfigMap.
	   @return the PdpConfigMap value.
	   @see #setPdpConfigMap
	**/
	public HashMap getPdpConfigMap() {
		return pdpConfigMap;
	}

	/**
	   Sets the PdpConfigMap.
	   @param pdpConfigMap the new PdpConfigMap value.
	   @see #getPdpConfigMap
	**/
	public void setPdpConfigMap(HashMap pdpConfigMap) {
		this.pdpConfigMap = pdpConfigMap;
	}

	/**
	   Returns the DefaultAttributeFactory.
	   @return the DefaultAttributeFactory value.
	   @see #setDefaultAttributeFactory
	**/
	public AttributeFactory getDefaultAttributeFactory() {
		return defaultAttributeFactory;
	}

	/**
	   Sets the DefaultAttributeFactory.
	   @param defaultAttributeFactory the new DefaultAttributeFactory value.
	   @see #getDefaultAttributeFactory
	**/
	public void setDefaultAttributeFactory(
			AttributeFactory defaultAttributeFactory) {
		this.defaultAttributeFactory = defaultAttributeFactory;
	}

	/**
	   Returns the DefaultCombiningFactory.
	   @return the DefaultCombiningFactory value.
	   @see #setDefaultCombiningFactory
	**/
	public CombiningAlgFactory getDefaultCombiningFactory() {
		return defaultCombiningFactory;
	}

	/**
	   Sets the DefaultCombiningFactory.
	   @param defaultCombiningFactory the new DefaultCombiningFactory value.
	   @see #getDefaultCombiningFactory
	**/
	public void setDefaultCombiningFactory(
			CombiningAlgFactory defaultCombiningFactory) {
		this.defaultCombiningFactory = defaultCombiningFactory;
	}

	/**
	   Returns the DefaultFunctionFactoryProxy.
	   @return the DefaultFunctionFactoryProxy value.
	   @see #setDefaultFunctionFactoryProxy
	**/
	public FunctionFactoryProxy getDefaultFunctionFactoryProxy() {
		return defaultFunctionFactoryProxy;
	}

	/**
	   Sets the DefaultFunctionFactoryProxy.
	   @param defaultFunctionFactoryProxy the new DefaultFunctionFactoryProxy value.
	   @see #getDefaultFunctionFactoryProxy
	**/
	public void setDefaultFunctionFactoryProxy(
			FunctionFactoryProxy defaultFunctionFactoryProxy) {
		this.defaultFunctionFactoryProxy = defaultFunctionFactoryProxy;
	}

	/**
	   Returns the DefaultPDPConfig.
	   @return the DefaultPDPConfig value.
	   @see #setDefaultPDPConfig
	**/
	public PDPConfig getDefaultPDPConfig() {
		return defaultPDPConfig;
	}

	/**
	   Sets the DefaultPDPConfig.
	   @param defaultPDPConfig the new DefaultPDPConfig value.
	   @see #getDefaultPDPConfig
	**/
	public void setDefaultPDPConfig(PDPConfig defaultPDPConfig) {
		this.defaultPDPConfig = defaultPDPConfig;
	}

}
