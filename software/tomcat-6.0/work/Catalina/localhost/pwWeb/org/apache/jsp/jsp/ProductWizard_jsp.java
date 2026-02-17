package org.apache.jsp.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.web.config.*;

public final class ProductWizard_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList(1);
    _jspx_dependants.add("/jsp/loginTest.jsp");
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
      			"error.jsp", true, 16384, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;

      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");

try{
	if ( session.getAttribute("pwUser") == null )
		response.sendRedirect("login.jsp");
}catch(Exception e) {
	e.printStackTrace();
}

      out.write('\r');
      out.write('\n');
      out.write("\r\n");
      out.write("\r\n");

	User user = (User) session.getAttribute("pwUser");
	String system = user.getProductSelected();
	ProductObject productObj = ProductManager.getInstance().getProduct(system);

      out.write("\r\n");
      out.write("\r\n");
      out.write("<HTML>\r\n");
      out.write("<HEAD>\r\n");
      out.write("<TITLE>");
      out.print(productObj.getName());
      out.write("</TITLE>\r\n");
      out.write("<script src=\"pwjsp.js\"></SCRIPT>\r\n");
      out.write("<script src=\"deployJava.js\"></script>\r\n");
      out.write("</HEAD>\r\n");
      out.write("\r\n");
      out.write("<BODY STYLE=\"margin: 0px 0px 0px 0px\">\r\n");
      out.write("\r\n");
      out.write("\t<script>\r\n");
      out.write("\t\r\n");
      out.write("\t\t var attributes = \r\n");
      out.write("\t\t{ \r\n");
      out.write("\t\t\tname:'wizard',\r\n");
      out.write("\t\t\tcodebase:'.',\r\n");
      out.write("\t\t\tcode:'com.csc.fsg.life.pw.client.ProductWizardApplet',\r\n");
      out.write("\t\t\tarchive: 'pwClient.jar,pwCommon.jar,lifeCommon.jar,looks-2.2.1.jar,forms-1.2.1.jar,commons-logging-1.1.1.jar,jcalendar-1.3.2.jar,sunxacml-1.2.jar',\r\n");
      out.write("\t\t\twidth:'100%',\r\n");
      out.write("\t\t\theight:'100%'\r\n");
      out.write("\t\t}\r\n");
      out.write("\r\n");
      out.write("\t\tvar parameters = \r\n");
      out.write("\t\t{\r\n");
      out.write("\t\t\t user: '");
      out.print(user.getUserId());
      out.write("',\r\n");
      out.write("\t\t\t contextpath: '");
      out.print(request.getContextPath());
      out.write("',\r\n");
      out.write("\t\t\t colorTheme: '");
      out.print(productObj.getColorTheme());
      out.write("',\r\n");
      out.write("\t\t\t system: '");
      out.print(user.getProductSelected());
      out.write("',\r\n");
      out.write("\t\t\t productName: '");
      out.print(productObj.getName());
      out.write("',\r\n");
      out.write("\t\t\t productVersion: '");
      out.print(productObj.getVersion());
      out.write("',\r\n");
      out.write("\t\t\t v1mode: ");
      out.print(productObj.getInstallBean().isV1mode());
      out.write(",\r\n");
      out.write("\t\t\t draggable: true\r\n");
      out.write("\r\n");
      out.write("\t\t}\r\n");
      out.write("\r\n");
      out.write("\t\tvar version = '1.6.0'\r\n");
      out.write("\r\n");
      out.write("\t\tdeployJava.runApplet(attributes, parameters, version); \r\n");
      out.write("\t\t\t\r\n");
      out.write("\t\t//deployJava.createWebStartLaunchButton(\"app/launch.jnlp\", \"1.6.0\");\r\n");
      out.write("\r\n");
      out.write("\t </script>\r\n");
      out.write("\r\n");
      out.write("</BODY>\r\n");
      out.write("</HTML>\r\n");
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
