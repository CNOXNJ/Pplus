package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.pplus.producer.bo.NotepadNotepadData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerNotepadCustomBackingBean extends
		ProducerNotepadBackingBean {
	
	private String cpyCode;
	private String agentId;
	
	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerNotepadCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerNotepadCustom");
	}
	
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(!isInitialized())
			super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		cpyCode = producer.getCompanyCode();
		agentId = DAOUtils.getJustifiedString(producer.getProducerId().trim().toUpperCase(), 6);
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();
	}
	
	public String fetchNotepads() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			//Notepad Inquiry 
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(agentId);
			
			notepadMain = (NotepadMain)((OfficeNotepadService)getService("officeNotepadService")).inquireNotepads(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
//			e.printStackTrace();
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(notepadMain==null){
				notepadMain = (NotepadMain)getBean("notepadMain");
				notepadMain.init(getUserContext());
			}
			if(notepad==null){
				notepad = (Notepad)getBean("notepad");
				notepad.init(getUserContext());
			}
		}
		return "success";
	}
	
	public String fetchNotepad(NotepadMainNotepadArea notepadArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setNoteType(notepadArea.getNoteType());
			
			notepad = (Notepad)((OfficeNotepadService)getService("officeNotepadService")).inquireNotepad(param, inquiryRequest);
						
			setOperation("UPDATE");
			
			getText();
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}

		return "success";
	}

	public void notepadMainNotepadAreaSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getNotepadMainNotepadAreaSelectedObject() != null)
			fetchNotepad(getNotepadMainNotepadAreaSelectedObject());

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"NOTES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws BusinessObjectException{
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		notepad.setChangedDate(new Date(System.currentTimeMillis()));
		notepad.setChangedOperid(getUserContext().getUserId());

		if(getNotepadMainNotepadAreaSelectedObject()!=null){ 		//update
			result = update();
		}else{														//add
			notepad.setOriginalDate(new Date(System.currentTimeMillis()));
			notepad.setOriginalOperid(getUserContext().getUserId());
			notepad.setCompanyCode(cpyCode);
			notepad.setAgentId(agentId);
			result = add();
		}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		
		return result;
	}

	private String validate() throws BusinessObjectException {

		if(getNotepad().getNoteType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadNoteType",errorUtil.getMessage("no_note_type"));
		
		if(getNotepadData()==null || getNotepadData().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("no_note_desc"));
		else if(getNotepadData().contains("^") || getNotepadData().contains("~"))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("invalid_note_desc"));
// SHK 07/02/2014 143760 Start
		int remaining = 19000 - notepadData.trim().length();
		if (remaining < 0) {
			FacesUtils.addErrorMessage("Note limit reached.");
		} else if (remaining < 100) {
			FacesUtils.addInfoMessage("Warning: Note limit approaching in " + remaining + " characters.");
		}
// SHK 07/02/2014 143760 End
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
			setText();
		return "success";
	}

	private void setText() throws BusinessObjectException {
		
		notepad.getNotepadNotepadData().clear();
		if(notepadData.length()>(950*20))
			notepadData = notepadData.substring(0, 950*20);
		for (int i = 0;i < notepadData.length();  i += 950) {
			NotepadNotepadData page = notepad.createNotepadNotepadData();
			page.setTextArea(notepadData.substring(i,Math.min(i+950,notepadData.length())));
			page.setPageNumber(new Long(notepad.getNotepadNotepadData().size() + 1));
			notepad.getNotepadNotepadData().add(page);
		}
		notepad.setNotepadLastPage(new Long(notepad.getNotepadNotepadData().size()));
	}
	
	private void getText() throws BusinessObjectException {
		List<NotepadNotepadData> note = notepad.getNotepadNotepadData();
		
		Iterator<NotepadNotepadData> iter = note.iterator();
		setNotepadData("");
		while (iter.hasNext()) {
			NotepadNotepadData page = iter.next();
			notepadData += page.getTextArea();
		}
// SHK 07/02/2014 143760 Start
		int remaining = 19000 - notepadData.trim().length();
		if (remaining < 0) {
			FacesUtils.addErrorMessage("Note limit reached.");
		} else if (remaining < 100) {
			FacesUtils.addInfoMessage("Warning: Note limit approaching in " + remaining + " characters.");
		}
// SHK 07/02/2014 143760 End
	}

	public String processAdd() throws BusinessObjectException{
		notepad = (Notepad)getBean("notepad");
		notepad.init(getUserContext());
		getNotepad().setNoteType("");
		setNotepadData(null);
		setOperation("ADD");
// SHK
		setNotepadMainNotepadAreaSelectedRows("");
// SHK
		return "NOTES";
	}

	public String processDelete() throws BusinessObjectException{
		fetchNotepad(getNotepadMainNotepadAreaSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		return result;
	}

	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			((OfficeNotepadService)getService("officeNotepadService")).add(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			((OfficeNotepadService)getService("officeNotepadService")).update(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			((OfficeNotepadService)getService("officeNotepadService")).delete(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		return "NOTES";
	}
}
