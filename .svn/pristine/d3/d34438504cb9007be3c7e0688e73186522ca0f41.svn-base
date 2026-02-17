package com.csc.fsg.life.xg.api;

import java.util.*;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.convert.*;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * Respresents the input required for running a transformation via XML Gateway.
 */
public class XGEngineInput {

	// Inputs
	private String map;
	private Object input;
	private NamespaceInfo namespaceInfo;
	private List<CopybookData> oldCopybook;

	// Options
	private boolean sourceValidation = false;
	private boolean targetValidation = false;
	private int debugLevel = 0;

	private boolean inputAscii;
	private boolean outputAscii;
	private String envKey;
    private UserContext userContext;
    private ServiceParam serviceParam;
    private Converter converter;

	/**
	 * The Constructor.
	 */
	public XGEngineInput() {
		this.envKey = EnvironmentInitializer.getMapperEnv().getEnvKey();
	}

	/**
	 * Input may be any of the following: o DOM document. o List of CopyBookData
	 * objects. o File name (assumed to be a XML document in the file) o Input
	 * stream (assumed to be an XML documen in the stream)
	 *
	 * @return the input
	 */
	public Object getInput() {
		return input;
	}

	/**
	 * Sets the input.
	 *
	 * @param i the i
	 */
	public void setInput(Object i) {
		input = i;
	}

	/**
	 * Gets the map.
	 *
	 * @return the map
	 */
	public String getMap() {
		return map;
	}

	/**
	 * Sets the map.
	 *
	 * @param m the m
	 */
	public void setMap(String m) {
		map = m;
	}

	/**
	 * Gets the namespace info.
	 *
	 * @return the namespace info
	 */
	public NamespaceInfo getNamespaceInfo() {
		return namespaceInfo;
	}

	/**
	 * Sets the namespace info.
	 *
	 * @param ni the ni
	 */
	public void setNamespaceInfo(NamespaceInfo ni) {
		namespaceInfo = ni;
	}

	/**
	 * Gets the old copybooks.
	 *
	 * @return the old copybooks
	 */
	public List<CopybookData> getOldCopybooks() {
		return oldCopybook;
	}

	/**
	 * Sets the old copybooks.
	 *
	 * @param o the o
	 */
	public void setOldCopybooks(List<CopybookData> o) {
		oldCopybook = o;
	}

	/**
	 * Gets the source validation.
	 *
	 * @return the source validation
	 */
	public boolean getSourceValidation() {
		return sourceValidation;
	}

	/**
	 * Gets the target validation.
	 *
	 * @return the target validation
	 */
	public boolean getTargetValidation() {
		return targetValidation;
	}

	/**
	 * Sets the source validation.
	 *
	 * @param v the v
	 */
	public void setSourceValidation(boolean v) {
		sourceValidation = v;
	}

	/**
	 * Sets the target validation.
	 *
	 * @param v the v
	 */
	public void setTargetValidation(boolean v) {
		sourceValidation = v;
	}

	/**
	 * Gets the debug level.
	 *
	 * @return the debug level
	 */
	public int getDebugLevel() {
		return debugLevel;
	}

	/**
	 * Sets the debug level.
	 *
	 * @param l the l
	 */
	public void setDebugLevel(int l) {
		debugLevel = l;
	}

	/**
	 * Checks if is input ascii.
	 *
	 * @return true, if is input ascii
	 */
	public boolean isInputAscii() {
		return inputAscii;
	}

	/**
	 * Checks if is output ascii.
	 *
	 * @return true, if is output ascii
	 */
	public boolean isOutputAscii() {
		return outputAscii;
	}

	/**
	 * Sets the input ascii.
	 *
	 * @param b the b
	 */
	public void setInputAscii(boolean b) {
		inputAscii = b;
	}

	/**
	 * Sets the output ascii.
	 *
	 * @param b the b
	 */
	public void setOutputAscii(boolean b) {
		outputAscii = b;
	}

	/**
	 * Gets the env key.
	 *
	 * @return the envKey
	 */
	public String getEnvKey() {
		return envKey;
	}

    public void setUserContext(UserContext userContext) {
        this.userContext = userContext;

    }

    public UserContext getUserContext() {
        return userContext;
    }

    public void setConverter(Converter converter) {
        this.converter = converter;
    }

    public Converter getConverter() {
        return converter;
    }

	/**
	 * @param serviceParam the serviceParam to set
	 */
	public void setServiceParam(ServiceParam serviceParam) {
		this.serviceParam = serviceParam;
	}

	/**
	 * @return the serviceParam
	 */
	public ServiceParam getServiceParam() {
		return serviceParam;
	}
}
