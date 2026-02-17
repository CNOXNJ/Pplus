package com.csc.fsg.life.xg.translation;

import java.util.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.exceptions.*;

public class DefaultTransModel implements ITranslationModel {
    public static final int UPDATED = 3;
    public static final int DELETED = 4;
    public static final int ADDED = 5;

    private String name;
    private List<ITranslationColumn> columnList;
    private List<ITranslationDataRow> dataList;

    public DefaultTransModel(String n, List<ITranslationColumn> c, List<ITranslationDataRow> d) {
        name = n;
        columnList = c;
        dataList = d;
    }

    public String getName() {
        return name;
    }
    public int getColumnCount() {
        return columnList.size();
    }

    public ITranslationColumn getColumnData(int col) {
        return columnList.get(col);
    }

    public List<ITranslationDataRow> getInitialData() {
        return dataList;
    }

    public void addChangedRow(int state, ITranslationDataRow dataRow, String user) {
    };

    public void update() throws XGException {
        //The default model does not support updating
        throw new XGException("Update of external allowable values not supported.");
    };
}
