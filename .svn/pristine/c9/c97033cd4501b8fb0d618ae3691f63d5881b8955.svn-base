package com.csc.fsg.life.common;

import java.io.Serializable;

/**
 * This class holds the state for a given data access model
 * 
 * @author CT07492
 */
public class DAOModelState implements Serializable {

	private static final long serialVersionUID = -544375136232200593L;
	public static final int CREATED_IN_MEMORY_DELETED = -1;
	public static final int CREATED_IN_MEMORY = 1;
	public static final int READ_FROM_DB = 2;
	public static final int READ_FROM_DB_UPDATED = 3;
	public static final int READ_FROM_DB_DELETED = 4;
	public static final int ADD_TO_DB = 5;

	private int state;

	/**
	 * Returns the state.
	 * 
	 * @return int
	 */
	public int getState() {
		return state;
	}

	/**
	 * Sets the state.
	 * 
	 * @param state The state to set
	 */
	public void setState(int state) {
		this.state = state;
	}

	public boolean isNew() {
		return state == CREATED_IN_MEMORY;
	}

	public boolean isReadFromDB() {
		return state == READ_FROM_DB;
	}

	public boolean isUpdated() {
		return state == READ_FROM_DB_UPDATED;
	}

	public boolean isDeleted() {
		return state == READ_FROM_DB_DELETED;
	}
}
