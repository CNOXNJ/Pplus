package com.csc.fsg.life.webapp.pplus.hierarchy;

import org.richfaces.component.*;
import org.richfaces.model.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.util.*;

public class HierarchyPrintPreviewBackingBean
	extends PPlusBaseBackingBean
	implements LifeInitBean
{
	private static final long serialVersionUID = -7264558012303884264L;

	private FacesErrorUtil errorUtil = null;

	TreeNode printRoot = null;

	/**
	 * Constructor
	 */
	public HierarchyPrintPreviewBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyPrintPreview");
	}

	/**
	 * Lifecycle method used to initialize this beanprior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		setInitialized(true);

		PPlusUserContext userContext = (PPlusUserContext) getUserContext();
		TreeNode previewBranch = (TreeNode) userContext.getUserData();
		userContext.setUserData(null);
		
		HierarchyNodeData previewData = (HierarchyNodeData) previewBranch.getData();
		HierarchyNodeKey previewKey = previewData.getNodeKey();

		printRoot = new TreeNodeImpl();
		printRoot.addChild(previewKey, previewBranch);
		previewBranch.setParent(printRoot);
	}

	/**
	 * @return Data model to be used to render tree on the preview page.
	 */
	public TreeNode getTreeModel()
	{
		return printRoot;
	}

	/**
	 * @param tree
	 *        The JSF component corresponding to the tree, whose nodes are being
	 *        rendered.
	 * 
	 * @return A flag indicating whether the currently-rendered node child of
	 *         <em>tree</em> is to be rendered in the open state.
	 */
	public Boolean adviseNodeOpened(UITree tree)
	{
		return Boolean.TRUE;
	}
}
