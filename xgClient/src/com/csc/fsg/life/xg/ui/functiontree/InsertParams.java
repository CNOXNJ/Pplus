/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.functiontree;

import javax.swing.tree.TreePath;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.function.BaseFunction;
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class InsertParams {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private ParamTree tree;
	private ParamTreeModel model;

	public InsertParams(ParamTreePanel treePanel) 
	{
		super();
		tree = treePanel.getParamTree();
		model = (ParamTreeModel) tree.getModel();
	}

	public void insertNode(Object obj) {

		XGTreeNode node = (XGTreeNode) obj;
		String path = null;

		ParamNode newNode = new ParamNode(obj.toString());

		if (node.isDraggedNDropped() ) 
		{
			if (node.isAssignedValue()) {
				path = newNode.toString();
				newNode.setConstant(true);
			}else
			{
				path = node.getOldParentPath().toString();
			}
		}
		else
		{
			path = new TreePath(node.getPath()).toString();
		}

		int returnType = node.getDataType();

		ParamNode selNode = (ParamNode) tree.getSelectionPath().getLastPathComponent();

		if (selNode.isInsertAllowed())
		{
			model.insertNodeInto(newNode, selNode, 0);
			selNode.setInsertAllowed(false);
			newNode.setType("NODE");
			newNode.setFullPath(path);
			newNode.setDataType(returnType);
			tree.expandPath(new TreePath(selNode.getPath()));
		}

		tree.updateUI();
	}

	public void insertFunction(Object functionObj) {

		int paramCount = 0;
		String name = null;
		String[] paramNames = null;
		int[] paramTypes = null;
		boolean generic = false;
		String defaultValue = "";

		// Cast to function object
		FunctionObject obj = (FunctionObject) functionObj;

		// Get the function type.
		boolean isTransformation = false;
		if (obj.getFunctionType() == BaseFunction.TRANSLATE)
			isTransformation = false;
		else
			isTransformation = true;

		try
		{
			paramCount = obj.getParameterCount();
			name = obj.getName();
			paramNames = obj.getParameterNames();

			if (paramCount == -1) {
				generic = true;
				defaultValue = obj.getDefaultValue();
				paramCount = obj.getMaxParameterCount();
			}

			paramTypes = obj.getParamTypesAsInt();
		}
		catch (Exception e) 
		{
			log.error("", e);
		}

		ParamNode selNode =
			(ParamNode) tree.getSelectionPath().getLastPathComponent();
		ParamNode newNode = new ParamNode(name);

		if (generic) {
			newNode.setGeneric(true);
			newNode.setDefaultValue(defaultValue);
		}

		for (int i = 0; i < paramCount; i++) {
			ParamNode node = new ParamNode(paramNames[i]);
			node.setInsertAllowed(true);
			node.setType("PARAM");
			if (paramTypes != null)
				node.setDataType(paramTypes[i]);
			if (name.trim().equals("ConvertDate") && (i == 0 || i == 1))
				ParamTreePanel.addFormats(node, obj, i);
			newNode.add(node);

		}

		if (selNode.isInsertAllowed()) {
			model.insertNodeInto(newNode, selNode, 0);
			selNode.setInsertAllowed(false);
			newNode.setType("FUNCTION");
			newNode.setTransFormation(isTransformation);
			tree.expandPath(new TreePath(selNode.getPath()));
		}
		tree.updateUI();
	}

	public void insertValue(Object obj) throws Exception {

		ParamNode selNode = (ParamNode) tree.getSelectionPath().getLastPathComponent();
		String value = obj.toString();

		int type = selNode.getDataType();

		if (type == Datatypes.CHAR) 
		{

			if (!value.startsWith(Constants.QUOTES))
				value = Constants.QUOTES + value + Constants.QUOTES;

			if (value.length() != 3)
				throw new Exception("Enter a single character");

		}
		else
		if (type == Datatypes.INT)
		{
			try {
				Integer.parseInt(value);
			} catch (Exception e) {
				throw new Exception("Invalid Integer");
			}
		}
		else if (type == Datatypes.NUMBER )
		{
			try {
				if (value.indexOf(".") > 0)
					Float.parseFloat(value);
				else
					Integer.parseInt(value);
			} catch (Exception e) {
				throw new Exception("Invalid Number");
			}
		}
		else 
		{
			if (!value.startsWith(Constants.QUOTES))
				value = Constants.QUOTES + value + Constants.QUOTES;
		}

		ParamNode newNode = new ParamNode(value);
		if (selNode.isInsertAllowed()) {
			model.insertNodeInto(newNode, selNode, 0);
			selNode.setInsertAllowed(false);
			newNode.setType("VALUE");
			tree.expandPath(new TreePath(selNode.getPath()));
		}
		tree.updateUI();
	}
}
