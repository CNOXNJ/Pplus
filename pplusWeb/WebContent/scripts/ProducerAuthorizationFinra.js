/**
 *  Modification ENH905B
 */

function init()
{
	 if(getById("operation").value =="ADD")
	 {
		disableButtons(true,true,false);
		disablefields(false, false,false,true,true,false);
	 }
	 else if(getById("operation").value =="UPDATE")
	 {
			disableButtons(true,false,false);		
			disablefields(true,true,true,false,false,true);
	 }
	 else if(getById("operation").value =="INQUIRY")
	 {
			disablefields(true, true,true,true,true,true);
			disableButtons(true,true,true);
	 }
}

function disableButtons(sub , del, cancel)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancel ;
}

function disablefields(stateCode,seriesCode,effDate,termDate,termReason,licenseNumber)
{
	disableField("producerFinraLicenseSegmentStateCode", stateCode);
	disableField("producerFinraLicenseSegmentFinraSeriesCode", seriesCode);
	disableField("producerFinraLicenseSegmentFinraEffDate", effDate);
	disableField("producerFinraLicenseSegmentFinraTermDate", termDate);
	disableField("producerFinraLicenseSegmentFinraTermReasonCode", termReason);
	disableField("producerFinraLicenseSegmentLicenseNumber", licenseNumber);
	
}

function onAdd()
{	
	if(getById("operation").value =="UPDATE")
	{
		if(document.getElementById("ProducerFinra_SelectedRows")!=null)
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
		
		disableButtons(false, true, false);
	}
}