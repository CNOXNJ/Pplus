package com.csc.fsg.life.xg.dbtable;

import java.util.*;

import org.w3c.dom.*;

public class TranslationModel extends BaseTableObject {

	private static final long serialVersionUID = 5770739476240059460L;
    /**
     * Literal used as system name of native XML Gateway system.
	 */
    public static final String NATIVE_SYSTEM = "XMLGateway";
    /** System Name **/
    private String systemName;

    /** Translation Name **/
    private String functionName;

    /** External system translation name -- when linking from native system **/
    private String externalFunctionName;
    
    /** External system name -- when copied from external system **/
    private String externalSystemName;

    /** Translation Description **/
    private String description;

    /** ArrayList of TLColumn models, display name is the key **/
	private ColumnMetaData colMetaData;

    /** List of TLJet Object data rows initially sent to the server **/
	private List<Variation> variations;

    /** List of TLJet Object data rows that have changed since the last save. **/
    private List<TLJets> data;
    private List<TLJets> originalData;

    /** Data is modifiable **/
    private boolean modifiable;

    /** External system data linked or copied to XML Gateway **/
    private boolean linked;

    /** Identify transition from linked to copy for external system **/
    private boolean firstCopy;
    
    public TranslationModel() {
        super();
        init();
    }

	public TranslationModel(boolean createFromDB) {
		super(createFromDB);
		init();
	}

    private void init(){
		colMetaData = new ColumnMetaData();
		data = new ArrayList<TLJets>();
		variations = new ArrayList<Variation>();
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public String getExternalFunctionName() {
        return externalFunctionName;
    }
    public void setExternalFunctionName(String externalName) {
        externalFunctionName = externalName;
    }

    public String getExternalSystemName() {
        return externalSystemName;
    }
    public void setExternalSystemName(String externalName) {
        externalSystemName = externalName;
    }

	public ColumnMetaData getColumnMetaData() {
        return colMetaData;
    }

	public void setColumnMetaData(ColumnMetaData meta) {
        this.colMetaData = meta;
    }

	public void setColModels(List<TLColumn> colModels) {
        this.colMetaData.setColumns(colModels);
    }

    /**
     **/
	public Iterator<TLJets> getChangedRows() {
        return data.iterator();
    }

    /**
	 * Adds a row to the chaned row section.
	 * 
	 * @param state - DAOModelState state.
	 * @param id - Database id, if available.
	 * @param columnValues - map of String(column-name) -> Object(value with
	 *            toString() called on it)
	 */
	public void addRow(int state, Object id, Map columnValues) {
        // Create a new row.
        TLJets row = new TLJets();

        // Set the function name on it.
        row.setFunctn(getFunctionName());

        // Set the values.
        row.setValues(columnValues);

        if (row.hasChanged())
            data.add(row);
    }

    /**
	 * Clears all changed rows.
	 */
	public void clearRows() {
        data.clear();
    }

    public String toString() {
        return functionName;
    }

    public String getDesc() {
        return description;
    }

    public void setDesc(String desc) {
        this.description = desc;
    }

    public boolean isModifiable() {
        return modifiable;
    }

    public void setModifiable(boolean flag) {
        modifiable = flag;
    }

    public boolean isLinked() {
        return linked;
    }

    public void setLinked(boolean flag) {
        linked = flag;
    }

    public boolean isFirstCopy() {
        return firstCopy;
    }

    public void setFirstCopy(boolean flag) {
        firstCopy = flag;
    }
    
    
    
	public String dump() {
        StringBuffer buf = new StringBuffer();

        buf.append("functionName: " + functionName + "\n");
        buf.append("desc: " + description + "\n");

        buf.append("Columns: \n");
        buf.append(colMetaData);
        buf.append("\nData: \n");
		for (Iterator<TLJets> itt = data.iterator(); itt.hasNext();) {
			TLJets nxt = itt.next();
            buf.append(nxt.dump("   "));
        }

        return buf.toString();
    }
    
	public Element toXMLElement(Document exprDOM) {

		Element trlElement = exprDOM.createElement("translation");
		trlElement.setAttribute("label", functionName);
		trlElement.setAttribute("type", "L");
		trlElement.setAttribute("description", description);
		trlElement.setAttribute("isComplex", "N");
		trlElement.setAttribute("handlerClass", "");
		
		if (getSystemName().equals(TranslationModel.NATIVE_SYSTEM))
			trlElement.setAttribute("systemName", getSystemName());
		else{
			trlElement.setAttribute("externalSystem", getExternalSystemName());
			trlElement.setAttribute("externalFunctionName", getExternalFunctionName());
		}
		if (getExternalSystemName() != null && getExternalSystemName().trim().length() > 0) {
			if (isLinked())
				trlElement.setAttribute("linkStatus","L");
			else
				trlElement.setAttribute("linkStatus","R");
		}
		
		if (!isLinked()) {
			Element tableElement = exprDOM.createElement("table");
			trlElement.appendChild(tableElement);

			for (Iterator<TLJets> itt = data.iterator(); itt.hasNext();) {
				TLJets nxt = itt.next();
				Element dataElem = nxt.toXMLElement(exprDOM);
				tableElement.appendChild(dataElem);
			}
		}
		
		Element varsElement = exprDOM.createElement("variations");
		trlElement.appendChild(varsElement);
		if( variations != null && !variations.isEmpty()){
			Iterator<Variation> varIter = variations.iterator();
			while (varIter.hasNext()) {
				Variation variation = varIter.next();
				varsElement.appendChild(variation.toXMLElement(exprDOM));
			}
		}

		Element colMetaElement = colMetaData.toXMLElement(exprDOM);
		trlElement.appendChild(colMetaElement);
		return trlElement;
	}

	public static TranslationModel buildFromXMLElement(Element trlElement) {
		TranslationModel model = new TranslationModel(true);
		model.setFunctionName(trlElement.getAttribute("label"));
		model.setDesc(trlElement.getAttribute("description"));
		
		String exSysName = trlElement.getAttribute("externalSystem");
		if( exSysName == null || exSysName.trim().length() == 0 )
			model.setSystemName(TranslationModel.NATIVE_SYSTEM);
		else {
			model.setExternalSystemName(trlElement.getAttribute("externalSystem"));
			model.setExternalFunctionName(trlElement.getAttribute("externalFunctionName"));
		}

		if( exSysName != null && exSysName.trim().length() > 0 ) {
			String linkStatus = trlElement.getAttribute("linkStatus");
			if(linkStatus != null && linkStatus.equals("L") )
				model.setLinked(true);
			else model.setLinked(false);
		}
		if (!model.isLinked()) {
			Element tableElement = (Element) trlElement.getElementsByTagName("table").item(0);
			NodeList dataList = tableElement.getElementsByTagName("data");
			List<TLJets> jetData = new ArrayList<TLJets>();
			for (int i = 0,size=dataList.getLength(); i < size; i++) {
				Element dataElem = (Element) dataList.item(i);
				TLJets tlJetObj = TLJets.buildFromXMLElement(dataElem);
				jetData.add(tlJetObj);
			}
			model.setData(jetData);
			model.originalData = Collections.unmodifiableList(jetData);
		}
		
		Element colMetaElement = (Element) trlElement.getElementsByTagName("columnsMetaData").item(0);
		ColumnMetaData columnMetadata = ColumnMetaData.buildFromXMLElement(colMetaElement);
		model.setColModels(columnMetadata.getColumns());
		model.setColumnMetaData(columnMetadata);

		Element varsElement = (Element) trlElement.getElementsByTagName("variations").item(0);
		if( varsElement != null ){
			NodeList varList = varsElement.getElementsByTagName("variation");
			List<Variation> variations = new ArrayList<Variation>();
			for (int i = 0,size= varList.getLength();i<size; i++) {
				Element varElem = (Element) varList.item(i);
				Variation varObj = Variation.buildFromXMLElement(varElem);
				varObj.setColMetaData(columnMetadata);
				variations.add(varObj);
			}
			model.setVariations(variations);
		}		
		return model;
	}

	public List<Variation> getVariations() {
		return variations;
	}
	public Variation getVariation(String varName){
		for (Variation variation : variations) {
			if( variation.getHandlerClass().equals(varName) )
				return variation;
		}
		throw new RuntimeException("Invalid varitaion Name");
	}

	public void setVariations(List<Variation> variations) {
		this.variations = variations;
	}

	public void addVariation(Variation variation) {
		this.variations.add(variation);
	}

	public List<TLJets> getData() {
		return data;
	}

	public void setData(List<TLJets> data) {
		this.data = data;
	}

	public List<TLJets> getOriginalData() {
		return originalData;
	}
}
