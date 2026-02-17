package com.csc.fsg.life.webapp.summarybar;

import java.io.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.el.*;


/**
 * JSF component for the summary bar.
 */
abstract public class SummaryBar
	extends UIComponentBase
{
	/** Constant for start of the first summary bar line. */
    protected static final String TABLE_START = "<table CLASS=\"SBBACK\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\" width=\"100%\" align=\"left\" rules=\"none\">\n";
	
    /** Constant for the start of the second summary bar line. */
    protected static final String TABLE_START2 = "<table CLASS=\"SBBACK\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\" height=\"100%\" width=\"100%\" style=\"border-bottom: 2 solid #000000; padding: 0px; margin: 0px;\">\n";
	
	/**
	 * Returns the summary bar backing bean retrieved from JSF.
	 * 
	 * @return the summary bar backing bean retrieved from JSF.
	 */
	protected SummaryBarBackingBean getBackingBean()
	{
		SummaryBarBackingBean bean = null;
		ValueBinding vb = getValueBinding("backingBean");
		if (vb != null)
			bean = (SummaryBarBackingBean) vb.getValue(getFacesContext());

		return bean;
	}

	/**
	 * Render the Quick Tab area.
	 * @param context
	 * @exception IOException
	 */
	public void encodeBegin(FacesContext context) 
		throws IOException
	{
		super.encodeBegin(context);

		ResponseWriter writer = context.getResponseWriter();
		SummaryBarBackingBean bean = getBackingBean();

		if (bean.isSummaryDataFound())
			renderSummaryBar(writer, bean);
	}

	/**
	 * @param writer
	 * @param bean
	 * @exception IOException
	 */
	abstract protected void renderSummaryBar(ResponseWriter writer, SummaryBarBackingBean bean) 
		throws IOException;

	
	/**
	 * Render an empty summary bar.
	 * @param colSpanStr
	 * @param message
	 * @return String
	 */
	public String renderNoSummaryBar(String colSpanStr, String message)
	{
		StringBuffer buf = new StringBuffer(1024);

		buf.append("      <tr>\n");
		buf.append("        <td " + colSpanStr + " >\n");
		buf.append("      " + TABLE_START);
		buf.append("            <tr><td>&nbsp</td></tr>\n");
		buf.append("          </table>\n");
		buf.append("        </td>\n");
		buf.append("      </tr>\n");
		buf.append("\n");
		buf.append("      <tr>\n");
		buf.append("        <td " + colSpanStr + " >\n");
		buf.append("          <table CLASS=\"SBBACK\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\" width=\"100%\" align=\"left\" rules=\"none\">\n");
		buf.append("            <tr><td>&nbsp</td></tr>\n");
		buf.append("          </table>\n");
		buf.append("        </td>\n");
		buf.append("      </tr>\n");

		return buf.toString();
	}

	/**
	 * @param label
	 * @param value
	 * @return String
	 */
	public String renderSBLabel(String label, String value)
	{
		return "<span class=\"SBLABEL\">" + label + "</span> " + value + "&nbsp;";
	}

	/**
	 * @param text
	 * @return String
	 */
	public String renderSBText(String text)
	{
		return "<td class=\"SBTEXT\">" + text + "</td>";
	}
	
	/**
	 * @return String
	 */
	public String getFamily()
	{
		return "wma_custom_component";
	}
}
