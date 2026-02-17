package com.csc.fsg.life.xg.dbtable;

import java.io.Serializable;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.xg.function.FunctionObject;

public class Variation implements Serializable {

	private static final long serialVersionUID = -6959987784015192497L;
	public static final String ELM_VARIATION = "variation";
	private static final String ATTR_INPUT_COLUMNS = "inputColumns";
	private static final String ATTR_OUTPUT_COLUMN = "outputColumn";
	
	private String outputColumn = null;
	private List<String> inputColumns = null;
	private String handlerClass = null;
	private ColumnMetaData colMetaData;
	private FunctionObject handlerClassObject = null;

	public Variation(ColumnMetaData colMetaData) {
		super();
		this.colMetaData = colMetaData;
		this.inputColumns = new ArrayList<String>();
	}

	private Variation() {
		super();
		this.inputColumns = new ArrayList<String>();
	}

	public String getOutputColumn() {
		return outputColumn;
	}

	public String getColumnDisplayName(String columnName) {
		List<TLColumn> columns = colMetaData.getColumns();
		for (TLColumn column : columns) {
			if (column.getColumnName().equals(columnName))
				return column.getDisplayName();
		}
		return columnName;
	}

	public void setOutputColumn(String outputColumn) {
		this.outputColumn = outputColumn;
	}

	public List<String> getInputColumns() {
		return inputColumns;
	}

	public void setInputColumns(List<String> inputColumns) {
		this.inputColumns = inputColumns;
	}

	public void addInputColumn(String inputColumn) {
		this.inputColumns.add(inputColumn);
	}

	public String getHandlerClass() {
		return handlerClass;
	}

	public void setHandlerClass(String handlerClass) {
		this.handlerClass = handlerClass;
	}

	public Element toXMLElement(Document exprDOM) {

		Element varElement = exprDOM.createElement(ELM_VARIATION);
		varElement.setAttribute(BaseTableObject.ATTR_HANDLER_CLASS, handlerClass);
		varElement.setAttribute(ATTR_OUTPUT_COLUMN, outputColumn);

		Iterator<String> iterator = inputColumns.iterator();
		String inputColsAttr = null;
		while (iterator.hasNext()) {
			String col = iterator.next();
			if (inputColsAttr == null)
				inputColsAttr = col;
			else
				inputColsAttr = inputColsAttr + "," + col;
		}
		varElement.setAttribute(ATTR_INPUT_COLUMNS, inputColsAttr);
		return varElement;
	}

	public static Variation buildFromXMLElement(Element ruleElement) {

		Variation varObj = new Variation();
		varObj.setHandlerClass(ruleElement.getAttribute(BaseTableObject.ATTR_HANDLER_CLASS));
		varObj.setOutputColumn(ruleElement.getAttribute(ATTR_OUTPUT_COLUMN));
		String inputCols = ruleElement.getAttribute(ATTR_INPUT_COLUMNS);

		List<String> inputList = new ArrayList<String>();
		if (inputCols != null && inputCols.trim().length() > 0) {
			StringTokenizer st = new StringTokenizer(inputCols, ",");
			while (st.hasMoreElements()) {
				String token = (String) st.nextElement();
				if (token != null && token.trim().length() > 0) {
					inputList.add(token);
				}
			}
		}
		varObj.setInputColumns(inputList);
		return varObj;
	}

	public void setColMetaData(ColumnMetaData colMetaData) {
		this.colMetaData = colMetaData;
	}

	public FunctionObject getHandlerClassObject() {
		return handlerClassObject;
	}

	public void setHandlerClassObject(FunctionObject handlerClassObject) {
		this.handlerClassObject = handlerClassObject;
	}
}
