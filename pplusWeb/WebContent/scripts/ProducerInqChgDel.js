function verifyTemplateUnlink()
{
}


function processSsnVerifyIndChange()
{

}

function initCustom(){
	eventOnKeyDown();
	disableButtons(true,false,true);
}

function disableButtons(cancel, del, sub){
	if(getById("cancelbutton")!= null)
		getById("cancelbutton").disabled = cancel;
	if(getById("deletebutton")!= null)
		getById("deletebutton").disabled = del;
	if(getById("submitbutton")!= null)
		getById("submitbutton").disabled = sub;
}

function enableButton(){

	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
		disableButtons(false,false,false);
	}else{
		disableButtons(true,false,true);
	}
}


function isAgentPlanRecordDetailGroupModalDialogRendered()
	{
		var commOptionsDisplayMode = getById("commOptionsDisplayMode").value;
		return commOptionsDisplayMode == "A" 
		    || commOptionsDisplayMode == "U";
	}
	
	function prepareAgentPlanRecordDetailGroupModalDialogControls()
	{
		if (!isRowSelected("AgentPersonalAgentPlan"))
		{
			getById("DeleteCommOptions").disabled = true;
			getById("UpdateCommOptions").disabled = true;
		}
		else
		{
			getById("DeleteCommOptions").disabled = false;
			getById("UpdateCommOptions").disabled = false;
		}
	
	}
	
	/**
	 * A callback method invoked by Pay Info index table
	 * when a row is selected or unselected.
	 */
	function onAgentPersonalAgentPlanRowSelection()
	{
		prepareAgentPlanRecordDetailGroupModalDialogControls();
	}
	
	/**
	 * A callback method invoked by Pay Info Detail modal dialog when it is closed.
	 */
	function onAgentPlanRecordDetailGroupModalDialogClose()
	{
		prepareAgentPlanRecordDetailGroupModalDialogControls();
	}
			
	/**
	 * A callback method invoked by Pay Info Detail modal dialog 
	 * when its contents are submitted to the backing bean.
	 */
	function onAgentPlanRecordDetailGroupModalDialogSubmit()
	{
	}

function prepareIDChangeTypeGroupModalDialogControls(){

}

function isIDChangeTypeGroupModalDialogRendered(){
	if(getById("idChangeDisplay").value=="false"){
		return false;
	}else{
		return true;
	}
}

function onIDChangeTypeGroupModalDialogClose(){

}

function onIDChangeTypeGroupModalDialogSubmit(){

}

function eventOnKeyDown(){
	document.mainform.onkeydown=checkKeyHit;	
}

function checkKeyHit(e){
	var keychar;
	if(window.event) // IE
	{
		keynum = window.event.keyCode;
	}
	if(keynum==13)
		return false;
}