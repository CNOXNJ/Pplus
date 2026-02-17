package com.csc.fsg.life.xg.ui.xgtable;

import java.sql.Types;

import javax.swing.JComboBox;
import javax.swing.table.TableColumn;

import com.csc.fsg.life.common.DAOModelState;
import com.csc.fsg.life.xg.dbtable.TLColumn;

public abstract class XGColumn extends TableColumn {

	private static final long serialVersionUID = 4213970357616187538L;
	protected int type;
	protected short length;
	protected String name;
	private int state;

	public XGColumn() {
		super();
		init();
	}
	public XGColumn(int modelIndex) throws Exception {
		super(modelIndex);
		init();
	}
	public XGColumn(int modelIndex, TLColumn colProps) throws Exception {

		super(modelIndex);
		setPreferredWidth(50);
		setColumnProperties(colProps);

	}
	private void init() {
		if (state == 0)
			state = DAOModelState.CREATED_IN_MEMORY;
		setPreferredWidth(50);
	}
	public void setColumnProperties(TLColumn colProps) {
		name = colProps.getDisplayName();
		type = colProps.getColType().intValue();
		length = colProps.getColSize().shortValue();

	}
	
	public Object createCellObject(String value)
	{
		return new XGTableString(value, length);
	}

	protected JComboBox createComboBox() {

		JComboBox combo = new JComboBox();
		return combo;
	}

	protected String getTooltip() {

		String s = null;
		StringBuffer sb = new StringBuffer();
		sb.append("Type: ");
		if (type == Types.CHAR) {
			sb.append("String - ");
		} else {
			sb.append("Numeric - ");
		}
		sb.append("max size: ").append(length);
		s = sb.toString();
		return s;
	}
	public short getLength() {
		return length;
	}
	public String getName() {
		return name;
	}
	public int getType() {
		return type;
	}
	public void setLength(short length) {
		this.length = length;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setType(int type) {
		this.type = type;
	}
	public int getState() {
		return state;
	}

	public void setState(int state) {
		this.state = state;
	}

}
