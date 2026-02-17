package com.csc.fsg.life.webapp.pplus.csvimport;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public interface CsvImportReportPresentation
{
	/**
	 * @return Current value of the property <em>entityType</em>.
	 */
	public CsvEntityType getEntityType();

	/**
	 * @return Textual representation of the current value of property
	 *         <em>entityType</em>.
	 */
	@MetaData(avref = "CsvEntityType")
	public String getEntityTypeText();

	/**
	 * @return Current value of the property <em>validCount</em>.
	 */
	public String getValidCount();

	/**
	 * @return Current value of the property <em>invalidCount</em>.
	 */
	public String getInvalidCount();
}
