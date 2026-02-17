<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb" %>
<jsp:useBean id="import_errmsg" class="java.lang.String" scope="session"/>

<%@ include file="loginTest.jsp" %>
<HTML>
<HEAD>
<TITLE>Import Business Rule Data</TITLE>
<LINK REL="STYLESHEET" HREF="../css/security.css" TYPE="text/css">
<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">
<!--

function resetForm()
{
	csc_import.filename.focus();
	csc_import.act.disabled = false;
	csc_import.dirImp.value = "no";
	csc_import.reset();
}

function setImportTableName( s )
{
   document.csc_import.tablename.value = s;
}

function getImportTableName()
{
   //alert( self.opener.getImportTableName() );
   document.csc_import.tablename.value = self.opener.getImportTableName();
}

function getImportSubsetName()
{
   //alert( self.opener.getImportSubsetName() );
   document.csc_import.subsetname.value = self.opener.getImportSubsetName();
}

function getImportTarget()
{
   //alert( self.opener.getImportTarget() );
   document.csc_import.import_target.value = self.opener.getImportTarget();
}

function getImportCompanyCode()
{
   //alert( self.opener.getImportCompanyCode() );
   document.csc_import.import_company.value = self.opener.getImportCompanyCode();
}

function getProductPrefix()
{
   //alert( self.opener.getImportProductPrefix() );
   document.csc_import.product_prefix.value = self.opener.getImportProductPrefix();
}

function getImportFilterType()
{
   //alert( self.opener.getImportFilterType() );
   document.csc_import.import_filter.value = self.opener.getImportFilterType();
}

function getImportSource()
{
   //alert( self.opener.getExportSource() );
   document.csc_import.import_source.value = self.opener.getExportSource();
}

function disableDI()
{
	var table = self.opener.getImportTableName();
	if(table == "T025X" || table == "T026X" || table == "T060X" )
 	{
 		var wizImp ="<%= request.getParameter("wizImp") %>";
 		if(wizImp!=null && wizImp == "true"){
			csc_import.dirImp.disabled = true;
 		}
 	}
}

function onLoadHandler()
{
   self.focus();
   self.resizeTo(700,400);
   resetForm();
   getImportTableName();
   getImportSubsetName();
   getImportTarget();
   getImportFilterType();
   getImportSource();
   getImportCompanyCode();
   getProductPrefix();
   //alert( csc_import.headers.checked );
   /** SPR 4805-Disable Direct Import for Wizards Import*/
   disableDI();
}

function isFormValid( f )
{
   if( f.filename.value == "" )
   {
      alert( "Select a file to Import" );
      f.filename.focus();
      return false;
   }
   if( f.filename.value.length <= 5 )
   {
      alert( "Not a vaild filename" );
      f.filename.focus();
      return false;
   }
   //self.blur();
   return true;
}

function setHeaders()
{	
	//if( !getImportTarget().equals("SUBSETS") )
	//	csc_import.headers.checked = true;	
	//alert(csc_import.dirImp.value);
	//alert(csc_import.act.value);
}	

function directImport(){
	if(document.csc_import.dirImp.checked){
		if( document.all.add.selected == false )
			alert("Direct Import is applicable only for ADD.")
		document.all.add.selected = true;
		csc_import.act.disabled = true;
		csc_import.dirImp.value = "yes";
	}
	else{
		csc_import.act.disabled = false;
		csc_import.dirImp.value = "no";
	}
}


//-->
</SCRIPT>
<META name="GENERATOR" content="IBM WebSphere Studio">
</HEAD>
<BODY ONLOAD="onLoadHandler()">
<CENTER>

	<TABLE border="0" cellpadding="2" cellspacing="0" width="100%">
	<TR align="left" valign="top" bgcolor="black" >
	<TD style="font-weight: bold; text-align: right; font-size: 5pt;font-family: verdana; color: white" height="20">
	WEALTH<BR>MANAGEMENT
	</TD>
	<TD style="font-weight: bold; text-align: left; font-size: 9pt; font-style:italic;font-family: verdana; color: white" height="20">
	ACCELERATOR - BUSINESS RULES</TD>
	</TR>
	</TABLE>

	<TABLE border="1" width="100%">
	<TR align="left" valign="top" bgcolor="silver" >
	<TD bgcolor="silver" style="font-weight: bold; text-align: center; font-size: 9pt; font-style:italic;font-family: verdana; color: black;vertical-align: middle" height="25">
	Import Business Rule Data
	</TD>
	</TR>
	</TABLE>


<%
String importErrMsg= (String)session.getAttribute( "import_errmsg" );
if( importErrMsg!=null && importErrMsg.length() != 0 )
{
%>
<H4>Import Error: <font color="red"><%= importErrMsg %></font></H4>

<%
}

session.removeAttribute( "import_errmsg" );
%>

<FORM NAME="csc_import" METHOD="POST" ENCTYPE="multipart/form-data" ACTION="<%=request.getContextPath()%>/action" ONSUBMIT="setHeaders();return isFormValid(this)">
<INPUT TYPE="hidden" NAME="product_prefix" VALUE="">
<INPUT TYPE="hidden" NAME="import_company" VALUE="">
<INPUT TYPE="hidden" NAME="import_target" VALUE="">
<INPUT TYPE="hidden" NAME="import_source" VALUE="">
<INPUT TYPE="hidden" NAME="import_filter" VALUE="">
<INPUT TYPE="hidden" NAME="tablename" VALUE="">
<INPUT TYPE="hidden" NAME="subsetname" VALUE="">
<INPUT TYPE="hidden" NAME="projectname" VALUE= <%= request.getParameter("projectname") %>>
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.importexport.ImportFileUploadAction'/>


<!-- TEMPORARY FIELD -->
<INPUT type="hidden" name="headers" value="on">

<TABLE border="1" bgcolor="#CCCCCC">
	<TBODY>
		<TR>
			<TD><TABLE border="1">
				<TBODY>
					<TR>
						<TD><B>From file</B></TD>
						<TD><INPUT type="file" name="filename" size="40" maxlength="160"
							accept="application/vnd.ms-excel,application/x-msexcel,application/ms-excel,text/tab-separated-values"
							value=""></TD>
					</TR>
					<TR>
						<TD><B>Action</B></TD>
						<TD>
						<TABLE border="0">
							<TBODY>
								<TR>
									<TD><SELECT name="act">
										<OPTION id="add" value="INSERT" selected>ADD</OPTION>
										<OPTION id="upd" value="UPDATE">REPLACE</OPTION>
										<OPTION id="del" value="DELETE">DELETE</OPTION>										
									</SELECT></TD>
									<TD width="130"></TD>
									<TD width="132"><INPUT type="checkbox" name="dirImp" value="no"
										onclick="directImport()"><B>
										Direct Import</B></TD>
								</TR>
							</TBODY>
						</TABLE>
						</TD>
					</TR>
					<TR>
						<TD><B>Format is </B></TD>
						<TD>
						<TABLE border="0">
							<TBODY>
								<TR>
									<TD width="170"><INPUT type="radio" name="delim" checked value="&#009">Tab separated</TD>
									<TD width="170"><INPUT type="radio" name="delim" value=",">Comma separated</TD>
								</TR>
							</TBODY>
						</TABLE>
						</TD>
					</TR>
				</TBODY>
			</TABLE>
			</TD>
		</TR>
		<TR>
			<TD><!--
			<INPUT type="checkbox" name="headers" checked><FONT color="blue"><FONT
				color="blue"><B>File contains column headers</B></FONT></FONT>
				--></TD>
		</TR>
	</TBODY>
</TABLE>

<P><INPUT TYPE="SUBMIT" style="HEIGHT: 26px; WIDTH: 141px" VALUE="Import">&nbsp;&nbsp;&nbsp;&nbsp;
	<INPUT TYPE="BUTTON" style="HEIGHT: 26px; WIDTH: 141px" VALUE="Reset" onclick="resetForm()">

</FORM>


<P>

<TABLE border="1">
<TR align="left" valign="top" bgcolor="silver" >
<TD bgcolor="silver" style="text-align: left; font-size: 9pt;;font-family: verdana; color: black;vertical-align: middle" width="885" height="50">
WARNING: "Direct Import" bypasses the Plan Pointer Maintenance.  Please be certain when checking
"Direct Import" that all table relationships are appropriately imported.
</TD>
</TR>
</TABLE>

</CENTER>

</BODY></HTML>
