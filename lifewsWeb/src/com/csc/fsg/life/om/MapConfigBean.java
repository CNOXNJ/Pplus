package com.csc.fsg.life.om;

import java.util.List;

import com.csc.fsg.life.om.extractor.IDataExtractor;
import com.csc.fsg.life.om.output.IOutputHandler;

public class MapConfigBean {

	private List<String> maps;
	private IDataExtractor dataExtractor;
	private IOutputHandler outputHandler;

	/**
	 * @return the dataExtractor
	 */
	public IDataExtractor getDataExtractor() {

		return dataExtractor;
	}

	/**
	 * @param dataExtractor the dataExtractor to set
	 */
	public void setDataExtractor(IDataExtractor dataExtractor) {

		this.dataExtractor = dataExtractor;
	}

	/**
	 * @return the maps
	 */
	public List<String> getMaps() {

		return maps;
	}

	/**
	 * @param maps the maps to set
	 */
	public void setMaps(List<String> maps) {

		this.maps = maps;
	}

	/**
	 * @return the outputHandler
	 */
	public IOutputHandler getOutputHandler() {

		return outputHandler;
	}

	/**
	 * @param outputHandler the outputHandler to set
	 */
	public void setOutputHandler(IOutputHandler outputHandler) {

		this.outputHandler = outputHandler;
	}
}
