/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.copybook.translator.tree.composite;

import java.util.*;

import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.FlyweightObject;

/**
 * TreeUtils class is to map the appropriate key and the corresponding
 * TaggedFieldDefinitionElement field name
 * 
 * @author Raghu G.
 */

public class Utils {
	
	public static void fillKey(Map<String, Object> key, FieldDefinitionEntry fde) {
		
		key.put("copy_book_name", fde.getCopybookName());
		key.put(FlyweightObject.FIELD_NAME , fde.getFieldName());
		key.put(FlyweightObject.FIELD_TYPE, fde.getFieldType());
		key.put(FlyweightObject.OFF_SET, Integer.valueOf(fde.getOffset()));
		key.put(FlyweightObject.FIELD_ID, Integer.valueOf(fde.getFieldId()));
		key.put(FlyweightObject.PARENT_FIELD_ID, Integer.valueOf(fde.getParentFieldId()));
		key.put(FlyweightObject.DATA_TYPE, fde.getDataType());
		key.put(FlyweightObject.DATA_LENGTH, Integer.valueOf(fde.getDataLength()));
		key.put(FlyweightObject.DATA_SCALE, Integer.valueOf(fde.getDataScale()));
		key.put(FlyweightObject.NBR_OF_OCCURS, Integer.valueOf(fde.getNbrOfOccurs()));
		key.put(FlyweightObject.REDEFINES_FIELD_ID, Integer.valueOf(fde.getRedefinesFieldId()));
	}
}