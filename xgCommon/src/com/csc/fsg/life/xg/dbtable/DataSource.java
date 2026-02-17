package com.csc.fsg.life.xg.dbtable;

import java.io.*;
import java.util.*;

import org.w3c.dom.*;

/**
 * @author mgandham
 *
 */
public class DataSource extends BaseTableObject {

	private static final long serialVersionUID = -6294333138931954840L;
	// DataSource XML Attributes
	public static final String ATTR_IDENTIFIER = "identifier";
	public static final String ATTR_SYSTEM = "system";
	public static final String ATTR_FILE_PATH = "filePath";
	public static final String ATTR_SCHEMA_ROOT = "schemaRoot";
	public static final String ATTR_ALIAS_PATH = "aliasPath";

	// DataSource XML Elements
	public static final String ELM_DATASOURCE = "datasource";
	public static final String ELM_DATASOURCELIST = "datasourcelist";

	public static final String COPYBOOK = "C";
	public static final String XML_DOC = "X";

	//ds.label or xgcipdef.description
	private String label;
	//ds.dataSource (IE. schema URI)  or xgcipdef.copybook_name
	private String dataSource;
	//values 'C' (copybook), 'X' XML document as defined above
	private String type;
	//only used for schema
	private String aliasPath;
	private String schemaRoot;
	private String system;
	private String description;
    private String identifier;

    private List<Selector> selectorList = new ArrayList<Selector>();
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
	 * This constructor creates an empty object assuming that it will be inserted into the database.
	 */
	public DataSource() {
		super();
	}
	
	/**
	 * This constructor creates an fully populated object from the database table model.
	 * If changes are made, the status must be manually updated.
	 */
	public DataSource(String name, String filePath, String type, String aliasPath,
            String schemaRoot, String system, String description) {
		super(true);
		setLabel(name);
		setDataSource(filePath);
		setType(type);
		setAliasPath(aliasPath);
		setSchemaRoot(schemaRoot);
		setSystem(system);
        setDescription(description);
	}
	
	/**
	 * Returns the aliasPath.
	 * @return String
	 */
	public String getAliasPath() {
		return aliasPath;
	}

	/**
	 * Returns the dataSource.
	 * @return String
	 */
	public String getDataSource() {
		return dataSource;
	}

	/**
	 * Returns the label.
	 * @return String
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Returns the system.
	 * @return String
	 */
	public String getSystem() {
		return system;
	}

	/**
	 * Returns the type.
	 * @return String
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets the aliasPath.
	 * @param aliasPath The aliasPath to set
	 */
	public void setAliasPath(String aliasPath) {
		this.aliasPath = aliasPath;
	}

	/**
	 * Sets the dataSource.
	 * @param dataSource The dataSource to set
	 */
	public void setDataSource(String filePath) {
		this.dataSource = filePath;
	}

	/**
	 * Sets the label.
	 * @param label The label to set
	 */
	public void setLabel(String name) {
		this.label = name;
	}

	/**
	 * Sets the system.
	 * @param system The system to set
	 */
	public void setSystem(String system) {
		this.system = system;
	}

	/**
	 * Sets the type.
	 * @param type The type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Returns the schemaRoot.
	 * @return String
	 */
	public String getSchemaRoot() {
		return schemaRoot;
	}

	/**
	 * Sets the schemaRoot.
	 * @param schemaRoot The schemaRoot to set
	 */
	public void setSchemaRoot(String schemaRoot) {
		this.schemaRoot = schemaRoot;
	}

	/**
	 * Returns a String representation of the object
	 * @return String
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer("DataSource: ");
		sb.append(" identifier=" +identifier);
		sb.append(" label=" +label);
		sb.append(" filePath=" +dataSource);
		sb.append(" type=" +type);
		sb.append(" aliasPath=" +aliasPath);
		sb.append(" schemaRoot=" +schemaRoot);
		sb.append(" system=" +system);
		return sb.toString();
	}

	/**
	 * @see java.lang.Object#equals(Object)
	 */
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (obj.getClass() != getClass()) {
			return false;
		}

		DataSource dsObj = (DataSource)obj;
		if( this.identifier.equals(dsObj.getIdentifier() ))
			return false;
		return true;
	}

	public Element toXMLElement(Document mapDOM){
		return toXMLElement(mapDOM, true);
	}
	public Element toXMLElement(Document mapDOM, boolean includeSelectors)
	{
		Element dataSrcElem = mapDOM.createElement(ELM_DATASOURCE);
		dataSrcElem.setAttribute(ATTR_LABEL,label);
		// Remove the physical path from the datasource before writing to xml.
		String filePath = dataSource.substring(dataSource.lastIndexOf(File.separator)+1);	
		dataSrcElem.setAttribute(ATTR_FILE_PATH, filePath);
		dataSrcElem.setAttribute(ATTR_TYPE, type);
		dataSrcElem.setAttribute(ATTR_ALIAS_PATH, aliasPath);
		dataSrcElem.setAttribute(ATTR_SCHEMA_ROOT, schemaRoot);
		dataSrcElem.setAttribute(ATTR_SYSTEM, system);
        dataSrcElem.setAttribute(ATTR_DESCRIPTION, description);
        dataSrcElem.setAttribute(ATTR_IDENTIFIER, getIdentifier());
        if(includeSelectors && !selectorList.isEmpty()){
            for (Iterator<Selector> itt = selectorList.iterator(); itt.hasNext();) {
                Selector nextSelector = itt.next();
                Element selectorElement = nextSelector.toXMLElement(mapDOM);
                dataSrcElem.appendChild(selectorElement);
            }
        }

		return dataSrcElem;
	}

	public String toXml()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("<");
		buf.append(ELM_DATASOURCE + " ");
		buf.append(ATTR_LABEL + "=\"");
		buf.append(label);
		buf.append("\" ");
		
		buf.append(ATTR_FILE_PATH + "=\"");
		buf.append(dataSource);
		buf.append("\" ");
		
		buf.append(ATTR_TYPE + "=\"");
		buf.append(type);
		buf.append("\" ");
		
		buf.append(ATTR_ALIAS_PATH + "=\"");
		buf.append(aliasPath);
		buf.append("\" ");
		
		buf.append(ATTR_SCHEMA_ROOT + "=\"");
		buf.append(schemaRoot);
		buf.append("\" ");
		
		buf.append(ATTR_SYSTEM + "=\"");
		buf.append(system);
		buf.append("\" ");
		
		buf.append(" />");
		return buf.toString();
	}
	
	public static DataSource buildFromXMLElement(Element dataSrcElem)
	{
		DataSource dataSrcObj = new DataSource();
		dataSrcObj.setLabel(dataSrcElem.getAttribute(ATTR_LABEL));
		dataSrcObj.setDataSource(dataSrcElem.getAttribute(ATTR_FILE_PATH));
		dataSrcObj.setType(dataSrcElem.getAttribute(ATTR_TYPE));
		dataSrcObj.setAliasPath(dataSrcElem.getAttribute(ATTR_ALIAS_PATH));
		dataSrcObj.setSchemaRoot(dataSrcElem.getAttribute(ATTR_SCHEMA_ROOT));
		dataSrcObj.setSystem(dataSrcElem.getAttribute(ATTR_SYSTEM));
        dataSrcObj.setDescription(dataSrcElem.getAttribute(ATTR_DESCRIPTION));
        dataSrcObj.setIdentifier(dataSrcElem.getAttribute(ATTR_IDENTIFIER));

        NodeList selectorNodes = dataSrcElem.getElementsByTagName(Selector.ELM_SELECTOR);
        ArrayList<Selector> selectorNodeList = new ArrayList<Selector>();
        for (int i = 0; i < selectorNodes.getLength(); i++) {
            Element tempElem = (Element) selectorNodes.item(i);
            Selector selector = Selector.buildFromXMLElement(tempElem);
            selectorNodeList.add(selector);
        }
        dataSrcObj.setSelectorList(selectorNodeList);
		return dataSrcObj;
	}

    public List<Selector> getSelectorList() {
        return selectorList;
    }

    public void setSelectorList(List<Selector> selectorList) {
        this.selectorList = selectorList;
    }

    public String getIdentifier() {
    	identifier = getDataSource()+"-"+getSystem();
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
}
