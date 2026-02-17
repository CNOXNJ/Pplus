package com.csc.fsg.life.xg.function;

import java.util.*;

public class GlobalObjectManger {

	private static Map<String, Object> allObjects = new HashMap<String, Object>();

	public static void addObject(String objectName, Object object) {
		allObjects.put(objectName, object);
	}

	public static Object getObject(String objectName) {
		return allObjects.get(objectName);
	}

	public static Object removeObject(String objectName) {
		return allObjects.remove(objectName);
	}
}
