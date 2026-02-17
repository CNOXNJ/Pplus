function init() {
	if (!businessUpdatePermitted) {
		if (document.getElementById("attachToPage") != null)
			document.getElementById("attachToPage").disabled = true;
	}
}

function attachToPageClicked() {
	var environment = document.getElementById("currentEnvironment").innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Attach of Field to Page not allowed in BASE Environment.");
        return false;
    }
}

function attachValidation() {
	if (!isRowSelected("AttachFieldPageList")) {
        alert("Must select a Page in order to proceed with attaching the Field.");
        return false;
    }
}