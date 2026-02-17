package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;

import javax.servlet.http.HttpServletResponse;


/* Modifications: CCCV-E190 */

public class IncrementalResponse implements IResponse {

	private HttpServletResponse servletResponse = null;
	private PrintWriter out = null;

	private String forwardURL = null;
	private String redirectURL = null;
	private String contentType = "text/tab-separated-values";
	private OutputStream outStream = null;


	public IncrementalResponse(HttpServletResponse res) throws IOException{
		servletResponse = res;
		outStream = servletResponse.getOutputStream();
		out = new PrintWriter(outStream,false);
	}

	public void println(String res) {
		out.println(res);
	}

	public void print(String res) {
		out.print(res);
	}

	public void print(int res) {
		out.print(res);
	}

	public void print(char res) {
		out.print(res);
	}

	public void setHeaderInfo(String key, String value) {
		servletResponse.setHeader(key, value);
	}

	public String getForwardURL() {
		return forwardURL;
	}

	public void setForwardURL(String string) {
		forwardURL = string;
	}

	public String getRedirectURL() {
		return redirectURL;
	}

	public void setRedirectURL(String string) {
		redirectURL = string;
	}
	
	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		servletResponse.setContentType(contentType);
	}

	public Object getResponse() {
		return null;
	}
	
	public void setResponse(Object buffer) {
	}

	public HashMap getHeader() {
		return null;
	}
	
	public void close() throws IOException{
		out.flush();
		out.close();
		outStream.close();
	}
	
	public boolean isIncrementalResponse(){
		return true;
	}
	
	public void writeExcelWB(org.apache.poi.hssf.usermodel.HSSFWorkbook wb) throws IOException{
		wb.write(outStream);
	}
	
	public void println(String s, boolean flush){
		println(s);
		if (flush)
			out.flush();
	}

}
