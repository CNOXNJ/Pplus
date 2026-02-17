function initCustom(){
	modifyOnClickDeleteEvent();
	
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableAchFields(false, false, false, false);
	}  
	//Begin ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
	//else if(getById("operation").value =="UPDATE"){
	//	disableButtons(true,false,true);		
	//	disableAchFields(true, false, false, false);
	if(getById("operation").value =="ACH_ROW_SELECTED"){
		disableButtons(false,false,true);		
		disableAchFields(false, false, false, false);
		disableGoalFields(true, true, true, true, true, true, true, true, true, true);
	}
	if(getById("operation").value =="ACH_ROW_UNSELECTED"){
		disableButtons(true,true,true);		
		disableAchFields(true, true, true, true);
	}
	//End ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
	if(getById("operation").value =="INQUIRY"){
		disableAchFields(true, true, true, true);
		disableButtons(true,true,true);
	}
	if(getById("operation").value =="MaxAchievements"){
		getById("achievementCode").value = "";
		getById("agentPersonalAchievementAreaAchievementYears").value = "";
		getById("achievementYyyyR").value = "";
		getById("achievementMmR").value = "";
		disableAchFields(true, true, true, true);
		disableButtons(true,true,true);
		getById("add").disabled=true;
	}
	
	//if(getById("operationGoal").value =="ADDGOAL"){
		//disableButtons(true,true,true);
		//disableGoalFields(false, false, false, false, false, false, false, false, false, false);
	
	//}
	
	if(getById("operationGoal").value =="GOAL_ROW_SELECTED"){
		disableButtons(false,false,true);		
		disableGoalFields(true, true, true, true, false, false, true, false, false, false);
	}
	if(getById("operationGoal").value =="GOAL_ROW_UNSELECTED"){
		disableButtons(true,true,true);		
		disableGoalFields(true, true, true, true, true, true, true, true, true, true);
	}
	if(getById("operationGoal").value =="INQUIRY"){
		disableButtons(true,true,true);
		disableGoalFields(true, true, true, true, true, true, true, true, true, true);
	}
	if(getById("operationGoal").value =="MaxGoals"){
		
		disableGoalFields(true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("cmdAdd").disabled=true;
	}
}

function goalLevel_changed(){
	if(getById("operationGoal").value =="ADDGOAL"){
		
		if(getById("producerGoalRecordGoalLevel").value ==null)
			return;
		var fieldValue = getById("producerGoalRecordGoalLevel").value
		if (fieldValue =="01"){
			disableField("producerGoalRecordAgentId",true)
			disableField("producerGoalRecordAgentProfile",true)
			disableField("producerGoalRecordGoalType",false)
			disableField("producerGoalRecordGoalAmount",false)
			disableField("ProducerGoalRecordBeginDate",false)
			disableField("producerGoalRecordTargetDate",false)
			disableField("producerGoalRecordActualAmount",false)
			disableField("producerGoalRecordStatusDate",false)
			disableField("producerGoalRecordAchievementDate",false)
			disableButtons(false,true,false);
		}
		else if (fieldValue =="02"){
			disableField("producerGoalRecordAgentId",false)
			disableField("producerGoalRecordAgentProfile",true)
			disableField("producerGoalRecordGoalType",false)
			disableField("producerGoalRecordGoalAmount",false)
			disableField("ProducerGoalRecordBeginDate",false)
			disableField("producerGoalRecordTargetDate",false)
			disableField("producerGoalRecordActualAmount",false)
			disableField("producerGoalRecordStatusDate",false)
			disableField("producerGoalRecordAchievementDate",false)
			disableButtons(false,true,false);
		}
		else if (fieldValue =="03"){
			disableField("producerGoalRecordAgentId",false)
			disableField("producerGoalRecordAgentProfile",false)
			disableField("producerGoalRecordGoalType",false)
			disableField("producerGoalRecordGoalAmount",false)
			disableField("ProducerGoalRecordBeginDate",false)
			disableField("producerGoalRecordTargetDate",false)
			disableField("producerGoalRecordActualAmount",false)
			disableField("producerGoalRecordStatusDate",false)
			disableField("producerGoalRecordAchievementDate",false)
			disableButtons(false,true,false);
		}
		else if (fieldValue =="04"){
			disableField("producerGoalRecordAgentId",true)
			disableField("producerGoalRecordAgentProfile",true)
			disableField("producerGoalRecordGoalType",true)
			disableField("producerGoalRecordGoalAmount",true)
			disableField("ProducerGoalRecordBeginDate",true)
			disableField("producerGoalRecordTargetDate",true)
			disableField("producerGoalRecordActualAmount",true)
			disableField("producerGoalRecordStatusDate",true)
			disableField("producerGoalRecordAchievementDate",true)
			disableButtons(true,true,true);
		}
		
	}
	}
/*function onAgentPersonalAchievementAreaRowSelection(tableRow, isSelected){	
	if(isSelected){
	//Begin ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
		getById("operation").value = "ACH_ROW_SELECTED";
	//End ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
	}	
	else{
		getById("operation").value = "INQUIRY";
	}
} */

function onProducerGoalIndexGoalAchievementOccursRowSelection(tableRow, isSelected){	
	if(isSelected){
	//Begin ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
		getById("operationGoal").value = "GOAL_ROW_SELECTED";
	//End ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
	}	
	else{
		getById("operationGoal").value = "INQUIRY";
	}
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		//Begin ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
		if(getById("operation").value == "ACH_ROW_SELECTED"){
		//End ** SPR 8  ** VA ** 7/24/2008 ** Rel 8.02
			disableButtons(false,false,false);
		}
		else if(getById("operationGoal").value == "GOAL_ROW_SELECTED"){
				disableButtons(false,false,false);
			}
		else if(getById("operation").value == "MaxAchievements"){
			disableButtons(true,true,true);
		}
		else if(getById("operationGoal").value == "MaxGoals"){
			disableButtons(true,true,true);
		}
		else{
			disableButtons(false,true,false);
		}	
		
	}
}

function disableAchFields( agentPersonalAchievementAreaAchievementCode,  agentPersonalAchievementAreaAchievementYears,  achievementYyyyR,  achievementMmR)
{
	if(agentPersonalAchievementAreaAchievementCode==true)
		disableField("achievementCode",true)
	else
		disableField("achievementCode",false)
		
	if(agentPersonalAchievementAreaAchievementYears==true)
		disableField("agentPersonalAchievementAreaAchievementYears",true)
	else
		disableField("agentPersonalAchievementAreaAchievementYears",false)
	
	if(achievementYyyyR==true)
		disableField("achievementYyyyR",true)
	else
		disableField("achievementYyyyR",false)
		
	if(achievementMmR==true)
		disableField("achievementMmR",true)
	else
		disableField("achievementMmR",false)
	
}

function disableGoalFields(goalLevelDetail, agentIdDetail, producerAgentDetail,goalTypeDetail, goalAmountDetail, beginDateDetail,targetDateDetail,statusDateDetail, actualAmountDetail, achievementDateDetail)
{
	if(goalLevelDetail==true)
		disableField("producerGoalRecordGoalLevel",true)
	else
		disableField("producerGoalRecordGoalLevel",false)
		
	if(agentIdDetail==true)
		disableField("producerGoalRecordAgentId",true)
	else
		disableField("producerGoalRecordAgentId",false)
	
	if(producerAgentDetail==true)
		disableField("producerGoalRecordAgentProfile",true)
	else
		disableField("producerGoalRecordAgentProfile",false)
		
	if(goalTypeDetail==true)
		disableField("producerGoalRecordGoalType",true)
	else
		disableField("producerGoalRecordGoalType",false)
		
	if(goalAmountDetail==true)
		disableField("producerGoalRecordGoalAmount",true)
	else
		disableField("producerGoalRecordGoalAmount",false)
	
	if(beginDateDetail==true)
		disableField("ProducerGoalRecordBeginDate",true)
	else
		disableField("producerGoalRecordBeginDate",false)
		
	if(targetDateDetail==true)
		disableField("producerGoalRecordTargetDate",true)
	else
		disableField("producerGoalRecordTargetDate",false)
	
	if(actualAmountDetail==true)
		disableField("producerGoalRecordActualAmount",true)
	else
		disableField("producerGoalRecordActualAmount",false)
		
	if(statusDateDetail==true)
		disableField("producerGoalRecordStatusDate",true)
	else
		disableField("producerGoalRecordStatusDate",false)
	if(achievementDateDetail==true)
		disableField("producerGoalRecordAchievementDate",true)
	else
		disableField("producerGoalRecordAchievementDate",false)
	
}

function physicalRefInd_changed()
{
	if(getById("operationAddress").value =="ADDGOAL"){
		enableButton();
		if(getCheckedRadio(document.getElementsByName("physicalRefer"))==null)
			return;
		if(getCheckedRadio(document.getElementsByName("physicalRefer")).value=="P")
		{
			getById("GetAddressBtn").disabled=true;	
			disableFields( false, true, true, false);	
		}else if(getCheckedRadio(document.getElementsByName("physicalRefer")).value=="R")
		{
			getById("GetAddressBtn").disabled=false;
			disableFields(false, false, false, true);
		}
	}
}

function onSubmit(){
	disableAchFields(false, false, false, false);
	disableGoalFields(false, false, false, false, false, false, false, false, false, false);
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
	disableAchFields(false, false, false, false); 
	disableGoalFields(false, false, false, false, false, false, false, false, false, false);
}

function onCancel(){
	disableAchFields(false, false, false, false); 
	disableGoalFields(false, false, false, false, false, false, false, false, false, false);
}

function onAdd(){
	disableAchFields(false, false, false, false); 
	disableGoalFields(true, true, true, true, true, true, true, true, true, true);
}

function onAddGoal(){
	disableGoalFields(false, false, false, false, false, false, false, false, false, false);
	disableAchFields(true, true, true, true);
}



function leavePanelBarItem(){
	if(getById("fieldChangeInd").value=="false")
		return true;

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		//setTimeout('submitPanel()',10);
	}else{
		return false;
	}
}

function emptyPanelBar(){
	var objList = getById("mainform");
	for(var i=0;i<objList.length;i++){
		if(objList.elements[i].tagName=="INPUT"){
			var obj = objList.elements[i];
			if(obj.type=="text")
				obj.value="";
			else if(obj.type=="radio" || obj.type=="checkBox")
				obj.checked=false;
		}else if(objList.elements[i].tagName=="SELECT"){
			var obj = objList.elements[i];
			obj.selectedIndex=0;
		}
	}
}

function goalsPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "goals";
	//enableAddress();
}

function achievementPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "achievements";
}