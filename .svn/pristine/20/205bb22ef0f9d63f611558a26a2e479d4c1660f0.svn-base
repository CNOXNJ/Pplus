/*
 * Created on Aug 6, 2007
 */
package com.csc.fsg.life.xg.sm.arch;

import java.util.List;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerResult;

abstract public class XgObjectService extends XgCopyobjectService {

	public String extractElementValue(Element root, String parentName,
			String targetName) {
		NodeList nl = root.getElementsByTagNameNS("*", targetName);
		int len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element e = (Element) nl.item(i);
			String tagName = ((Element) e.getParentNode()).getTagName();
			if (tagName.indexOf(":") != -1)
				tagName = tagName.substring(tagName.indexOf(":") + 1);
			if (tagName.equals(parentName)) {
				Node n = e.getFirstChild();
				if (n != null) {
					String s = n.getNodeValue();
					if (s != null) {
						return s;
					}
				}
			}
		}
		return "";
	}

	public String extractAttributeValue(Element root, String parentName,
			String targetName, String attrName) {
		NodeList nl = root.getElementsByTagNameNS("*", targetName);
		int len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element e = (Element) nl.item(i);
			String tagName = ((Element) e.getParentNode()).getTagName();
			if (tagName.indexOf(":") != -1)
				tagName = tagName.substring(tagName.indexOf(":") + 1);
			if (tagName.equals(parentName)) {
				String s = e.getAttribute(attrName);
				if (s != null)
					return s;
			}
		}
		return "";
	}
	
	public Element extractElement(Element root, String parentName,
			String targetName) {
		NodeList nl = root.getElementsByTagNameNS("*", targetName);
		int len = nl.getLength();
		for (int i = 0; i < len; i++) {
			Element e = (Element) nl.item(i);
			String tagName = ((Element) e.getParentNode()).getTagName();
			if (tagName.indexOf(":") != -1)
				tagName = tagName.substring(tagName.indexOf(":") + 1);
			if (tagName.equals(parentName)) {
				return e;
			}
		}
		return null;
	}

	/**
	 * Get the first return object contained in the ServiceManagerResult.
	 * 
	 * @param result ServiceManagerResult
	 * @param singleObject very first object in returnObjects list
	 * 
	 * @return either first object in returnObjects list or returnObjects list
	 *         depending on the singleObject boolean argument
	 * 
	 * @throws BusinessServiceException the business service exception
	 */
	public Object getReturnObject(ServiceManagerResult result, boolean singleObject) 
		throws BusinessServiceException {
		
		// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        if (singleObject) {
        	return returnObjects.get(0);
        }
		return returnObjects;
	}
}
