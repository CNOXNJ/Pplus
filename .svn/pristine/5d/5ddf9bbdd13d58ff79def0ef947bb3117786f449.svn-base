package com.csc.fsg.life.webapp.util;

import java.io.IOException;
import java.util.List;

import javax.faces.application.Application;
import javax.faces.component.UIComponent;
import javax.faces.component.html.HtmlCommandLink;
import javax.faces.component.html.HtmlGraphicImage;
import javax.faces.component.html.HtmlOutputText;
import javax.faces.context.FacesContext;

import org.apache.myfaces.custom.collapsiblepanel.HtmlCollapsiblePanel;
import org.apache.myfaces.custom.collapsiblepanel.HtmlCollapsiblePanelRenderer;

/**
   Overrides rendering of collapsible panel for My Faces control.
**/
public class CustomHtmlCollapsiblePanelRenderer extends HtmlCollapsiblePanelRenderer
{
    private static final String LINK_ID = "ToggleCollapsed".intern();
    private static final String COLLAPSE_IMAGE = "/images/collapse.gif";
    private static final String EXPAND_IMAGE = "/images/expand.gif";
    
    protected HtmlCommandLink getLink(FacesContext facesContext,
                                      HtmlCollapsiblePanel collapsiblePanel)
            throws IOException
    {
        Application application = facesContext.getApplication();
        HtmlCommandLink link = 
            (HtmlCommandLink) application.createComponent(HtmlCommandLink.COMPONENT_TYPE);
        link.setId(collapsiblePanel.getId() + LINK_ID);
        link.setTransient(true);
        link.setImmediate(true);

        List<UIComponent> children = link.getChildren();
        
        // add the appropriate collapse/expand image
        HtmlGraphicImage uiImage = 
            (HtmlGraphicImage) application.createComponent(HtmlGraphicImage.COMPONENT_TYPE);
        if (collapsiblePanel.isCollapsed())
            uiImage.setUrl(EXPAND_IMAGE);
        else
            uiImage.setUrl(COLLAPSE_IMAGE);
        uiImage.setStyle("border: 0");
        children.add(uiImage);
        
        /*
        HtmlOutputText uiText = 
            (HtmlOutputText) application.createComponent(HtmlOutputText.COMPONENT_TYPE);
        uiText.setTransient(true);
        uiText.setValue(collapsiblePanel.isCollapsed() ? "&gt;" : "&#957;");
        uiText.setEscape(false);
        uiText.setStyleClass(collapsiblePanel.getStyleClass());
        uiText.setStyle(collapsiblePanel.getStyle());
        children.add(uiText);
        */
        
        // Create the optional label
        String label = collapsiblePanel.getTitle();
        if (label != null) {
            HtmlOutputText uiText = (HtmlOutputText) application.createComponent(HtmlOutputText.COMPONENT_TYPE);
            uiText.setTransient(true);
            uiText.setValue(" " + label);
            uiText.setStyleClass(collapsiblePanel.getStyleClass());
            uiText.setStyle(collapsiblePanel.getStyle());
            children.add(uiText);
        }
        return link;
    }
}
