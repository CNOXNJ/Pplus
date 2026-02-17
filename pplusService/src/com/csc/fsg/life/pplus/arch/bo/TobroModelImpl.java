package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the TOBRO table.
**/
public class TobroModelImpl 
	extends BaseBusinessObject
	implements TobroModel
{

	private String companyCode;
	private String errorCode;
	private String userArea;
	private String severityCode;
	private String statusIndicator;
	private String errorMessage;

	/**
	   Creates a new TobroModelImpl object.
	**/
	public TobroModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new TobroModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobroModelImpl(TobroModel model)
	{
		companyCode = model.getCompanyCode();
		errorCode = model.getErrorCode();
		userArea = model.getUserArea();
		severityCode = model.getSeverityCode();
		statusIndicator = model.getStatusIndicator();
		errorMessage = model.getErrorMessage();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: companyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the errorCode property.
	 *	@param value New value for errorCode property.
	 *  @see #getErrorCode
	 */
	public void setErrorCode(String value)
	{
		this.errorCode = value;
	}

	/**
	 *  Returns the current value of the errorCode property.
#renderdoc(pcolumnName: ERROR_CODE columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: errorCode modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the errorCode property.
	 *  @see #setErrorCode
	 */
	public String getErrorCode()
	{
		return this.errorCode;
	}	
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc(pcolumnName: USER_AREA columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: userArea modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
	}	
	
	/**
	 *  Sets a new value to the severityCode property.
	 *	@param value New value for severityCode property.
	 *  @see #getSeverityCode
	 */
	public void setSeverityCode(String value)
	{
		this.severityCode = value;
	}

	/**
	 *  Returns the current value of the severityCode property.
#renderdoc(pcolumnName: SEVERITY_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: severityCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the severityCode property.
	 *  @see #setSeverityCode
	 */
	public String getSeverityCode()
	{
		return this.severityCode;
	}	
	
	/**
	 *  Sets a new value to the statusIndicator property.
	 *	@param value New value for statusIndicator property.
	 *  @see #getStatusIndicator
	 */
	public void setStatusIndicator(String value)
	{
		this.statusIndicator = value;
	}

	/**
	 *  Returns the current value of the statusIndicator property.
#renderdoc(pcolumnName: STATUS_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statusIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statusIndicator property.
	 *  @see #setStatusIndicator
	 */
	public String getStatusIndicator()
	{
		return this.statusIndicator;
	}	
	
	/**
	 *  Sets a new value to the errorMessage property.
	 *	@param value New value for errorMessage property.
	 *  @see #getErrorMessage
	 */
	public void setErrorMessage(String value)
	{
		this.errorMessage = value;
	}

	/**
	 *  Returns the current value of the errorMessage property.
#renderdoc(pcolumnName: ERROR_MESSAGE columnType: CHAR precision: 32 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: errorMessage modelColumnType: String modelColumnSize: 32 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the errorMessage property.
	 *  @see #setErrorMessage
	 */
	public String getErrorMessage()
	{
		return this.errorMessage;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nerrorCode: ");
        buf.append(errorCode);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\nseverityCode: ");
        buf.append(severityCode);
		buf.append("\nstatusIndicator: ");
        buf.append(statusIndicator);
		buf.append("\nerrorMessage: ");
        buf.append(errorMessage);
        return buf.toString();
    }
}
