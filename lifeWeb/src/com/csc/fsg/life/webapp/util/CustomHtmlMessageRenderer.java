package com.csc.fsg.life.webapp.util;

import java.io.IOException;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.context.ResponseWriter;

import org.apache.myfaces.renderkit.html.ext.HtmlMessageRenderer;
import org.apache.myfaces.shared_tomahawk.renderkit.html.HTML;

/**
   Overrides rendering of Error messages for JSF.
**/
public class CustomHtmlMessageRenderer extends HtmlMessageRenderer
{
	/** Constant for the GIF that is the error image for error display next to a field. **/
    public static final String ERROR_IMAGE = "/images/common/error.gif";
    
    protected void renderSingleFacesMessage(FacesContext facesContext,
                                            UIComponent message,
                                            FacesMessage facesMessage,
                                            String messageClientId)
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
        {
            title = summary;
        }

        ResponseWriter writer = facesContext.getResponseWriter();

        // start the image element
        writer.startElement(HTML.IMG_ELEM, message);
        
        // get the context and build path to image
        String context = facesContext.getExternalContext().getRequestContextPath();
        String imageSrc = context + ERROR_IMAGE;
        
        writer.writeAttribute(HTML.SRC_ATTR, imageSrc, null);
       
        boolean showSummary = isShowSummary(message) && (summary != null);
        boolean showDetail = isShowDetail(message) && (detail != null);
        
        if (showSummary) {
            if (showDetail)
                writer.writeAttribute(HTML.TITLE_ATTR, summary + " " + detail, null);
            else
                writer.writeAttribute(HTML.TITLE_ATTR, summary, null);
        } else {
            writer.writeAttribute(HTML.TITLE_ATTR, detail, null);
        }
        
        writer.endElement(HTML.IMG_ELEM);

    }
}
