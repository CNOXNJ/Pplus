package com.csc.fsg.life.xg.translation.jets;

/**
 * @author manand
 *
 * This represents a changed row that needs to be added/updated/deleted to the database.
 * 
 */
public class JetsChangedTranslationDataRow extends JetsTranslationDataRow {
	
	private String user;

	/**
	 * Constructor for JetsChangedTranslationDataRow.
	 */
	public JetsChangedTranslationDataRow(String user) {
		super();
		this.user = user;
	}
	
	
	/**
	 * Returns the user.
	 * @return String
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the user.
	 * @param user The user to set
	 */
	public void setUser(String user) {
		this.user = user;
	}

}
