package com.csc.fsg.life.webapp.util;

import java.io.*;
import java.util.*;

import javax.faces.component.*;
import javax.faces.context.*;

import org.apache.myfaces.custom.popup.*;
import org.apache.myfaces.renderkit.html.util.*;
import org.apache.myfaces.shared_tomahawk.renderkit.*;
import org.apache.myfaces.shared_tomahawk.renderkit.html.*;
import org.apache.myfaces.shared_tomahawk.renderkit.html.util.*;

public class CustomHtmlPopupRenderer extends HtmlPopupRenderer
{

    public void encodeEnd(FacesContext facesContext, UIComponent uiComponent)
            throws IOException
    {
        RendererUtils.checkParamValidity(facesContext, uiComponent, HtmlPopup.class);

        HtmlPopup popup = (HtmlPopup) uiComponent;

        UIComponent popupFacet = popup.getPopup();

        // write popup scirpt
        AddResourceFactory.getInstance(facesContext).addJavaScriptAtPosition(facesContext,
                AddResource.HEADER_BEGIN, HtmlPopupRenderer.class, "JSPopup.js");

        String popupId = JavascriptUtils.getValidJavascriptName(popup.getClientId(facesContext)
                + "Popup", false);

        ResponseWriter writer = facesContext.getResponseWriter();
        writer.startElement(HTML.SCRIPT_ELEM, uiComponent);
        writer.writeAttribute(HTML.SCRIPT_TYPE_ATTR, HTML.SCRIPT_TYPE_TEXT_JAVASCRIPT, null);
        writer.writeText("var "
                + popupId
                + "=new orgApacheMyfacesPopup('"
                + popup.getClientId(facesContext)
                + "',"
                + (popup.getDisplayAtDistanceX() == null ? -5 : popup.getDisplayAtDistanceX()
                        .intValue())
                + ","
                + (popup.getDisplayAtDistanceY() == null ? -5 : popup.getDisplayAtDistanceY()
                        .intValue()) + ");", null);
        writer.endElement(HTML.SCRIPT_ELEM);

        // writeMouseOverAndOutAttribs(popupId, popupFacet.getChildren());

        writeMouseOverAttribs(popupId, uiComponent.getChildren(), popup
                .getClosePopupOnExitingElement() == null
                || popup.getClosePopupOnExitingElement().booleanValue());

        RendererUtils.renderChildren(facesContext, uiComponent);

        // ResponseWriter writer = facesContext.getResponseWriter();

        writer.startElement(HTML.DIV_ELEM, popup);
        writer.writeAttribute(HTML.STYLE_ATTR,
                (popup.getStyle() != null ? (popup.getStyle() + (popup.getStyle().trim().endsWith(
                        ";") ? "" : ";")) : "")
                        + "position:absolute;display:none;", null);
        if (popup.getStyleClass() != null) {
            writer.writeAttribute(HTML.CLASS_ATTR, popup.getStyleClass(), null);
        }
        writer.writeAttribute(HTML.ID_ATTR, popup.getClientId(facesContext), null);
        writer.writeAttribute(HTML.ONMOUSEOVER_ATTR, new String(popupId + ".redisplay();"), null);

        Boolean closeExitPopup = popup.getClosePopupOnExitingPopup();

        if (closeExitPopup == null || closeExitPopup.booleanValue())
            writer.writeAttribute(HTML.ONMOUSEOUT_ATTR, popupId + ".hide();", null);

        RendererUtils.renderChild(facesContext, popupFacet);
        writer.endElement(HTML.DIV_ELEM);
    }

    private void writeMouseOverAttribs(String popupId, List children, boolean renderMouseOut)
    {
        for (int i = 0; i < children.size(); i++) {
            UIComponent uiComponent = (UIComponent) children.get(i);

            // callMethod(uiComponent,"onclick",
            // "javascript:if(orgApacheMyfacesPopupCurrentlyOpenedPopup!=null)
            // "+popupId + ".hide(event); else{" +popupId +
            // ".display(event);orgApacheMyfacesPopupCurrentlyOpenedPopup=null;}");
            callMethod(uiComponent, "onclick", popupId + ".display(event);");

            if (renderMouseOut)
                callMethod(uiComponent, "onmouseout", popupId + ".hide(event);");

            writeMouseOverAttribs(popupId, uiComponent.getChildren(), renderMouseOut);
        }
    }

    private void callMethod(UIComponent uiComponent, String propName, String value)
    {
        Object oldValue = uiComponent.getAttributes().get(propName);

        String oldValueStr = "";

        String genCommentary = "/* generated code */";

        if (oldValue != null) {
            oldValueStr = oldValue.toString().trim();

            int genCommentaryIndex;

            // check if generated code has already been added...
            if ((genCommentaryIndex = oldValueStr.indexOf(genCommentary)) != -1) {
                oldValueStr = oldValueStr.substring(0, genCommentaryIndex);
            }

            if (oldValueStr.length() > 0 && !oldValueStr.endsWith(";"))
                oldValueStr += ";";
        }

        value = oldValueStr + genCommentary + value;

        uiComponent.getAttributes().put(propName, value);
    }

}
