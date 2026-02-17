package com.csc.fsg.life.webapp.util;

import java.io.IOException;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.context.ResponseWriter;

import org.apache.myfaces.renderkit.html.ext.HtmlMessagesRenderer;
import org.apache.myfaces.shared_tomahawk.renderkit.html.HTML;


/**
 * Overrides rendering of messages component to add links to the field where appropriate.
 */
public class CustomHtmlMessagesRenderer extends HtmlMessagesRenderer
{   
	@Override
    protected void renderSingleFacesMessage(FacesContext facesContext,
                                            UIComponent message,
                                            FacesMessage facesMessage,
                                            String messageClientId, 
                                            boolean renderId)
            throws IOException
    {
        // determine style and style class
        String[] styleAndClass = getStyleAndStyleClass(message, facesMessage.getSeverity());
        String style = styleAndClass[0];
        String styleClass = styleAndClass[1];

        String summary = getSummary(facesContext, message, facesMessage, messageClientId);
        String detail = getDetail(facesContext, message, facesMessage, messageClientId);

        String title = getTitle(message);
        boolean tooltip = isTooltip(message);

        if (title == null && tooltip)
            title = summary;

        ResponseWriter writer = facesContext.getResponseWriter();

        // start the error element
        writer.startElement(HTML.SPAN_ELEM, message);

        if (messageClientId != null) {
            String onclick = "if (document.getElementById('" + messageClientId + "')) { document.getElementById('" + messageClientId + "').focus(); document.getElementById('" + messageClientId + "').className+=' errorFocus';}";
            writer.writeAttribute(HTML.ONCLICK_ATTR, onclick, null);
            styleClass += " cursorHand";
        }
        
        writer.writeAttribute(HTML.CLASS_ATTR, styleClass, null);

        boolean showSummary = isShowSummary(message) && (summary != null);
        boolean showDetail = isShowDetail(message) && (detail != null);

        if (showSummary) {
            writer.writeText(summary, null);
            if (showDetail)
                writer.writeText(" ", null);
        }

        if (showDetail)
            writer.writeText(detail, null);

        writer.endElement(HTML.SPAN_ELEM);
    }
}
