package com.csc.fsg.life.xg.treemodels.schema;

import java.io.Serializable;

import com.csc.fsg.life.xg.treemodels.*;

/**
 * The Class Schema.
 */
public class Schema implements Serializable, ITreeModelUserObject {

	public String getIdentifier() {
		return name+"-"+system;
	}

	private static final long serialVersionUID = -294180702901150794L;
	private String name = null;
	private String root = null;
	private String version = null;
	private String system = null;

	/**
	 * Instantiates a new schema.
	 */
	public Schema() {
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModelUserObject#getName()
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns just the schema base file name. For example for a name of:
	 * c:\xmlGateway\schemafiles\TXLife2.8.00.xsd It returns: TXLife2.8.00
	 * 
	 * @return the short name
	 */
	public String getShortName() {
		String fixedName = name.replace('/', '\\');

		// First pull of the extension.
		if (fixedName.endsWith(".xsd") || fixedName.endsWith(".XSD")) {
			fixedName = fixedName.substring(0, (fixedName.length() - 4));
		}

		int idx = fixedName.lastIndexOf("\\");
		if (idx >= 0) {
			return fixedName.substring(idx + 1);
		}
		return fixedName;
	}

	/**
	 * Gets the root.
	 * 
	 * @return the root
	 */
	public String getRoot() {
		return root;
	}

	/**
	 * Sets the root.
	 * 
	 * @param root the new root
	 */
	public void setRoot(String root) {
		this.root = root;
	}

	/**
	 * Gets the version.
	 * 
	 * @return the version
	 */
	public String getVersion() {
		return version;
	}

	/**
	 * Sets the version.
	 * 
	 * @param version the new version
	 */
	public void setVersion(String version) {
		this.version = version;
	}

	/**
	 * Gets the system.
	 * 
	 * @return the system
	 */
	public String getSystem() {
		return system;
	}

	/**
	 * Sets the system.
	 * 
	 * @param system the new system
	 */
	public void setSystem(String system) {
		this.system = system;
	}

	/**
	 * @return a <code>String</code> representation 
	 * of this object.
	 */
	public String toString() {
		
		final String INDENT = ", ";
		StringBuffer retValue = new StringBuffer();
		retValue.append("Schema [ ");
		retValue.append(super.toString()).append(INDENT);
		retValue.append("name = ").append(getShortName()).append(INDENT);
		retValue.append("root = ").append(this.root).append(INDENT);
		retValue.append("system = ").append(this.system).append(INDENT);
		retValue.append("version = ").append(this.version).append(INDENT);
		retValue.append(" ]");
	    return retValue.toString();
	}
}
