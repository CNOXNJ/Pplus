package com.csc.fsg.life.dbutils.ibatis;

import java.sql.*;

import com.csc.fsg.life.common.config.*;
import com.ibatis.sqlmap.client.extensions.*;

/**
 * Custom iBatis SQL Map type handler, used to facilitate access to CHAR fields,
 * which may be partially or fully filled with high-value characters. Any such
 * characters are replaced with '*'. Additionally, on input strings are trimmed
 * and upshifted.
 */
public class StringHighValuesTypeHandler
	implements TypeHandlerCallback
{
	public final static char WILD_CARD_CHARACTER = '*';

	/**
	 * Perform processing on a value before it is used to set the parameter of a
	 * PreparedStatement.
	 */
	public void setParameter(ParameterSetter setter, Object parameter)
		throws SQLException
	{
		if (parameter == null)
		{
			setter.setNull(Types.CHAR);
		}
		else
		{
			char highValuesChar = getHighValuesCharacter();

			String value = (String) parameter;
			char[] chars = value.toCharArray();
			for (int i = 0, n = chars.length; i < n; i++)
				if (chars[i] == WILD_CARD_CHARACTER)
					chars[i] = highValuesChar;

			setter.setString(new String(chars));
		}
	}

	/**
	 * Perform processing on a value before after it has been retrieved from a
	 * ResultSet.
	 */
	public Object getResult(ResultGetter getter)
		throws SQLException
	{
		String result = getter.getString();
		if (getter.wasNull())
			return null;

		char highValuesChar = getHighValuesCharacter();

		char[] chars = result.toCharArray();
		for (int i = 0, n = chars.length; i < n; i++)
			if (chars[i] == highValuesChar)
				chars[i] = WILD_CARD_CHARACTER;

		result = new String(chars);
		return result.trim().toUpperCase();
	}

	/**
	 * Cast the string representation of a value into a type recognized by this
	 * type handler
	 */
	public Object valueOf(String s)
	{
		return s;
	}

	/**
	 * @return Value of the character, which is to be used for matching of
	 *         high-values in key columns, is obtained from the Application
	 *         Environment associated with the current session.
	 */
	private char getHighValuesCharacter()
	{
		ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
		return environment.getHighValueChar();
	}
}
