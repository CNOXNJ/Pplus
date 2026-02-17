
function showDocument(url, target,w,h) {
	var newWin = window.open(url, target, 'width='+w+',height='+h+',left='+157+',top='+282+',resizable=yes,scrollbars=yes,status=no,menubar=yes', false);
	if ( window.focus ) {
		newWin.focus();
	}
	return false;
}

function notifyApplet(){
    document.applets.wizard.browserImportDone();
}

function getImportTableName(){
	var tablename;
   tablename = document.applets.wizard.getImportTableName();
   return tablename;
}

function getIntRateUpdateWizardParams(){
   IntRateUpdateWizardParams = document.applets.wizard.getIntRateUpdateWizardParams();
   return IntRateUpdateWizardParams;
}

function getImportCompanyCode(){
   companyCode = document.applets.wizard.getCurrentCompanyCode();
   return companyCode;
}

function getImportSubsetName(){
   subsetName = document.applets.wizard.getImportSubsetName();
   return subsetName;
}

function getResIntWizardParams(){
   ResIntWizardParams = document.applets.wizard.getResIntWizardParams();
   return ResIntWizardParams;
}

function getExportSource(){
    var env;
    env = document.applets.wizard.getExportSource();
    return env;
}

function getExportProjects(){
    var val;
    val = document.applets.wizard.getExportProjects();
    return val;
}

function getExportTableIds(){
    var val;
    val = document.applets.wizard.getExportTableIds();
    return val;
}

function getExportUserIds(){
    var val;
    val = document.applets.wizard.getExportUserIds();
    return val;
}

function getExportSQL(){
   var export_sql;
   export_sql = document.applets.wizard.getExportSQL();
   return export_sql;
}

function getAuditFilter(){
	var filter;
	filter = document.applets.wizard.getAuditFilter();
	return filter;
}

function getImportTarget(){
	var target;
	target = document.applets.wizard.getImportTarget();
	return target;
}                                                     
function getImportProductPrefix(){
	var prefix;
	prefix = document.applets.wizard.getImportProduct();
	return prefix;
}                                
                     
function getImportFilterType(){
	var filter;
	filter = document.applets.wizard.getImportFilterType();
	return filter;
}                                                     

function getASUData(){
	var filter;
	filter = document.applets.wizard.getASUData();
	return filter;
}