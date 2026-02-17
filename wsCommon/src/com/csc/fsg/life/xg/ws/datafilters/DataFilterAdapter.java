package com.csc.fsg.life.xg.ws.datafilters;

/*
 * ENH880 :	Webservice Input Data Filter Support
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.xg.sm.arch.IInputDataFilter;

public class DataFilterAdapter implements IInputDataFilter {

	private Map<String, List<String>> allowedElemsMap = null;

	public void filterData(Document requestDoc) {
		// DEFAULT IMPLEMENTATION WILL NOT FILTER ANY ELEMENTS
		// FOR CUSTOM REQUIREMENT OVERRIDE THIS METHOD IN SUB CLASS.
	}

	protected void prune(Node element) {
		String nodeName = element.getLocalName();
		if( nodeName == null ) nodeName = element.getNodeName();
		List<String> allowedElems = allowedElemsMap.get(nodeName);
		
		NodeList childNodes = element.getChildNodes();
		List<Node> nodesToRemove = new ArrayList<Node>();		
		for (int i = 0; i < childNodes.getLength(); i++) {
			Node item = childNodes.item(i);
			if( item.getNodeType() != Node.ELEMENT_NODE )
				continue;
			String childName = item.getLocalName();
			if( childName == null ) childName = item.getNodeName();
			if( allowedElems.contains(childName)){
				if( allowedElemsMap.containsKey(childName))
					prune(item);
				continue;
			}			
			nodesToRemove.add(item);
		}
		for (Node node : nodesToRemove) {
			element.removeChild(node);
		}		
	}

	public Map<String, List<String>> getAllowedElemsMap() {
		return allowedElemsMap;
	}

	public void setAllowedElemsMap(Map<String, List<String>> allowedElemsMap) {
		this.allowedElemsMap = allowedElemsMap;
	}
}
