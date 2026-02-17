package com.csc.fsg.life.xg.engine;

import java.util.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.copybook.output.CopybookData;

public class GatewayInput {

	private Integer mapId;
	private List<EngineData> engineData = new ArrayList<EngineData>(3);
	private boolean profile = false;
	private XGEngineInput xgeInput;

	/** Methods for dumping out simple profiling information. */
	private StringBuffer profileBuf = new StringBuffer();
	/** Methods for dumping out debug information. */
	private StringBuffer debugBuf = new StringBuffer(1024 * 20);

	public GatewayInput(XGEngineInput input) {
		this.xgeInput = input;
	}

	/**
	 * Gets the XG Engine input.
	 * 
	 * @return the input
	 */
	public Object getInput() {
		return xgeInput.getInput();
	}

	/**
	 * Checks if input is in ASCII format.
	 * 
	 * @return true, if is input ascii
	 */
	public boolean isInputAscii() {
		return xgeInput.isInputAscii();
	}

	/**
	 * Gets the map label.
	 * 
	 * @return the map label
	 */
	public String getMapLabel() {
		return xgeInput.getMap();
	}

	/**
	 * Checks if output is in ASCII format.
	 * 
	 * @return true, if is output ascii
	 */
	public boolean isOutputAscii() {
		return xgeInput.isOutputAscii();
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
	 * Gets the old copybooks.
	 * 
	 * @return the old copybooks
	 */
	public List<CopybookData> getOldCopybooks() {
		return xgeInput.getOldCopybooks();
	}

	/**
	 * Gets the engine data.
	 * 
	 * @return the engine data
	 */
	public List<EngineData> getEngineData() {
		return engineData;
	}

	/**
	 * Adds the engine data.
	 * 
	 * @param engineData the engine data
	 */
	public void addEngineData(EngineData engineData) {
		this.engineData.add(engineData);
	}

	/**
	 * Gets the XG engine input.
	 * 
	 * @return the XG engine input
	 */
	public XGEngineInput getXGEngineInput() {
		return xgeInput;
	}

	/**
	 * Sets the XG engine input.
	 * 
	 * @param input the input
	 */
	public void setXGEngineInput(XGEngineInput input) {
		xgeInput = input;
	}

	/**
	 * Gets the debug buf.
	 * 
	 * @return the debug buf
	 */
	public String getDebugBuf() {
		return debugBuf.toString();
	}

	/**
	 * Checks if is debug mappings.
	 * 
	 * @return true, if is debug mappings
	 */
	public boolean isDebugMappings() {
		int debugLevel = xgeInput.getDebugLevel();
		return (debugLevel > 1);
	}

	/**
	 * Checks if is debug output.
	 * 
	 * @return true, if is debug output
	 */
	public boolean isDebugOutput() {
		int debugLevel = xgeInput.getDebugLevel();
		return (debugLevel > 0);
	}

	/**
	 * Dlog.
	 * 
	 * @param msg the msg
	 */
	public void dlog(String msg) {
		if (isDebugMappings()) {
			debugBuf.append(msg + Constants.NEXTLINE);
		}
	}

	/**
	 * Gets the profile buffer.
	 * 
	 * @return the profile buffer
	 */
	public String getProfileBuf() {
		return profileBuf.toString();
	}

	/**
	 * Checks if profiling is on.
	 * 
	 * @return true, if profiling is on
	 */
	public boolean isProfiling() {
		return profile;
	}

	/**
	 * Profile.
	 * 
	 * @param msg the message
	 * @param startTime the start time
	 * @return the long
	 */
	public long profile(String msg, long startTime) {
		if (profile) {
			long endTime = System.currentTimeMillis();
			String timeMsg = msg + ": " + ((endTime - startTime) / 1000.0);
			profileBuf.append(timeMsg + "\n");
			return endTime;
		}
		return 0;
	}

	/**
	 * Gets the environment key.
	 * 
	 * @return the env key
	 */
	public String getEnvKey() {
		return xgeInput.getEnvKey();
	}
}
