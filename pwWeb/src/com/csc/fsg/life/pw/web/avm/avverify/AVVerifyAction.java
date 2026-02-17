package com.csc.fsg.life.pw.web.avm.avverify;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Connection;
import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: CCCV-E190 ,V-E190, V-E105, T0115*/

public class AVVerifyAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception{
		HashMap req = reqObj.getRequest();
		Connection conn = null;
		try {
			String schema = getRequestParam(req, "SCHEMA");
			String company = getRequestParam(req, "COMPANY");
			String product_prefix = getRequestParam(req, "PRODUCT_PREFIX");
			out.setContentType("text/html");
			AVVerify av = new AVVerify(schema, company, product_prefix);
			// CCCV-E190: call new AVVerify method to provide feedback
			// and avoid out of memory
			conn = DBConnMgr.getInstance().getConnection(schema,DBConnMgr.BUSINESS_RULES);
			av.verifyAVColumnFilter(out,conn);
			//StringBuffer sb = av.verifyAV();
			//out.print(sb.toString());
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			printHTMLMessage("Export Error",sw.toString(),out);
			sw.close();
		}finally{
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}
	
	public static void printHTMLMessage(String header,String msg, IResponse res){
		res.setContentType("text/html");
		res.println("<html>");
		res.println("<head>");
		res.println("</head>");
		res.println("<body>");
		res.println("<H1> "+header+"</H1>");
		res.println(msg);
		res.println("</pre>");
		res.println("</body>"); 
		res.println("</html>");
	}

}
