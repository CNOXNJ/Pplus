package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.sql.Date;
import java.util.*;

import org.richfaces.model.*;
import org.springframework.util.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.util.*;

public class HierarchyEntireReportBackingBean
	extends PPlusBaseBackingBean
	implements LifeInitBean
{
	private static final long serialVersionUID = 4663123423495872004L;

	public static final String REPORT_PRODUCER_KEY = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.PRODUCER_KEY";
	public static final String REPORT_EFF_DATE = "com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReportBackingBean.EFF_DATE";

	private FacesErrorUtil errorUtil = null;

	private List<HierarchyEntireReportRow> report = null;

	/**
	 * Constructor
	 */
	public HierarchyEntireReportBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyEntireReport");
	}

	/**
	 * Lifecycle method used to initialize this bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (isInitialized())
			return;

		setInitialized(true);
		report = new ArrayList<HierarchyEntireReportRow>();

		List<HmReportModel> rawData = getReportRawData();
		if (rawData != null && rawData.size() > 0)
		{
			HmReportModel prototype = rawData.get(0);
			HmReportModel rootData = new HmReportModelImpl();

			rootData.setSubordAgentId(prototype.getAgentId());
			rootData.setSubordAgentPro(prototype.getAgentProfile());
			rootData.setSubHierLvl(prototype.getHierarchyLevel());
			rootData.setSubLastName(prototype.getLastName());
			rootData.setSubFirstName(prototype.getFirstName());
			rootData.setSubCorpName(prototype.getCorporateName());
			rootData.setSubContractType(prototype.getContractType());

			TreeNode reportTree = new TreeNodeImpl();
			reportTree.setData(rootData);
			buildTree(reportTree, rawData);
			buildFinalReport(reportTree, report);
		}
	}

	/**
	 * @return The raw report data, which will be used to create the formatted
	 *         report.
	 */
	private List<HmReportModel> getReportRawData()
	{
		List<HmReportModel> rawData = null;
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();

		@SuppressWarnings("unchecked")
		Map<String, ?> parameterMap = (Map<String, ?>) userContext.getUserData();
		HierarchyNodeKey selectedKey = (HierarchyNodeKey) parameterMap.get(REPORT_PRODUCER_KEY);
		Date effDate = (Date) parameterMap.get(REPORT_EFF_DATE);
		userContext.setUserData(null);

		try
		{
			HiermngModel model = (HiermngModel) getBean("hiermngModel");
			model.setCompanyCode(selectedKey.getCompanyCode());
			model.setAgentId(selectedKey.getAgentId());
			model.setAgentProfile(selectedKey.getAgentProfile());

			Date effectiveDate = new Date(System.currentTimeMillis());
			model.setEffectiveDate(effectiveDate);
			model.setAcrTermDte(effectiveDate);

			String userId = userContext.getUserId8();
			model.setUserId(userId);

			ServiceParam param = buildServiceParam();
			rawData = getHierarchyManagementService().getEntireHierarchyReportData(param, model);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (rawData == null)
			rawData = new ArrayList<HmReportModel>();

		return rawData;
	}

	/**
	 * Build a tree structure reflecting the hierarchy, which is to be reflected
	 * in the report.
	 * 
	 * @param root
	 *        Root of the hierarchy tree reflecting <em>rawData</em>.
	 * 
	 * @param rawData
	 *        Rows with report information, as retrieved from the database.
	 */
	private void buildTree(TreeNode root, List<HmReportModel> rawData)
	{
		HmReportModel rootModel = (HmReportModel) root.getData();
		List<HmReportModel> matchingModels = separateMatchingModels(rawData, rootModel);

		for (HmReportModel model : matchingModels)
		{
			TreeNode child = new TreeNodeImpl();
			child.setData(model);
			root.addChild(UUID.randomUUID(), child);
			child.setParent(root);
			buildTree(child, rawData);
		}
	}

	/**
	 * Remove elements matching the given <em>model</em> from <em>rawData</em>,
	 * and return them to the caller, packaged int a list.
	 */
	private List<HmReportModel> separateMatchingModels(List<HmReportModel> rawData, HmReportModel model)
	{
		String subAgentId = model.getSubordAgentId();
		String subAgentProfile = model.getSubordAgentPro();

		List<HmReportModel> matchingModels = new ArrayList<HmReportModel>();
		for (HmReportModel rawDataModel : rawData)
			if (rawDataModel.getAgentId().equals(subAgentId) && rawDataModel.getAgentProfile().equals(subAgentProfile))
				matchingModels.add(rawDataModel);

		rawData.removeAll(matchingModels);
		return matchingModels;
	}

	/**
	 * This method is used to create a list of report lines, ready to by used
	 * for presentation to the user. This task consists of two steps:
	 * <ol>
	 * <li>Report lines are placed in the applicable order. This is achieved
	 * through preorder traversal of the tree rooted at <em>reportTree</em>.</li>
	 * <li>Each line is wrapped in a presentation class, which provides
	 * additional services.</li>
	 * </ol>
	 * 
	 * @param reportTree
	 *        Root of the hierarchy tree, which is to be reflected by the
	 *        report.
	 * 
	 * @param report
	 *        List of report lines generated using information from
	 *        <em>reportTree</em>.
	 */
	private void buildFinalReport(TreeNode reportNode, List<HierarchyEntireReportRow> report)
	{
		HmReportModel model = (HmReportModel) reportNode.getData();
		int treeDepth = getTreeDepth(reportNode);

		boolean isFirstLine = report.size() == 0;
		boolean isShadowLine = report.size() % 2 == 0;
		HierarchyEntireReportRow reportRow = new HierarchyEntireReportRow(model, treeDepth, isFirstLine, isShadowLine);
		report.add(reportRow);

		@SuppressWarnings("unchecked")
		Iterator<Map.Entry<String, TreeNode>> childIterator = reportNode.getChildren();
		while (childIterator.hasNext())
		{
			TreeNode child = childIterator.next().getValue();
			buildFinalReport(child, report);
		}
	}

	/**
	 * @return The structural level of <em>reportNode</em> in the report tree.
	 */
	private int getTreeDepth(TreeNode reportNode)
	{
		int depth = 0;
		while (reportNode.getParent() != null)
		{
			depth++;
			reportNode = reportNode.getParent();
		}

		return depth;
	}

	/**
	 * @return Current value of the property <em>reportLabel</em>.
	 */
	public String getReportLabel()
	{
		if (report.size() == 0)
			return "";

		StringBuffer buf = new StringBuffer();
		HmReportModel model = report.get(0).getModel();
		String corporateName = model.getSubCorpName();

		if (StringUtils.hasText(corporateName))
		{
			buf.append(corporateName);
		}
		else
		{
			buf.append(model.getSubFirstName());
			buf.append(' ');
			buf.append(model.getSubLastName());
		}

		buf.append(" (");
		buf.append(model.getSubordAgentId());
		buf.append('-');
		buf.append(model.getSubordAgentPro());
		buf.append(')');

		return buf.toString();
	}

	/**
	 * @return Current value of the property <em>report</em>.<br>
	 *         The returned object is a list of report lines - each element will
	 *         provide information to render one line of the report.
	 */
	public List<HierarchyEntireReportRow> getReport()
	{
		return report;
	}

	/**
	 * @return The instance of HierarchyManagementService to be used by this
	 *         backing bean.
	 */
	private HierarchyManagementService getHierarchyManagementService()
	{
		return (HierarchyManagementService) getService("hierarchyManagementService");
	}
}
