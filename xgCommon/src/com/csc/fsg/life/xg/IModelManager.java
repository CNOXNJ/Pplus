package com.csc.fsg.life.xg;

import java.util.List;

public interface IModelManager {

	/**
	 * Returns the model for the specified source.
	 */
	public Object getModel(Object source) throws Exception;

	/**
	 * Returns a list of the available models.
	 */
	public List getNames(String system) throws Exception;
}
