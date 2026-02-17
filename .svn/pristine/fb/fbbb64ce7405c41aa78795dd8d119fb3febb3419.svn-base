function init() {
	if (!businessUpdatePermitted) {
		if (document.getElementById("clone") != null)
			document.getElementById("clone").disabled = true;
		if (document.getElementById("add") != null)
			document.getElementById("add").disabled = true;
		if (document.getElementById("process") != null) {
		    disableAllElements();
			document.getElementById("cancel").disabled = false;
			document.getElementById("viewpages").disabled = false;
		}
	}
}

function maintainClicked() {

	if (!isRowSelected("FieldIndex")) {
        alert("Must select a Field in order to proceed.");
        return false;
    }

	var selectedRowIndex = getSelectedRowIndex("FieldIndex");
	var environment = document.getElementById(buildIdSuffix("fieldIndexEnvrnmntid", selectedRowIndex)).innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Update not allowed in BASE Environment. Information will be display only.");
        return true;
    }
}

function cloneClicked() {
	var environment = document.getElementById("currentEnvironment").innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Clone not allowed in BASE Environment.");
        return false;
    }
	
	if (!isRowSelected("FieldIndex")) {
        alert("Must select a Field in order to clone.");
        return false;
    }
}

function addClicked() {
	var environment = document.getElementById("currentEnvironment").innerHTML;
	if (!allowBaseChanges 
	&&  environment == "BASE") {
        alert("Add not allowed in BASE Environment.");
        return false;
    }
}

function processClicked() {
	var environment = document.getElementById("avFieldIndexModelEnvrnmntid").innerHTML;
	if (environment == "BASE")
		return true;
		
	var project = document.getElementById("projectId").value;
	if (project == "") {
		alert("Must select a Save Under Project in order to process.");
		return false;
	}
}

function defaultClicked(control) {
	try {
		for (var i = 0; i < AllowableValues_RowCount; i++) {
			var id = buildIdSuffix("avFieldIndexModelAllowableValuesDefaultInd", i);
			var tableControl = getById(id);
			
			if (control.id == undefined) {
				if (tableControl.checked)
					control = tableControl;
			} else {
				if (control.id == tableControl.id) 
					continue;
				
				if (control.checked)
					tableControl.checked = false;
			}
		}
	} catch(e) {}
}