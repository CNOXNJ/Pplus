function init() {
	if (!setupUpdatePermitted) {
		if (document.getElementById("cmdAdd") != null)
			document.getElementById("cmdAdd").disabled = true;
		if (document.getElementById("cmdProcess") != null) {
		    disableAllElements();
			document.getElementById("cancel").disabled = false;
		}
	}
}
