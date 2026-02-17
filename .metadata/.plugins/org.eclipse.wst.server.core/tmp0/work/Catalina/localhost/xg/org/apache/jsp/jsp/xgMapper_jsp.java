package org.apache.jsp.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.webapp.xg.common.*;

public final class xgMapper_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<HTML>\r\n");
      out.write("<HEAD>\r\n");
      out.write("<TITLE>XMLGateway Designer(Mapper)</TITLE>\r\n");
      out.write("</HEAD>\r\n");
      out.write("<BODY>\r\n");
      out.write("\r\n");

	SessionData sd = (SessionData) (new SessionData().get(request));
	String envKey = sd.getUserData().getEnvironment();
	EnvironmentBean envBean = EnvironmentFactory.getEnvironment(envKey);

	if (sd == null || !sd.isLoginValid()) {
		response.sendRedirect("../jsp/login.jsp?expired=yes");
		return;
	}

	String widthStr = request.getParameter("screenWidth");
	String heightStr = request.getParameter("screenHeight");
	float width = (new Float(widthStr)).floatValue();
	float height = (new Float(heightStr)).floatValue();

	float w;
	float h;

	if (width <= 800) {
		w = (float) 0.96;
		h = (float) 0.7;
	} else if ((width > 800) && (width <= 1024)) {
		w = (float) 0.98;
		h = (float) 0.825;
	} else {
		w = (float) 0.985;
		h = (float) 0.85;
	}

	StringBuffer sb = new StringBuffer(256);

	sb.append("<div id=\"xmlgApplet\" style=\"position:absolute;left:0px; top:0px; visibility:visible; z-index:1\">");

	sb.append("<object name=\"xmlgateway\" classid=\"clsid:CAFEEFAC-0016-0000-0011-ABCDEFFEDCBA\" width=\"");
	sb.append(((int) (width * w)));
	sb.append("\" height=\"");
	sb.append(((int) (height * h)));
	sb.append("\" codebase=\"http://java.sun.com/update/1.6.0/jinstall-6u11-windows-i586.cab#Version=1,6,0,11\">");
	
	String codeBase = "../../jsp";
	String runtimeURL = "http://ehrpsnt01:9097/lifews";
	String cacheArchive = "lifeCommon.jar,xgClient.jar,xgCommon.jar,commons-logging-1.1.1.jar";

      out.write('\r');
      out.write('\n');
      out.print(sb.toString());
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<param name=\"cache_option\" value=\"Plugin\" />\r\n");
      out.write("<param name=\"cache_archive\" value=\"");
      out.print( cacheArchive );
      out.write("\" />\r\n");
      out.write("<param name=\"code\" value=\"com.csc.fsg.life.xg.ui.XGApplet.class\" />\r\n");
      out.write("<param name=\"codebase\" value=\"");
      out.print( codeBase );
      out.write("\" />\r\n");
      out.write("<param name=\"context-path\" value=\"");
      out.print( request.getContextPath() );
      out.write("\" />\r\n");
      out.write("<param name=\"mayscript\" value=\"false\" />\r\n");
      out.write("<param name=\"RuntimeURL\" value=\"");
      out.print( runtimeURL );
      out.write("\" />\r\n");
      out.write("<param name=\"scriptable\" value=\"true\" />\r\n");
      out.write("<param name=\"type\" value=\"application/x-java-applet;version=1.6\" />\r\n");
      out.write("\r\n");

	String qEnd = "\" ";
	sb.setLength(0);
	sb.append("<comment><embed name=\"xmlgateway" + qEnd);
	sb.append("code=\"com.csc.fsg.life.xg.ui.XGApplet.class" + qEnd);
	sb.append("codebase=\"" + codeBase + qEnd);
	sb.append("height=\"" + ((int) (height * h)) + qEnd);
	sb.append("width=\"" + ((int) (width * w)) + qEnd);

	sb.append("cache_option=\"Plugin" + qEnd);
	sb.append("cache_archive=\"" + cacheArchive + qEnd);
	sb.append("context-path=\"" + request.getContextPath() + qEnd);
	sb.append("mayscript=\"false" + qEnd);
	sb.append("pluginspage=\"http://java.sun.com/javase/downloads/index_jdk6.jsp" + qEnd);
	sb.append("RuntimeURL=\"" + runtimeURL + qEnd);
	sb.append("type=\"application/x-java-applet;version=1.6" + qEnd);

	sb.append(">");
	sb.append("<noembed>No JDK 1.6 support for APPLET!</noembed>");
	sb.append("</embed></comment></object>");
	sb.append("</div>");


      out.write("\r\n");
      out.write("\r\n");
      out.print(sb.toString());
      out.write("\r\n");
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
