package com.csc.fsg.life.webapp.csvimport.engine;

import static com.csc.fsg.life.biz.bo.BatchEventTrxStatusType.*;

import java.io.*;
import java.lang.reflect.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;

import org.apache.commons.logging.*;
import org.springframework.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.webapp.csvimport.driver.*;
import com.csc.fsg.life.webapp.csvimport.exception.*;

public abstract class CsvEntity
	implements Serializable
{
	private static final long serialVersionUID = 7580948362094748920L;
	private static Log log = LogFactory.getLog("com.csc.fsg.life.webapp.csvimport");

	private static final String MESSAGE_SEPARATOR = ";";
	private static final String SUCCESS_INDICATOR = "_____**S-u-c-c-e-s-s**_____";
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.csvimport.engine.CsvEntity");

	private int listOrigin = 0;
	private boolean isComment = false;
	private BatchEventTrxStatusType processingState = INITIAL;

	private String[] headers;
	protected String[] fieldValues;
	protected CsvEntityKey parentEntityKey = null;
	protected String childEntityDifferentiator = null;

	/**
	 * Constructor.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param line
	 *        A text line holding a series of comma-separated-values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @exception IOException
	 */
	public CsvEntity(String[] headers, String line)
		throws IOException
	{
		this.headers = headers;
		List<String> fieldValuesList = new ArrayList<String>();
		boolean isBadInput = false;

		try
		{
			CsvStringTokenizer tokenizer = new CsvStringTokenizer(line);
			String nextToken = tokenizer.nextToken();
			while (nextToken != null)
			{
				fieldValuesList.add(nextToken);
				nextToken = tokenizer.nextToken();
			}
		}
		catch (CsvMalformedInputException e)
		{
			isBadInput = true;
		}

		fieldValues = buildValuesArray(headers.length, fieldValuesList);

		if (isBadInput)
		{
			String message = messages.getString("malformed_csv_input");
			message = message.replaceFirst("\\{0\\}", line);
			indicateFailure(message);
		}

		else if (isComment)
			processingState = SUCCESSFUL;
		else
			processingState = INITIAL;
	}

	/**
	 * @param columnCount
	 *        Number of columns in the input csv file, as determined by counting
	 *        number of column headers.
	 * 
	 * @param fieldValuesList
	 *        A list of values retrieved from the current csv input file line;
	 *        this list may not include the implied trailing empty columns.
	 * 
	 * @return An array of String values supplied in <em>fieldValuesList</em>.
	 *         Size of the array is adjusted to reflect value of
	 *         <em>columnCount</em>.
	 */
	private String[] buildValuesArray(int columnCount, List<String> fieldValuesList)
	{
		if (columnCount > fieldValuesList.size())
		{
			// Create the implied empty columns
			do
				fieldValuesList.add("");
			while (columnCount > fieldValuesList.size());
		}
		else
		{
			if (fieldValuesList.get(columnCount - 1).equalsIgnoreCase(SUCCESS_INDICATOR))
			{
				isComment = true;
			}
			else
			{
				// Trim the list if necessary, and reset the column used to
				// return messages
				fieldValuesList = fieldValuesList.subList(0, columnCount - 1);
				fieldValuesList.add("");
			}
		}

		return fieldValuesList.toArray(new String[0]);
	}

	/**
	 * A helper method used to parse strings representing Java's integral data
	 * types, and return their values wrapped in type Long.
	 * 
	 * @param input
	 *        The input string. Leading and trailing white space must be trimmed
	 *        prior to invoking this method.
	 * 
	 * @return The parsed value.
	 * 
	 * @exception CsvInvalidDataException
	 *            Thrown if contents of <em>input</em> do not represent a valid
	 *            integral value.
	 */
	private Long parseIntegralType(String input)
		throws CsvDataParseException
	{
		if (input.length() == 0)
			return new Long(0L);

		try
		{
			return Long.valueOf(input);
		}
		catch (NumberFormatException e)
		{
			throw new CsvDataParseException(messages.getString("invalid_numeric_data"));
		}
	}

	/**
	 * A helper method used to parse strings representing Java's floating-point
	 * data types, and return their values wrapped in type Double.
	 * 
	 * @param input
	 *        The input string. Leading and trailing white space must be trimmed
	 *        prior to invoking this method.
	 * 
	 * @return The parsed value.
	 * 
	 * @exception CsvInvalidDataException
	 *            Thrown if contents of <em>input</em> do not represent a valid
	 *            floating-point value.
	 */
	private Double parseFloatingPointType(String input)
		throws CsvDataParseException
	{
		if (input.length() == 0)
			return new Double(0d);

		try
		{
			return Double.valueOf(input);
		}
		catch (NumberFormatException e)
		{
			throw new CsvDataParseException(messages.getString("invalid_numeric_data"));
		}
	}

	/**
	 * A helper method used to parse strings representing dates, and return
	 * their values wrapped in type java.util.Date.
	 * 
	 * @param input
	 *        The input string. Leading and trailing white space must be trimmed
	 *        prior to invoking this method.
	 * 
	 * @return The parsed value.
	 * 
	 * @exception CsvInvalidDataException
	 *            Thrown if contents of <em>input</em> do not represent a valid
	 *            date.
	 */
	private Date parseDateType(String input)
		throws CsvDataParseException
	{
		if (input.length() == 0)
			return null;

		if (input.equals("99999999"))
			input = "99991231";

		try
		{
			DateFormat df = new SimpleDateFormat("yyyyMMdd");
			df.setLenient(false);
			return df.parse(input);
		}
		catch (ParseException e)
		{
			throw new CsvDataParseException(messages.getString("invalid_date_data"));
		}
	}

	/**
	 * A helper method used to parse strings representing booleans, and return
	 * their values wrapped in type Boolean.
	 * 
	 * @param input
	 *        The input string. Leading and trailing white space must be trimmed
	 *        prior to invoking this method.
	 * 
	 * @return The parsed value.
	 */
	private Boolean parseBooleanType(String input)
	{
		if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES") || input.equalsIgnoreCase("T") || input.equalsIgnoreCase("TRUE"))
			return Boolean.TRUE;
		else
			return Boolean.FALSE;
	}

	/**
	 * Set value of a property in the given copy object.
	 * 
	 * @param transaction
	 *        The copy object, whose property value is to be set.
	 * 
	 * @param propertyName
	 *        Name of the property, whose value is to be set.
	 * 
	 * @param propertyValue
	 *        Value of the property to set.
	 * 
	 * @param lineNbr
	 *        Line in the input csv file, corresponding to this Entity.
	 * 
	 * @param columnNbr
	 *        Column in the csv file, corresponding to <em>propertyName</em>.
	 */
	protected void setPropertyValue(CopyObject transaction, String propertyName, String propertyValue, int lineNbr, int columnNbr)
	{
		try
		{
			Method setterMethod = getPropertySetterMethod(transaction, propertyName);
			Object setterMethodParam = buildSetterMethodParam(setterMethod, propertyName, propertyValue);
			setterMethod.invoke(transaction, setterMethodParam);
			validateProperty(transaction, propertyName, setterMethodParam);
		}
		catch (NoSuchMethodException e)
		{
			e.printStackTrace();
			indicateInvalidPropertyName(propertyName);
		}
		catch (IllegalAccessException e)
		{
			e.printStackTrace();
			indicateFailure(e.getMessage());
		}
		catch (CsvDataParseException e)
		{
			String responseMessage = buildResponseMessage(e, lineNbr, columnNbr, propertyValue);
			indicateFailure(responseMessage);
		}
		catch (CsvDataValidationException e)
		{
			String responseMessage = buildResponseMessage(e, lineNbr, columnNbr, propertyValue);
			indicateFailure(responseMessage);
		}
		catch (InvocationTargetException e)
		{
			String responseMessage = buildResponseMessage(e, lineNbr, columnNbr, propertyValue);
			indicateFailure(responseMessage);
		}
	}

	/**
	 * Indicate that the Business Object property <em>propertyName</em>, does
	 * not exist, even though an attempt was made to set its value.
	 */
	private void indicateInvalidPropertyName(String propertyName)
	{
		String message = messages.getString("no_such_property");
		String boClassName = getCopyObject().getClass().getCanonicalName();

		message = message.replaceFirst("\\{0\\}", propertyName);
		message = message.replaceFirst("\\{1\\}", boClassName);

		log.error(message);
		indicateFailure(message);
	}

	/**
	 * Use Java reflection to get a reference to the method, which can be used
	 * to set value of the property <em>propertyName</em>.
	 * 
	 * @param transaction
	 *        The copy object, whose property value is to be set.
	 * 
	 * @param propertyName
	 *        Name of the property, whose value is to be set.
	 * 
	 * @return The method to be used to set value of <em>propertyName</em>.
	 */
	private Method getPropertySetterMethod(CopyObject transaction, String propertyName)
		throws NoSuchMethodException
	{
		// Build setter method name
		StringBuffer buf = new StringBuffer("set");
		buf.append(Character.toUpperCase(propertyName.charAt(0)));
		buf.append(propertyName.substring(1));
		String setterMethodName = buf.toString();

		// Get a reference to the setter method
		Method[] allMethods = transaction.getClass().getMethods();
		Method setterMethod = null;
		for (Method m : allMethods)
		{
			if (m.getName().equals(setterMethodName))
			{
				setterMethod = m;
				break;
			}
		}

		// Make sure that the setter method exists, and has exactly one
		// parameter
		if (setterMethod == null)
			throw new NoSuchMethodException();

		Class<?>[] setterMethodParams = setterMethod.getParameterTypes();
		if (setterMethodParams == null || setterMethodParams.length != 1)
			throw new NoSuchMethodException();

		return setterMethod;
	}

	/**
	 * Use setter method's parameter type to determine what data type conversion
	 * is necessary, if any, and carry it out.
	 */
	private Object buildSetterMethodParam(Method setterMethod, String propertyName, String propertyValue)
		throws CsvDataParseException, CsvDataValidationException
	{
		Class<?> paramType = setterMethod.getParameterTypes()[0];

		if (paramType == Long.class)
		{
			validateNumberSize(setterMethod, propertyName, propertyValue);
			return parseIntegralType(propertyValue);
		}

		if (paramType == Double.class)
		{
			validateNumberSize(setterMethod, propertyName, propertyValue);
			return parseFloatingPointType(propertyValue);
		}

		if (paramType == Date.class)
			return parseDateType(propertyValue);

		if (paramType == Boolean.class)
			return parseBooleanType(propertyValue);

		return propertyValue;
	}

	/**
	 * Validate proposed value of a numeric property, before
	 * <code>setterMethod</code> is implied, in order to avoid rounding of
	 * numeric input.
	 */
	private void validateNumberSize(Method setterMethod, String propertyName, String propertyValue)
		throws CsvDataValidationException
	{
		String testValue = propertyValue;
		if (testValue.indexOf('.') < 0)
			testValue += '.';

		testValue = testValue.replaceAll("^[\\s0]+|[\\s0]+$", "");
		String[] testValueParts = testValue.split("\\.", 2);

		int valueSize = testValueParts[0].length();
		int valueScale = (testValueParts.length > 1) ? testValueParts[1].length() : 0;

		MetaData metadata = MetaDataHelper.getMetaData(setterMethod.getDeclaringClass(), propertyName);
		if (valueSize > metadata.size() || valueScale > metadata.scale())
			throw new CsvDataValidationException(messages.getString("invalid_numeric_data_size"));
	}

	/**
	 * If property <em>propertyName</em> of <em>transaction</em> has an
	 * associated allowable values domain, then validate the proposed value
	 * against this domain.<br>
	 * If the validation fails, throw <code>CsvDataValidationException</code>,
	 * to indicate the error.
	 * 
	 * @param transaction
	 *        The copy object, which is being filled.
	 * 
	 * @param propertyName
	 *        Name of the field to validate.
	 * 
	 * @param propertyValue
	 *        Proposed value of the property <em>propertyName</em>.
	 * 
	 * @exception CsvDataValidationException
	 */
	private void validateProperty(CopyObject transaction, String propertyName, Object propertyValue)
		throws CsvDataValidationException
	{
		MetaData metaData = MetaDataHelper.getMetaData(transaction.getClass(), propertyName);
		if (metaData == null || metaData.avref().trim().length() == 0)
			return;

		ServiceValidationException ex = new ServiceValidationException();
		((CopyObject) transaction).validateField(propertyName, propertyValue, ex);
		if (ex.hasMessages())
			throw new CsvDataValidationException(ex.getMessage());
	}

	/**
	 * Iterate through all getter methods of <em>transaction</em>, and use the
	 * corresponding metadata to determine whether they correspond to required
	 * fields. If an empty/missing value is found in any such field, then
	 * indicate failure of the import process.
	 * 
	 * @param transaction
	 *        The copy object, which is being edited.
	 */
	protected void checkAllRequiredValues(CopyObject transaction)
	{
		for (Method method : transaction.getClass().getMethods())
		{
			String methodName = method.getName();
			if (methodName.startsWith("get") && methodName.length() > 3 && method.getParameterTypes().length == 0)
			{
				StringBuffer buf = new StringBuffer();
				buf.append(Character.toLowerCase(methodName.charAt(3)));
				if (methodName.length() > 4)
					buf.append(methodName.substring(4));

				String propertyName = buf.toString();
				MetaData metaData = MetaDataHelper.getMetaData(transaction.getClass(), propertyName);
				if (metaData != null && metaData.required() && !isExemptFromBeingRequired(propertyName))
				{
					try
					{
						Object value = method.invoke(transaction);
						checkRequiredValue(propertyName, value, method.getReturnType());
					}
					catch (InvocationTargetException e)
					{
						e.printStackTrace();
						indicateFailure(e.getMessage());
					}
					catch (IllegalAccessException e)
					{
						e.printStackTrace();
						indicateFailure(e.getMessage());
					}
				}
			}
		}
	}

	/**
	 * This is the default implementation of a method, which can be used to
	 * either override default values defined in AVM, or provide additional
	 * customized defaults.<br>
	 * Since this method is invoked after the csv import values have already
	 * been applied, it is possible to examine all values, which are to be
	 * submitted as part of the imported copy object, determine which still
	 * remain unpopulated, and override corresponding values.
	 */
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
	}

	/**
	 * This is the default implementation of a method, which can be used to
	 * override the edit for value of a required field. Such override can be
	 * useful if a field is marked as required, but only in a specific context
	 * of other values held by the copy object.<br>
	 * In such cases a custom implementation of the method may be provided in a
	 * subclass, and provide finer granularity of the edit.
	 * 
	 * @param propertyName
	 *        Name of the property representing the potentially required field.
	 * 
	 * @return A flag indicating whether the property indicated by
	 *         <em>propertyName</em> should be exempted from the regular edit.
	 *         The default value is <em>false</em>.
	 * 
	 */
	protected boolean isExemptFromBeingRequired(String propertyName)
	{
		return false;
	}

	/**
	 * Examine the provided <em>propertyName</em>, and determine whether its
	 * value indicates a missing input field. If so, then indicate failure of
	 * the import process.
	 * 
	 * @param propertyName
	 *        Name of the property, whose value is checked for presence of the
	 *        input data.
	 * 
	 * @param propertyValue
	 *        Value of the property, which is being checked for presence of the
	 *        input data.
	 */
	private void checkRequiredValue(String propertyName, Object propertyValue, Object obj)
	{
		if (propertyValue instanceof Long)
		{
			Long longValue = (Long) propertyValue;
			if (longValue == null || longValue.longValue() == 0L)
				indicateMissingRequiredValue(propertyName);
		}
		else if (propertyValue instanceof Double)
		{
			Double doubleValue = (Double) propertyValue;
			if (doubleValue == null)
			{
				indicateMissingRequiredValue(propertyName);
			}
			else
			{
				BigDecimal dec = new BigDecimal(doubleValue.doubleValue());
				dec = dec.setScale(9, BigDecimal.ROUND_HALF_UP);
				if (dec.compareTo(new BigDecimal(0)) == 0)
					indicateMissingRequiredValue(propertyName);
			}
		}
		else if (propertyValue instanceof Date)
		{
			if (propertyValue == null)
				indicateMissingRequiredValue(propertyName);
		}
		else if (obj.toString().equalsIgnoreCase("class java.util.Date"))
		{
			if (propertyValue == null)
				indicateMissingRequiredValue(propertyName);
		}
		else if (propertyValue instanceof String)
		{
			String stringValue = (String) propertyValue;
			if (!StringUtils.hasText(stringValue))
				indicateMissingRequiredValue(propertyName);
		}
	}

	/**
	 * Indicate that the input data corresponding to the field indicated by
	 * <em>propertyName</em>, is missing, and the import process has failed.
	 */
	private void indicateMissingRequiredValue(String propertyName)
	{
		String message = messages.getString("missing_required_field");
		message = message.replaceFirst("\\{0\\}", propertyName);
		indicateFailure(message);
	}

	/**
	 * Build detailed error message, which includes the actual message, as found
	 * in the caught exception <em>e</em>, as well as location within the input
	 * file, and actual value of the offending field.
	 */
	private String buildResponseMessage(Exception e, int lineNbr, int columnNbr, Object value)
	{
		String msg = e.getMessage();
		Throwable cause = e.getCause();

		if (cause != null)
		{
			msg = cause.getMessage();
			if (cause instanceof ArrayIndexOutOfBoundsException)
				msg = messages.getString("invalid_input_value_length");
		}

		if (msg == null)
			msg = messages.getString("other_error");

		String valueString = Matcher.quoteReplacement(value.toString());

		String message = messages.getString("failure_message");
		message = message.replaceFirst("\\{0\\}", String.valueOf(lineNbr));
		message = message.replaceFirst("\\{1\\}", headers[columnNbr - 1]);
		message = message.replaceFirst("\\{2\\}", valueString);
		message = message.replaceFirst("\\{3\\}", msg);

		return message;
	}

	/**
	 * Set the state of this Entity to indicate successfully completed import
	 * process.<br>
	 * As part of this process the pre-defined message indicating successful
	 * completion is placed in the column used for status reporting (i.e. the
	 * last column).
	 */
	public void indicateSuccess()
	{
		processingState = SUCCESSFUL;
		fieldValues[fieldValues.length - 1] = SUCCESS_INDICATOR;
	}

	/**
	 * Set the state of this Entity to indicate that a processing error has
	 * occurred.<br>
	 * As part of this process the value of <em>message<em> is appended 
	 * to contents of the column used for status reporting (i.e. the last column).
	 * 
	 * @param message
	 *        Text of the message to be reported as a description of the error.
	 */
	public void indicateFailure(String message)
	{
		processingState = FAILED;
		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);
		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(message);
		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * Set the state of this Entity to indicate that a processing error has
	 * occurred.
	 * <p>
	 * This method is used by entities, which represent child copybooks of this
	 * object. If an error occurrs in a parent entity, it must be indicated at
	 * the child level as well.
	 * 
	 * @param parentType
	 *        Type of the entity parent of this object, which has failed edits.
	 */
	public void indicateFailure(CsvEntityType parentType)
	{
		processingState = FAILED;
		String message = messages.getString("parent_failure");
		message = message.replaceFirst("\\{0\\}", parentType.toString());

		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);
		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(message);

		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * Set the state of this Entity to indicate that a processing error has
	 * occurred.
	 * <p>
	 * This method is used by entities, which represent parent copybooks of this
	 * object. If an error occurrs in a child entity, it must be indicated at
	 * the parent entity level, in order to prevent it from being submitted to
	 * Service Manager. If the parent entity was successfully added, it would
	 * make it impossible to subsequently add the corrected child entity.
	 * 
	 * @param childType
	 *        Type of the entity child of this object, which has failed edits,
	 *        and which must prevent this object from being submitted, event if
	 *        it does not have any errors of its own.
	 * 
	 * @param childDifferentiator
	 *        Textual representation of the data, which makes makes the child,
	 *        whose error is being reported here, unique among its siblings.
	 */
	public void indicateFailure(CsvEntityType childType, String childDifferentiator)
	{
		processingState = FAILED;
		String message = messages.getString("child_failure");
		message = message.replaceFirst("\\{0\\}", childType.toString());
		message = message.replaceFirst("\\{1\\}", childDifferentiator);

		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);
		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(message);

		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * Set the state of this Entity to indicate that a processing error has
	 * occurred.<br>
	 * As part of this process the value of <em>message<em> is appended 
	 * to contents of the column used for status reporting (i.e. the last column).
	 * 
	 * @param message
	 *        Text of the message to be reported as a description of the error.
	 */
	public void indicateFailure(BusinessMessage message)
	{
		processingState = FAILED;
		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);

		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(message.getMessage());

		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * Set the state of this Entity to indicate that the corresponding
	 * transaction has been cancelled.
	 */
	public void indicateCancelled()
	{
		processingState = CANCELLED;

		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);
		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(messages.getString("cancelled"));
		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * Set the state of this Entity to indicate that the corresponding
	 * transaction has been skipped by the host system.
	 */
	public void indicateSkipped()
	{
		processingState = SKIPPED;

		StringBuffer buf = new StringBuffer(fieldValues[fieldValues.length - 1]);
		if (buf.length() > 0)
			buf.append(MESSAGE_SEPARATOR);

		buf.append(messages.getString("skipped_by_host"));
		fieldValues[fieldValues.length - 1] = buf.toString();
	}

	/**
	 * @return A flag indicating whether this Entity is in the initial state.
	 */
	public boolean isStateInitial()
	{
		return processingState == INITIAL;
	}

	/**
	 * @return A flag indicating whether this Entity's contents have been
	 *         successfully uploaded and applied to the database.
	 */
	public boolean isStateCompleted()
	{
		return processingState == SUCCESSFUL;
	}

	/**
	 * @return A flag indicating whether an error occurred during upload and/or
	 *         processing of this Entity's contents.
	 */
	public boolean isStateFailed()
	{
		return processingState == FAILED;
	}

	/**
	 * @return A flag indicating whether the transaction corresponding to this
	 *         Entity has been skipped by the host system.
	 */
	public boolean isStateSkipped()
	{
		return processingState == SKIPPED;
	}

	/**
	 * @return The parent entity key associated with this entity.
	 */
	public CsvEntityKey getParentEntityKey()
	{
		return parentEntityKey;
	}

	/**
	 * @return The String, which contains descriptive information representing
	 *         part of this object's Entity Key, which makes it unique among its
	 *         sibling entities.
	 */
	public String getChildEntityDifferentiator()
	{
		return childEntityDifferentiator;
	}

	/**
	 * @return A flag indicating whether the given <em>compareKey</em> is equal
	 *         to the <code>CsvEntityKey</code> associated with this object.<br>
	 *         If either one or both of the keys are null, the value of
	 *         <code>false</code> is returned.
	 */
	public boolean isMatchingParentEntityKey(CsvEntityKey compareKey)
	{
		if (parentEntityKey == null || compareKey == null)
			return false;
		else
			return parentEntityKey.equals(compareKey);
	}

	/**
	 * @return A flag indicating whether this Entity is treated as a comment,
	 *         i.e. ignored during import process.<br>
	 *         An Entity is designated as commented out, if the error column
	 *         contains the SUCCESS_INDICATOR string.
	 */
	public boolean isComment()
	{
		return isComment;
	}

	/**
	 * Indicate whether this object is capable of being a parent to other
	 * Entities. In terms of copy objects wrapped by these Entities, returned
	 * value of <code>true</code> indicates that copy object in this entity has
	 * at least one property of type compatible with
	 * <code>? extends CopyObject</code>, whose elements could be wrapped by
	 * other Entity objects. Although the returned value would indicate that
	 * such relationship is possible, it would not imply that it actually
	 * exists.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is
	 *         capable of being a parent to other Entities.
	 */
	public boolean isParentEntity()
	{
		return false;
	}

	/**
	 * Indicate whether this object represents a real-time financial
	 * transaction.
	 * 
	 * @return A flag indicating whether this object represents a real-time
	 *         financial transaction.
	 */
	public boolean isRealTimeFinancialEntity()
	{
		return false;
	}

	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities
	 * may be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at
	 *         root level of the copybook.
	 */
	public boolean isRootCopybook()
	{
		return false;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	abstract public CsvEntityType getEntityType();

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	abstract public CopyObject getCopyObject();

	/**
	 * Default implementation of the method used to obtain the instance of class
	 * of the copy object, which is populated with data extracted from the csv
	 * file line corresponding to this object. This method is intended to be
	 * overridden in all applicable subclasses.
	 * 
	 * @return Class of the copy object.
	 */
	public Class<? extends CopyObject> getCopyObjectClass()
	{
		return CopyObject.class;
	}

	/**
	 * @return Value of list origin, i.e. the index value identifying the
	 *         position within the list, that this object came from prior to
	 *         final sort and submission to Service Manager for processing.
	 */
	public int getListOrigin()
	{
		return listOrigin;
	}

	/**
	 * Set value of list origin, the index value identifying the position within
	 * the list, that this object came from prior to final sort and submission
	 * to Service Manager for processing.
	 * 
	 * @param listOrigin
	 *        New value of <code>listOrigin</code>.
	 */
	public void setListOrigin(int listOrigin)
	{
		this.listOrigin = listOrigin;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * <p>
	 * This is the default implementation of this method, intended to be
	 * overriden in applicable subclasses.
	 * 
	 * @return The container with copy object and associated data.
	 */
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem(null, getCopyObject());
	}

	/**
	 * @return Current values of this Entity expressed in as a series of
	 *         comma-separated values.
	 */
	public String toCsv()
	{
		StringBuffer buf = new StringBuffer();

		for (int i = 0, n = fieldValues.length; i < n; i++)
		{
			// Make sure that any quote characters are not interpreted
			// as column boundaries in the csv file, by using a pair of
			// double-quote characters for each embedded double-quote.
			String fieldValue = fieldValues[i].replaceAll("\\\"", "\"\"");

			boolean isCommaEmbedded = fieldValue.indexOf(',') >= 0;
			boolean isQuoteEmbedded = fieldValue.indexOf('"') >= 0;

			if (isCommaEmbedded || isQuoteEmbedded)
				buf.append('"');

			buf.append(fieldValue);

			if (isCommaEmbedded || isQuoteEmbedded)
				buf.append('"');
			if (i < n - 1)
				buf.append(',');
		}

		return buf.toString();
	}

	/**
	 * Write a log entry with information about input file parse progress; this
	 * information can be used for troubleshooting purposes.
	 */
	protected void logParseActivity(CsvEntityType type, int lineNbr)
	{
		// Ignore the header line number for logging purposes.
		int dataLineNbr = lineNbr - 1;
		if (dataLineNbr == 1 || dataLineNbr % 100 == 0)
			log.info(type + ".csv - parsing input line " + dataLineNbr + " on " + new Date());
	}
}
