package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the REG table.
**/
public class RegModelImpl 
	extends BaseBusinessObject
	implements RegModel
{

	private String recordKey;
	private String fileMaintTrxCd;
	private Date logDtR;
	private Integer logTime;
	private String imageInd;
	private String originatorCd;
	private String termId;
	private String operId;
	private String syncFileInd;
	private String recordArea;

	/**
	   Creates a new RegModelImpl object.
	**/
	public RegModelImpl()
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
	   Creates a new RegModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public RegModelImpl(RegModel model)
	{
		recordKey = model.getRecordKey();
		fileMaintTrxCd = model.getFileMaintTrxCd();
		logDtR = model.getLogDtR();
		logTime = model.getLogTime();
		imageInd = model.getImageInd();
		originatorCd = model.getOriginatorCd();
		termId = model.getTermId();
		operId = model.getOperId();
		syncFileInd = model.getSyncFileInd();
		recordArea = model.getRecordArea();
	}

	/**
	 *  Sets a new value to the recordKey property.
	 *	@param value New value for recordKey property.
	 *  @see #getRecordKey
	 */
	public void setRecordKey(String value)
	{
		this.recordKey = value;
	}

	/**
	 *  Returns the current value of the recordKey property.
#renderdoc(pcolumnName: RECORD_KEY columnType: CHAR precision: 100 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: recordKey modelColumnType: String modelColumnSize: 100 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the recordKey property.
	 *  @see #setRecordKey
	 */
	public String getRecordKey()
	{
		return this.recordKey;
	}	
	
	/**
	 *  Sets a new value to the fileMaintTrxCd property.
	 *	@param value New value for fileMaintTrxCd property.
	 *  @see #getFileMaintTrxCd
	 */
	public void setFileMaintTrxCd(String value)
	{
		this.fileMaintTrxCd = value;
	}

	/**
	 *  Returns the current value of the fileMaintTrxCd property.
#renderdoc(pcolumnName: FILE_MAINT_TRX_CD columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: fileMaintTrxCd modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the fileMaintTrxCd property.
	 *  @see #setFileMaintTrxCd
	 */
	public String getFileMaintTrxCd()
	{
		return this.fileMaintTrxCd;
	}	
	
	/**
	 *  Sets a new value to the logDtR property.
	 *	@param value New value for logDtR property.
	 *  @see #getLogDtR
	 */
	public void setLogDtR(Date value)
	{
		this.logDtR = value;
	}

	/**
	 *  Returns the current value of the logDtR property.
#renderdoc(pcolumnName: LOG_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: logDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the logDtR property.
	 *  @see #setLogDtR
	 */
	public Date getLogDtR()
	{
		return this.logDtR;
	}	
	
	/**
	 *  Sets a new value to the logTime property.
	 *	@param value New value for logTime property.
	 *  @see #getLogTime
	 */
	public void setLogTime(Integer value)
	{
		this.logTime = value;
	}

	/**
	 *  Returns the current value of the logTime property.
#renderdoc(pcolumnName: LOG_TIME columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: logTime modelColumnType: Integer modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the logTime property.
	 *  @see #setLogTime
	 */
	public Integer getLogTime()
	{
		return this.logTime;
	}	
	
	/**
	 *  Sets a new value to the imageInd property.
	 *	@param value New value for imageInd property.
	 *  @see #getImageInd
	 */
	public void setImageInd(String value)
	{
		this.imageInd = value;
	}

	/**
	 *  Returns the current value of the imageInd property.
#renderdoc(pcolumnName: IMAGE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: imageInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the imageInd property.
	 *  @see #setImageInd
	 */
	public String getImageInd()
	{
		return this.imageInd;
	}	
	
	/**
	 *  Sets a new value to the originatorCd property.
	 *	@param value New value for originatorCd property.
	 *  @see #getOriginatorCd
	 */
	public void setOriginatorCd(String value)
	{
		this.originatorCd = value;
	}

	/**
	 *  Returns the current value of the originatorCd property.
#renderdoc(pcolumnName: ORIGINATOR_CD columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: originatorCd modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	public String getOriginatorCd()
	{
		return this.originatorCd;
	}	
	
	/**
	 *  Sets a new value to the termId property.
	 *	@param value New value for termId property.
	 *  @see #getTermId
	 */
	public void setTermId(String value)
	{
		this.termId = value;
	}

	/**
	 *  Returns the current value of the termId property.
#renderdoc(pcolumnName: TERM_ID columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: termId modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the termId property.
	 *  @see #setTermId
	 */
	public String getTermId()
	{
		return this.termId;
	}	
	
	/**
	 *  Sets a new value to the operId property.
	 *	@param value New value for operId property.
	 *  @see #getOperId
	 */
	public void setOperId(String value)
	{
		this.operId = value;
	}

	/**
	 *  Returns the current value of the operId property.
#renderdoc(pcolumnName: OPER_ID columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: operId modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the operId property.
	 *  @see #setOperId
	 */
	public String getOperId()
	{
		return this.operId;
	}	
	
	/**
	 *  Sets a new value to the syncFileInd property.
	 *	@param value New value for syncFileInd property.
	 *  @see #getSyncFileInd
	 */
	public void setSyncFileInd(String value)
	{
		this.syncFileInd = value;
	}

	/**
	 *  Returns the current value of the syncFileInd property.
#renderdoc(pcolumnName: SYNC_FILE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: syncFileInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the syncFileInd property.
	 *  @see #setSyncFileInd
	 */
	public String getSyncFileInd()
	{
		return this.syncFileInd;
	}	
	
	/**
	 *  Sets a new value to the recordArea property.
	 *	@param value New value for recordArea property.
	 *  @see #getRecordArea
	 */
	public void setRecordArea(String value)
	{
		this.recordArea = value;
	}

	/**
	 *  Returns the current value of the recordArea property.
#renderdoc(pcolumnName: RECORD_AREA columnType: VARCHAR precision: 5400 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: recordArea modelColumnType: String modelColumnSize: 5400 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the recordArea property.
	 *  @see #setRecordArea
	 */
	public String getRecordArea()
	{
		return this.recordArea;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nrecordKey: ");
        buf.append(recordKey);
		buf.append("\nfileMaintTrxCd: ");
        buf.append(fileMaintTrxCd);
		buf.append("\nlogDtR: ");
        buf.append(logDtR);
		buf.append("\nlogTime: ");
        buf.append(logTime);
		buf.append("\nimageInd: ");
        buf.append(imageInd);
		buf.append("\noriginatorCd: ");
        buf.append(originatorCd);
		buf.append("\ntermId: ");
        buf.append(termId);
		buf.append("\noperId: ");
        buf.append(operId);
		buf.append("\nsyncFileInd: ");
        buf.append(syncFileInd);
		buf.append("\nrecordArea: ");
        buf.append(recordArea);
        return buf.toString();
    }
    
}
