function AccountListBtnOnClick()
{
	document.mainform.target = "_top";
}

function LicenseListBtnOnClick()
{

	wait();
	document.mainform.target = "_top";
	
}

function ViewAccountBtnOnClick()
{
	document.mainform.target = "_top";
}
function AgreementListBtnOnClick()
{
	document.mainform.target = "_top";
}

function onDisplayHierarchyClick()
{
	document.mainform.target = "_top";
}


function onPolicyHistoryShowReversalsChange()
{
	//Ignore calls from onLoadMain()
	if (!event.srcElement)
		return;
	
	var policyEventSelection = getById("PolHistPremiumModel_SelectedRows");
	policyEventSelection.value = "";
}

function onPcrxrefModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("viewAccountB").disabled = false;
	}
	else {
		getById("viewAccountB").disabled = true;
	}
}