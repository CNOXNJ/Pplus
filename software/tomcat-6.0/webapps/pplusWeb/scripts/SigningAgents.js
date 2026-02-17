function initCustom()
{
	getById("clear").className="buttonTiny";
     modifyOnClickDeleteEvent();
     putZeroValues();
	 if (getById("operation") == null)
        return;
     var fieldValue = getById("operation").value
     
	 if (fieldValue == "INQUIRY"){
     	disableButtons(true,true,true);
     	disableFields(true, true, true, true, true, true, true, true);
     	disableGrid(true,true);
     }else if (fieldValue == "ADD"){
     	disableButtons(true,true,true);
     	disableFields(false, false, false, true, true, false, false, false);
     	disableGrid(false, true);     	
     	getById("getRecords").disabled=true;
     }else if(fieldValue == "UPDATE_Terminated"){
     	//If not system terminated, enable Termination Date and Termination Reason
     	disableButtons(true,false,true);
     	disableFields(true, true, true, true, true, true, false, false);
     	disableGrid(true, true);
     }else if(fieldValue == "UPDATE_Active" || fieldValue == "UPDATE_Active_Terminated" || fieldValue == "UPDATE_Active_System_Terminated"){
     	disableButtons(true,false,true);
      	disableFields(true, true, true, false, true, false, false, false);
     	disableGrid(false, true);
     }else if(fieldValue == "UPDATE_System_Terminated"){
     //When the term reason value is not empty and for System terminated reason value, disable all the fields in the page
     	disableButtons(true,true,true);
     	disableFields(true, true, true, true, true, true, true, true);
     	disableGrid(true, true);
     }

	recordsOnChange();
	recordsType_changed(getCheckedRadio(document.getElementsByName("recordsType")));
	
	 if(fieldValue == "NO_PLAN"){
     	disableButtons(true,true,true);
     	disableFields(true, true, true, true, true, true, true, true);
     	disableGrid(true,true);
     	disableField("sgnAgents",true);
     	disableField("accessDate",true);     	
     	getById("getRecords").disabled=true;
     }
}

function onSegmentClick(){
	if(getById("operation").value== "UPDATE_Active"){
		if(getCheckedRadio(document.getElementsByName("segment")).value=="R"){
			disableFields(true, true, true, false, true, false, false, false);
			getById("changeEffDate").value='';			
		}else{
			getById("roleInfoRoleTermDte").value='';
			getById("roleInfoTermReasonCode").value='';
			disableFields(true, true, true, false, false, true, true, true);
		}
	}
	else if(getById("operation").value== "UPDATE_Active_System_Terminated"){
		if(getCheckedRadio(document.getElementsByName("segment")).value=="R"){
			disableFields(true, true, true, false, true, true, false, false);
			getById("changeEffDate").value='';			
		}else{
			getById("roleInfoRoleTermDte").value='';
			getById("roleInfoTermReasonCode").value='';
			disableFields(true, true, true, false, false, true, true, true);
		}
	}
}

function enableButton(){
	if(getById("fieldChangeInd").value == "true"){
		if(getById("operation").value == "ADD"){
			disableButtons(false,true,false);
		}else{
			disableButtons(false,false,false);
		}	
	}
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableClear(){
	var id = "replaceHierarchy";
	for(var i=1;i<=10;i++){
		var obj=getById(id+i);
		if(obj.checked){
			getById("clear").disabled=false;
			break;		
		}else
			getById("clear").disabled=true;
	}
}

function onSubmit(){
   	disableFields(false, false, false, false, false, false, false, false);
   	disableGrid(false, false);

   	getById("zeroField").value="";
   	checkZeroValues("roleInfoCommissionPercentSplit1st");
   	checkZeroValues("roleInfoCommissionPercentSplitRnl");
   	checkZeroValues("roleInfoProductionPercentSplit1st");
   	checkZeroValues("roleInfoProductionPercentSplitRnl");
   	
   	if(getById("zeroField").value!="")
   		getById("zeroField").value.replace(getById("zeroField").value.charAt(0),"");
}

function checkZeroValues(id){
	for(var i=1;i<=10;i++){
		if(getById(id+i).value=="0.00%")
			getById("zeroField").value=getById("zeroField").value+"|"+id+i;
	}
}

function putZeroValues(){
	var obj = new Array();
	obj=getById("zeroField").value.split("|");
	
	for(var i=1;i<obj.length;i++){
		getById(obj[i]).value="0.00%";
	}
}

function onDelete(){
   	disableFields(false, false, false, false, false, false, false, false);
   	disableGrid(false, false);

   	getById("zeroField").value="";
   	checkZeroValues("roleInfoCommissionPercentSplit1st");
   	checkZeroValues("roleInfoCommissionPercentSplitRnl");
   	checkZeroValues("roleInfoProductionPercentSplit1st");
   	checkZeroValues("roleInfoProductionPercentSplitRnl");
   	
   	if(getById("zeroField").value!="")
   		getById("zeroField").value.replace(getById("zeroField").value.charAt(0),"");
}

function recordsOnChange(){

	var fieldValue = getCheckedRadio(document.getElementsByName("recordsType")).value
	if (fieldValue == "AL")
	{
		document.all.RoleTestRoleInfoDiv.style.display = "block";
		document.all.ActiveSgnAgentsDiv.style.display = "none";
	}
	else if (fieldValue == "AC")
	{
		document.all.RoleTestRoleInfoDiv.style.display = "none";
		document.all.ActiveSgnAgentsDiv.style.display = "block";
	}
	else if (fieldValue == "AN")
	{
		document.all.RoleTestRoleInfoDiv.style.display = "none";
		document.all.ActiveSgnAgentsDiv.style.display = "none";
		
		getById("operation").value = "ADD";
	}
}

function disableFields(planLevelAgent, roleInfoSigningAgent, roleInfoRoleCode, segment, changeEffDate, roleInfoRoleEffDte, roleInfoRoleTermDte, roleInfoTermReasonCode){
	disableField("planLevelAgent",planLevelAgent);
	disableField("roleInfoSigningAgent",roleInfoSigningAgent);
	disableField("roleInfoRoleCode",roleInfoRoleCode);
	disableField("segment",segment);

	disableField("changeEffDate",changeEffDate);
	disableField("roleInfoRoleEffDte",roleInfoRoleEffDte);
	disableField("roleInfoRoleTermDte",roleInfoRoleTermDte);
	disableField("roleInfoTermReasonCode",roleInfoTermReasonCode);
}

function disableGrid(value,totVal){

	setReadOnly("commission1stTot", totVal);
	setReadOnly("commissionRnlTot", totVal);
	setReadOnly("production1stTot", totVal);
	setReadOnly("productionRnlTot", totVal);

	var id = "replaceHierarchy";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoAgentId";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoAgentProfile";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoCommissionPercentSplit1st";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoCommissionPercentSplitRnl";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoProductionPercentSplit1st";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}

	id = "roleInfoProductionPercentSplitRnl";
	for(var i=1;i<=10;i++){
		disableField(id+i,value);
	}
}

function enableGetRecords(){
	if(getCheckedRadio(document.getElementsByName("recordsType")).value== "AC"){	  
	   if(getById("accessDate").value != ''){	   
			getById("getRecords").disabled = false;
			}else {
			getById("getRecords").disabled = true;
			}		
	   }
	  if(getCheckedRadio(document.getElementsByName("recordsType")).value== "AL"){		   
	   		getById("getRecords").disabled = false;			
	   }    
	  if(getCheckedRadio(document.getElementsByName("recordsType")).value== "AN"){	  
	   		getById("getRecords").disabled = true;			
	   }  
}

function recordsType_changed(obj)
{
      if (getById("recordsType") == null)
          return;
	  if (obj == null)
   		  return;
    
      var fieldValue = obj.value;
      if (fieldValue == "AL"){
		  disableField("sgnAgents",false);
      }else {
          disableField("sgnAgents",true);
      } 

      if (fieldValue == "AC"){
		  disableField("accessDate",false);
      }
	  else {
          disableField("accessDate",true);
      } 
}

function calculateTotal1(){
	enableButton();
	calculateTotal("Commission","1st");
}
function calculateTotal2(){
	enableButton();
	calculateTotal("commission","Rnl");
}
function calculateTotal3(){
	enableButton();
	calculateTotal("production","1st");
}
function calculateTotal4(){
	enableButton();
	calculateTotal("production","Rnl");
}

function calculateTotal(prefix,postfix){
	if(getById("operation").value == "INQUIRY"){
		return;
	}
	var common1 = "roleInfo";
	var common2 = "PercentSplit";
	var tot = "Tot";
	var total = new Number("0.0");
	for(var i=1;i<=10;i++){
		var obj = getById(common1+prefix+common2+postfix+i);
		if(obj!=null){
			var val = parseFloat(obj.value);
			if(!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById(prefix+postfix+tot).value = total.toString();
//	getById(prefix+postfix+tot).value +='%';
}

function planLevelAgentchanged()
{
	if(getById("operation").value=="ADD"){
      if (getById("planLevelAgent") == null)
          return;
     var fieldValue;
	if (getById("planLevelAgent").checked)
  	  fieldValue = "Y";
    else
  	  fieldValue = "N";

      if (fieldValue == "Y")
      {
          if (getById("roleInfoSigningAgent") != null) {
              getById("roleInfoSigningAgent").value = 'PLANAGENT';
          }
      }else
      {
          if (getById("roleInfoSigningAgent") != null && getById("roleInfoSigningAgent").value== 'PLANAGENT') {
              getById("roleInfoSigningAgent").value = '';
          }
      }

      if (fieldValue == "Y")
      {
      	 disableField("roleInfoSigningAgent",true);
      }
	else {
      	 disableField("roleInfoSigningAgent",false);
      }
   } 
}

/*
If an user terminated record exists, and the user tries to delete an active segment record, the
confirmation msg "Prior Segment will NOT be reactivated.  Continue?" will be displayed.
*/
function deleteOnClick_Custom(){
	var fieldValue = getById("operation").value;
	var conf;
	if(fieldValue == "UPDATE_Active_System_Terminated")
		conf = confirm("Prior Segment will be reactivated.  Continue?");
	else if(fieldValue == "UPDATE_Active_Terminated")
		conf = confirm("Prior Segment will NOT be reactivated.  Continue?");
	else
		conf = confirm("Are you sure you want to delete this record?");

    if (conf == true){
    	document.getElementById('Delete').click();
    	return true;
    }
    else
    	return false;
}

function modifyOnClickDeleteEvent(){
	var deleteButton = document.getElementById("deletebutton");
	if(!deleteButton)
		return;
	deleteButton.onclick = deleteOnClick_Custom;
}

function setReadOnly(id,value){
	if(value==true)
	{
		var obj = getById(id);
        if (obj != null) {
           obj.readOnly= true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }	
	}else
	{
		var obj = getById(id);
        if (obj != null) {
            obj.readOnly = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	}
}