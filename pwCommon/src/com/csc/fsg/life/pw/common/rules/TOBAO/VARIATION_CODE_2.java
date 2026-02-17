
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBAO;

import com.csc.fsg.life.pw.common.rules.*;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Class VARIATION_CODE_2
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class VARIATION_CODE_2
    extends StringRule {

    private static final String VARIATION_CODE_1 = "VARIATION_CODE_1";
    private static final String VARIATION_CODE_2 = "VARIATION_CODE_2";

    /**
     * Constructor VARIATION_CODE_2
     * @param table
     * @param column
     */

    public VARIATION_CODE_2(String table, String column) {
        super(table, column);
    }

    /**
     * Method check
     * @param row
     * @param da
     * @return
     *
     * @throws Exception
     */

    public boolean check(int row, IDataAccess da)
        throws Exception {

        super.check(row, da);

        Object obj = da.getEditValue(row, VARIATION_CODE_1);

        boolean isAstrick = false;
        short s = 1;
        StringInterface gotValue = new StringUtility(_value, s);
        StringInterface ValueToCheck = new StringUtility(gotValue.toDBString(true),
            s);

//        if (ValueToCheck.isHighValues()) {
//            isAstrick = true;
//        } else 
        if (isEqual("*")) {
            isAstrick = true;
        }

        _values.add("A");

        if (isEqual(obj, _values)) {

            if (!isEqual("1") && !isEqual("2") && !isEqual("3")
                && !isEqual("4") && !isAstrick) {
                _error.append(_column);
                _error.append(" must be 1,2,3,4 or * when ");
                _error.append(VARIATION_CODE_1);
                _error.append(" is A");
                return false;
            }
        }
        _values.clear();
        _values.add("I");

        if (isEqual(obj, _values)) {
            if (!isEqual("1") && !isEqual("2") && !isAstrick) {
                _error.append(_column);
                _error.append(" must be 1,2 or * when ");
                _error.append(VARIATION_CODE_1);
                _error.append(" is I");

                return false;
            }
        }

        _values.clear();
        _values.add("T");
        if (isEqual(obj, _values)) {
            // rpy 30 sep 2002
            if (!isEqual("1")  &&  !isAstrick) {
                _error.append(_column);
                _error.append(" must be 1 or * when ");
                _error.append(VARIATION_CODE_1);
                _error.append(" is T");

                return false;
            }
        }
        _values.clear();
        _values.add("U");
        if (isEqual(obj, _values)) {
            if (!isEqual("1") && !isEqual("2") && !isAstrick) {
                _error.append(_column);
                _error.append(" must be 1,2 or * when ");
                _error.append(VARIATION_CODE_1);
                _error.append(" is U");

                return false;
            }
        }
        _values.clear();

        StringInterface gotVal = new StringUtility(obj.toString(), s);
        StringInterface ValToCheck = new StringUtility(gotVal.toDBString(true),
            s);

        if (ValToCheck.equals("*")) {
            if (!isAstrick) {

                _error.append(_column);
                _error.append(" must be * when ");
                _error.append(VARIATION_CODE_1);
                _error.append(" is *");

                return false;
            }

        }

        return true;
    }
}










