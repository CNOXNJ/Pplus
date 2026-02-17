package com.csc.fsg.life.xg.engine.utils;

import com.csc.fsg.life.xg.dbtable.DataSource;

/**
 * The Class MapSourceRecord.
 *
 * @author mgandham
 */
public class MapSourceRecord extends DataSource {

	private static final long serialVersionUID = 4195180096356372483L;
	// MAP level variables
	private Integer mapId = null;
	private String mapLabel = null;
	private String virtualRoot = null;
	private String errorRuleName = null;
	private String description = null;

	// MAP SOURCE variables
	private String msrcType = null;
	private String sequence = null;

	// DATASOURCE variables
	private String dsrcId = null;
	private String dsrcType = null;
	private String dsrcLabel = null;
	private String srcSystem = null;
	private DataSource dataSourceObj = null;
	/**
	 * The Constructor.
	 */
	public MapSourceRecord() {

		super();
	}

	/**
	 * Gets the map label.
	 *
	 * @return the map label
	 */
	public String getMapLabel() {

		return mapLabel;
	}

	/**
	 * Sets the map label.
	 *
	 * @param mapLabel the map label
	 */
	public void setMapLabel(String mapLabel) {

		this.mapLabel = mapLabel;
	}

	/**
	 * Gets the map id.
	 *
	 * @return the map id
	 */
	public Integer getMapId() {

		return mapId;
	}

	/**
	 * Sets the map id.
	 *
	 * @param mapId the map id
	 */
	public void setMapId(Integer mapId) {

		this.mapId = mapId;
	}

	/**
	 * Gets the virtual root.
	 *
	 * @return the virtual root
	 */
	public String getVirtualRoot() {

		return virtualRoot;
	}

	/**
	 * Sets the virtual root.
	 *
	 * @param virtualRoot the virtual root
	 */
	public void setVirtualRoot(String virtualRoot) {

		this.virtualRoot = virtualRoot;
	}

	/**
	 * Gets the msrc type.
	 *
	 * @return the msrc type
	 */
	public String getMsrcType() {

		return msrcType;
	}

	/**
	 * Sets the msrc type.
	 *
	 * @param msrcType the msrc type
	 */
	public void setMsrcType(String msrcType) {

		this.msrcType = msrcType;
	}

	/**
	 * Gets the dsrc type.
	 *
	 * @return the dsrc type
	 */
	public String getDsrcType() {

		return dsrcType;
	}

	/**
	 * Sets the dsrc type.
	 *
	 * @param dsrcType the dsrc type
	 */
	public void setDsrcType(String dsrcType) {

		this.dsrcType = dsrcType;
	}

	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {

		return description;
	}

	/**
	 * Sets the description.
	 *
	 * @param description the description
	 */
	public void setDescription(String description) {

		this.description = description;
	}

	/**
	 * Gets the dsrc label.
	 *
	 * @return the dsrc label
	 */
	public String getDsrcLabel() {

		return dsrcLabel;
	}

	/**
	 * Sets the dsrc label.
	 *
	 * @param dsrcLabel the dsrc label
	 */
	public void setDsrcLabel(String dsrcLabel) {

		this.dsrcLabel = dsrcLabel;
	}

	/**
	 * Gets the sequence.
	 *
	 * @return the sequence
	 */
	public String getSequence() {

		return sequence;
	}

	/**
	 * Sets the sequence.
	 *
	 * @param sequence the sequence
	 */
	public void setSequence(String sequence) {

		this.sequence = sequence;
	}

	/**
	 * Gets the src system.
	 *
	 * @return the src system
	 */
	public String getSrcSystem() {

		return srcSystem;
	}

	/**
	 * Sets the src system.
	 *
	 * @param srcSystem the src system
	 */
	public void setSrcSystem(String srcSystem) {

		this.srcSystem = srcSystem;
	}

	/**
	 * Gets the dsrc id.
	 *
	 * @return the dsrc id
	 */
	public String getDsrcId() {

		return dsrcId;
	}

	/**
	 * Sets the dsrc id.
	 *
	 * @param dsrcId the dsrc id
	 */
	public void setDsrcId(String dsrcId) {

		this.dsrcId = dsrcId;
	}

    public DataSource getDataSourceObj() {
        return dataSourceObj;
    }

    public void setDataSourceObj(DataSource dataSourceObj) {
        this.dataSourceObj = dataSourceObj;
    }

	public String getErrorRuleName() {
		return errorRuleName;
	}

	public void setErrorRuleName(String errorRuleName) {
		this.errorRuleName = errorRuleName;
	}
}
