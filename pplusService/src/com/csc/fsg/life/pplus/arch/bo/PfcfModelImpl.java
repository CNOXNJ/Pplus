package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PFCF table.
**/
public class PfcfModelImpl 
	extends BaseBusinessObject
	implements PfcfModel
{

	private String companyCd;
	private String freqCd;
	private String freqCategory;
	private String freqValue;
	private Integer freqDayRange;
	private Integer electedDt1;
	private Integer electedDt2;
	private Integer electedDt3;
	private Integer electedDt4;
	private Integer electedDt5;
	private Date nextPayDtR;
	private Integer useCounter;
	private String thisMakes50Byte;
	private Timestamp timeStamp;

	/**
	   Creates a new PfcfModelImpl object.
	**/
	public PfcfModelImpl()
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
	   Creates a new PfcfModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PfcfModelImpl(PfcfModel model)
	{
		companyCd = model.getCompanyCd();
		freqCd = model.getFreqCd();
		freqCategory = model.getFreqCategory();
		freqValue = model.getFreqValue();
		freqDayRange = model.getFreqDayRange();
		electedDt1 = model.getElectedDt1();
		electedDt2 = model.getElectedDt2();
		electedDt3 = model.getElectedDt3();
		electedDt4 = model.getElectedDt4();
		electedDt5 = model.getElectedDt5();
		nextPayDtR = model.getNextPayDtR();
		useCounter = model.getUseCounter();
		thisMakes50Byte = model.getThisMakes50Byte();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the companyCd property.
	 *	@param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value)
	{
		this.companyCd = value;
	}

	/**
	 *  Returns the current value of the companyCd property.
#renderdoc(pcolumnName: COMPANY_CD columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: companyCd modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	public String getCompanyCd()
	{
		return this.companyCd;
	}	
	
	/**
	 *  Sets a new value to the freqCd property.
	 *	@param value New value for freqCd property.
	 *  @see #getFreqCd
	 */
	public void setFreqCd(String value)
	{
		this.freqCd = value;
	}

	/**
	 *  Returns the current value of the freqCd property.
#renderdoc(pcolumnName: FREQ_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: freqCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the freqCd property.
	 *  @see #setFreqCd
	 */
	public String getFreqCd()
	{
		return this.freqCd;
	}	
	
	/**
	 *  Sets a new value to the freqCategory property.
	 *	@param value New value for freqCategory property.
	 *  @see #getFreqCategory
	 */
	public void setFreqCategory(String value)
	{
		this.freqCategory = value;
	}

	/**
	 *  Returns the current value of the freqCategory property.
#renderdoc(pcolumnName: FREQ_CATEGORY columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: freqCategory modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the freqCategory property.
	 *  @see #setFreqCategory
	 */
	public String getFreqCategory()
	{
		return this.freqCategory;
	}	
	
	/**
	 *  Sets a new value to the freqValue property.
	 *	@param value New value for freqValue property.
	 *  @see #getFreqValue
	 */
	public void setFreqValue(String value)
	{
		this.freqValue = value;
	}

	/**
	 *  Returns the current value of the freqValue property.
#renderdoc(pcolumnName: FREQ_VALUE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: freqValue modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the freqValue property.
	 *  @see #setFreqValue
	 */
	public String getFreqValue()
	{
		return this.freqValue;
	}	
	
	/**
	 *  Sets a new value to the freqDayRange property.
	 *	@param value New value for freqDayRange property.
	 *  @see #getFreqDayRange
	 */
	public void setFreqDayRange(Integer value)
	{
		this.freqDayRange = value;
	}

	/**
	 *  Returns the current value of the freqDayRange property.
#renderdoc(pcolumnName: FREQ_DAY_RANGE columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: freqDayRange modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the freqDayRange property.
	 *  @see #setFreqDayRange
	 */
	public Integer getFreqDayRange()
	{
		return this.freqDayRange;
	}	
	
	/**
	 *  Sets a new value to the electedDt1 property.
	 *	@param value New value for electedDt1 property.
	 *  @see #getElectedDt1
	 */
	public void setElectedDt1(Integer value)
	{
		this.electedDt1 = value;
	}

	/**
	 *  Returns the current value of the electedDt1 property.
#renderdoc(pcolumnName: ELECTED_DT_1 columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: electedDt1 modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the electedDt1 property.
	 *  @see #setElectedDt1
	 */
	public Integer getElectedDt1()
	{
		return this.electedDt1;
	}	
	
	/**
	 *  Sets a new value to the electedDt2 property.
	 *	@param value New value for electedDt2 property.
	 *  @see #getElectedDt2
	 */
	public void setElectedDt2(Integer value)
	{
		this.electedDt2 = value;
	}

	/**
	 *  Returns the current value of the electedDt2 property.
#renderdoc(pcolumnName: ELECTED_DT_2 columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: electedDt2 modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the electedDt2 property.
	 *  @see #setElectedDt2
	 */
	public Integer getElectedDt2()
	{
		return this.electedDt2;
	}	
	
	/**
	 *  Sets a new value to the electedDt3 property.
	 *	@param value New value for electedDt3 property.
	 *  @see #getElectedDt3
	 */
	public void setElectedDt3(Integer value)
	{
		this.electedDt3 = value;
	}

	/**
	 *  Returns the current value of the electedDt3 property.
#renderdoc(pcolumnName: ELECTED_DT_3 columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: electedDt3 modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the electedDt3 property.
	 *  @see #setElectedDt3
	 */
	public Integer getElectedDt3()
	{
		return this.electedDt3;
	}	
	
	/**
	 *  Sets a new value to the electedDt4 property.
	 *	@param value New value for electedDt4 property.
	 *  @see #getElectedDt4
	 */
	public void setElectedDt4(Integer value)
	{
		this.electedDt4 = value;
	}

	/**
	 *  Returns the current value of the electedDt4 property.
#renderdoc(pcolumnName: ELECTED_DT_4 columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: electedDt4 modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the electedDt4 property.
	 *  @see #setElectedDt4
	 */
	public Integer getElectedDt4()
	{
		return this.electedDt4;
	}	
	
	/**
	 *  Sets a new value to the electedDt5 property.
	 *	@param value New value for electedDt5 property.
	 *  @see #getElectedDt5
	 */
	public void setElectedDt5(Integer value)
	{
		this.electedDt5 = value;
	}

	/**
	 *  Returns the current value of the electedDt5 property.
#renderdoc(pcolumnName: ELECTED_DT_5 columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: electedDt5 modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the electedDt5 property.
	 *  @see #setElectedDt5
	 */
	public Integer getElectedDt5()
	{
		return this.electedDt5;
	}	
	
	/**
	 *  Sets a new value to the nextPayDtR property.
	 *	@param value New value for nextPayDtR property.
	 *  @see #getNextPayDtR
	 */
	public void setNextPayDtR(Date value)
	{
		this.nextPayDtR = value;
	}

	/**
	 *  Returns the current value of the nextPayDtR property.
#renderdoc(pcolumnName: NEXT_PAY_DT_R columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nextPayDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nextPayDtR property.
	 *  @see #setNextPayDtR
	 */
	public Date getNextPayDtR()
	{
		return this.nextPayDtR;
	}	
	
	/**
	 *  Sets a new value to the useCounter property.
	 *	@param value New value for useCounter property.
	 *  @see #getUseCounter
	 */
	public void setUseCounter(Integer value)
	{
		this.useCounter = value;
	}

	/**
	 *  Returns the current value of the useCounter property.
#renderdoc(pcolumnName: USE_COUNTER columnType: SMALLINT precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: useCounter modelColumnType: Integer modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the useCounter property.
	 *  @see #setUseCounter
	 */
	public Integer getUseCounter()
	{
		return this.useCounter;
	}	
	
	/**
	 *  Sets a new value to the thisMakes50Byte property.
	 *	@param value New value for thisMakes50Byte property.
	 *  @see #getThisMakes50Byte
	 */
	public void setThisMakes50Byte(String value)
	{
		this.thisMakes50Byte = value;
	}

	/**
	 *  Returns the current value of the thisMakes50Byte property.
#renderdoc(pcolumnName: THIS_MAKES_50_BYTE columnType: CHAR precision: 20 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: thisMakes50Byte modelColumnType: String modelColumnSize: 20 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the thisMakes50Byte property.
	 *  @see #setThisMakes50Byte
	 */
	public String getThisMakes50Byte()
	{
		return this.thisMakes50Byte;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc(pcolumnName: TIME_STAMP columnType: TIMESTAMP precision: 26 scale: 6 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: timeStamp modelColumnType: Timestamp modelColumnSize: 26 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCd: ");
        buf.append(companyCd);
		buf.append("\nfreqCd: ");
        buf.append(freqCd);
		buf.append("\nfreqCategory: ");
        buf.append(freqCategory);
		buf.append("\nfreqValue: ");
        buf.append(freqValue);
		buf.append("\nfreqDayRange: ");
        buf.append(freqDayRange);
		buf.append("\nelectedDt1: ");
        buf.append(electedDt1);
		buf.append("\nelectedDt2: ");
        buf.append(electedDt2);
		buf.append("\nelectedDt3: ");
        buf.append(electedDt3);
		buf.append("\nelectedDt4: ");
        buf.append(electedDt4);
		buf.append("\nelectedDt5: ");
        buf.append(electedDt5);
		buf.append("\nnextPayDtR: ");
        buf.append(nextPayDtR);
		buf.append("\nuseCounter: ");
        buf.append(useCounter);
		buf.append("\nthisMakes50Byte: ");
        buf.append(thisMakes50Byte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
