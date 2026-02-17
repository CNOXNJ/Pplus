package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the NPAD table.
**/
public class NpadModelImpl 
	extends BaseBusinessObject
	implements NpadModel
{

	private String companyCd;
	private String agencyNum;
	private String agentId;
	private String noteType;
	private Integer pageNum;
	private String originalOperid;
	private Date originalDtR;
	private String changedOperid;
	private Date changedDtR;
	private String notepadData;
	private Integer notepadLastPage;
	private Timestamp timeStamp;

	/**
	   Creates a new NpadModelImpl object.
	**/
	public NpadModelImpl()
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
	   Creates a new NpadModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public NpadModelImpl(NpadModel model)
	{
		companyCd = model.getCompanyCd();
		agencyNum = model.getAgencyNum();
		agentId = model.getAgentId();
		noteType = model.getNoteType();
		pageNum = model.getPageNum();
		originalOperid = model.getOriginalOperid();
		originalDtR = model.getOriginalDtR();
		changedOperid = model.getChangedOperid();
		changedDtR = model.getChangedDtR();
		notepadData = model.getNotepadData();
		notepadLastPage = model.getNotepadLastPage();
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
#renderdoc(pcolumnName: COMPANY_CD columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: companyCd modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	public String getCompanyCd()
	{
		return this.companyCd;
	}	
	
	/**
	 *  Sets a new value to the agencyNum property.
	 *	@param value New value for agencyNum property.
	 *  @see #getAgencyNum
	 */
	public void setAgencyNum(String value)
	{
		this.agencyNum = value;
	}

	/**
	 *  Returns the current value of the agencyNum property.
#renderdoc(pcolumnName: AGENCY_NUM columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyNum modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyNum property.
	 *  @see #setAgencyNum
	 */
	public String getAgencyNum()
	{
		return this.agencyNum;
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
	 *  Sets a new value to the noteType property.
	 *	@param value New value for noteType property.
	 *  @see #getNoteType
	 */
	public void setNoteType(String value)
	{
		this.noteType = value;
	}

	/**
	 *  Returns the current value of the noteType property.
#renderdoc(pcolumnName: NOTE_TYPE columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: noteType modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the noteType property.
	 *  @see #setNoteType
	 */
	public String getNoteType()
	{
		return this.noteType;
	}	
	
	/**
	 *  Sets a new value to the pageNum property.
	 *	@param value New value for pageNum property.
	 *  @see #getPageNum
	 */
	public void setPageNum(Integer value)
	{
		this.pageNum = value;
	}

	/**
	 *  Returns the current value of the pageNum property.
#renderdoc(pcolumnName: PAGE_NUM columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: pageNum modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the pageNum property.
	 *  @see #setPageNum
	 */
	public Integer getPageNum()
	{
		return this.pageNum;
	}	
	
	/**
	 *  Sets a new value to the originalOperid property.
	 *	@param value New value for originalOperid property.
	 *  @see #getOriginalOperid
	 */
	public void setOriginalOperid(String value)
	{
		this.originalOperid = value;
	}

	/**
	 *  Returns the current value of the originalOperid property.
#renderdoc(pcolumnName: ORIGINAL_OPERID columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: originalOperid modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the originalOperid property.
	 *  @see #setOriginalOperid
	 */
	public String getOriginalOperid()
	{
		return this.originalOperid;
	}	
	
	/**
	 *  Sets a new value to the originalDtR property.
	 *	@param value New value for originalDtR property.
	 *  @see #getOriginalDtR
	 */
	public void setOriginalDtR(Date value)
	{
		this.originalDtR = value;
	}

	/**
	 *  Returns the current value of the originalDtR property.
#renderdoc(pcolumnName: ORIGINAL_DT_R columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: originalDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the originalDtR property.
	 *  @see #setOriginalDtR
	 */
	public Date getOriginalDtR()
	{
		return this.originalDtR;
	}	
	
	/**
	 *  Sets a new value to the changedOperid property.
	 *	@param value New value for changedOperid property.
	 *  @see #getChangedOperid
	 */
	public void setChangedOperid(String value)
	{
		this.changedOperid = value;
	}

	/**
	 *  Returns the current value of the changedOperid property.
#renderdoc(pcolumnName: CHANGED_OPERID columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: changedOperid modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the changedOperid property.
	 *  @see #setChangedOperid
	 */
	public String getChangedOperid()
	{
		return this.changedOperid;
	}	
	
	/**
	 *  Sets a new value to the changedDtR property.
	 *	@param value New value for changedDtR property.
	 *  @see #getChangedDtR
	 */
	public void setChangedDtR(Date value)
	{
		this.changedDtR = value;
	}

	/**
	 *  Returns the current value of the changedDtR property.
#renderdoc(pcolumnName: CHANGED_DT_R columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: changedDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the changedDtR property.
	 *  @see #setChangedDtR
	 */
	public Date getChangedDtR()
	{
		return this.changedDtR;
	}	
	
	/**
	 *  Sets a new value to the notepadData property.
	 *	@param value New value for notepadData property.
	 *  @see #getNotepadData
	 */
	public void setNotepadData(String value)
	{
		this.notepadData = value;
	}

	/**
	 *  Returns the current value of the notepadData property.
#renderdoc(pcolumnName: NOTEPAD_DATA columnType: VARCHAR precision: 950 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: notepadData modelColumnType: String modelColumnSize: 950 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the notepadData property.
	 *  @see #setNotepadData
	 */
	public String getNotepadData()
	{
		return this.notepadData;
	}	
	
	/**
	 *  Sets a new value to the notepadLastPage property.
	 *	@param value New value for notepadLastPage property.
	 *  @see #getNotepadLastPage
	 */
	public void setNotepadLastPage(Integer value)
	{
		this.notepadLastPage = value;
	}

	/**
	 *  Returns the current value of the notepadLastPage property.
#renderdoc(pcolumnName: NOTEPAD_LAST_PAGE columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: notepadLastPage modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the notepadLastPage property.
	 *  @see #setNotepadLastPage
	 */
	public Integer getNotepadLastPage()
	{
		return this.notepadLastPage;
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
		buf.append("\nagencyNum: ");
        buf.append(agencyNum);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nnoteType: ");
        buf.append(noteType);
		buf.append("\npageNum: ");
        buf.append(pageNum);
		buf.append("\noriginalOperid: ");
        buf.append(originalOperid);
		buf.append("\noriginalDtR: ");
        buf.append(originalDtR);
		buf.append("\nchangedOperid: ");
        buf.append(changedOperid);
		buf.append("\nchangedDtR: ");
        buf.append(changedDtR);
		buf.append("\nnotepadData: ");
        buf.append(notepadData);
		buf.append("\nnotepadLastPage: ");
        buf.append(notepadLastPage);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
