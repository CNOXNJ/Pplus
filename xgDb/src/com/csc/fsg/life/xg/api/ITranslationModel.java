package com.csc.fsg.life.xg.api;

import java.util.List;

import com.csc.fsg.life.xg.exceptions.XGException;

/** This interface represents a single translation. */
public interface ITranslationModel {

	/** States used in the addChangedRow() method. */
	public static enum State {UPDATED, DELETED, ADDED};

	/** Gets the number of columns of data in this object. */
	public int getColumnCount();

	/** Gets the column data for the specified column. */
	public ITranslationColumn getColumnData(int col);

	/**
	 * Gets the initial data for this transalation model.
	 * 
	 * @return A list of ITranslationDataRow objects, one for each row of data.
	 */
	public List<ITranslationDataRow> getInitialData();

	/**
	 * Adds a row to the chaned row section. This is for row that was either
	 * added, deleted, or updated.
	 * 
	 * @param state DAOModelState state - added, deleted, or updated.
	 * @param translationDataRow - changed row that implements
	 *            ITranslationDataRow.
	 * @param user User who made this change for auditing purposes.
	 */
	public void addChangedRow(int state,
			ITranslationDataRow translationDataRow, String user);

	/**
	 * Performs the update operation. No updates are made to the target system
	 * until this method is called. This should be implemented as an all or none
	 * commit.
	 */
	public void update() throws XGException;
}
