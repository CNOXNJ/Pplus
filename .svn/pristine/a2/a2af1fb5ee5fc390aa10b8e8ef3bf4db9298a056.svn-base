package com.csc.fsg.life.xg.exportimport;

import java.io.*;
import java.util.List;

import org.w3c.dom.*;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Class ExportMaps.
 */
public class ExportMaps {

	private Export export;

	/**
	 * Creates a new instance of ExportMaps.
	 * 
	 * @param export the export
	 */
	public ExportMaps(Export export) {

		this.export = export;
	}

	/**
	 * Exports maps to ZIP file.
	 * 
	 * @param outputDoc the output doc
	 * @param maps the maps
	 * @param root the root
	 * 
	 * @throws XGException the XG exception
	 */
	public void exportMaps(List<String> maps, Document outputDoc, Element root) throws XGException {

		// For each map in the list, export its xml definition.
		export.reportOut("***Following MAPS have been added to ZIP.***");
		for (String mapFileName : maps) {

			String mapFilePath = export.getEnv().getMapsLocation() + mapFileName;
			try {
				export.addToZip(mapFilePath, "Map");
				export.reportOut(mapFileName);
			} catch (IOException ex) {
				export.errorOut("*** Error exporting map file " + mapFilePath, ex);
			}
			Element e = export.parseInput(new File(mapFilePath));
			Node newE = outputDoc.importNode(e, true);
			root.appendChild(newE);
			//export.reportOut("Map " + ((Element) newE).getAttribute("label") + " added to export xml.");
		}
		export.reportOut("");
	}
}
