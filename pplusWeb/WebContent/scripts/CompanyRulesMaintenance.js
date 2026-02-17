function initCustom(){
	disableButtons(true,true,true);
}

//Begin ** SPR 92 ** VA ** 7/25/2008 
function setDefault(control){

	if(control.value == "")
	{
		control.value = "0";
	}
	enableButton();	
}
//End ** SPR 92 ** VA ** 7/25/2008 
function disableButtons(cancel, del, sub){
//Begin ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
/*	if(getById("Cancel")!= null)
		getById("Cancel").disabled = cancel;
	if(getById("Delete")!= null)
		getById("Delete").disabled = del;
	if(getById("Submit")!= null)
		getById("Submit").disabled = sub;
*/
	if(getById("cancelbutton")!= null)
		getById("cancelbutton").disabled = cancel;
	if(getById("deletebutton")!= null)
		getById("deletebutton").disabled = del;
	if(getById("submitbutton")!= null)
		getById("submitbutton").disabled = sub;
//End ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
}
function enableButton(){

	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
		//Begin ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
		//disableButtons(true,true,false);
		disableButtons(false,true,false);
		//End ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
	}else{
		disableButtons(true,true,true);
	}
}

function onSubmit(){

}