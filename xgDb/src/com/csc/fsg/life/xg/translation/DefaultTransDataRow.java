package com.csc.fsg.life.xg.translation;

import com.csc.fsg.life.xg.api.*;

public class DefaultTransDataRow implements ITranslationDataRow {
    private String rowId;
    private int colCount;
    private String[] valueList;

    public DefaultTransDataRow(String r, int c, String[] v) {
        rowId = r;
        colCount = c;
        valueList = v;
    }

    public String getRowId() {
        return rowId;
    }
    public int getColumnCount() {
        return colCount;
    }
    public String getValueAt(int col) {
        return valueList[col];
    }
}
