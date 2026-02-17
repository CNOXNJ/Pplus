/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.treemodels;

/**
 * Simple interface which allows generic reference to specific user objects from
 * differing tree models.
 */
public interface ITreeModelUserObject {

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName();
	public String getIdentifier();
	public String getSystem();
	
}
