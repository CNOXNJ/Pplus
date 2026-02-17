package org.apache.jsp.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import com.csc.fsg.life.pw.web.config.*;
import java.util.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List _jspx_dependants;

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

      out.write("\r\n");
      out.write("\r\n");
      out.write("<!-- SHK 07/10/2013 136543 -->\r\n");
      com.csc.fsg.life.pw.web.config.PwVersion pwVersion = null;
      synchronized (request) {
        pwVersion = (com.csc.fsg.life.pw.web.config.PwVersion) _jspx_page_context.getAttribute("pwVersion", PageContext.REQUEST_SCOPE);
        if (pwVersion == null){
          pwVersion = new com.csc.fsg.life.pw.web.config.PwVersion();
          _jspx_page_context.setAttribute("pwVersion", pwVersion, PageContext.REQUEST_SCOPE);
        }
      }
      out.write("\r\n");
      out.write("<!-- SHK 07/10/2013 136543 -->\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("\r\n");

   boolean retry = ( request.getParameter("retry") != null && request.getParameter("retry").equals("yes") );
   //boolean retry = false;
   String imageURL = "../images";
	
	String appKey = request.getParameter("appKey") ;
	if (appKey==null || appKey.length() > 64)
   		appKey = "";

   String alertMsg = "Login failed.";
   String error = request.getParameter("error");
   if (error != null) {
	   if ( error.matches("[\\w\\s%\\.]*") )
		alertMsg += "\\n\\n[" + error + "] \\nPlease try again.";
   }
   // SHK 07/10/2014 136543
   pwVersion.init();
   // SHK 07/10/2014 136543
 
      out.write("\r\n");
      out.write("\r\n");
      out.write("<head>\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<title>CSC-COMPENSATION DESIGNER </title>\r\n");
      out.write("<LINK REL=\"STYLESHEET\" HREF=\"../css/cscStyle.css\" TYPE=\"text/css\">\r\n");
      out.write("\r\n");
      out.write("<script language=\"javascript\">\r\n");
      out.write("\r\n");
      out.write("var sso = ");
      out.print( request.getParameter("appKey")!=null && request.getParameter("appKey").trim().length()>0);
      out.write(";\r\n");
      out.write("\r\n");
      out.write("function getScreenDimensions(f)\r\n");
      out.write("{\r\n");
      out.write("\tf.screen_width.value = screen.availWidth;\r\n");
      out.write("\tf.screen_height.value = screen.availHeight;\r\n");
      out.write("\treturn true;\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function init()\r\n");
      out.write("{\r\n");
      out.write("    ");
 if (retry) { 
      out.write("\r\n");
      out.write("    \talert(\"");
      out.print(alertMsg);
      out.write("\");\r\n");
      out.write("    ");
 } 
      out.write("\r\n");
      out.write("    enableButtons(false);\r\n");
      out.write("    out();\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function enableButtons(disableEnv)\r\n");
      out.write("{\r\n");
      out.write("\tstatepw  = document.loginform.username.value == \"\";\r\n");
      out.write("\tdocument.loginform.pwbutton.disabled = statepw;\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function out()\r\n");
      out.write("{\r\n");
      out.write("\twindow.status = \"Enter User Name and Password and press 'Log In' button.\";\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function changeToUpperCase()\r\n");
      out.write("{\r\n");
      out.write("\tdocument.loginform.username.value = document.loginform.username.value.toUpperCase();\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function entsub()\r\n");
      out.write("{\r\n");
      out.write("  if (window.event && window.event.keyCode == 13)\r\n");
      out.write("\t  pwbuttonclick();\r\n");
      out.write("  else\r\n");
      out.write("    return true;\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("function pwbuttonclick()\r\n");
      out.write("{\r\n");
      out.write("\tlogin(\"PW\");\r\n");
      out.write("}\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("function login(product)\r\n");
      out.write("{\r\n");
      out.write("\tgetScreenDimensions(document.loginform);\r\n");
      out.write("\r\n");
      out.write("\tif (!sso) {\r\n");
      out.write("\t\tdocument.loginform.userid.value = document.loginform.username.value;\r\n");
      out.write("\t\tdocument.loginform.passwd.value = document.loginform.password.value;\r\n");
      out.write("\t\tdocument.loginform.region.value = \"VCSTST51\";\r\n");
      out.write("\t}\r\n");
      out.write("\tif(!sso && document.loginform.userid.value == \"\")\r\n");
      out.write("\t{\r\n");
      out.write("\t\talert(\"Please enter User Name\");\r\n");
      out.write("\t\tdocument.loginform.username.focus();\r\n");
      out.write("\t\treturn;\r\n");
      out.write("\t}\r\n");
      out.write("\r\n");
      out.write("\telse if(!sso && document.loginform.passwd.value == \"\")\r\n");
      out.write("\t{\r\n");
      out.write("\t\talert(\"Please enter the Password.\");\r\n");
      out.write("\t\tdocument.loginform.password.focus();\r\n");
      out.write("\t\treturn;\r\n");
      out.write("\t}\r\n");
      out.write("\telse if (product = \"PW\") {\r\n");
      out.write("\t\tdocument.loginform.action = \"../action?action=com.csc.fsg.life.pw.web.actions.SecurityAction\";\r\n");
      out.write("\t\tdocument.loginform.submit();\r\n");
      out.write("\t}\r\n");
      out.write("\r\n");
      out.write("}//-- end of login()\r\n");
      out.write("\r\n");
      out.write("window.onload = function() {\r\n");
      out.write("\tif (sso) {\r\n");
      out.write("\t\tpwbuttonclick();\r\n");
      out.write("\t} else {\r\n");
      out.write("\t\tinit();\r\n");
      out.write("\t\tdocument.loginform.username.focus();\r\n");
      out.write("\t\t\r\n");
      out.write("\t}\r\n");
      out.write("}\r\n");
      out.write("</script>\r\n");
      out.write("</head>\r\n");
      out.write("\r\n");
      out.write("<body  style=\"margin:0; padding:0\" class=\"loginbody\">\r\n");
      out.write("\r\n");
      out.write("<form name=\"loginform\" method=\"post\">\r\n");
      out.write("    <input TYPE=\"hidden\" name=\"search\" value=\"0\"/>\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"passwd\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"userid\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"pwaction\" VALUE=\"LOGIN\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"screen_width\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"screen_height\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"region\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"appKey\" VALUE= \"");
      out.print(appKey);
      out.write("\" />\r\n");
      out.write("\t<INPUT TYPE=\"hidden\" NAME=\"pw\" VALUE=\"Go To PW\" />\r\n");
      out.write("\t\r\n");
 if (request.getParameter("appKey")==null || request.getParameter("appKey").trim().length()==0) {  
      out.write("\r\n");
      out.write("\r\n");
      out.write("\t<table id=\"layoutTable\" height=\"100%\" border=\"0\" width=\"100%\" cellspacing=\"0\" cellpadding=\"0\" style=\"border: solid 2px black\">\r\n");
      out.write("\t\t<tr height=\"30px\" class=\"titlebar\">\r\n");
      out.write("\t\t\t<td width=\"100%\">\r\n");
      out.write("\t\t\t\t<table cellpadding=\"2\" border=\"0\" width=\"100%\" style=\"border-bottom: solid 2px red;\">\r\n");
      out.write("\t\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t    <td width=\"80\">\r\n");
      out.write("\t\t\t\t\t     <a href=\"http://www.csc.com/\"><img border=\"0\" alt=\"CSC Home Page\" src=\"");
      out.print(imageURL);
      out.write("/cscloginlogo.gif\"></img></a>\r\n");
      out.write("\t\t\t\t\t    </td>\r\n");
      out.write("\t\t\t\t\t    <td align=\"left\" class=\"loginMessageText3\">\r\n");
      out.write("\t\t\t\t\t\t   <img border=\"0\" src=\"");
      out.print(imageURL);
      out.write("/pplus.jpg\"/>\r\n");
      out.write("\t\t\t\t\t\t   Compensation Designer&nbsp;&nbsp;09.1.0\r\n");
      out.write("\t\t\t\t\t\t   </td>\r\n");
      out.write("\t\t\t\t\t\t   <!-- SHK 07/10/2013 136543 -->\r\n");
      out.write("\t    \t\t\t\t\t<td align=\"right\" style='padding-left:2px'>\r\n");
      out.write("\t\t\t\t\t\t\t\t");
      out.print( pwVersion.getImplementationVersion() );
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t\t\t\t<!-- SHK 07/10/2013 136543 -->\r\n");
      out.write("\t\t\t\t\t\t</tr>\r\n");
      out.write("\t\t\t\t</table>\r\n");
      out.write("\t\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\t<tr>\r\n");
      out.write(" \t\t<td>\r\n");
      out.write("\t\t\t<table align=\"center\" border=\"0\" cellpadding=\"10\" cellspacing=\"0\" width=\"400\">\r\n");
      out.write("                <tr>\r\n");
      out.write("\t\t    \t\t<td class=\"loginMessageText\">&nbsp;&nbsp;&nbsp;COMPENSATION DESIGNER</td>\r\n");
      out.write("\t\t\t \t</tr>\r\n");
      out.write("\t\t\t</table>\r\n");
      out.write("\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\t<tr>\r\n");
      out.write("\t\t<td align=\"center\" class=\"loginMessageText2\" style=\"padding-top:10px\">\r\n");
      out.write("\t\t\t\tPlease enter your User Name and Password.</span>\r\n");
      out.write("\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\t<tr>\r\n");
      out.write("\t\t<td colspan=\"2\" rowspan=\"1\" style=\"padding-top:10px\">\r\n");
      out.write("\r\n");
      out.write("\t\t<table align=\"center\" border=\"0\" bordercolor=\"#666666\"\r\n");
      out.write("\t\t\tbgcolor=\"#ffffff\" rules=\"none\" frame=\"box\" cellpadding=\"10\"\r\n");
      out.write("\t\t\tcellspacing=\"0\" width=\"320\">\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\t\t\t\t<td colspan=\"2\" align=\"center\" rowspan=\"1\"></td>\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\t\t\t\t<td class=\"loginsubheaderTitle\" >User Name:</td>\r\n");
      out.write("\t\t\t\t<td ><input name=\"username\" type=\"text\" maxlength=\"16\"\r\n");
      out.write("\t\t\t\t\tsize=\"20\" onkeyup=\"enableButtons()\" onblur=\"changeToUpperCase()\" /></td>\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\r\n");
      out.write("\t\t\t\t<td class=\"loginsubheaderTitle\" >Password:</td>\r\n");
      out.write("\t\t\t\t<td ><input type=\"password\"\r\n");
      out.write("\t\t\t\t\tid=\"password\" name=\"password\" maxlength=\"16\" size=\"20\"\r\n");
      out.write("\t\t\t\t\tonkeyup=\"enableButtons()\" onkeypress=\"return entsub()\" /></td>\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t\t\r\n");
      out.write("\t\t\t\r\n");
      out.write("\t\t\t");
 if (ProductManager.getInstance().getProducts().keySet().size()>1){ 
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t<tr>\r\n");
      out.write("\t\t\t\t\t\t\t\t<td><span class=\"label\">Product</span></td>\r\n");
      out.write("\t\t\t\t\t\t\t\t<td>\r\n");
      out.write("\t\t\t\t\t\t\t\t\t<select name=\"combo\" size=\"1\" >\r\n");
      out.write("\t\t\t\t\t\t\t\t\t    ");
 
									    	Iterator products = ProductManager.getInstance().getProducts().keySet().iterator();
									    	while (products.hasNext()){
											String product = (String)products.next();
									    
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t\t\t  \t  <option value=\"");
      out.print(product);
      out.write('"');
      out.write('>');
      out.print(product);
      out.write("</option>\r\n");
      out.write("\t\t\t\t\t\t\t\t\t    ");

									    }
									    
      out.write("\r\n");
      out.write("\t\t\t\t\t\t\t\t    </select>\r\n");
      out.write("\t\t\t\t\t\t\t\t</td>\r\n");
      out.write("\t\t\t\t\t\t\t</tr>\r\n");
      out.write("\t\t\t");
 }
      out.write("\r\n");
      out.write("\t\t\t\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\t\t\t\t<td align=\"center\" colspan=\"2\" rowspan=\"1\"><input type=\"button\"\r\n");
      out.write("\t\t\t\t\tid=\"pwbutton\"  value=\"Log In\" class=\"button\"\r\n");
      out.write("\t\t\t\t\tonmouseover=\"window.status='Launch PW application.'\"\r\n");
      out.write("\t\t\t\t\tonmouseout=\"out()\" onclick=\"pwbuttonclick()\" /></td>\r\n");
      out.write("\t\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t</table>\r\n");
      out.write("\t\t</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("\r\n");
      out.write("\t<tr height=\"30%\">\r\n");
      out.write("\t\t<td valign=\"bottom\" style=\"padding-bottom:10px\" colspan=\"2\"\r\n");
      out.write("\t\t\talign=\"center\" rowspan=\"1\">&#169;Copyright 2008, CSC. All rights reserved.</td>\r\n");
      out.write("\t</tr>\r\n");
      out.write("</table>\r\n");
      out.write("\t");
 } 
      out.write("\r\n");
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
