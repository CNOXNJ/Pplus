package com.csc.fsg.life.xg.schema.parser;

import java.util.HashMap;
import java.util.Map;

import com.csc.fsg.life.xg.treenodes.schema.ElementTypeNode;
import org.apache.xerces.xs.XSTerm;

public class ElementStore {

	private ElementStore() {
		super();
	}

	private static Map<XSTerm, ElementTypeNode> elements = new HashMap<XSTerm, ElementTypeNode>();

	public static void storeElement(XSTerm element, ElementTypeNode node) {
		elements.put(element, node);
	}

	public static ElementTypeNode getElement(XSTerm element) {
		ElementTypeNode storedVal = elements.get(element);
		return storedVal;
	}

}
