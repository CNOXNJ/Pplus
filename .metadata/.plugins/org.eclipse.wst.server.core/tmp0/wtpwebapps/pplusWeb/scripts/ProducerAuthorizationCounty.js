/**
 *  Modification ENH905B
 */
function initCustom()
{	
	if(getById("operation").value =="INQUIRY")
	{
		disableLicFields(true,true,true,true,true,true,true,true,true);;
		disableButtons(true, true, true);
	}
	if(getById("operation").value =="ADD")
	{
		disableLicFields(false,false,false,false,false,false,false,false,false);
		disableButtons(false,true,false);
	}
	if(getById("operation").value =="UPDATE")
	{
		disableLicFields(true,true,true,false,true,true,false,false,false);
		disableButtons(false,false,true);
	}
	
}

function disableButtons(cancel, del, sub){
	
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function disableLicFields(stateCode,statutoryCompanyCode,appointmentType,countyStatus,countyEffDate,county,termDate,termReason,comments)
{
	disableField("producerCountyAppointmentSegmentStateCode", stateCode);
	disableField("producerCountyAppointmentSegmentStatutoryCompanyCode", statutoryCompanyCode);
	disableField("producerCountyAppointmentSegmentAppointmentType", appointmentType);
	disableField("producerCountyAppointmentSegmentCountyStatus", countyStatus);
	disableField("producerCountyAppointmentSegmentCountyEffDate", countyEffDate);
	disableField("producerCountyAppointmentSegmentCountyCode", county);
	disableField("producerCountyAppointmentSegmentCountyTermDate", termDate);
	disableField("producerCountyAppointmentSegmentCountyTermReasonCode", termReason);
	disableField("producerCountyAppointmentSegmentUserArea", comments);
}


function onAdd()
{	
	if(getById("operation").value =="UPDATE")
	{
		if(document.getElementById("CountyIndex_SelectedRows")!=null)
			{
				var answer=confirm("Do you want to cancel your changes");
				if(answer)
					getById("confirm").value ="yes"
				else
					getById("confirm").value ="no"
			}
	}
	
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		
		disableButtons(false, false, false);
	}
}
