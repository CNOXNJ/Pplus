package com.csc.fsg.life.xg.engine;

import java.util.*;

import com.csc.fsg.life.xg.engine.core.Mapping;
import com.csc.fsg.life.xg.treemodels.ITreeModel;

/**
 * The Class EngineData.
 */
public class EngineData {

	private ITreeModel sourceModel = null;
	private ITreeModel targetModel = null;
	private List<Mapping> mappings = null;

	/**
	 * The Constructor.
	 */
	public EngineData() {
		super();
	}

	/**
	 * Gets the list of mappings.
	 * 
	 * @return the mappings
	 */
	public List<Mapping> getMappings() {
		return mappings;
	}

	/**
	 * Gets the source tree model.
	 * 
	 * @return the source model
	 */
	public ITreeModel getSourceModel() {
		return sourceModel;
	}

	/**
	 * Gets the target tree model.
	 * 
	 * @return the target model
	 */
	public ITreeModel getTargetModel() {
		return targetModel;
	}

	/**
	 * Adds the all mappings.
	 * 
	 * @param allMappings the all mappings
	 */
	public void addAllMappings(List<Mapping> allMappings) {
		mappings = allMappings;
	}

	/**
	 * Sets the source tree model.
	 * 
	 * @param sourceModel the source tree model
	 */
	public void setSourceModel(ITreeModel sourceTreeModel) {
		this.sourceModel = sourceTreeModel;
	}

	/**
	 * Sets the target tree model.
	 * 
	 * @param targetModel the target tree model
	 */
	public void setTargetModel(ITreeModel targetTreeModel) {
		this.targetModel = targetTreeModel;
	}

	/**
	 * Checks if Map is valid.
	 * 
	 * @return true, if Map is valid
	 */
	public boolean isMapValid() {
		Iterator<Mapping> it = mappings.iterator();
		while (it.hasNext()) {
			Mapping element = it.next();
			if (!element.getStatus()) {
				return false;
			}
		}
		return true;
	}
}
