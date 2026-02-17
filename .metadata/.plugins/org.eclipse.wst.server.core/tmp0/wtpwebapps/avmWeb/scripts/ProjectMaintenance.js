function init() {
	if (!businessUpdatePermitted) {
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
	return confirm("Are you sure you want to delete this Project?");
}

function maintainClicked() {
	if (!isRowSelected("avProjectList")) {
        alert("Must select a Project in order to proceed.");
        return false;
    }
}