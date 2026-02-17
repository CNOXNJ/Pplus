package com.csc.fsg.life.avm.context;

/**
 * Configuration class for AVM.
 */
public class AvmApplicationConfigBeanImpl
	implements AvmApplicationConfigBean
{
	private String importExportLocation = "";

	/**
	 * Set value of importExportLocation
	 * 
	 * @param importExportLocation
	 *            New value of importExportLocation.
	 */
	public void setImportExportLocation(String importExportLocation)
	{
		this.importExportLocation = importExportLocation;
	}

	/**
	 * Return value of importExportLocation.
	 * 
	 * @return String
	 */
	public String getImportExportLocation()
	{
		return importExportLocation;
	}
}
