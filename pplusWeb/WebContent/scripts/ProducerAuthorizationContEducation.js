function init()
{
	getById("add").className = "buttonBig";
	 disablefields(true,true,true,true,true)
	 if(getById("operation").value =="ADD"){
		 disableStandardButtons(false,true,false);
		disablefields(false, false,false,false,false);
	 }else if(getById("operation").value =="UPDATE"){
		 disableStandardButtons(false,false,false);		
// SHK 03/27/2012 126178
		 disablefields(true,true,false,false,false);
// SHK 03/27/2012 126178
	 }else if(getById("operation").value =="INQUIRY"){
		 disablefields(true, true,true,true,true);
		 disableStandardButtons(true,true,true);
		}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disablefields(stateCode,productTraining,courseHours,effDate,termDate)
{
	getById("ProducerContEducationSegmentStateCode").disabled=stateCode;
	getById("ProducerContEducationSegmentProductTraining").disabled=productTraining;
	getById("ProducerContEducationSegmentCourseHours").disabled=courseHours;
	getById("ProducerContEducationSegmentCeuEffectiveDate").disabled=effDate;
	getById("ProducerContEducationSegmentCeuExpirationDate").disabled=termDate;
}

function onSubmit()
{
	 return;
}

function onCancel()
{
	 return;
}

function onDelete()
{
	 return;
}

function onAdd()
{	
	if(getById("operation").value =="UPDATE")
	{
		if(document.getElementById("ProducerEducation_SelectedRows")!=null)
			{
				var answer=confirm("Do you want to cancel your changes");
				if(answer)
					getById("confirm").value ="yes"
				else
					getById("confirm").value ="no"
			}
	}
	
}

