package com.csc.fsg.life.tools.daogen.create;

import java.util.*;

public class ParseSQL 
{
    private String sql;
    private String schema;
    
    public ParseSQL(String sql) 
    {
        this.sql = sql;
    }
    
    public void setSchema(String schema) 
    {
        this.schema = schema;
    }
    
    public String getSQLWithSchema() 
    {
        StringBuffer retval = new StringBuffer(sql);
        replaceAll(retval, "    ", " ");        
        replaceAll(retval, "   ", " ");        
        replaceAll(retval, "  ", " ");        
        HashMap<String, String> list =  getUniqueTableNames();
        Set<String> keyset = list.keySet();
        Iterator<String> iter = keyset.iterator();
        int i=0;
        while (iter.hasNext()) {
            i++;
            String tableName = iter.next();
            String tableId = "T" + String.valueOf(i);
            String tableNameSpace = tableName + " ";
            replaceAll(retval, tableNameSpace, schema+"."+tableNameSpace+"AS "+tableId+" ");
            String tableNameComma = tableName + ",";
            replaceAll(retval, tableNameComma, schema+"."+tableNameSpace+"AS "+tableId+",");
            String tableNamePeriod = tableName + ".";
            replaceAll(retval, tableNamePeriod, tableId+".");
        }
        return new String(retval);
    }
    
    private void replaceAll(StringBuffer target, 
                            String original, 
                            String changed) 
    {
        int index = 0;    
        while (index != -1 && index < target.length()) {
            index = indexOf( target, original, index );
            if (index != -1 
            &&  index < target.length()) {
                target.replace(index, index+original.length(), changed);
                index = indexOf(target, changed, index) + changed.length();
            }
        }
    }
    
    private HashMap<String, String> getUniqueTableNames() 
    {
        HashMap<String, String> retList = new HashMap<String, String>();    
        StringTokenizer stok = new StringTokenizer(sql, " ");
        while (stok.hasMoreTokens()) {
            String tok = stok.nextToken();
            int indexofdot = tok.indexOf(".");
            if (indexofdot > 0) {
                String tableName = tok.substring(0, indexofdot);
                if (tableName.indexOf("UPPER(") != -1) {
                    tableName = tableName.substring(tableName.indexOf("UPPER(") + 6);
                }
                
                if ( ! retList.containsKey(tableName) && tableName.indexOf('(') == -1)
				{
                    retList.put(tableName, tableName);
                }
            }
        }
        return retList;
    }
    
    private int indexOf(StringBuffer target, 
                        String str, 
                        int fromIndex) 
    {
        char[] value = new char[target.length()];
        target.getChars( 0, target.length(), value, 0);
        return indexOf1_4(value, 0, value.length,
                          str.toCharArray(), 0, str.length(), fromIndex);
    }
    
    private int indexOf1_4(char[] source, 
                           int sourceOffset, 
                           int sourceCount,
                           char[] target, 
                           int targetOffset, 
                           int targetCount,
                           int fromIndex) 
    {
        if (fromIndex >= sourceCount) {
            return (targetCount == 0 ? sourceCount : -1);
        }
        if (fromIndex < 0) {
            fromIndex = 0;
        }
        if (targetCount == 0) {
            return fromIndex;
        }
        
        char first  = target[targetOffset];
        int i = sourceOffset + fromIndex;
        int max = sourceOffset + (sourceCount - targetCount);
        
        startSearchForFirstChar:
        while (true) {
            /* Look for first character. */
            while (i <= max && source[i] != first) {
                i++;
            }
            if (i > max)
                return -1;
                
            /* Found first character, now look at the rest of v2 */
            int j = i + 1;
            int end = j + targetCount - 1;
            int k = targetOffset + 1;
            while (j < end) {
                if (source[j++] != target[k++]) {
                    i++;
                    /* Look for str's first char again. */
                    continue startSearchForFirstChar;
                }
            }
            return i - sourceOffset;	/* Found whole string. */
        }
    }
}
