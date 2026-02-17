package com.csc.fsg.life.webapp.util;

import java.io.IOException;

import javax.faces.component.UIComponent;
import javax.faces.component.UIData;
import javax.faces.context.FacesContext;
import javax.faces.context.ResponseWriter;

import org.apache.myfaces.renderkit.html.ext.HtmlTableRenderer;
import org.apache.myfaces.shared_tomahawk.renderkit.html.HTML;


/**
   Overrides rendering of table to show &quot;no records found&quot; when 
   no rows in the table.
**/
public class CustomHtmlTableRenderer extends HtmlTableRenderer
{    
    /** Count of number of rows rendered for this table */
    private int renderedRowCount = 0;

    /**
     * Renders everything inside the <tbody> tag.
     */
    public void encodeInnerHtml(FacesContext facesContext, UIComponent component)
            throws IOException
    {
        UIData uiData = (UIData) component;

        // render an empty row if the row count is 0
        if (uiData.getRowCount() <= 0)
            encodeBlankRow(facesContext, component);
        else
            super.encodeInnerHtml(facesContext, component);
    }

    /**
     * Encodes a blank row to represent an empty table.
     */
    private void encodeBlankRow(FacesContext facesContext, UIComponent component)
            throws IOException
    {
        UIData uiData = (UIData) component;

        ResponseWriter writer = facesContext.getResponseWriter();

        writer.startElement(HTML.TR_ELEM, uiData);
        writer.startElement(HTML.TD_ELEM, uiData);

        int childCount = uiData.getChildCount();
        writer.writeAttribute(HTML.COLSPAN_ATTR, new Integer(childCount), null);
        writer.writeAttribute(HTML.CLASS_ATTR, "noRecords", null);
        writer.write("No Records Found");

        writer.endElement(HTML.TD_ELEM);
        writer.endElement(HTML.TR_ELEM);
    }

    /**
     * Renders the start of a new row of body content.
     * 
     * @param facesContext the <code>FacesContext</code>.
     * @param writer the <code>ResponseWriter</code>.
     * @param uiData the <code>UIData</code> being rendered.
     * @param rowStyleIterator te styleClass of the row or <code>null</code>
     *            if there is none.
     * @throws IOException if an exception occurs.
     */
    protected void renderRowStart(FacesContext facesContext,
                                  ResponseWriter writer,
                                  UIData uiData,
                                  Styles styles,
                                  int arg4)
            throws IOException
    {
        super.renderRowStart(facesContext, writer, uiData, styles, arg4);
        
        // write an additional attribute with the row index
        int index = uiData.getRowIndex();
        writer.writeAttribute(HTML.ID_ATTR, uiData.getId() + "_" + String.valueOf(index), null);
        
        renderedRowCount++;
    }

    /**
     * Declare javascript variable that contains the number of rows in the
     * table.
     */
    protected void afterTable(FacesContext facesContext, UIData uiData)
            throws IOException
    {
        super.afterTable(facesContext, uiData);

        ResponseWriter writer = facesContext.getResponseWriter();
        writer.startElement(HTML.SCRIPT_ELEM, uiData);
        writer.writeAttribute(HTML.SCRIPT_LANGUAGE_ATTR, HTML.SCRIPT_LANGUAGE_JAVASCRIPT, null);
        writer.write("var " + uiData.getId() + "_RowCount = " + renderedRowCount + ";");
        writer.endElement(HTML.SCRIPT_ELEM);

        // reset rendered row count
        renderedRowCount = 0;
    }
}