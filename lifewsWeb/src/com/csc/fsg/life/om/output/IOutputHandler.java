package com.csc.fsg.life.om.output;

import com.csc.fsg.life.om.dao.model.*;

/**
 * The Interface IOutputHandler.
 */
public interface IOutputHandler {

	/**
	 * Processes the mapOutput to specifed location or network path etc...
	 * 
	 * @param mapOutput the map output
	 * @param xmIndexKey the xm index key
	 * 
	 * @return true, if processed successfully
	 * 
	 * @throws OutputException the output exception
	 */
	public boolean process(Object mapOutput, IXmIndex xmIndexKey)
			throws OutputException;
}
