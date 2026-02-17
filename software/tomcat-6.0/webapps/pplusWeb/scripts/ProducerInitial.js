function initCustom()
{
	// TODO initial condition handling
}

function call()
{
	document.mainform.submit();
}


function enableButtons()
{
	if(getById("fieldChangeInd").value == "true"){
		getById("producerAddBtn").disabled=false;
	}else{
		getById("producerAddBtn").disabled=true;
	}
}
