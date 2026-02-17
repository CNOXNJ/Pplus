package com.csc.fsg.life.xg.tablemodels;

import java.io.Serializable;

public interface IXgRow extends Serializable {

	public abstract boolean isBlankRow();

	public abstract void setValue(Object obj, int col);

	public abstract boolean isCompleteRow();

	public abstract Object getValue(int col);

	public abstract String getColumnName(int col);

	public abstract void clear();
}