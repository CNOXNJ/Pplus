package com.csc.fsg.life.xg.dbtable;

/**
 * This class abstracts the Transport table (Transport).
 */
public class Transport extends BaseTableObject {

	private static final long serialVersionUID = -5282859555718969880L;
	public static final String TYPE_FTP = "T";
	public static final String TYPE_RMI = "R";
	public static final String TYPE_FILESYSTEM = "F";

	private Integer id;
	private String label;
	private String handlerClass;
	private String type; // values 'T': FTP, 'R': RMI, 'F': Filesystem
	private String targetType; // see DataSource constants for type
	private String guiClass;
	private String transportInfo;

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public Transport() {
		super();
	}

	/**
	 * This constructor creates an fully populated object from the database
	 * table model. If changes are made, the status must be manually updated.
	 */
	public Transport(Integer id, String transportName, String handlerClass,
			String type, String targetType, String guiClass,
			String transportInfo) {
		super(true);
		this.id = id;
		this.label = transportName;
		this.handlerClass = handlerClass;
		this.type = type;
		this.targetType = targetType;
		this.guiClass = guiClass;
		this.transportInfo = transportInfo;
	}

	/**
	 * Returns the id.
	 * 
	 * @return Integer
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * Returns the label.
	 * 
	 * @return String
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Returns the handlerClass.
	 * 
	 * @return String
	 */
	public String getHandlerClass() {
		return handlerClass;
	}

	/**
	 * Returns the type.
	 * 
	 * @return String
	 */
	public String getType() {
		return type;
	}

	/**
	 * Returns the targetType.
	 * 
	 * @return String
	 */
	public String getTargetType() {
		return targetType;
	}

	/**
	 * Returns the guiClass.
	 * 
	 * @return String
	 */
	public String getGUIClass() {
		return guiClass;
	}

	/**
	 * Returns the transportInfo.
	 * 
	 * @return String
	 */
	public String getTransportInfo() {
		return transportInfo;
	}

	/**
	 * Sets the id.
	 * 
	 * @param id The id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Sets the label.
	 * 
	 * @param label The label to set
	 */
	public void setLabel(String transportName) {
		this.label = transportName;
	}

	/**
	 * Sets the handlerClass.
	 * 
	 * @param handlerClass The handlerClass to set
	 */
	public void setHandlerClass(String handlerClass) {
		this.handlerClass = handlerClass;
	}

	/**
	 * Sets the type.
	 * 
	 * @param type The type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Sets the targetType.
	 * 
	 * @param targetType The targetType to set
	 */
	public void setTargetType(String targetType) {
		this.targetType = targetType;
	}

	/**
	 * Sets the guiClass.
	 * 
	 * @param guiClass The guiClass to set
	 */
	public void setGUIClass(String guiClass) {
		this.guiClass = guiClass;
	}

	/**
	 * Sets the transportInfo.
	 * 
	 * @param transportInfo The transportInfo to set
	 */
	public void setTransportInfo(String transportInfo) {
		this.transportInfo = transportInfo;
	}

	/**
	 * Returns a String representation of the object
	 * 
	 * @return String
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer("\ttransport: ");
		sb.append(" id=" + id);
		sb.append(" label=" + label);
		sb.append(" handlerClass=" + handlerClass);
		sb.append(" type=" + type);
		sb.append(" targetType=" + targetType);
		sb.append(" guiClass=" + guiClass);
		sb.append(" transportInfo=" + transportInfo.trim());
		sb.append("\n");
		return sb.toString();
	}

}