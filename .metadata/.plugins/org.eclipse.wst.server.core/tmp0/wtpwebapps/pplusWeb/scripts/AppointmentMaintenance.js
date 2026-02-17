function initCustom(){
	var P_STATE = document.mainform.operation;
	if(P_STATE == null || P_STATE.value == "" || P_STATE.value == "INQUIRY")
	{
		disableAppointmentFields(true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableStandardButtons(true, true, true);
		getById("addLoa").disabled = true
	}
	if(P_STATE.value == "APPT_ROW_SELECTED")
	{
		//begin ** SPR 46 ** VA ** 7/23/2008 ** Rel 8.02
		//disableStandardButtons(true,false,true);
		disableStandardButtons(true,false,false);
		//end ** SPR 46 ** VA ** 7/23/2008 ** Rel 8.02	
		disableAppointmentFields(true, false, true, true, false, false, true, false, true, false, true, false, false)
		getById("addLoa").disabled = false
	}
	if(P_STATE.value == "APPT_ROW_UNSELECTED")
	{
		disableStandardButtons(true, true, true);
		disableAppointmentFields(true, false, true, true, false, false, true, false, true, true, true, true, false)
		getById("addLoa").disabled = true
	}
	if(P_STATE.value == "ADD")
	{
		disableAppointmentFields(false, false, false, true, false, false, false, false, true, true, true, true, false)
	 	disableStandardButtons(true, true, true);
		getById("addLoa").disabled = false
	}
	lobApptStatus_changed();
		
}

function disableAppointmentFields(var1 , var2 , var3 , var4 , var5 , var6 , var7, var8 , var9 , var10 , var11 , var12 , var13 )
{
	 disableField("AppointmentRecordStateCode", var1);
	 disableField("appointmentRecordApptStatus", var2);
	 disableField("appointmentRecordStatutoryCompanyCode", var3);
	 disableField("appointmentRecordPriorStatus", var4);
	 disableField("appointmentRecordCountryCode", var5);
	 disableField("appointmentRecordApptEffectiveDate", var6);
	 disableField("appointmentRecordAppointmentType", var7);
	 disableField("appointmentRecordApptRenewalDate", var8);
	 disableField("appointmentRecordCorporateAgentId", var9);
	 disableField("appointmentRecordApptTerminationDate", var10);
	 disableField("appointmentRecordCorporateAgentLicenseNo", var11);
	 disableField("appointmentRecordTerminationReason", var12);
	 disableField("appointmentRecordUserArea1", var13);
} 

function onAdd()
{
	//TODO
}

function onAppointmentRecordsPplusApptRecRowSelection(tableRow, isSelected)
{
	if(isSelected)
	{
		//TODO
	}
	else
	{
		//TODO
	}
}

function disableLOAFields(disable)
{
	disableField("appointmentRecordLineOfBusinessLobCode", disable);
	disableField("appointmentRecordLineOfBusinessLobEffectiveDate", disable);
	disableField("appointmentRecordLineOfBusinessLobApptStatus", disable);
}

function onSubmit()
{
	disableAppointmentFields(false, false, false, false, false, false, false, false, false, false, false, false, false)
	disableStandardButtons(false, true, false);
}

function onDelete()
{
   	disableStandardButtons(true, false, false)
	disableAppointmentFields(false, false, false, true, false, false, false, false, true, true, true, true, false) 
}

function onAdd_LOA()
{
	disableAppointmentFields(false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function onUpdate_LOA()
{
	disableAppointmentFields(false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function onDelete_LOA()
{
	disableAppointmentFields(false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function onAppointmentRecordLineOfBusinessRowSelection(tableRow, isSelected)
{ 
	if(isSelected)
	{
		 disableLOAFields(false);
	}
	else
	{
		 disableLOAFields(false);
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}
 
function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
	//Begin ** SPR 88 ** VA ** Rel 8.02 ** 7/24/2008
	if(getById("operation").value == "APPT_ROW_SELECTED"){
			disableStandardButtons(false,false,false);
		}else{
			disableStandardButtons(false,true,false);
		}
	//End ** SPR 88 ** VA ** Rel 8.02 ** 7/24/2008
	}
	
} 

function isAppointmentLOBDetailModalDialogRendered()
	{
		var appointmentLOBDisplayMode = getById("appointmentLOBDisplayMode").value;
		return appointmentLOBDisplayMode == "A" 
		    || appointmentLOBDisplayMode == "U";
	}
	
function prepareAppointmentLOBDetailModalDialogControls()
{
	if (!isRowSelected("AppointmentRecordLineOfBusiness"))
	{
		getById("deleteLoa").disabled = true;
		getById("updateLoa").disabled = true;
	}
	else
	{
		getById("deleteLoa").disabled = false;
		getById("updateLoa").disabled = false;
	}

}

/**
 * A callback method invoked by LOB index table
 * when a row is selected or unselected.
 */
function onAppointmentRecordLineOfBusinessRowSelection()
{
	prepareAppointmentLOBDetailModalDialogControls();
}

/**
 * A callback method invoked by LOB Detail modal dialog when it is closed.
 */
function onAppointmentLOBDetailModalDialogClose()
{
	prepareAppointmentLOBDetailModalDialogControls();
}
		
/**
 * A callback method invoked by LOB Detail modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onAppointmentLOBDetailModalDialogSubmit()
{
} 
function lobApptStatus_changed(){
        if (getById("appointmentRecordLineOfBusinessLobApptStatus") == null)
            return;
        var fieldValue = getById("appointmentRecordLineOfBusinessLobApptStatus").value
        if (fieldValue == "T")
        {
			disableField("appointmentLOBDetailModalDialogModalDialogForm:appointmentRecordLineOfBusinessLobTerminationDate", false);
        }
		else {
			disableField("appointmentLOBDetailModalDialogModalDialogForm:appointmentRecordLineOfBusinessLobTerminationDate", true);
        } 

        if (fieldValue == "T")
        {
			disableField("appointmentRecordLineOfBusinessLobTerminationReason", false);       
		}
		else {
			disableField("appointmentRecordLineOfBusinessLobTerminationReason", true);       
        } 

}

function appointmentRecordAppointmentType_changed()
{

	if(getById("operation").value!="APPT_ROW_SELECTED"){  	
      if (getById("appointmentRecordAppointmentType") == null)
          return;
      var fieldValue = getById("appointmentRecordAppointmentType").value
      if (fieldValue == "F" || 
           fieldValue == "G" || 
           fieldValue == "H" || 
           fieldValue == "I" || 
           fieldValue == "B" || 
           fieldValue == "C")
      {
          if (getById("appointmentRecordCorporateAgentId") != null) {
              getById("appointmentRecordCorporateAgentId").value = '';
          }
      }

      if (fieldValue == "G" || 
           fieldValue == "H" || 
           fieldValue == "I" || 
           fieldValue == "B" || 
           fieldValue == "C")
      {
          if (getById("appointmentRecordCorporateAgentLicenseNo") != null) {
              getById("appointmentRecordCorporateAgentLicenseNo").value = '';
          }
      }

      if (fieldValue == "S")
      {
      	disableField("appointmentRecordCorporateAgentId", false);
      }
	else {
      	disableField("appointmentRecordCorporateAgentId", true);
      } 

      if (fieldValue == "S" || 
           fieldValue == "F")
      {
      	disableField("appointmentRecordCorporateAgentLicenseNo", false);
      }
	else {
      	disableField("appointmentRecordCorporateAgentLicenseNo", true);
      } 
      enableButton();
  }
}