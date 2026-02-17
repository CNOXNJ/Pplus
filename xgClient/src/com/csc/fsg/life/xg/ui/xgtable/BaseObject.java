package com.csc.fsg.life.xg.ui.xgtable;

public abstract class BaseObject implements Cloneable {

	protected boolean dirty;

	public BaseObject() {
		super();
	}

	public abstract String toDBString(boolean initial);

	public abstract void resetInitialValue();

	public abstract void resetValue();

	public abstract boolean isBlank();

	public boolean isDirty() {
		return dirty;
	}

	public void setDirty(boolean dirty) {
		this.dirty = dirty;
	}

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}
