/**
 *  Modification ENH905B
 */
/*
	 * A.Add Appointment and All LOAs 
	 * B.Add Appointment and Specific LOAS
	 * C.Update Appointment Record 
	 * D.Update LOA Record
	 * E.Terminate Appointment
	 * F.Terminate LOA Record 
	 * G.Add LOA Record 
	 * H.Delete Appointment Record
	 * I.Delete LOA Record
	 */

function initCustom()
{
	if(getById("caFcStatus").value=="CA" && getById("submitStatus").value=="yes")
	{
		if(getById("validateStatus").value=="false")
		{
			var answr=confirm("Producer terminated due  to cause");
			if(answr)
			{
				getById("ans").value ="yes";
				document.mainform.submit();
			}
		}
		getById("submitStatus").value="";
	}
	
	
	
	if(getById("operation").value =="INQUIRY")
	{
		disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
		disableButtons(true,true,true) ;
	}
	
	if(getById("operation").value =="UPDATE")
	{	
		disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
	}
	if(getById("action").value=="B"&&getById("loaStatus").value=="true")
		disableButtons(false, true, false);
}
function enableActionfields()
{	
	var row=getById("AppointmentAuthorization_SelectedRows").value;
	var index=getSelectedRowIndex("AppointmentAuthorization");
	
	if(getById("action").value==" " && isRowSelected('AppointmentAuthorization'))
	{
		disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
		disableButtons(true,true,true);
		return;
	}
	
	if (isRowSelected('AppointmentAuthorization')) 
	{
		if(getById("appointmentAuthorizationAppointmentType["+index+"]").innerHTML=="SUBSIDIARY")
		{
			if(getById("action").value=="C"||getById("action").value=="D" ||getById("action").value=="E"
			||getById("action").value=="F"||getById("action").value=="G" ||getById("action").value=="H"
			||getById("action").value=="I")
			disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
			return;
		}
	} 
	if(getById("action").value=="B" &&getById("producerAppointmentLoaSegmentAppointmentType").value=="S")
	{
		disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
		return;
	}
	if(getById("action").value =="A")
	{	
		getById("operation").value =="ADD_ALL_LOA";
		disableFields(false,false,false,true,false,false,true,true,true,false,false,false,true);
		disableButtons(false,true,true);
	}
	if(getById("action").value =="B")
	{
		if(getById("action").value=="B" && getById("loaStatus").value=="true"){
			disableFields(true,true,true,true,true,true,true,true,true,true,true,false,false);
			disableButtons(false, true, false);
		}
		else{
		disableFields(false,false,false,true,true,false,true,true,true,false,true,false,false);
		disableModalFields();
		disableButtons(false,true,false);
		}
	}
	if(getById("action").value =="C")
	{	
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else
		{
// SHK 09/28/2011 121719
			disableFields(true,false,true,true,true,true,true,true,true,false,true,true,true);
// SHK 09/28/2011 121719
			disableButtons(false,true,true);
		}
	}	
	if(getById("action").value =="D")
	{
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else  
		{
// SHK 09/28/2011 121719
			disableFields(true,true,true,true,false,false,true,true,true,true,false,false,true);
// SHK 09/28/2011 121719
			disableButtons(false,true,true);
		}
	}
	if(getById("action").value =="E")
	{
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else 
		{
			disableFields(true,true,true,true,true,true,true,false,false,false,false,false,true);
			disableButtons(false,true,true);
			getById("producerAppointmentLoaSegmentAloaApptStatus").value="T";
		}
	}
	if(getById("action").value =="F")
	{
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else  
		{
			disableFields(true,true,true,true,true,true,true,false,false,true,false,false,true);
			disableButtons(false,true,true);
			getById("producerAppointmentLoaSegmentAloaApptStatus").value="T";
		}
	}
	if(getById("action").value =="G")
	{
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else
		{
			disableFields(true,true,true,false,false,false,true,true,true,true,false,false,true);
			disableButtons(false,true,true);
		}
	}
	if(getById("action").value =="H" || getById("action").value =="I")
	{
		if (!isRowSelected('AppointmentAuthorization')) 
	        alert("Must select a row in order to proceed.");
		else
		{
			disableFields(true,true,true,true,true,true,true,true,true,true,true,true,true);
			disableButtons(false,true,false);
		}
	}
}
// SHK
function disableFields(stateCode,statComp,apptType,loaCode,effDate,apptStatus,corpAgentId,termDate,termReason,apptComment,loaComment,loaRenewalDt,addLoa)
// SHK
{
	disableField("producerAppointmentLoaSegmentStateCode", stateCode);
	disableField("producerAppointmentLoaSegmentStatutoryCompanyCode", statComp);
	disableField("producerAppointmentLoaSegmentAppointmentType", apptType);
	disableField("producerAppointmentLoaSegmentAloaCode", loaCode);
	disableField("producerAppointmentLoaSegmentAloaEffectiveDate", effDate);
	disableField("producerAppointmentLoaSegmentAloaApptStatus", apptStatus);
	disableField("appointmentRecordCorporateAgentId", corpAgentId);
	disableField("mainform:producerAppointmentLoaSegmentAloaTerminationDate", termDate);
	disableField("producerAppointmentLoaSegmentAloaTerminationReason", termReason);
	disableField("appointmentRecordUserArea", apptComment);
	disableField("producerAppointmentLoaSegmentUserArea", loaComment);
// SHK
	disableField("producerAppointmentLoaSegmentLoaRenewalDt", loaRenewalDt);
// SHK
	disableField("add", addLoa);
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function disableModalFields()
{
	disableField("appointmentLOBDetailModalDialogModalDialogForm:terminationDate", true);
	disableField("terminationReason", true);
	
}

function enableButton()
{	if(getById("action").value=="B"&&getById("loaStatus").value=="true")
	disableButtons(false, true, false);
	else if(getById("fieldChangeInd").value == "true"){
		
		disableButtons(false, true, false);
	}
}

function onSubmit()
{	
	getById("submitStatus").value="yes";
	if(getById("action").value =="H" ||getById("action").value =="I")
	{
			var termAnswer=confirm("Are you sure you want to delete this record");
			if(termAnswer)
				getById("confirm").value ="yes";
			else
				getById("confirm").value ="no";
	}
	
	if(getById("terminatedCaFc").value=="yes" && getById("action").value=="D" && getById("producerAppointmentLoaSegmentAloaApptStatus").value=="A")
	{
		var answer=confirm("Producer terminated due to cause");
		if(answer)
			getById("updateCaFc").value ="yes";
		else
			getById("updateCaFc").value ="no";
	}

}
function prepareAppointmentLOBDetailModalDialogControls()
{
	return;
}

function displayAppointmentLOBDetailModalDialog()
{
	return;
}

function isAppointmentLOBDetailModalDialogRendered()
{	
	if(getById("operation").value =="ADD_SPECIFIC_LOA")
	return true;
}

function onAppointmentLOBDetailModalDialogSubmit()
{
	if(getById("action").value=="B"&&getById("loaStatus").value=="true")
		disableButtons(false, true, false);
}

function onAppointmentLOBDetailModalDialogClose()
{
	return true;
}


