package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the ACRS1 table.
**/
public class Acrs1ModelImpl 
	extends BaseBusinessObject
	implements Acrs1Model
{

	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date terminationDte;
	private Integer sequenceNumber;
	private String coveragePlanCode;
	private String productCode;
	private Double commRateOride;
	private String tblEntOride;
	private String overrideIndicator;

	/**
	   Creates a new Acrs1ModelImpl object.
	**/
	public Acrs1ModelImpl()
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
	   Creates a new Acrs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Acrs1ModelImpl(Acrs1Model model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		terminationDte = model.getTerminationDte();
		sequenceNumber = model.getSequenceNumber();
		coveragePlanCode = model.getCoveragePlanCode();
		productCode = model.getProductCode();
		commRateOride = model.getCommRateOride();
		tblEntOride = model.getTblEntOride();
		overrideIndicator = model.getOverrideIndicator();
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
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
#renderdoc(pcolumnName: AGENT_PROFILE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentProfile modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
#renderdoc(pcolumnName: TERMINATION_DTE columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: terminationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the sequenceNumber property.
	 *	@param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value)
	{
		this.sequenceNumber = value;
	}

	/**
	 *  Returns the current value of the sequenceNumber property.
#renderdoc(pcolumnName: SEQUENCE_NUMBER columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sequenceNumber modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	public Integer getSequenceNumber()
	{
		return this.sequenceNumber;
	}	
	
	/**
	 *  Sets a new value to the coveragePlanCode property.
	 *	@param value New value for coveragePlanCode property.
	 *  @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value)
	{
		this.coveragePlanCode = value;
	}

	/**
	 *  Returns the current value of the coveragePlanCode property.
#renderdoc(pcolumnName: COVERAGE_PLAN_CODE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: coveragePlanCode modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the coveragePlanCode property.
	 *  @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return this.coveragePlanCode;
	}	
	
	/**
	 *  Sets a new value to the productCode property.
	 *	@param value New value for productCode property.
	 *  @see #getProductCode
	 */
	public void setProductCode(String value)
	{
		this.productCode = value;
	}

	/**
	 *  Returns the current value of the productCode property.
#renderdoc(pcolumnName: PRODUCT_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: productCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productCode property.
	 *  @see #setProductCode
	 */
	public String getProductCode()
	{
		return this.productCode;
	}	
	
	/**
	 *  Sets a new value to the commRateOride property.
	 *	@param value New value for commRateOride property.
	 *  @see #getCommRateOride
	 */
	public void setCommRateOride(Double value)
	{
		this.commRateOride = value;
	}

	/**
	 *  Returns the current value of the commRateOride property.
#renderdoc(pcolumnName: COMM_RATE_ORIDE columnType: DECIMAL precision: 5 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commRateOride modelColumnType: Double modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commRateOride property.
	 *  @see #setCommRateOride
	 */
	public Double getCommRateOride()
	{
		return this.commRateOride;
	}	
	
	/**
	 *  Sets a new value to the tblEntOride property.
	 *	@param value New value for tblEntOride property.
	 *  @see #getTblEntOride
	 */
	public void setTblEntOride(String value)
	{
		this.tblEntOride = value;
	}

	/**
	 *  Returns the current value of the tblEntOride property.
#renderdoc(pcolumnName: TBL_ENT_ORIDE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: tblEntOride modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the tblEntOride property.
	 *  @see #setTblEntOride
	 */
	public String getTblEntOride()
	{
		return this.tblEntOride;
	}	
	
	/**
	 *  Sets a new value to the overrideIndicator property.
	 *	@param value New value for overrideIndicator property.
	 *  @see #getOverrideIndicator
	 */
	public void setOverrideIndicator(String value)
	{
		this.overrideIndicator = value;
	}

	/**
	 *  Returns the current value of the overrideIndicator property.
#renderdoc(pcolumnName: OVERRIDE_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: overrideIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the overrideIndicator property.
	 *  @see #setOverrideIndicator
	 */
	public String getOverrideIndicator()
	{
		return this.overrideIndicator;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\ncoveragePlanCode: ");
        buf.append(coveragePlanCode);
		buf.append("\nproductCode: ");
        buf.append(productCode);
		buf.append("\ncommRateOride: ");
        buf.append(commRateOride);
		buf.append("\ntblEntOride: ");
        buf.append(tblEntOride);
		buf.append("\noverrideIndicator: ");
        buf.append(overrideIndicator);
        return buf.toString();
    }
}
