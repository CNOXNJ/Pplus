function initCustom()
{   modifyOnClickDeleteEvent();
	
	if(getById("operation").value =="INQUIRY"){
        disableButtons(true,true,true);
        disableGoalFields(true,true,true,true,true,true, true);	
	}
	else if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableGoalFields(false, false, false, false, false, false, false);
	}
	else if(getById("operation").value =="GOAL_ROW_SELECTED"){
		disableButtons(false,false,true);		
		disableGoalFields(true, false, false, true, false, false, false);
	}else if(getById("operation").value =="GOAL_ROW_UNSELECTED"){
		disableButtons(true,true,true);		
		disableGoalFields(true,true,true,true,true,true, true);
	}else if(getById("operationGoal").value =="MaxGoals"){	
		disableGoalFields(true,true,true,true,true,true, true);
		disableButtons(true,true,true);
		getById("cmdAdd").disabled=true;
	}

}

function disableGoalFields( goalTypeDetail,goalAmountDetail,beginDateDetail,targetDateDetail,actualAmountDetail,statusDateDetail,achievementDateDetail)
{
	if(goalTypeDetail==true)
		disableField("producerGoalRecordGoalType",true)
	else
		disableField("producerGoalRecordGoalType",false)
    if (goalAmountDetail==true)
		disableField("producerGoalRecordGoalAmount",true)
	else
		disableField("producerGoalRecordGoalAmount",false)
	if (beginDateDetail==true)
		disableField("producerGoalRecordBeginDate",true)
	else
		disableField("producerGoalRecordBeginDate",false)
	if (actualAmountDetail==true)
		disableField("producerGoalRecordActualAmount",true)
	else
		disableField("producerGoalRecordActualAmount",false)
	if (targetDateDetail==true)
		disableField("producerGoalRecordTargetDate",true)
	else
		disableField("producerGoalRecordTargetDate",false)
	if (statusDateDetail==true)
		disableField("producerGoalRecordStatusDate",true)
	else
		disableField("producerGoalRecordStatusDate",false)
	if (achievementDateDetail==true)
		disableField("producerGoalRecordAchievementDate",true)
	else
		disableField("producerGoalRecordAchievementDate",false)	
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		
		if(getById("operation").value == "GOAL_ROW_SELECTED"){
			disableButtons(false,false,false);
		}else if(getById("operation").value == "MaxGoals"){
			disableButtons(true,true,true);
		}		else{
			disableButtons(false,true,false);
		}
	}
}

function onSubmit(){
	disableGoalFields(false,false,false,false,false,false, false);
	if(getById("fieldChangeInd").value == "true"){
		if(getById("warning").value == "WARN"){
			var termAnswer=confirm("Are you sure you want to change a system generated record?" );
			if(termAnswer)
				getById("confirm").value ="yes";
			else
				getById("confirm").value ="no";		
		}
	}
}

function modifyOnClickDeleteEvent(){
	var deleteButton = document.getElementById("deletebutton");
	if(!deleteButton)
		return;
	deleteButton.onclick = deleteOnClick_Custom;
}

function deleteOnClick_Custom(){
	disableGoalFields(false,false,false,false,false,false, false);
	if(getById("warning").value == "WARN"){
		var termAnswer=confirm("Are you sure you want to Delete a system generated record?" );
		if(termAnswer==true)
			getById("confirm").value ="yes";
		else
			getById("confirm").value ="no";
	}
		document.getElementById('Delete').click();
}

function onDelete(){
	disableGoalFields(false,false,false,false,false,false, false);
	if(getById("warning").value == "WARN"){
		var termAnswer=confirm("Are you sure you want to Delete a system generated record?" );
		if(termAnswer)
			getById("confirm").value ="yes";
		else
			getById("confirm").value ="no";
}
}

function onCancel(){
	disableGoalFields(false,false,false,false,false,false, false);
}

function onAdd(){
	//disableGoalFields(false,false,false,false,false,false,false); 
	//return true;
}