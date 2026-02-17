package com.csc.fsg.life.xg.translation.ppfa;

import com.csc.fsg.life.xg.api.*;

/**
 * @author manand
 *
 * It is a abstract class that represents a single column in a translation and contains the meta information about the column.
 */
public abstract class AVBaseTranslationColumn implements ITranslationColumn {

	/**
	 * Constructor for AVBaseTranslationColumn.
	 */
	public AVBaseTranslationColumn() {
		super();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getName()
	 */
	abstract public String getName();

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getDisplayName()
	 */
	abstract public String getDisplayName(); 

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getColumnSize()
	 */
	abstract public int getColumnSize();

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getColumnType()
	 */
	abstract public int getColumnType();

}
