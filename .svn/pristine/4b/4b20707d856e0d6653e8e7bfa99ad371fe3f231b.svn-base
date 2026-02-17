package com.csc.fsg.life.xg.engine.handlers;

import java.util.*;

import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.utils.MapSourceRecord;

/**
 * The Class ModelHandlerFactory.
 */
public class ModelHandlerFactory {

	/**
	 * The Constructor.
	 */
	private ModelHandlerFactory() {

		super();
	}

	/**
	 * Gets the source model handler.
	 * 
	 * @param mapSources the map sources
	 * @param input the gateway input
	 * @return the source model handler
	 * @throws Exception the exception
	 */
	public static ModelHandler getSourceModelHandler(List<MapSourceRecord> mapSources,
	        GatewayInput input) throws Exception {

		MapSourceRecord srcRecord = null;
		for (Iterator<MapSourceRecord> iter = mapSources.iterator(); iter.hasNext();) {
			srcRecord = iter.next();
			if ("S".equals(srcRecord.getMsrcType())) {
				break;
			}
		}

		if (srcRecord == null) {
			throw new Exception("Unable to get the records for the map: "
			        + input.getMapLabel());
		}

		if (DataSource.COPYBOOK.equals(srcRecord.getDsrcType())) {
			return new CopyBookModelHandler(input);
		}
		if (DataSource.XML_DOC.equals(srcRecord.getDsrcType())) {
			return new XMLModelHandler(input);
		}
		return null;
	}

	/**
	 * Gets the target model handler.
	 * 
	 * @param mapSources the map sources
	 * @param input the gateway input
	 * @return the target model handler
	 * @throws Exception the exception
	 */
	public static ModelHandler getTargetModelHandler(List<MapSourceRecord> mapSources,
	        GatewayInput input) throws Exception {

		MapSourceRecord srcRecord = null;
		for (Iterator<MapSourceRecord> iter = mapSources.iterator(); iter.hasNext();) {
			srcRecord = iter.next();
			input.setMapId(srcRecord.getMapId());
			if ("D".equals(srcRecord.getMsrcType())) {
				break;
			}
		}

		if (srcRecord == null) {
			throw new Exception("Unable to get the records for the map: Source record NULL");
		}

		if (DataSource.COPYBOOK.equals(srcRecord.getDsrcType())) {
			return new CopyBookModelHandler(input);
		}
		if (DataSource.XML_DOC.equals(srcRecord.getDsrcType())) {
			return new XMLModelHandler(input);
		}
		return null;
	}
}
