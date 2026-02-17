
function onLoadMain() {

	if (true == self.opener.document.applets.xmlgateway.isDataSourceUpdate()) {
		document.mainForm.system.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(0);
		document.mainForm.system.disabled = true;
		document.mainForm.newSystem.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(0);
		document.mainForm.newSystem.readOnly = true;

		document.mainForm.label.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(1);
		document.mainForm.label.readOnly = true;
		
		//document.mainForm.dataSource.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(2);
		document.mainForm.aliasPath.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(4);
		document.mainForm.aliasPath.readOnly = true;

		document.mainForm.schemaRoot.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(5);
		//document.mainForm.schemaRoot.disabled = true;

		document.mainForm.description.value = self.opener.document.applets.xmlgateway.getDataSource().getValue(6);
		//document.mainForm.description.disabled = 'disabled';
		
		document.mainForm.operation.value = 'Update';
		document.mainForm.dsBtn.value = 'Update';
	} else {
		document.mainForm.operation.value = 'Add';
	}
	
	enableButtons();
	document.mainForm.label.disabled = true;
}

function populateLabel() {
	var dataSource = new String(document.mainForm.dataSource.value);
	if (dataSource == "" || dataSource == null) {
		return;
	}
	else {
		var index = new Number(dataSource.lastIndexOf("\\"));
		var indexExt = new Number(dataSource.lastIndexOf("."));

		if (document.mainForm.system.value == null || document.mainForm.system.value == "")
			var systemString = new String (document.mainForm.newSystem.value);
		else
			var systemString = new String (document.mainForm.system.value);
        document.mainForm.label.value = systemString + "-" + dataSource.substring(index+1,indexExt);
	}
}

function enableButtons() {

	// we need to fill the label field automatically when the Datasource changes
	if (document.mainForm.system.value != null && document.mainForm.system.value != "" && document.mainForm.dsBtn.value != 'Update') {
		populateLabel();
	}
	
	if (document.mainForm.label.value == null ||  document.mainForm.label.value == "") {
		document.mainForm.dsBtn.disabled = true;
		return;
	}
	if (document.mainForm.dataSource.value == null ||  document.mainForm.dataSource.value == "") {
		document.mainForm.dsBtn.disabled = true;
		return;
	}
	document.mainForm.dsBtn.disabled = false;
	var ds = document.mainForm.dataSource.value;
	var indexExt = new Number(ds.lastIndexOf("."));
	var dataSrcEtn = ds.substring(indexExt);
	if(dataSrcEtn == ".xsd" ){
			var element =document.getElementById("schemaRoot");
			if(document.mainForm.schemaRoot.value =="" ){
				element.className="textLabelRequired";
				document.mainForm.dsBtn.disabled = true;
			}
	}else{
		var element =document.getElementById("schemaRoot");
		element.className="textLabel";
		document.mainForm.dsBtn.disabled = false;
	}
}

function submitPage() {

	if (document.mainForm.system.selectedIndex < 1 ) {
		if (document.mainForm.newSystem.value == null ||  document.mainForm.newSystem.value == "" ) {
	
			alert("Required field is not entered.");
			document.mainForm.system.focus();
			return;
		}
	}

	if (document.mainForm.label.value == null ||  document.mainForm.label.value == "") {
	
		alert("Required field is not entered.");
		document.mainForm.label.focus();
		return;
	}
	if (document.mainForm.dataSource.value == null ||  document.mainForm.dataSource.value == "") {
		alert("Required field is not entered.");
		document.mainForm.dataSource.focus();
		return;
	}
	if(document.mainForm.label.disabled==true)
	{
		document.mainForm.labelVal.value=document.mainForm.label.value;
	}
}
/** Invoked when the add button is pressed.*/
function manageDataSource() {

	//document.mainForm.action = "/xgWeb/servlet/DataSourceServlet";
	submitPage();
}
/** closes the datasource window */
function closeWindow() {
	self.close();
	self.opener.document.applets.xmlgateway.setDataSource(null);
	self.opener.document.applets.xmlgateway.setDataSourceUpdate(false);
}
function enableNewSystem(systemDropDown) {
	if (systemDropDown.selectedIndex > 0) {
		document.mainForm.newSystem.disabled = true;
		document.mainForm.newSystem.value = "";
		populateLabel();
	} else {
		document.mainForm.newSystem.disabled = false;
	}
}
function enableSystem(newSystemField) {
	if (newSystemField.value.length > 0) {
		document.mainForm.system.disabled = true;
		populateLabel();
	} else {
		document.mainForm.system.disabled = false;
	}
}	
function enterSchemaDetails(){
	if (document.mainForm.schemaRoot.value == "")
		document.mainForm.dsBtn.disabled = true;
    else
        document.mainForm.dsBtn.disabled = false;
}
