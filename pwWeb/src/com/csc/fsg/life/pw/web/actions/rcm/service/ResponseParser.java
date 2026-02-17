
package com.csc.fsg.life.pw.web.actions.rcm.service;

import java.util.ArrayList;

/* Modifications: T0091 */

public class ResponseParser{
    
    public static final String SUCCESS = "SUCCESS";

	public static final String FAILURE = "FAILURE";

	private String _result;

	private int _sqlCode;

	private int _numErrors;

	public int get_numErrors() {
		return _numErrors;
	}

	private ArrayList _errorCodes = new ArrayList();

	private ArrayList _programNames = new ArrayList();

	public ResponseParser(String rsp) {
	    parseSPResponse(rsp);
	}
	
	public ResponseParser(PWEventCopyObject rsp) {
	    parseSMResponse(rsp);
	}

	private void parseSPResponse(String rsp) {
		rsp = rsp.replace((char) 0x0, ' ');
		_result = rsp.substring(1, 8);

		String tmp = rsp.substring(8, 13).trim();
		if (tmp.length() > 0) {
			if (tmp.charAt(0) == '+')
				tmp = tmp.substring(1);
			_sqlCode = Integer.parseInt(tmp);
		} else {
			_sqlCode = 0;
		}

		tmp = rsp.substring(13, 15).trim();
		if (tmp.length() > 0)
			_numErrors = Integer.parseInt(tmp);
		else
			_numErrors = 0;

		int start = 15;
		//total error records only 10 in the copybook.
		int errorCount = (_numErrors > 10) ? 10: _numErrors; 
		for (int i = 0; i < errorCount; i++) {
			tmp = rsp.substring(start, start + 12);
			_errorCodes.add(tmp.substring(0, 4));
			_programNames.add(tmp.substring(4, 12));
			start += 12;
		}
	}
	
	
	public void parseSMResponse(PWEventCopyObject rsp) {
		_result = rsp.getRequestStatus();
		if (!isSuccessful()) {
			
			try {
				_sqlCode = rsp.getRsSqlcode().intValue();
			} catch (NumberFormatException e1) {
				_sqlCode = 0;
				//IGNORE-Problem in Copy book Generator-Not excluding leading sign
				//e1.printStackTrace();
			}
			
			try {
				_numErrors = rsp.getNoOfErrors().intValue();
			} catch (NumberFormatException e1) {
				//IGNORE-Problem 
				_numErrors = -1;
				_errorCodes.add("UNKNOWN");
				_programNames.add("UNKNOWN");
			}
			//total error records only 10 in the copybook.
			int errorCount = (_numErrors > 10) ? 10: _numErrors; 
			
			for (int i = 0; i < errorCount; i++) {
				PWEventRsErrorMessageCopyObject eobj = rsp
						.getPWEventRsErrorMessage().get(i);
				_errorCodes.add(eobj.getRsErrorCode());
				_programNames.add(eobj.getRsPrgmName());
			}
			
		}

	}

	public String getResult() {
		return _result;
	}

	public boolean isSuccessful() {
		return SUCCESS.equals(_result);
	}

	public int getSqlCode() {
		return _sqlCode;
	}

	public ArrayList getErrors() {
		ArrayList ret = new ArrayList();

		for (int i = 0; i < _errorCodes.size(); i++) {
			ret.add("Error: " + _errorCodes.get(i) + " Program: "
			        + _programNames.get(i));
		}

		return ret;
	}
}
