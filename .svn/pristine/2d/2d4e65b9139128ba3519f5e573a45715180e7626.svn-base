package com.csc.fsg.life.xg.schema.parser;

import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.treenodes.schema.BaseTypeNode;
import org.apache.xerces.xs.StringList;
import org.apache.xerces.xs.XSAttributeDeclaration;
import org.apache.xerces.xs.XSComplexTypeDefinition;
import org.apache.xerces.xs.XSElementDeclaration;
import org.apache.xerces.xs.XSSimpleTypeDefinition;
import org.apache.xerces.xs.XSTypeDefinition;

public class XercesDataTypeHelper {

	// extracts on the base/simple data types
	// org.apache.xerces.impl.dv.XSSimpleType for primitive data types constants
	public static String extractDataType(BaseTypeNode node,
			XSElementDeclaration xsElemDecl) {
		XSTypeDefinition xsTypeDef = xsElemDecl.getTypeDefinition();
		return extractDataType(node, xsTypeDef);
	}

	public static String extractAttrDataType(BaseTypeNode node,
			XSAttributeDeclaration xsAttrDecl) {
		String datatype = getBaseDataTypeDeclaration(xsAttrDecl.getTypeDefinition());
		extractAllowedValues(node, xsAttrDecl.getTypeDefinition());
		return datatype;
	}

	private static String getBaseDataTypeDeclaration(XSTypeDefinition xsTypeDef) {
		if (xsTypeDef != null) {
			String type = null;

			if (xsTypeDef instanceof XSSimpleTypeDefinition) {
				type = ((XSSimpleTypeDefinition) xsTypeDef).getName();
			}
			if (type != null) {
				for (int i = 0; i < Constants.EDITABLE_DATA_TYPES.length; i++) {
					if (type.equals(Constants.EDITABLE_DATA_TYPES[i])) {
						return type;
					}
				}
			}
			if (xsTypeDef.getBaseType() != null) {
				return getBaseDataTypeDeclaration(xsTypeDef.getBaseType());
			}
		}
		return null;
	}

	private static String extractDataType(BaseTypeNode node,
			XSTypeDefinition xsTypeDef) {
		String type = null;

		if (xsTypeDef instanceof XSSimpleTypeDefinition) {
			type = ((XSSimpleTypeDefinition) xsTypeDef).getPrimitiveType().getName();
			// type = ((XSSimpleTypeDefinition) xsTypeDef).getName();

			extractAllowedValues(node, (XSSimpleTypeDefinition) xsTypeDef);

		}
		// try one more level deeper
		else if (xsTypeDef instanceof XSComplexTypeDefinition) {
			// XSParticle xsParticle = ((XSComplexTypeDefinition)
			// xsTypeDef).getParticle();
			// if (xsParticle != null)
			// {
			// extractMinMax(xsParticle);
			// }

			XSSimpleTypeDefinition xsSimpleType = ((XSComplexTypeDefinition) xsTypeDef).getSimpleType();
			type = extractDataType(node, xsSimpleType);
			extractAllowedValues(node, xsSimpleType);
		}

		// System.out.println(" Found primitive type:" + type);
		return type;
	}

	private static void extractAllowedValues(BaseTypeNode node,
			XSSimpleTypeDefinition xsSimpleTypeDef) {
		if (xsSimpleTypeDef != null
				&& xsSimpleTypeDef.isDefinedFacet(XSSimpleTypeDefinition.FACET_ENUMERATION)) {
			StringList strList = xsSimpleTypeDef.getLexicalEnumeration();
			int size = strList.getLength();
			if (size > 0) {
				List<String> enumList = new ArrayList<String>();

				for (int i = 0; i < size; i++) {
					enumList.add(strList.item(i));
				}
				node.setEnumList(enumList);
			}
		}
	}
}
