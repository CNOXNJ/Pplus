package org.apache.jsp.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import com.csc.fsg.life.xg.common.XgVersion;
import java.util.*;
import com.csc.fsg.life.webapp.xg.common.*;
import com.csc.fsg.life.webapp.xg.lib.action.*;
import com.csc.fsg.life.webapp.lib.*;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.db.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

/**
	 * Simple method to quote a string.
	 */
	public String quoteMe(String me) {

		return "'" + me + "'";
	}

	/** Simple method to replace all occurances of a character
	 * to a string within a string.
	 */
	public String replaceCharWithString(String in, char charToChange,
			String result) {

		StringBuffer sb = new StringBuffer(in.length());

		for (int i = 0; i < in.length(); i++) {
			char curChar = in.charAt(i);
			if (curChar == charToChange) {
				sb.append(result);
			} else {
				sb.append(curChar);
			}
		}

		return sb.toString();
	}

	/** Replace all occurances of ' with \'
	 */
	public String escapeSingleQuotes(String in) {

		return replaceCharWithString(in, '\'', "\\'");
	}

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList(1);
    _jspx_dependants.add("/jsp/global.jsp");
  }

  private javax.el.ExpressionFactory _el_expressionfactory;
  private org.apache.AnnotationProcessor _jsp_annotationprocessor;

  public Object getDependants() {
    return _jspx_dependants;
  }

  public void _jspInit() {
    _el_expressionfactory = _jspxFactory.getJspApplicationContext(getServletConfig().getServletContext()).getExpressionFactory();
    _jsp_annotationprocessor = (org.apache.AnnotationProcessor) getServletConfig().getServletContext().getAttribute(org.apache.AnnotationProcessor.class.getName());
  }

  public void _jspDestroy() {
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;


    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;

      out.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");

long jspStartTime = System.currentTimeMillis();

      out.write("\r\n");
      out.write("\r\n");
      out.write("<SCRIPT>\r\n");
      out.write("  var globalStartTime = new Date().getTime();\r\n");
      out.write("</SCRIPT>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");

	UriLookup ulu = new XGUriLookup(application, request);
	String contextURL = ulu.getContextUri();
	String imageURL = ulu.getImageUri();
	String scriptURL = ulu.getScriptUri();
	String actionURL = ulu.getActionUri();
	String stylesheetURL = ulu.getStylesheetUri();

      out.write("\r\n");
      out.write("\r\n");
      out.write("<script>\r\n");
      out.write("var contextURL = \"");
      out.print( contextURL );
      out.write("\";\r\n");
      out.write("var actionURL = \"");
      out.print( actionURL );
      out.write("\";\r\n");
      out.write("</script>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");

	boolean retry = (request.getParameter("retry") != null && request.getParameter("retry").equals("yes"));
	boolean expired = (request.getParameter("expired") != null && request.getParameter("expired").equals("yes"));
	boolean logout = (request.getParameter("logout") != null && request.getParameter("logout").equals("yes"));

	// Session is invalidated on failed login, so have to use request params
	String username = request.getParameter("username");
	if (username == null)
		username = "";
	String password = request.getParameter("password");
	if (password == null)
		password = "";

	String alertMsg = "Login failed.  Please try again.";
	if (request.getParameter("error") != null) {
		alertMsg += "\\n\\n" + request.getParameter("error");
	}

      out.write("\r\n");
      out.write("\r\n");
      out.write("<head>\r\n");
      out.write("<title>CSC-FSG XML Gateway</title>\r\n");
      out.write("<LINK REL=\"STYLESHEET\" HREF=\"../../css/cscStyle.css\" TYPE=\"text/css\">\r\n");
      out.write("\r\n");
      out.write("<script language=\"javascript\">\r\n");
      out.write("\r\n");
      out.write("function init() {\r\n");
      out.write("\r\n");
      out.write("\t");
	if (expired) { 
      out.write("\r\n");
      out.write("\t\t\tif ( self != window.top ) {\r\n");
      out.write("\t\t\t\t//alert(\"busting...\");\r\n");
      out.write("\t\t\t\twindow.top.location = \"../../action/common/Login?expired=yes\";\r\n");
      out.write("\t\t\t\r\n");
      out.write("\t\t\t} else {\r\n");
      out.write("\t\t\t\talert(\"Your session has expired.  Please login.\");\r\n");
      out.write("\t\t\t}\r\n");
      out.write("\t");
	} else if (retry) { 
      out.write("\r\n");
      out.write("\t\t\talert(\"");
      out.print(alertMsg);
      out.write("\");\r\n");
      out.write("\t");
	} else if (logout) { 
      out.write("\r\n");
      out.write("\t\t\talert(\"Logout successful.\");\r\n");
      out.write("\t");
	} 
      out.write("\r\n");
      out.write("\r\n");
      out.write("\tenableButtons();\r\n");
      out.write("\tsetDimensions();\r\n");
      out.write("\tout();\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function enableButtons() {\r\n");
      out.write("\r\n");
      out.write("    if (document.loginform.username.value == \"\" || document.loginform.password.value == \"\")\r\n");
      out.write("        document.loginform.xgbutton.disabled = true;\r\n");
      out.write("    else\r\n");
      out.write("        document.loginform.xgbutton.disabled = false;\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function out() {\r\n");
      out.write("\twindow.status = \"Enter login info and press a button.\";\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function xgbuttonclick() {\r\n");
      out.write("\tlogin(\"XG\");\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function login(product) {\r\n");
      out.write("\r\n");
      out.write("    if(document.loginform.username.value == \"\") {\r\n");
      out.write("        \r\n");
      out.write("\t\talert(\"Please enter User Name\");\r\n");
      out.write("\t\tdocument.loginform.username.focus();\r\n");
      out.write("\t\treturn;\r\n");
      out.write("\t} else if(document.loginform.password.value == \"\") {\r\n");
      out.write("\r\n");
      out.write("\t\talert(\"Please enter Password\");\r\n");
      out.write("\t\tdocument.loginform.password.focus();\r\n");
      out.write("\t\treturn;\r\n");
      out.write("    }\r\n");
      out.write("    document.loginform.submit();\r\n");
      out.write("}\r\n");
      out.write("function setDimensions(){\r\n");
      out.write("\tdocument.loginform.screenWidth.value = screen.availWidth;\r\n");
      out.write("\tdocument.loginform.screenHeight.value = screen.availHeight;\r\n");
      out.write("}\r\n");
      out.write("</script>\r\n");
      out.write("\r\n");
      out.write("</head>\r\n");

	ApplicationConfig appConfig = EnvironmentFactory.getApplicationConfig();
	Map<String, EnvironmentBean> dataSources = appConfig.getDataSources();
	Set<String> envList = dataSources.keySet();

      out.write("\r\n");
      out.write("\r\n");
      out.write("<body onload=\"init();document.loginform.username.focus()\"\r\n");
      out.write("\tstyle=\"margin: 0; padding: 0\" class=\"loginbody\">\r\n");
      out.write("\r\n");
      out.write("<form name=\"loginform\" method=\"post\" onSubmit=\"login(); return false;\"\r\n");
      out.write("\taction=\"");
      out.print(actionURL);
      out.write("/common/Login\"><input TYPE=\"hidden\"\r\n");
      out.write("\tname=\"search\" value=\"0\"> <input TYPE=\"hidden\"\r\n");
      out.write("\tname=\"screenWidth\" value=\"\"> <input TYPE=\"hidden\"\r\n");
      out.write("\tname=\"screenHeight\" value=\"\">\r\n");
      out.write("\r\n");
      out.write("<table height=\"100%\" border=\"0\" width=\"100%\" cellspacing=\"0px\"\r\n");
      out.write("\tstyle=\"border: 2px solid #000000; padding: 0px;\">\r\n");
      out.write("\t<!--");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "header.jsp", out, false);
      out.write("-->\r\n");
      out.write("\t<tr height=\"30px\" class=\"logintitlebar\">\r\n");
      out.write("\r\n");
      out.write("\t\t<td width=\"100%\">\r\n");
      out.write("\t\t<table cellpadding=\"2\" border=\"0\" width=\"100%\"\r\n");
      out.write("\t\t\tstyle=\"border-bottom: solid 2px red;\">\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\t\t\t\t<td width=\"80\"><a href=\"http://www.csc.com/\"><img\r\n");
      out.write("\t\t\t\t\tborder=\"0\" alt=\"CSC Home Page\"\r\n");
      out.write("\t\t\t\t\tsrc=\"../../images/cscloginlogo.gif\"></img></a>\r\n");
      out.write("\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t<td align=\"left\"><span style=\"font-size: 16pt; font-weight: bold; color: black; font-variant: small-caps\">XMLGateway</span>\r\n");
      out.write("\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t<td align=\"right\" style='padding-left: 2px'>\r\n");
      out.write("\t\t\t\t<span style=\"font-size: 8pt; font-weight: bold; color: black; font-variant: small-caps; padding-left: 15\">");
      out.print(XgVersion.getImplementationVersion());
      out.write("</span>\r\n");
      out.write("\t\t\t\t</td>\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t</table>\r\n");
      out.write("\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\t<tr><td style=\"padding-top:140px\"><br/></td></tr>\r\n");
      out.write("\t<tr>\r\n");
      out.write("\t\t<td>\r\n");
      out.write("\t\t\t<table align=\"center\" border=\"0\" cellpadding=\"10\" cellspacing=\"0\" width=\"210\">\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td align=\"right\" class=\"loginMessageText\">Logon to\t</td>\r\n");
      out.write("\t\t\t\t\t<td align=\"left\">\r\n");
      out.write("\t\t\t\t\t\t<span style=\"font-size: 16pt; font-weight: bold; font-style: italic; color: black; font-variant: small-caps\">XMLGateway</span>\r\n");
      out.write("\t\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td align=\"center\" class=\"loginMessageText2\" style='padding-top:10px' colspan=\"2\">\r\n");
      out.write("\t\t\t\t\t\tPlease enter your User Name and Password.\r\n");
      out.write("\t\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td class=\"loginsubheaderTitle\" rowspan=\"1\" colspan=\"1\">User Name</td>\r\n");
      out.write("\t\t\t\t\t<td rowspan=\"1\" colspan=\"1\"><input id=\"username\"\r\n");
      out.write("\t\t\t\t\t\tname=\"username\" type=\"text\" value=\"");
      out.print(username);
      out.write("\" maxlength=\"16\"\r\n");
      out.write("\t\t\t\t\t\tsize=\"20\" onkeyup=\"enableButtons()\" /></td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td class=\"loginsubheaderTitle\" rowspan=\"1\" colspan=\"1\">Password</td>\r\n");
      out.write("\t\t\t\t\t<td rowspan=\"1\" colspan=\"1\"><input type=\"password\"\r\n");
      out.write("\t\t\t\t\t\tid=\"password\" name=\"password\" maxlength=\"16\" size=\"20\"\r\n");
      out.write("\t\t\t\t\t\tvalue=\"");
      out.print(password);
      out.write("\" onkeyup=\"enableButtons()\" /></td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td class=\"loginsubheaderTitle\" rowspan=\"1\" colspan=\"1\">Environment</td>\r\n");
      out.write("\t\t\t\t\t<td rowspan=\"1\" colspan=\"1\">\r\n");
      out.write("\t\t\t\t\t\t<SELECT name=\"environment\"\r\n");
      out.write("\t\t\t\t\t\t\tid=\"environment\" name=\"environment\" size=\"1\">\r\n");
      out.write("\t\t\t\t\t\t\t");

								for(String envKey : envList){
									EnvironmentBean envBean = appConfig.getEnvironmentBean(envKey);
									if (envKey != null)
							
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t<OPTION VALUE='");
      out.print(envKey );
      out.write('\'');
      out.write('>');
      out.print(envBean.getDescription());
      out.write("</OPTION>\r\n");
      out.write("\t\t\t\t\t\t\t");

							}
							
      out.write("\r\n");
      out.write("\t\t\t\t\t\t</SELECT></td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t<td align=\"center\" colspan=\"2\" rowspan=\"1\"><input type=\"button\"\r\n");
      out.write("\t\t\t\t\t\tid=\"xgbutton\" id=\"xgbutton\" value=\"Log In\" class=\"button\"\r\n");
      out.write("\t\t\t\t\t\tonmouseover=\"window.status='Enter XMLGateway main page.'\"\r\n");
      out.write("\t\t\t\t\t\tonmouseout=\"out()\" onclick=\"xgbuttonclick()\" /></td>\r\n");
      out.write("\t\t\t\t</tr>\r\n");
      out.write("\t\t\t</table>\r\n");
      out.write("\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\t");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "footer.jsp", out, false);
      out.write("\r\n");
      out.write("</table>\r\n");
      out.write("</form>\r\n");
      out.write("</body>\r\n");
      out.write("</html>\r\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          try { out.clearBuffer(); } catch (java.io.IOException e) {}
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
