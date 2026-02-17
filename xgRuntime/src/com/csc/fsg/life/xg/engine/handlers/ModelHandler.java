package com.csc.fsg.life.xg.engine.handlers;

import java.util.*;

import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.utils.MapSourceRecord;
import com.csc.fsg.life.xg.treemodels.ITreeModel;

/**
 * The Class ModelHandler.
 */
public abstract class ModelHandler {

	/** The Gateway input. */
	protected GatewayInput input = null;

	/**
	 * The Constructor.
	 */
	public ModelHandler() {

		super();
	}

	/**
	 * Builds the source model.
	 * 
	 * @param mapSources the map sources
	 * @return the source model object
	 * @throws Exception the exception
	 */
	public abstract Object buildSourceModel(List<MapSourceRecord> mapSources)
	        throws Exception;

	/**
	 * Builds the target model.
	 * 
	 * @param mapSources the map sources
	 * @return the tree model
	 * @throws Exception the exception
	 */
	public abstract ITreeModel buildTargetModel(List<MapSourceRecord> mapSources)
	        throws Exception;

	/**
	 * Builds the target model.
	 * 
	 * @param mapSources the map sources
	 * @param oldCopybooks the old copybooks
	 * @return the tree model
	 * @throws Exception the exception
	 */
	public abstract ITreeModel buildTargetModel(List<MapSourceRecord> mapSources,
	        List<CopybookData> oldCopybooks) throws Exception;

	/**
	 * Validate input.
	 * 
	 * @param inValue the in value
	 * @throws Exception the exception
	 */
	protected final void validateInput(Object inValue) throws Exception {

		if (inValue == null) {
			throw new IllegalArgumentException("ModelHandler's handle method was called with null value");
		}

		GatewayInput input = (GatewayInput) inValue;

		if ((input.getMapLabel() == null)
		        || (input.getMapLabel().trim().length() == 0)) {
			throw new IllegalArgumentException("Invalid Map Label");
		}

		if (input.getInput() == null) {
			throw new IllegalArgumentException("Input is NULL");
		}
	}
}
