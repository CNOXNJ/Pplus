package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class SelectChildNodes extends BaseTransformation {

	private static final long serialVersionUID = -2602730089725574094L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

	public int getTransformType()
	{
		return CUSTOM_FUNCTION;
	}

	public int getReturnTypeAsInt() {
		int returnType = Datatypes.OBJECT;
		return returnType;
	}

	public int[] getParamTypesAsInt()
	{
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		return paramTypes;
	}

	public String getName() {
		return "SelectChildNodes";
	}

	public int getParameterCount() {
		return 2; //fixed
	}

	public int getMinParameterCount() {
		return MIN_PARAMS;
	}

	public int getMaxParameterCount() {
		return MAX_PARAMS;
	}

	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	public String[] getParameterTypes()
	{
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMinParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	public String[] getParameterNames()
	{
		String[] names = new String[getMinParameterCount()];
		names[0] = "parent-node";
		names[1] = "path-of-child-node";
		return names;
	}

	public boolean isPathType()
	{
		return true;
	}

	/**
	   Perform the equals function.
	**/
	public static Object process(IXGContext context, List<?> parameterList)
		throws XGException
	{
		//parameter
		if ((parameterList == null) || (parameterList.size() != 2))
			throw new XGException(
				"Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for SelectChildNodes function.");


		Object p1 = parameterList.get(0);
        Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
        if (p2 == null)
            throw new XGException("SelectChildNodes: Parameter 2 no value specified.");
        String path = p2.toString();

        List<TreeNode> nodes = new ArrayList<TreeNode>();
		if (p1 != null ){
            if (p1 instanceof List)
            {
                List l = (List)p1;
                if (l.size() == 0) return nodes; // No children, if no root node.

                /*
                 * IF THE PARENT NODE IS A LIST, THEN RETURN THE REQUESTED CHILD ELEMENTS
                 * UNDER EACH OF THE PARENT.
                 */
                Iterator<TreeNode> iter = l.iterator();
                while (iter.hasNext()) {
                    TreeNode rootNode = iter.next();
                    nodes.addAll(context.selectNodes(rootNode, path));
                }
            }
            else{
                TreeNode rootNode = (TreeNode)p1;
                nodes.addAll(context.selectNodes(rootNode, path));
            }
        }
		return nodes;
	}
}
