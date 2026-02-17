package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.producer.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvAgentAddress
	extends CsvEntity
{
	private static final long serialVersionUID = -2392348234346897197L;

	private transient AddressDetailCopyObject address = null;
	private static final Collection<String> exemptProperties = Arrays.asList("addressLine1", "cityCode", "stateCode", "zipPostalCode", "countryCode");

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentAddress(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ADDR, lineNbr);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which provides access to the framework-provided managed
	 *        bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		address = (AddressDetailCopyObject) beanFactory.getManagedBean("addressDetail");
		address.init(userContext);
		address.setLastChgOperator(userContext.getUserId8());
		address.setLastChgDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(address, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "physicalRefer", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		StringBuffer buf = new StringBuffer(values.getNextValue());
		while (buf.length() < 5)
			buf.append(' ');
		buf.append(values.getNextValue());
		setPropertyValue(address, "zipPostalCode", buf.toString(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(address, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String referAddressId = values.getNextValue();
		int referAddressIdColumnNo = values.getLatest1BasedColumn();
		
		String referRecordType = values.getNextValue();
		int referRecordTypeColumnNo = values.getLatest1BasedColumn();
		
		if(referRecordType.equalsIgnoreCase("01") || referRecordType.equalsIgnoreCase("1")){
			if(referAddressId.length()<=10)
				referAddressId=DAOUtils.getJustifiedString(referAddressId, 10);
		}else if(referRecordType.equalsIgnoreCase("02")|| referRecordType.equalsIgnoreCase("2")){
			if(referAddressId.length()<=6)
				referAddressId=DAOUtils.getJustifiedString(referAddressId, 10);
			else
				referAddressId = "referAddressId"+referAddressId;
		}
		
		setPropertyValue(address, "referAddressId", referAddressId, lineNbr, referAddressIdColumnNo);
		setPropertyValue(address, "referRecordType", referRecordType, lineNbr, referRecordTypeColumnNo);
		setPropertyValue(address, "referAddressType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		address.setRecordType(1L);
// SHK
		setPropertyValue(address, "doNotMail", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
// SHK
		checkAllRequiredValues(address);
	}

	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		address.setEffectiveDate(new Date());
	}

	/**
	 * This method, is used to override the edit for value of a required field.
	 * Such override can be useful if a field is marked as required, but only in
	 * a specific context of other values held by the copy object.<br>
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
	@Override
	protected boolean isExemptFromBeingRequired(String propertyName)
	{
		// For referential addresses, the physical address information is not
		// required.
		if (address.getPhysicalRefer().equals("R"))
			if (exemptProperties.contains(propertyName))
				return true;

		return super.isExemptFromBeingRequired(propertyName);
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
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return ADDR;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject()
	{
		return address;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0260", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (address != null)
			return address.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
