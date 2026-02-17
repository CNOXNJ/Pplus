package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: CCCV-E190,V-E190, V-E105 */

public class BufferedResponse implements IResponse {

	
	private StringBuffer response = null;
	private String forwardURL = null;
	private String redirectURL = null;
	private String contentType = "text/tab-separated-values";
	private HashMap header = null;

	public BufferedResponse() {
		response = new StringBuffer();
		header = new HashMap();
	}

	public void println(String res) {
		response.append(res).append(Constants.SEOL);
	}

	public void print(String res) {
		response.append(res);
	}

	public void print(int res) {
		response.append(res);
	}

	public void print(char res) {
		response.append(res);
	}

	
	public void writeToFile(String fileName) throws IOException {
		BufferedWriter out = new BufferedWriter(new FileWriter(fileName));
		out.write(response.toString());
		out.close();
	}

	public String getContentType() {
		return contentType;
	}

	public Object getResponse() {
		return response;
	}

	public void setContentType(String string) {
		contentType = string;
	}

	public void setResponse(Object buffer) {
		response = (StringBuffer)buffer;
	}

	public HashMap getHeader() {
		return header;
	}

	public void setHeaderInfo(String key, String value) {
		if (header == null)
			header = new HashMap();
		header.put(key, value);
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

	public boolean isIncrementalResponse(){
		return false;
	}
	
	public void close()throws IOException{
	}
	
	public void writeExcelWB(org.apache.poi.hssf.usermodel.HSSFWorkbook wb) throws IOException{
	}
	
	public void println(String s, boolean flush){
		println(s);
	}
	
}
