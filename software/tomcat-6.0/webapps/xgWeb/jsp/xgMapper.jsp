<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">

<%@page import="com.csc.fsg.life.xg.db.EnvironmentFactory"%>
<%@page import="com.csc.fsg.life.xg.db.EnvironmentBean"%>
<%@ page import="com.csc.fsg.life.webapp.xg.common.*"%>

<HTML>
<HEAD>
<TITLE>XMLGateway Designer(Mapper)</TITLE>
</HEAD>
<BODY>

<%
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
%>
<%=sb.toString()%>


<param name="cache_option" value="Plugin" />
<param name="cache_archive" value="<%= cacheArchive %>" />
<param name="code" value="com.csc.fsg.life.xg.ui.XGApplet.class" />
<param name="codebase" value="<%= codeBase %>" />
<param name="context-path" value="<%= request.getContextPath() %>" />
<param name="mayscript" value="false" />
<param name="RuntimeURL" value="<%= runtimeURL %>" />
<param name="scriptable" value="true" />
<param name="type" value="application/x-java-applet;version=1.6" />

<%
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

%>

<%=sb.toString()%>

</BODY>
</HTML>
