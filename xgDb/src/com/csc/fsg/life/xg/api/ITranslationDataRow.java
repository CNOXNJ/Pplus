package com.csc.fsg.life.xg.api;

/**
   This interface represents a single row of data in a translation.
**/
public interface ITranslationDataRow {
    /**
       Returns a unique Identifier for this row.
    **/
    public String getRowId();

    /**
       Gets the number of columns of data in this
       object.
    **/
    public int getColumnCount();

    /**
       Get the value in this data row object at the
       specific col index.
    **/
    public String getValueAt(int col);
}
