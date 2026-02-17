package com.csc.fsg.life.xg.dbtable;

import java.io.Serializable;
import java.util.*;

import org.w3c.dom.*;

public class ColumnMetaData implements Serializable {

	private static final long serialVersionUID = -110620550720194307L;
	private List<TLColumn> columns = null;

	public ColumnMetaData() {
		super();
		columns = new ArrayList<TLColumn>();
	}

	public List<TLColumn> getColumns() {
		return columns;
	}

	public void setColumns(List<TLColumn> columns) {
		this.columns = columns;
	}

	public Element toXMLElement(Document exprDOM) {
		Element colMetaElement = exprDOM.createElement("columnsMetaData");

		TLColumn tlcolModel = null;
		for (int i = 0, size = columns.size(); i < size; i++) {
			tlcolModel = columns.get(i);
			colMetaElement.appendChild(tlcolModel.toXMLElement(exprDOM));
		}
		return colMetaElement;
	}

	public static ColumnMetaData buildFromXMLElement(Element colMetaElement) {
		ColumnMetaData cmd = new ColumnMetaData();
		NodeList tlcolElems = colMetaElement.getElementsByTagName("column");

		List<TLColumn> colModels = new ArrayList<TLColumn>();
		for (int i = 0, size = tlcolElems.getLength(); i < size; i++) {
			Element colElement = (Element) tlcolElems.item(i);
			colModels.add(TLColumn.buildFromXMLElement(colElement));
		}
		cmd.setColumns(colModels);
		return cmd;
	}
}
