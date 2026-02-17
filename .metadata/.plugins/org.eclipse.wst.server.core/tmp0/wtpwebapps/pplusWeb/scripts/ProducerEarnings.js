function initCustom()
{
	if(getById("operation").value == "init")
	{	
		getById("showEarnings").disabled = true ;
		getById("showEarningsIndex").disabled = true ;
		disableStandardButtons(true, true, true);
	}
	
	disablePeriodEndDates()
	disableEarningsIndexPeriodEndDates()
	
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true")
		disableStandardButtons(true, true, false)
	else
		disableStandardButtons(true, true, true)
}

function businessCodeInd_Changed(obj)
{
    if (getById("businessCodeInd") == null)
    {
		disableField("businessCode" , true);
    	return;
    }
    getById("showEarnings").disabled = checkRadioButtons();	
    	
    var fieldValue = obj.value;
    if (fieldValue == "B"){
		disableField("businessCode" , false);
    }else {
		disableField("businessCode" , true);
      } 
	
	enableButton();
}

function earningsIndexBusinessCodeInd_Changed(obj)
{
    if (getById("earningIndexBusinessCodeInd") == null)
    {
		disableField("earningIndexBusinessCode" , true);
    	return;
    }
    getById("showEarningsIndex").disabled = checkEarningsIndexRadioButtons();	
    	
    var fieldValue = obj.value;
    if (fieldValue == "B"){
		disableField("earningIndexBusinessCode" , false);
    }else {
		disableField("earningIndexBusinessCode" , true);
      } 
	
	enableButton();
}

function earningPeriod_Changed(obj)
{
    if (getById("earningPeriod").value == null)
    {
    	return;
    }
    
    getById("showEarnings").disabled = checkRadioButtons();	
    
	enableButton();
}

function earningsIndexEarningPeriod_Changed()
{
    if (getById("earningIndexPeriodInd").value == null)
    {
    	return;
    }
    
    getById("showEarningsIndex").disabled = checkEarningsIndexRadioButtons();	
    
	enableButton();
}

function checkRadioButtons(){
    var bussCodeIndChecked = getCheckedRadio(document.getElementsByName("businessCodeInd"));
    if(bussCodeIndChecked!=null){
    	var earnedPrdIndChecked = getById("earningPeriod").value;
    	if(earnedPrdIndChecked!=null)
    		return false;
    }
    return true;
}

function checkEarningsIndexRadioButtons(){
    var bussCodeIndChecked = getCheckedRadio(document.getElementsByName("earningIndexBusinessCodeInd"));
    if(bussCodeIndChecked!=null){
    	var earnedPrdIndChecked = getById("earningIndexPeriodInd").value;
    	if(earnedPrdIndChecked!=null)
    		return false;
    }
    return true;
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disablePeriodEndDates()
{
	disableField("earningsEndDate" , true);
}

function disableEarningsIndexPeriodEndDates()
{
	disableField("earningsIndexEndDate" , true);
}

function producerEarningsIndexPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "producerEarningsIndex";
	//enableAddress();
}

function producerEarningsPanelBarItem(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanel").value = "producerEarnings";
}