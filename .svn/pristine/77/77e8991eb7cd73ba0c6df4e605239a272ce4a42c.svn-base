package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.biz.exception.*;

/**
 * This interface is implemented by classes used to create structural
 * connections between entities of different types.
 * <p>
 * For example, references to lists of objects representing Achievements or
 * Communication Numbers, held by the Agent Personal object, are elements of
 * such structure.
 */
public interface CsvEntityStructuralizer
	extends Serializable
{
	/**
	 * Create structural connections between objects stored in the
	 * <em>columnData</em>.
	 * 
	 * @param columnData
	 *        A map of associations between entity types, and lists of
	 *        corresponding import data.
	 * 
	 * @return A map used to associate each new occurrence of an external group
	 *         copy object, added to the top-level copybook, to corresponding
	 *         instances of CsvEntity.
	 * 
	 * @exception BusinessException
	 */
	public HashMap<CsvEntityPointer, CsvEntityPointer> structuralize(Map<CsvEntityType, List<CsvEntity>> columnData)
		throws BusinessException;
}
