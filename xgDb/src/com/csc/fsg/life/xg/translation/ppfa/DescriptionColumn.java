package com.csc.fsg.life.xg.translation.ppfa;

import java.sql.*;

/**
 * @author manand
 *
 * The class holds the Description column meta data
 */
public class DescriptionColumn extends AVBaseTranslationColumn {
	
	private static final String COLNAME = "DESCRIPTION";
	private static final String DISPNAME = "DESCRIPTION";
	private static final int COLSIZE = 100;
	private static final int COLTYPE = Types.CHAR;
	/**
	 * Constructor for DescriptionColumn.
	 */
	public DescriptionColumn() {
		super();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getName()
	 */
	public String getName() {
		return COLNAME;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getDisplayName()
	 */
	public String getDisplayName() {
		return DISPNAME;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getColumnSize()
	 */
	public int getColumnSize() {
		return COLSIZE;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationColumn#getColumnType()
	 */
	public int getColumnType() {
		return COLTYPE;
	}

}
