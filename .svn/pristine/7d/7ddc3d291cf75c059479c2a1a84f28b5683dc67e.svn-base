package com.csc.fsg.life.tools.daogen.create;

import java.util.StringTokenizer;
import com.csc.fsg.life.tools.daogen.exception.SrcGenBaseException;

public class ColumnHolder 
{
    public String column_name;
    public String column_type;
	public int precision = 0;
	public int scale = 0;
    public boolean column_isPrimaryKey = false;
    public boolean isNullable = true;
    public boolean isAutoIncremented = false;
    public String var_name;
    public String var_type;
    public int var_size = 0;
    // index to be used for the order by clause (-1 = do not include)
    public int sortIndex = -1;
    
    // stored procedure support
    public int inputOutputType;
    
	/**
	   Is this column a 8-character string that realy holds a date
	   value - mostly legacy Vantage/RPS tables that have this type 
	   of column.
	**/
	private boolean vantageDate = false;

	
    public ColumnHolder(String columnName,
                        String columnType)
        throws SrcGenBaseException 
    {    
        this.column_name = columnName;
        this.column_type = columnType;
        populateVariables();
    }
    
    private void populateVariables() 
        throws SrcGenBaseException 
    {
        this.var_type = PropertyLoader.getInstance().getProperty(column_type);
        if (this.var_type == null)
            throw new SrcGenBaseException("Missing ColumnType in Property File " + column_type);
        String columnLower = this.column_name.toLowerCase();
        StringBuffer buf = new StringBuffer("");
        StringTokenizer st = new StringTokenizer(columnLower,"_");
        while (st.hasMoreTokens()) {
            if (buf.toString().equals(""))
                buf.append(st.nextToken());
            else {
                String s = st.nextToken();
                char c = s.charAt(0);
                c = Character.toUpperCase(c);
                buf.append(c);
                buf.append(s.substring(1));
            }
        }
        this.var_name = buf.toString();
    }

	public boolean isVantageDate() { return vantageDate; }
	public void setVantageDate(boolean val) { vantageDate = val; }

	public String getStringVarName()
	{
		if (isVantageDate())
			return var_name + "AsString";
		else
			return var_name;
	}	
}
