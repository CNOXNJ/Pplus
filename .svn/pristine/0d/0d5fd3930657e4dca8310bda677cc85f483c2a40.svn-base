package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;

import com.csc.fsg.life.pplus.arch.service.*;

/**
 * This interface is implemented by objects facilitating access to a managed
 * bean facility, such as that provided by the Spring framework.
 */
public interface ManagedBeanFactory
	extends Serializable
{
	/**
	 * @return An instance of a managed bean, registered in the framework under
	 *         the indicated <em>name</em>.
	 */
	public Object getManagedBean(String name);

	/**
	 * @return An instance of a managed service bean, suitable for submission of
	 *         the imported data to Service Manager for COBOL-side processing.
	 */
	public CsvImportService getImportService();
}
