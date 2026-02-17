/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dbtable;

import java.util.List;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.utils.Converter;

/**
 * Utility class used to format an Expression for display to the user.
 */
public class ExpressionFormatter {

	// Style of formatting to use.
	public static final int NONE = 0;
	public static final int HTML = 1;
	private int format = NONE;

	// Path length to use for variables.
	public static final int FULL_PATH = -1;
	private int pathLength = 1;

	public int getFormat() {
		return format;
	}

	public void setFormat(int v) {
		format = v;
	}

	public boolean isHTML() {
		return (format == HTML);
	}

	public int getPathLength() {
		return pathLength;
	}

	public void setPathLength(int v) {
		pathLength = v;
	}

	/**
	 * Main display method to foramt an expression.
	 */
	public String toString(Expression e) {
		String core = toString(e, "");
		if (isHTML()) {
			return "<html>" + core + "</html>";
		}
		return core;
	}

	public String toString(Expression e, String indent) {
		// Build the param indent based off of the function
		// name size and the current indent.
		StringBuffer funcBuf = new StringBuffer();

		// Determine if this is an operator function, if so
		// function operator goes between two parameters.
		boolean specialFunc = (e.isLogic() || e.isMath());

		// If it isn't a special function then the function name
		// goes up front.
		String funcName = e.getName();
		if (isHTML())
			funcName = "<b>" + funcName + "</b>";
		int funcNameLen = funcName.length();
		// System.out.println("Start Func Name: " + funcName + " length: " +
		// funcNameLen);
		if (!specialFunc) {
			funcBuf.append(funcName);
			funcBuf.append("(");
			indent += spaces(funcNameLen + 1);
		} else {
			funcBuf.append("(" + spaces(1));
			indent += spaces(2);
		}

		// First build the parameters comma separated.
		StringBuffer paramBuf = new StringBuffer();
		List<Parameter> params = e.getParams();
		int count = params.size();
		int[] commaIndice = new int[0];
		if (count > 0) {
			commaIndice = new int[count - 1];
			for (int i = 0; i < count; i++) {
				Parameter p = params.get(i);
				paramBuf.append(toString(p, indent));

				// If it isn't the last parameter then add a comma.
				if (i < (count - 1)) {
					if (specialFunc) {
						// System.out.println("Comma[" + i + "] " +
						// paramBuf.length());
						commaIndice[i] = paramBuf.length() + funcNameLen
								+ spaces(1).length();
						paramBuf.append(spaces(1));
						paramBuf.append(funcName);
						paramBuf.append(spaces(1));
					} else {
						// System.out.println("Comma[" + i + "] " +
						// paramBuf.length());
						commaIndice[i] = paramBuf.length() + 1;
						paramBuf.append("," + spaces(1));
					}
				}
			}
		}

		// Now determine if the line is too big, if so, break
		// at commas.
		if ((getSpacesLength(indent) + paramBuf.length()) > 120) {
			// For debugging.
			int lastIndice = 0;
			int i = 0;
			/**
			 * System.out.println("\nP: " + paramBuf.toString()); for(i = 0; i <
			 * commaIndice.length; i++) { System.out.println(i + ". " +
			 * paramBuf.substring(lastIndice, commaIndice[i])); lastIndice =
			 * commaIndice[i] + spaces(1).length(); } System.out.println(i + ". " +
			 * paramBuf.substring(lastIndice) + "\n");
			 */

			lastIndice = 0;
			for (i = 0; i < commaIndice.length; i++) {
				if (i > 0) {
					funcBuf.append(getLineBreak());
					funcBuf.append(indent);
				}

				funcBuf.append(paramBuf.substring(lastIndice, commaIndice[i]));
				lastIndice = commaIndice[i] + spaces(1).length();
			}

			funcBuf.append(getLineBreak());
			funcBuf.append(indent);
			funcBuf.append(paramBuf.substring(lastIndice));
		} else {
			funcBuf.append(paramBuf);
		}

		// Add then ending parenthesis
		if (specialFunc)
			funcBuf.append(spaces(1));
		funcBuf.append(")");

		// System.out.println("End Func Name: " + funcName + " length: " +
		// funcNameLen);

		return funcBuf.toString();
	}

	/**
	 * Foramts a parameter as specified.
	 */
	public String toString(Parameter p, String indent) {
		StringBuffer sb = new StringBuffer();

		// If an expression, recurse for display.
		if (p.isExpression()) {
			sb.append(toString((Expression) p.getValue(), indent));
		}

		// If a path, check for pathLength.
		else if (p.isPath()) {
			if (pathLength < 1) {
				sb.append(p.getQuotedValue());
			} else {
				String path = (String) p.getValue();

				String[] pathElements = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);

				sb.append("\"");
				int start = pathElements.length - pathLength;
				if (start <= 0)
					start = 0;
				else
					sb.append("...");

				for (int i = start; i < pathElements.length; i++) {
					sb.append(Constants.TREE_PATH_DELIMTER);
					sb.append(pathElements[i]);
				}
				sb.append("\"");
			}
		}

		else if (p.isVariable()) {
			sb.append(p.getValue());
		}

		// Else, just display value.
		else {
			String val = (String) p.getValue();

			try {
				Double.parseDouble(val);
			} catch (NumberFormatException nfe) {
				val = p.getQuotedValue();
			}
			sb.append(val);
		}

		return sb.toString();
	}

	/**
	 * Returns a string with the specified number of spaces in it.
	 */
	private String spaces(int count) {
		StringBuffer s = new StringBuffer();
		for (int i = 0; i < count; i++) {
			if (isHTML())
				// s.append("&nbsp;");
				s.append(" ");
			else
				s.append(" ");
		}
		return s.toString();
	}

	/**
	 * Gets the line break.
	 */
	private String getLineBreak() {
		// return (isHTML() ? "<br/>" : "\n");
		return (isHTML() ? " " : "\n");
	}

	/**
	 **/
	private int getSpacesLength(String indent) {
		// Divide length by 6 for HTML b/c &nbsp; is 6 characters long.
		// return (isHTML() ? (indent.length() / 6) : indent.length());
		return (isHTML() ? (indent.length() / 1) : indent.length());
	}
}
