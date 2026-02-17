function init() {
	if (!businessUpdatePermitted) {
		if (document.getElementById("attachPage") != null)
			document.getElementById("attachPage").disabled = true;
		if (document.getElementById("detachPage") != null)
			document.getElementById("detachPage").disabled = true;
		if (document.getElementById("add") != null)
			document.getElementById("add").disabled = true;
		if (document.getElementById("deletefield") != null)
			document.getElementById("deletefield").disabled = true;
	}
}

function viewFieldsValidation() {
	if (!isRowSelected("AvmAppEnvPageList")) {
        alert("Must select a Page in order to proceed to view Fields attached to the Page.");
        return false;
    }
}

function attachPageClicked() {
	var environment = document.getElementById("currentEnvironment").innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Attachment of a Page not allowed to a BASE Environment.");
        return false;
    }
}

function detachPageValidation() {
	var environment = document.getElementById("currentEnvironment").innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Detachment of a Page not allowed from a BASE Environment.");
        return false;
    }

	if (!isRowSelected("AvmAppEnvPageList")) {
        alert("Must select a Page in order to proceed with detaching it from the application/environment.");
        return false;
    }
    
	return confirm("Are you sure you want to detach this Page from this Application/Environment?");
}

function attachValidation() {
	if (!isRowSelected("AttachAppEnvPageList")) {
        alert("Must select a Page in order to proceed with attaching it to application/environment.");
        return false;
    }
}

function maintainFieldValidation() {
	if (!isRowSelected("PageFields")) {
        alert("Must select a Field in order to proceed.");
        return false;
    }    
}

function deleteFieldValidation() {
	if (!isRowSelected("PageFields")) {
        alert("Must select a Field in order to proceed with detaching it from the page.");
        return false;
    }
    
	return confirm("Are you sure you want to detach this Field from this Page?");
}