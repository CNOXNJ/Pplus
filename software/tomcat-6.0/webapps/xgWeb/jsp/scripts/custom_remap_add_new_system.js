
function setremapAddNewSystem_cancel()
{	
	//Closes the screen and returns the user to the Select System screen.
	document.location.href = actionURL + "/remap/RemapSelectSystem";	
}

function setremapAddNewSystem_oK()
{
	//Update the database with newly defined system name and description and reflect the new
	//entry to the select system page.
	document.mainform.boMode.value = "INSERT";
	document.mainform.action = getActionUrl("/remap/RemapAddNewSystemTrx");
	
	submitPage();		
}