package com.csc.fsg.life.webapp.sliders;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponentBase;
import javax.faces.context.FacesContext;
import javax.faces.context.ResponseWriter;
import javax.faces.el.ValueBinding;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.myfaces.shared_tomahawk.renderkit.html.HTML;

import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: CCCV-E139 */
/**
 * JSF Component for a quick tab.
 */
public class QuickTabArea
	extends UIComponentBase
{
	private static final String VALIGN_ATTR = "valign";

	/**
	 * @return QuickTabBackingBean
	 */
	private QuickTabBackingBean getBackingBean()
	{
		QuickTabBackingBean bean = null;
		ValueBinding vb = getValueBinding("backingBean");
		if (vb != null)
			bean = (QuickTabBackingBean) vb.getValue(getFacesContext());

		return bean;
	}

	/**
	 * @return String
	 */
	private String getResizeHandler()
	{
		String resizeHandler = (String) getAttributes().get("resizeHandler");
		return resizeHandler;
	}
	
	/**
	 * @return String
	 */
	private String getScriptTrigger()
	{
		String scriptTrigger = (String) getAttributes().get("scriptTrigger");
		return scriptTrigger;
	}

	/**
	 **/
	private String getActiveTab()
	{
		String activeTab = (String) getAttributes().get("activeTab");
		return activeTab;
	}

	/**
	 **/
	private int getWidth()
	{
		Integer width = (Integer) getAttributes().get("width");
		if (width == null)
			return 0;
		return width.intValue();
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
		QuickTabBackingBean bean = getBackingBean();

        HttpServletRequest request = FacesUtils.getServletRequest();
        String appContext = request.getContextPath();
		
		// Render supporting script
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.SCRIPT_ELEM, this);
		writer.writeAttribute(HTML.SCRIPT_LANGUAGE_ATTR, "javascript", null);
		writer.write(buildScripts(bean, appContext));
		writer.endElement(HTML.SCRIPT_ELEM);

		// Render actual quick tabs only if corresponding session data is present
		boolean isQuickTabDataFound = bean.isQuickTabDataFound(); 
		if (isQuickTabDataFound)
		    renderQuickTabs(bean, appContext, writer);
	}

	/**
	 * @param isQuickTabDataFound
	 * @param bean
	 * @param writer
	 * @exception IOException
	 */
	private void renderQuickTabs(QuickTabBackingBean bean,
								 String context,
								 ResponseWriter writer) 
		throws IOException
	{
		// Start HTML table
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.TABLE_ELEM, this);
		writer.writeAttribute(HTML.HEIGHT_ATTR, "100%", null);		
		writer.writeAttribute(HTML.CELLPADDING_ATTR, "0", null);
		writer.writeAttribute(HTML.CELLSPACING_ATTR, "0", null);
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.TR_ELEM, this);

		// Render tabs
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.TD_ELEM, this);
		writer.writeAttribute(HTML.ID_ATTR, "quickbuttontd", null);
		writer.writeAttribute(VALIGN_ATTR, "top", null);
		writer.writeAttribute(HTML.WIDTH_ATTR, "20px", null);
		writer.write(buildSliders(bean));
		writer.endElement(HTML.TD_ELEM);

		// Render quick view area
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.TD_ELEM, this);
		writer.writeAttribute(HTML.ID_ATTR, "quickdivtd", null);
		writer.writeAttribute(HTML.WIDTH_ATTR, "1px", null);
		writer.startElement(HTML.DIV_ELEM, this);
		writer.writeAttribute(HTML.ID_ATTR, "quickdiv", null);
		String activeTab = getActiveTab();
		boolean hasActiveTab = ((activeTab != null) && (activeTab.length() > 0));
		if (hasActiveTab)
		{
			int width = getWidth();
			if (width <= 0)
				width = 400;  // Should never get hit.
			writer.writeAttribute(HTML.STYLE_ATTR, "visibility: visible; width: " + width, null);
		}

        writer.write(buildViewArea(context));
		writer.endElement(HTML.DIV_ELEM);
		writer.endElement(HTML.TD_ELEM);

		// Render grabber
		writer.write(Character.LINE_SEPARATOR);
		writer.startElement(HTML.TD_ELEM, this);
		writer.writeAttribute(HTML.HEIGHT_ATTR, "100%", null);
		writer.writeAttribute(HTML.WIDTH_ATTR, "5px", null);
		writer.write(buildGrabber());
		writer.endElement(HTML.TD_ELEM);

		// Close HTML table
		writer.write(Character.LINE_SEPARATOR);
		writer.endElement(HTML.TR_ELEM);
		writer.write(Character.LINE_SEPARATOR);
		writer.endElement(HTML.TABLE_ELEM);
	}

	/**
	 * @return String
	 */
	private String buildScripts(QuickTabBackingBean bean, String context)
	{
		HttpSession session = FacesUtils.getSession();
		List sliders = bean.getSliders(session);

		StringBuffer buf = new StringBuffer();
		buf.append("function ");
		buf.append(getScriptTrigger());
		buf.append("\n{ \n");
		buf.append("    ");
		buf.append(getResizeHandler());
		buf.append("; \n");
		buf.append("    quickTabOnLoad(); \n");
		buf.append("} \n\n");

		buf.append("var tabs; \n");
		buf.append("function quickTabOnLoad() \n");
		buf.append("{ \n");
		buf.append("    tabs = new Object(); \n");
		
		int count = 0;
		String activeTab = getActiveTab();
		boolean hasActiveTab = ((activeTab != null) && (activeTab.length() > 0));
		int activeTabInt = -1;
		for (Iterator itt = sliders.iterator(); itt.hasNext(); count++)
		{
			SliderData sd = (SliderData) itt.next();
			buf.append("    var tabImg = document.getElementById('tab" + count + "Img'); \n");
			buf.append("    tabImg.openSrc = '" + context + sd.getOutImage() + "'; \n");
			buf.append("    tabImg.closeSrc = '" + context + sd.getInImage() + "'; \n");
			buf.append("    tabImg.quickaction = '" + context + sd.getPage() + "'; \n");
			buf.append("    tabs.tab" + count +
					   " = new Tab('tab" + count + "', '" + sd.getName() + "', tabImg, false); \n");
			
			if (hasActiveTab && activeTab.equals(sd.getName()))
				activeTabInt = count;
		}

		buf.append("    for (var tab in tabs) \n");
		buf.append("    { \n");
		buf.append("      tabs[tab].image.src = tabs[tab].image.closeSrc; \n");
		buf.append("	  tabs[tab].image.onclick = new Function(\"e\", \"tabs.\" + tab + \".toggle();\"); \n");
		buf.append("    } \n");

		// If width specified in state, set it.
		int width = getWidth();
		if (width > 0)
			buf.append("    jsframe.quickCurWidth = " + width + ";\n");
		
		// Open the active tab.
		if (activeTabInt != -1)
			buf.append("    tabs.tab" + activeTabInt + ".toggleNoState(); \n");

		// End function
		buf.append("}");
		
		return buf.toString();
	}

	/**
	 * Renders the quick tab buttons.
	 * @return String
	 */
	private String buildSliders(QuickTabBackingBean bean)
	{
		HttpSession session = FacesUtils.getSession();
		List sliders = bean.getSliders(session);

		StringBuffer buf = new StringBuffer();

		int count = 0;
		for (Iterator itt = sliders.iterator(); itt.hasNext(); count++)
		{
			itt.next();
			buf.append("  <div class=\"quickViewTabClass\"><img id=\"tab" + count + "Img\" /></div> \n");
		}

		return buf.toString();
	}

	/**
	 * Render the iframe element, which will be used to host the quicktabs.
	 * @return String
	 */
	private String buildViewArea(String context)
	{
		StringBuffer buf = new StringBuffer();
		buf.append("<iframe id=\"quickFrame\" class=\"quickViewFrameClass\" scrolling=\"auto\"");
		
		// initially set the src of iframe to a blank html page to avoid IE secure/nonsecure warning
		buf.append(" frameborder=\"0\" height=\"100%\" width=\"100%\" src=\"" + context + "/blank.html\">");
		buf.append("\n</iframe>");

		buf.append("<iframe id=\"quickFrameState\" name=\"quickFrameState\" height=\"0\" width=\"0\" src=\"");
		buf.append(context);
		buf.append("/quicktabstate.jsf\" ></iframe> \n");
		return buf.toString();
	}

	/**
	 * Render the grabber bar.
	 * @return String
	 */
	private String buildGrabber()
	{
		return "<div onmousedown=\"jsframe.startResize(event)\" id=\"grabberbar\"></div>";
	}

	/**
	 * @return String
	 */
	public String getFamily()
	{
		return "wma_custom_component";
	}
}
