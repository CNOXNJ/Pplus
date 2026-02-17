package com.csc.fsg.life.xg.api;

import java.util.List;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * Implement this interface to add a new system with translation data that the
 * XMLGateway can use for translations.
 */
public interface ITranslationSystem {

	/**
	 * Returns the system name. This system name should match the name attribute
	 * of the system in the ExternalTranslationAdapters section of
	 * SystemConfig.xml.
	 */
	public String getSystemName();

	/**
	 * Returns the list of avaliable translations for this system.
	 */
	public List<String> getTranslationNames() throws XGException;

	/**
	 * Returns true if the external system's translations are modifiable, and
	 * false if not.
	 */
	public boolean isModifiable();

	/**
	 * Returns a specific translation from this system.
	 * 
	 * @param name The name of the translation.
	 */
	public ITranslationModel getTranslation(String name) throws XGException;

}
