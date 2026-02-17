function init() {
	if (!setupUpdatePermitted) {
		if (document.getElementById("cmdAdd") != null)
			document.getElementById("cmdAdd").disabled = true;
		if (document.getElementById("cmdPromote") != null)
			document.getElementById("cmdPromote").disabled = true;
		if (document.getElementById("cmdImport") != null)
			document.getElementById("cmdImport").disabled = true;
		if (document.getElementById("cmdProcess") != null) {
		    disableAllElements();
			document.getElementById("cancel").disabled = false;
		}
	}
}

function viewPagesClicked() {

	if (!isRowSelected("avAppEnvList")) {
        alert("Must select an Application/Environment in order to proceed to View Pages.");
        return false;
    }
}

function maintainClicked() {

	if (!isRowSelected("avAppEnvList")) {
        alert("Must select an Application/Environment in order to maintain.");
        return false;
    }

	var selectedRowIndex = getSelectedRowIndex("avAppEnvList");
	var environment = document.getElementById(buildIdSuffix("avAppEnvListEnvrnmntid", selectedRowIndex)).innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Update not allowed to a BASE Environment. Information will be display only.");
        return true;
    }
}

function exportClicked() {

	if (!isRowSelected("avAppEnvList")) {
        alert("Must select an Application/Environment in order to proceed with Promote/Export.");
        return false;
    }
}

function importClicked() {

	if (!isRowSelected("avAppEnvList")) {
        alert("Must select an Application/Environment in order to proceed with Import.");
        return false;
    }

	var selectedRowIndex = getSelectedRowIndex("avAppEnvList");
	var environment = document.getElementById(buildIdSuffix("avAppEnvListEnvrnmntid", selectedRowIndex)).innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Import not allowed into a BASE Environment.");
        return false;
    }
}

function disableProcessDelete() 
{
	if (!allowBaseChanges 
	&&  document.getElementById("avapenModelEnvrnmntKey").value == "AVENVBASE") {
        document.getElementById("cmdProcess").disable = true;
    }
}

function processClicked()
{
	if (!allowBaseChanges 
	&&  document.getElementById("avapenModelEnvrnmntKey").value == "AVENVBASE") {
        alert("Add of a BASE Environment is not allowed.");
        return false;
    }
}

function deleteClicked()
{
	return confirm("Are you sure you want to delete this Application/Environment?");
}