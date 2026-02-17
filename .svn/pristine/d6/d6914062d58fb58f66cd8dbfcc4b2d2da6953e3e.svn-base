/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.util.*;
import javax.swing.text.*;

import org.apache.commons.logging.*;

// Shared client/server objects (xgcommon)
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.utils.Tokenizer;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Parameter;


public class ExpressionBuilder
{
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private TextNFuncPanel m_funcPanel;

	
	public ExpressionBuilder(TextNFuncPanel funcPanel)
	{
		m_funcPanel = funcPanel;
	}

	public Expression buildExpression()
		throws BadLocationException
	{
		Expression expression = null;
		
		Element section =
			m_funcPanel.getTextPanel().getXSDoucument().getDefaultRootElement();
		
		int paraCount = section.getElementCount();

		try
		{
			for (int i = 0; i < paraCount; i++) 
			{
				Element para = section.getElement(i);
				for (int j = 0; j < para.getElementCount(); j++) 
				{
					Element element = para.getElement(j);
					
					AttributeSet set = element.getAttributes();
					
					int rangeStart = element.getStartOffset();
					int rangeEnd = element.getEndOffset();
					String word =
						m_funcPanel.getTextPanel().getTextPane().getText(
									 rangeStart,
									 rangeEnd - rangeStart);
					
					String property = (String) set.getAttribute(word);
					
					if (property != null) 
					{
						expression = parseTokens(expression, word, property);
					}
				}
			}
		}
		catch(Error err)
		{
			// Debug on exception.
			if (expression != null)
			{
				expression = expression.getRoot();
				log.error(expression.toXML());
			}
			log.error("", err);
			throw err;
		}

		// Be sure we have the root expression.
		if (expression != null)
			expression = expression.getRoot();

		return expression;
	}

	/**
	   Parses the next token in the expression.
	**/
	private Expression parseTokens(Expression expression,
								   String     word,
								   String     property)
	{
		StringTokenizer tokens = new StringTokenizer(property, "\t");
		String fToken = tokens.nextToken();

		// For debugging.
		log.info("Word: '" + word + "' Property: '" + property + "'");
		
		if (fToken.equals("NODE")) 
		{
			// Error check.
			if (expression == null)
				throw new Error("NODE token without expression");
			
			String fullPath = tokens.nextToken();
			String dPath = getChangedPath(fullPath);
			
			Parameter p = new Parameter(true, dPath);
			expression.addParam(p);
		}
		else if (fToken.equals("FUNCTION") ||
				 fToken.equals("INNERFUNCTION")) 
		{
			Expression e = new Expression(word);
			Parameter p = new Parameter(e);
            tokens.nextToken(); //String funcname
			String functype = tokens.nextToken();
			if (functype.equals("TRANSLATION"))
				e.setTranslation();
			if (expression != null)
				expression.addParam(p);
			return e;
		}
		else if (fToken.equals("FUNCTIONNODE")) 
		{
			// Error check.
			if (expression == null)
				throw new Error("FUNCTIONNODE token without expression");
			
			String fullPath = tokens.nextToken();
			String dPath = getChangedPath(fullPath);

			// Get the function to determine if it wants a node or a path.
			String funcNameStr = expression.getName();
			FunctionObject funcObj = m_funcPanel.getFunctionClass(funcNameStr);

			Parameter p = null;
			if (funcObj.isPathType())
			{
				p = new Parameter(false, dPath);
			}
			else
			{
				p = new Parameter(true, dPath);
			}
			
			expression.addParam(p);
		}
		else if (fToken.equals("VALUEINFUNCTION")) 
		{
			// Error check.
			if (expression == null)
				throw new Error("VALUEINFUNCTION token without expression");

			if (word.equals("NIL"))
				word = "\"NIL\"";
			
			Parameter p = new Parameter(false, word);
			expression.addParam(p);
		}
		else if (fToken.equals("ENDFUNCTION") ||
				 fToken.equals("ENDINNERFUNCTION"))
		{
			Expression parent = expression.getParent();
			if (parent != null)
				return parent;
			return expression;
		}
		// Tokens that can be ignored.
		else if (fToken.equals("BEGINFUNCTION")      ||  // This equates to the (
				 fToken.equals("BEGININNERFUNCTION") ||  // This equates to the ( for an inner function.
				 fToken.equals("COMMAINFUNCTION")    ||  // This equates to a ,
				 fToken.equals("SIMPLECOMMA"))           // This equates to a ,
		{
			// Error check.
			if (expression == null)
				throw new Error(fToken + "token without expression");
		}
		else if (fToken.equals("PARENTHESIS"))
		{
			word = word.trim();

			// For a starting paren, create an anonymous expression.
			if (word.equals("("))
			{
				Expression e = new Expression();
				Parameter p = new Parameter(e);
				if (expression != null)
					expression.addParam(p);
				return e;
			}
			else if (word.equals(")"))
			{
				Expression parent = expression.getParent();
				if (parent != null)
					return parent;
				return expression;
			}
		}
		else if (fToken.equals("VALUE"))
		{
			word = word.trim();

			// If we don't have an expression, create an anonymous one.
			if (expression == null)
				expression = new Expression();

			Parameter p = new Parameter(false, word);
			expression.addParam(p);
		}
		else if (fToken.equals("SIMPLEPARAMETER"))
		{
			String dataType = tokens.nextToken();
			String paramName = tokens.nextToken();

			// Add variable parameter to the expression.
			Parameter p = new Parameter(paramName, dataType);
			expression.addParam(p);
		}
		
		else
		{
			word = word.trim();

			if (word.equals("AND") || word.equals("OR") || fToken.equals("OPERATOR"))
			{
				// Error check.
				if (expression == null)
					throw new Error(word + " token without expression");

                word = checkEntity(word);
                                
				// If we are on an anonymous expression, then
				// set the expression to this logical function.
				if (expression.isAnonymous())
				{
					expression.setName(word);
					return expression;
				}

				// Else, if we are on an expression then if the
				// precedence of this operator is greater than
				// the current then insert, other make parent.
						
				// Create a new expression for the operator
				Expression opEx = new Expression(word);
				Parameter opExP = new Parameter(opEx);

				if (opEx.isHigherPrecedence(expression))
				{
					// Remocve last parameter from expression.
					Parameter lastParam = expression.removeLastParam();
					
					// Add that paremter as child of this expression.
					opEx.addParam(lastParam);
					
					// Insert this new operator expression as a
					// child of expression.
					expression.addParam(opExP);
				}
				else
				{
					// Else, if we don't have a parent then put in
					// this logical expression as a parent.
					Expression parent = expression.getParent();
					if (parent == null)
					{
						parent = opEx;
						Parameter p = new Parameter(expression);
						parent.addParam(p);
					}
					else
					{
						// Assume this expression is the last child of parent.
						Parameter expP = parent.removeLastParam();
						
						// Add as child of the opEx pression.
						opEx.addParam(expP);
						
						// Add op expression as child of parent.
						parent.addParam(opExP);
					}
				}

				return opEx;
			}

			throw new Error(fToken + " not yet handled with value: '" + word + "'");
		}

		return expression;
	}


	public String getChangedPath(String s)
	{
		StringBuffer sb = new StringBuffer();
		Tokenizer tokens = new Tokenizer(s.trim(), ",");
		int tokenCount = tokens.countTokens();
		//exclude source or destination node
		String firstToken = tokens.nextToken().trim();
		if (!(firstToken.startsWith("[Source"))) {
			Tokenizer tk = new Tokenizer(firstToken, "[");
			tk.nextToken();
			sb.append(tk.nextToken()).append("/");
		}
		for (int i = 1; i < tokenCount; i++) {
			if (i != (tokenCount - 1))
				sb.append(tokens.nextToken().trim() + "/");
			else {
				Tokenizer tk = new Tokenizer(tokens.nextToken(), "]");
				sb.append(tk.nextToken().trim());
			}
		}
		return sb.toString();
	}

    private String checkEntity(String word) {
        if (word.equals("<"))
            return "&lt;";
        return word;           
    }
    
	/**
	   
	public String getReturnTypeString(int datatype)
	{
		String s = null;

		switch (datatype) {
			case Datatypes.BYTE :
				s = "byteValue()";
				break;
			case Datatypes.SHORT :
				s = "shortValue()";
				break;
			case Datatypes.INT :
				s = "intValue()";
				break;
			case Datatypes.FLOAT :
				s = "floatValue()";
				break;
			case Datatypes.DOUBLE :
				s = "doubleValue()";
				break;
			case Datatypes.BOOLEAN :
				s = "booleanValue()";
				break;
			case Datatypes.CHAR :
				s = "charValue()";
				break;
			case Datatypes.NUMBER :
				s = "intValue()";
				break;
			case Datatypes.BYTE_OBJ :
			case Datatypes.SHORT_OBJ :
			case Datatypes.INTEGER_OBJ :
			case Datatypes.LONG_OBJ :
			case Datatypes.FLOAT_OBJ :
			case Datatypes.DOUBLE_OBJ :
			case Datatypes.BOOLEAN_OBJ :
			case Datatypes.CHARACTER_OBJ :
			case Datatypes.OBJECT :
			case Datatypes.XGOBJECT :
			case Datatypes.XGNUMBER :
			case Datatypes.XGSTRING :
			case Datatypes.XGBOOLEAN :
				s = "objectValue()";
				break;
			case Datatypes.STRING :
				s = "toString()";
				break;
			default :
				//				System.out.println("UNDEFINED :: TAKING AS STRING");
				s = "toString()";
		}

		return s;
	}

	public String getReturnObjString(int datatype) {
		String s = null;

		switch (datatype) {
			case Datatypes.BYTE :
			case Datatypes.SHORT :
			case Datatypes.INT :
			case Datatypes.FLOAT :
			case Datatypes.DOUBLE :
				s = "XGNumber";
				break;
			case Datatypes.BOOLEAN :
				s = "XGBoolean";
				break;
			case Datatypes.CHAR :
				s = "XGString";
				break;
			case Datatypes.BYTE_OBJ :
			case Datatypes.SHORT_OBJ :
			case Datatypes.INTEGER_OBJ :
			case Datatypes.LONG_OBJ :
			case Datatypes.FLOAT_OBJ :
			case Datatypes.DOUBLE_OBJ :
			case Datatypes.BOOLEAN_OBJ :
			case Datatypes.CHARACTER_OBJ :
			case Datatypes.OBJECT :
			case Datatypes.XGOBJECT :
			case Datatypes.XGNUMBER :
			case Datatypes.XGSTRING :
			case Datatypes.XGBOOLEAN :
				s = "XGObject";
				break;
			case Datatypes.STRING :
				//		case Datatypes.DATE:
				s = "XGString";
				break;
			default :
				s = "XGObject";
		}

		return s;
	}

	**/
}
