/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.schema.XMLTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;
import com.csc.fsg.life.xg.utils.Tokenizer;

public final class CheckFieldInList extends BaseTransformation {

	private static final long serialVersionUID = -1702775024471319274L;

	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		paramTypes[2] = Datatypes.STRING;
		paramTypes[3] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "CheckFieldInList";
	}

	@Override
	public int getParameterCount() {
		return 4;
	}

	@Override
	public int getMinParameterCount() {
		return 4;
	}

	@Override
	public int getMaxParameterCount() {
		return 4;
	}

	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMinParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	@Override
	public String[] getParameterNames() {
		String[] names = new String[getMinParameterCount()];
		names[0] = "left side condition";
		names[1] = "comma separated list";
		names[2] = "value if in the list";
		names[3] = "value if not in the list";
		return names;
	}

	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	public static Object process(List<?> parameterList) throws XGException {

		Object[] objects = new Object[parameterList.size()];

		for (int i = 0; i < parameterList.size(); i++) {
			objects[i] = parameterList.get(i);
		}
		return process(objects);
	}

	@SuppressWarnings("unchecked")
	public static Object process(Object[] obj) throws XGException {

		String lhs = obj[0].toString().trim();
		String csv = obj[1].toString().trim();
		String inListValue = obj[2].toString().trim();
		String notInListValue = obj[3].toString().trim();
		ITreeModel model = (ITreeModel) obj[4];

		// System.out.println("In CheckFieldInList Process");
		// System.out.println("LHS "+lhs);
		// System.out.println("List "+csv);
		// System.out.println("Value if in List "+inListValue);
		// System.out.println("Value if not in List "+notInListValue);

		if (!(model instanceof XMLTreeModel)) {
			return null;
		}

		XGTreeModel sourceModel = (XGTreeModel) model;

		List<String> list = new ArrayList<String>();

		if (csv.indexOf(Constants.TREE_PATH_DELIMTER) != -1) {
			csv = XGTreeModel.deleteOccuranceNumber(csv);
			Object objMatches = sourceModel.getTreePathWithNoOccurs(csv);
			if (objMatches == null) {
				return null;
			}

			if (objMatches instanceof TreePath) {
				XMLNode node = (XMLNode) ((TreePath) objMatches).getLastPathComponent();
				if (node.getNodeValue() != null) {
					list.add(node.getNodeValue().toString().trim());
				}

			} else {
				List<TreePath> matchList = (List<TreePath>) objMatches;

				for (int index = 0; index < matchList.size(); index++) {
					XMLNode node = (XMLNode) matchList.get(index).getLastPathComponent();
					if (node.getNodeValue() != null) {
						list.add(node.getNodeValue().toString().trim());
					}
				}
			}
		} else {
			if (csv.indexOf(",") != -1) {
				Tokenizer tokenizer = new Tokenizer(csv, ",");
				while (tokenizer.hasMoreTokens()) {
					Object token = tokenizer.nextToken();
					list.add(token.toString().trim());
				}
			} else {
				list.add(csv);
			}
		}

		// System.out.println("The Check List is ");
		// for (int k=0;k<list.size();k++)
		// System.out.print(list.get(k)+"\t");

		List<String> relCodes = getPathValues(sourceModel, lhs);

		// System.out.println("The Relcode list ");
		// for (int m=0;m<relCodes.size();m++)
		// System.out.print(relCodes.get(m)+"\t");

		if (relCodes.isEmpty()) {
			return null;
		}

		for (int i = 0; i < relCodes.size(); i++) {
			String value = relCodes.get(i);
			if (list.contains(value)) {
				return new XGString(inListValue);
			}
		}

		return new XGString(notInListValue);
	}

	private static List<String> getPathValues(XGTreeModel srcModel, String lhs) throws XGException {

		List<String> sendList = new ArrayList<String>();

		lhs = XGTreeModel.deleteOccuranceNumber(lhs);

		// System.out.println("The LHS before going for matches in srcModel");

		Object lhsMatches = srcModel.getTreePathWithNoOccurs(lhs);

		if (lhsMatches == null) {
			// System.out.println("NO LhsMatches ");
			return sendList;
		}

		if (lhsMatches instanceof TreePath) {
			XMLNode roleCodeNode = (XMLNode) ((TreePath) lhsMatches).getLastPathComponent();
			String roleCodeValue = roleCodeNode.getNodeValue().toString();
			if (roleCodeValue != null) {
				sendList.add(roleCodeValue);
			}
		} else {

			List<TreePath> list = (List<TreePath>) lhsMatches;
			// System.out.println("matches for relcode "+list.size());

			for (int index = 0; index < list.size(); index++) {
				XMLNode roleCodeNode = (XMLNode) list.get(index).getLastPathComponent();
				// System.out.println("Node RelationRole "+roleCodeNode);
				String roleCodeValue = roleCodeNode.getNodeValue().toString();
				if (roleCodeValue != null) {
					sendList.add(roleCodeValue);
				}
			}
		}
		return sendList;
	}

	@Override
	public boolean isPathType() {
		return true;
	}
}
