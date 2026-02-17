package com.csc.fsg.life.webapp.pplus.hierarchy;

import org.springframework.util.*;

import com.csc.fsg.life.pplus.arch.bo.*;

/**
 * This class provides a wrapper around the data model used to return contents
 * of the Entire Hierarchy report.
 */
public class HierarchyEntireReportRow
{
	private static final String INDENT = "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
	private static final String BULLET = "&bull;&nbsp;";

	private HmReportModel model;
	private int treeDepth = 0;
	private boolean isFirstLine = false;
	private boolean isShadowLine = false;

	/**
	 * Constructor.
	 */
	HierarchyEntireReportRow(HmReportModel model, int treeDepth, boolean isFirstLine, boolean isShadowLine)
	{
		this.model = model;
		this.treeDepth = treeDepth;
		this.isFirstLine = isFirstLine;
		this.isShadowLine = isShadowLine;
	}

	/**
	 * @return Current value of the property <em>model</em>.
	 */
	public HmReportModel getModel()
	{
		return model;
	}

	/**
	 * This method returns an indicator used to determine whether the background
	 * shadow is to be applied to the current report line.
	 * 
	 * @return Current value of the property <em>shadowLine</em>.
	 */
	public boolean isShadowLine()
	{
		return isShadowLine;
	}

	/**
	 * This method returns an indicator used to determine whether the current
	 * line is the first line of the report.
	 * 
	 * @return Current value of the property <em>firstLine</em>.
	 */
	public boolean isFirstLine()
	{
		return isFirstLine;
	}

	/**
	 * @return Applicable indentation and the bullet character for the current
	 *         line of the report.
	 */
	public String getIndentedBullet()
	{
		StringBuffer buf = new StringBuffer();
		for (int i = 0; i < treeDepth; i++)
			buf.append(INDENT);

		if (treeDepth > 0)
			buf.append(BULLET);

		return buf.toString();
	}

	/**
	 * @return A visual representation of the current line's unique key,
	 *         formatted in a way suitable for display.
	 */
	public String getProducer()
	{
		StringBuffer buf = new StringBuffer(model.getSubordAgentId());
		buf.append('-');
		buf.append(model.getSubordAgentPro());
		return buf.toString();
	}

	/**
	 * @return Producer name, built using data in <em>model</em>, and formatted
	 *         in a fashion suitable for display.
	 */
	public String getProducerName()
	{
		String corporateName = model.getSubCorpName();
		if (StringUtils.hasText(corporateName))
			return corporateName;

		StringBuffer buf = new StringBuffer(model.getSubLastName());
		String firstName = model.getSubFirstName();
		if (StringUtils.hasText(firstName))
		{
			buf.append(", ");
			buf.append(firstName);
		}

		return buf.toString();
	}
}
