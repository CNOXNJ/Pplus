function init() {
	if (!setupUpdatePermitted) {
		if (document.getElementById("add") != null)
			document.getElementById("add").disabled = true;
		if (document.getElementById("process") != null) {
		    disableAllElements();
			document.getElementById("cancel").disabled = false;
		}
	}
}


function confirmDelete()
{
	return confirm("Are you sure you want to delete this Environment?");
}

function maintainClicked() {
	if (!isRowSelected("EnvironmentIndex")) {
        alert("Must select an Environment in order to proceed.");
        return false;
    }
}