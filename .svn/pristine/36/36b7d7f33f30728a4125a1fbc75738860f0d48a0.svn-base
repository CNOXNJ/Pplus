/*
 * Created on Feb 26, 2008
 */
package com.csc.fsg.life.xg.dbtable;

import java.io.*;

import org.w3c.dom.*;

public class Selector implements Serializable{

	private static final long serialVersionUID = 3114047618120354463L;
	public static final String ELM_SELECTOR = "selector";
    private static final String ATTR_SELECTOR_FUNCTN = "selectorFunctn";
	private static final String ATTR_SELECTOR_TYPE = "selectorType";

	private String sourcePath;
    private String targetPath;
    private String selectorType;
    private String selectorFunctn;
    public String getSelectorFunctn() {
        return selectorFunctn;
    }
    public void setSelectorFunctn(String selectorFunctn) {
        this.selectorFunctn = selectorFunctn;
    }
    public String getSelectorType() {
        return selectorType;
    }
    public void setSelectorType(String selectorType) {
        this.selectorType = selectorType;
    }
    public String getSourcePath() {
        return sourcePath;
    }
    public void setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
    }
    public String getTargetPath() {
        return targetPath;
    }
    public void setTargetPath(String targetPath) {
        this.targetPath = targetPath;
    }

    public Element toXMLElement(Document ownerDOM)
    {
        Element selectorElement = ownerDOM.createElement(ELM_SELECTOR);
        selectorElement.setAttribute(MapElementSourcePath.ATTR_SOURCE_PATH, getSourcePath());
        selectorElement.setAttribute(MapElement.ATTR_TARGET_PATH, getTargetPath());
        selectorElement.setAttribute(ATTR_SELECTOR_TYPE, getSelectorType());
        selectorElement.setAttribute(ATTR_SELECTOR_FUNCTN, getSelectorFunctn());
        return selectorElement;
    }
    public static final Selector buildFromXMLElement(Element selectorElement)
    {
        Selector selectorObj = new Selector();
        selectorObj.setSourcePath(selectorElement.getAttribute(MapElementSourcePath.ATTR_SOURCE_PATH));
        selectorObj.setTargetPath(selectorElement.getAttribute(MapElement.ATTR_TARGET_PATH));
        selectorObj.setSelectorType(selectorElement.getAttribute(ATTR_SELECTOR_TYPE));
        selectorObj.setSelectorFunctn(selectorElement.getAttribute(ATTR_SELECTOR_FUNCTN));
        return selectorObj;
    }
}
