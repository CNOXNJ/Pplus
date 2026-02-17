/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

/**
 * @author Peter Santoro
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.StringTokenizer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;

/* Modifications: ENH961 */

/**
 * Class HttpComm
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class HttpComm {

	public static final String CUSTOM_ERROR_HEADER = "Custom-Error";

	// rpy
	public static final String SESSION_EXPIRED_ERROR_HEADER = "SessionExpired-Error";

	private static final int BUFFER_SIZE = 32768;

	private String _serverURL;

	private String _sessionId;

	private String _msg;

	private WaitCursor _waitCursor;

	private static Log _log = PWClientLogManager.getLog();

	private StringBuffer _streamData = new StringBuffer(8192);

	private StringBuffer _formData = new StringBuffer(4096);

	public static String urlSuffix = "action";

	private boolean _useGzip = false;

	/**
	 * Constructor HttpComm
	 * 
	 * @param waitCursor
	 * @param serverURL
	 */

	public HttpComm(WaitCursor waitCursor, String serverURL, boolean useGzip) {

		super();
		_waitCursor = waitCursor;
		_serverURL = serverURL;
		_useGzip = useGzip;
	}

	/**
	 * Constructor HttpComm
	 * 
	 * @param waitCursor
	 * @param serverURL
	 * @param sessionId
	 */

	public HttpComm(WaitCursor waitCursor, String serverURL, String sessionId,
	        boolean useGzip) {

		super();
		_waitCursor = waitCursor;
		_serverURL = serverURL;
		_sessionId = sessionId;
		_useGzip = useGzip;
	}

	/**
	 * Method addFormParameter
	 * 
	 * @param key
	 * @param value
	 */

	public void addFormParameter(String key, String value) {

		if (_formData.length() != 0) {
			_formData.append('&');
		}

		try {
			_formData.append(URLEncoder.encode(key,"UTF-8"));
			_formData.append('=');
			_formData.append(URLEncoder.encode(value,"UTF-8"));
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Method addStreamData
	 * 
	 * @param data
	 * @param appendEOL
	 */

	public void addStreamData(String data, boolean appendEOL) {

		_streamData.append(data);

		if (appendEOL) {
			_streamData.append('\n');
		}
	}

	private void clearFormData() {
		_formData.setLength(0);
	}

	private void clearStreamData() {
		_streamData.setLength(0);
	}

	private static String debugString(String s, char match, char replace) {

		StringBuffer sb = new StringBuffer(160);

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			if (c == match) {
				c = replace;
			}

			sb.append(c);
		}

		return sb.toString();
	}

	private HttpURLConnection getHttpURLConnection(String urlSuffix,
	        String contentType, boolean fGzip) throws MalformedURLException,
	        IOException, ProtocolException {

		HttpURLConnection huc = null;
		StringBuffer sb = new StringBuffer(160);

		sb.append(_serverURL);
		sb.append(urlSuffix);

		URL url = new URL(sb.toString());

		huc = (HttpURLConnection) url.openConnection();
		huc.setUseCaches(false);
		huc.setDoOutput(true);
		huc.setDoInput(true);
		huc.setRequestMethod("POST");
		huc.setRequestProperty("Accept", "text/plain");
		huc.setRequestProperty("Content-type", contentType);

		if (fGzip) {
			huc.setRequestProperty("Accept-Encoding", "x-gzip");
		}
		if (_sessionId != null) {
			//System.out.println("SessionID " + _sessionId);
			huc.setRequestProperty("Cookie", "JSESSIONID=" + _sessionId);
		}

		return huc;
	}

	/**
	 * Method getMessage
	 * 
	 * @return
	 */

	public String getMessage() {
		return _msg;
	}

	/**
	 * Insert the method's description here. Creation date: (09/18/2001 11:10:05
	 * AM)
	 * 
	 * @return java.lang.String
	 */

	public String getSessionId() {
		return _sessionId;
	}

	/**
	 * Method postForm
	 * 
	 * @param urlSuffix
	 * @param reader
	 * @param fGzip
	 * @return
	 * @throws Exception
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	private int postForm(String urlSuffix, IHttpCommReader reader, boolean fGzip)
	        throws MalformedURLException, IOException, Exception {

		int rc = 500;
		int lines = 0;
		long startTime = System.currentTimeMillis();
		HttpURLConnection huc = null;
		OutputStream os = null;

		try {
			if (_waitCursor != null) {
				_waitCursor.on();
			}

			_msg = null;

			huc = getHttpURLConnection(urlSuffix,
			        "application/x-www-form-urlencoded", fGzip);

			os = huc.getOutputStream();
			os.write(_formData.toString().getBytes());
			os.flush();

			huc.connect();

			lines = readResults(huc, fGzip, reader);
		} finally {
			if (_waitCursor != null) {
				_waitCursor.off();
			}

			if (os != null) {
				os.close();
			}

			if (huc != null) {
				rc = huc.getResponseCode();

				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}
				// rpy
				String hdrFldKey;
				// change this to 0 and you'll be sorrrrrrrrrrrrry
				int ii = 1;

				while ((hdrFldKey = huc.getHeaderFieldKey(ii)) != null) {
					if (hdrFldKey.startsWith(SESSION_EXPIRED_ERROR_HEADER)) {
						_msg = hdrFldKey;
						break;
					}
					ii++;
				}
				// rpy
			}
			_log.debug("postForm returned " + rc + " " + _msg);
			_log.debug("postForm msecs: "
			        + (System.currentTimeMillis() - startTime) + ", lines: "
			        + lines);

			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	/**
	 * Method getSession
	 * 
	 * @param urlSuffix
	 * @return
	 * @throws Exception
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int getSession() throws MalformedURLException, IOException,
	        Exception {

		int rc = 500;
		int lines = 0;
		long startTime = System.currentTimeMillis();
		HttpURLConnection huc = null;
		OutputStream os = null;
		String jSessionId = null;

		try {
			if (_waitCursor != null) {
				_waitCursor.on();
			}

			_msg = null;

			huc = getHttpURLConnection(urlSuffix,
			        "application/x-www-form-urlencoded", false);

			os = huc.getOutputStream();
			os.write(_formData.toString().getBytes());
			os.flush();

			huc.connect();

			jSessionId = huc.getHeaderField("Set-Cookie");
			StringTokenizer stringTokenizer1 = new StringTokenizer(jSessionId,
			        "=");

			stringTokenizer1.nextToken();
			StringTokenizer stringTokenizer2 = new StringTokenizer(
			        stringTokenizer1.nextToken(), ";");

			_sessionId = stringTokenizer2.nextToken();

		} finally {
			if (_waitCursor != null) {
				_waitCursor.off();
			}

			if (os != null) {
				os.close();
			}

			if (huc != null) {
				rc = huc.getResponseCode();

				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}
			}

			_log.debug("getSession returned " + rc + " " + _msg);
			_log.debug("getSession msecs: "
			        + (System.currentTimeMillis() - startTime) + ", lines: "
			        + lines);
			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	private int postForm(String urlSuffix, StringBuffer results, boolean fGzip)
	        throws MalformedURLException, IOException {

		int rc = 500;
		int lines = 0;
		long startTime = System.currentTimeMillis();
		HttpURLConnection huc = null;
		OutputStream os = null;

		try {
			if (_waitCursor != null) {
				_waitCursor.on();
			}

			results.setLength(0);
			_msg = null;

			huc = getHttpURLConnection(urlSuffix,
			        "application/x-www-form-urlencoded", fGzip);

			os = huc.getOutputStream();
			os.write(_formData.toString().getBytes());
			os.flush();

			huc.connect();

			lines = readResults(huc, fGzip, results);

		} finally {
			if (_waitCursor != null) {
				_waitCursor.off();
			}

			if (os != null) {
				os.close();
			}

			if (huc != null) {
				rc = huc.getResponseCode();
				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}

				// rpy
				String hdrFldKey;
				// change this to 0 and you'll be sorrrrrrrrrrrrry
				int ii = 1;

				while ((hdrFldKey = huc.getHeaderFieldKey(ii)) != null) {
					if (hdrFldKey.startsWith(SESSION_EXPIRED_ERROR_HEADER)) {
						_msg = hdrFldKey;
						break;
					}
					ii++;
				}
				// rpy
			}
			_log.debug("postForm returned " + rc + " " + _msg);
			_log.debug("postForm msecs: "
			        + (System.currentTimeMillis() - startTime) + ", lines: "
			        + lines + ", bytes: " + results.length());
			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	// ENH961 - added postFormIncremental
	public HttpURLConnection postFormIncremental()
	        throws MalformedURLException, IOException {

		HttpURLConnection huc = null;
		OutputStream os = null;

		addFormParameter(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true");
		try {
			_msg = null;

			huc = getHttpURLConnection(urlSuffix, "application/x-www-form-urlencoded", false);

			os = huc.getOutputStream();
			os.write(_formData.toString().getBytes());
			os.flush();

			huc.connect();
		} finally {
			if (os != null) {
				os.close();
			}

			clearFormData();
			if (huc != null) {
				int rc = huc.getResponseCode();
				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}

				// rpy
				String hdrFldKey;
				// change this to 0 and you'll be sorrrrrrrrrrrrry
				int ii = 1;

				while ((hdrFldKey = huc.getHeaderFieldKey(ii)) != null) {
					if (hdrFldKey.startsWith(SESSION_EXPIRED_ERROR_HEADER)) {
						_msg = hdrFldKey;
						break;
					}
					ii++;
				}
				// rpy
				_log.debug("postFormIncremental returned " + rc + " " + _msg);
			}
		}

		return huc;
	}

	private int postStream(String urlSuffix, IHttpCommReader reader,
	        boolean fGzip) throws MalformedURLException, IOException, Exception {

		int rc = 500;
		int lines = 0;
		long startTime = System.currentTimeMillis();
		HttpURLConnection huc = null;
		GZIPOutputStream gos = null;
		OutputStream os = null;

		try {
			if (_waitCursor != null) {
				_waitCursor.on();
			}

			_msg = null;

			huc = getHttpURLConnection(urlSuffix, "text/plain", fGzip);

			if (fGzip) {
				huc.setRequestProperty("Content-Encoding", "x-gzip");
				gos = new GZIPOutputStream(huc.getOutputStream());
				gos.write(_streamData.toString().getBytes());
				gos.finish();
			} else {
				os = huc.getOutputStream();
				os.write(_streamData.toString().getBytes());
				os.flush();
			}

			huc.connect();

			lines = readResults(huc, fGzip, reader);
		} finally {
			if (_waitCursor != null) {
				_waitCursor.off();
			}

			if (gos != null) {
				gos.close();
			} else if (os != null) {
				os.close();
			}

			if (huc != null) {
				rc = huc.getResponseCode();

				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}
				// rpy
				String hdrFldKey;
				// change this to 0 and you'll be sorrrrrrrrrrrrry
				int ii = 1;

				while ((hdrFldKey = huc.getHeaderFieldKey(ii)) != null) {
					if (hdrFldKey.startsWith(SESSION_EXPIRED_ERROR_HEADER)) {
						_msg = hdrFldKey;
						break;
					}
					ii++;
				}

			}

			_log.debug("postStream returned " + rc + " " + _msg);
			_log.debug("postStream msecs: "
			        + (System.currentTimeMillis() - startTime) + ", lines: "
			        + lines);

			if (huc != null) {
				huc.disconnect();
			}

			clearStreamData();
		}

		return rc;
	}

	/**
	 * Method postStream
	 * 
	 * @param urlSuffix
	 * @param results
	 * @param fGzip
	 * @return
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	private int postStream(String urlSuffix, StringBuffer results, boolean fGzip)
	        throws MalformedURLException, IOException {

		int rc = 500;
		int lines = 0;
		long startTime = System.currentTimeMillis();
		HttpURLConnection huc = null;
		GZIPOutputStream gos = null;
		OutputStream os = null;

		try {
			if (_waitCursor != null) {
				_waitCursor.on();
			}

			results.setLength(0);
			_msg = null;

			huc = getHttpURLConnection(urlSuffix, "text/plain", fGzip);

			if (fGzip) {
				huc.setRequestProperty("Content-Encoding", "x-gzip");
				gos = new GZIPOutputStream(huc.getOutputStream());
				gos.write(_streamData.toString().getBytes());
				gos.finish();
			} else {
				os = huc.getOutputStream();
				os.write(_streamData.toString().getBytes());
				os.flush();
			}

			huc.connect();

			lines = readResults(huc, fGzip, results);
		} finally {
			if (_waitCursor != null) {
				_waitCursor.off();
			}

			if (gos != null) {
				gos.close();
			} else if (os != null) {
				os.close();
			}

			if (huc != null) {
				rc = huc.getResponseCode();

				if ((_msg = huc.getHeaderField(CUSTOM_ERROR_HEADER)) == null) {
					_msg = huc.getResponseMessage();
				}
				// rpy
				String hdrFldKey;
				// change this to 0 and you'll be sorrrrrrrrrrrrry
				int ii = 1;

				while ((hdrFldKey = huc.getHeaderFieldKey(ii)) != null) {
					if (hdrFldKey.startsWith(SESSION_EXPIRED_ERROR_HEADER)) {
						_msg = hdrFldKey;
						break;
					}
					ii++;
				}
				// rpy
			}
			_log.debug("postStream returned " + rc + " " + _msg);
			_log.debug("postStream msecs: "
			        + (System.currentTimeMillis() - startTime) + ", lines: "
			        + lines + ", bytes: " + results.length());

			if (huc != null) {
				huc.disconnect();
			}

			clearStreamData();
		}

		return rc;
	}

	private int readResults(HttpURLConnection huc, boolean fGzip,
	        IHttpCommReader reader) throws Exception {

		int lines = 0;
		BufferedReader br = null;
		InputStreamReader isr = null;

		try {
			if (huc.getResponseCode() != 200) {
				return 0;
			}

			InputStream is = huc.getInputStream();

			if (fGzip) {
				GZIPInputStream gis = new GZIPInputStream(is, BUFFER_SIZE);

				isr = new InputStreamReader(gis);
			} else {
				isr = new InputStreamReader(is);
			}

			br = new BufferedReader(isr, BUFFER_SIZE);

			lines = reader.read(br);
		} finally {
			if (br != null) {
				br.close();
			}
		}

		return lines;
	}

	private int readResults(HttpURLConnection huc, boolean fGzip,
	        StringBuffer results) throws IOException {

		int lines = 0;
		BufferedReader br = null;
		InputStreamReader isr = null;

		try {
			if (huc.getResponseCode() != 200) {
				return 0;
			}

			InputStream is = huc.getInputStream();

			if (fGzip) {
				GZIPInputStream gis = new GZIPInputStream(is, BUFFER_SIZE);

				isr = new InputStreamReader(gis);
			} else {
				isr = new InputStreamReader(is);
			}

			br = new BufferedReader(isr, BUFFER_SIZE);

			String line;

			while ((line = br.readLine()) != null) {
				if (line.length() == 0) { // ignore blank lines from JSPs
					continue;
				}

				_log.debug("results: " + debugString(line, '\t', '#'));

				lines++;
				results.append(line);
				results.append('\n');
			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		return lines;
	}

	public int postForm(Object obj, boolean fGzip)
	        throws MalformedURLException, IOException, Exception {
		int rc = -1;

		if (!_useGzip) {
			_log.debug(" gZIP is disabled ");
			fGzip = false;
		}

		if (obj instanceof StringBuffer)
			rc = postForm(urlSuffix, (StringBuffer) obj, fGzip);

		if (obj instanceof IHttpCommReader)
			rc = postForm(urlSuffix, (IHttpCommReader) obj, fGzip);

		return rc;
	}

	public int postStream(Object obj, boolean fGzip)
	        throws MalformedURLException, IOException, Exception {
		int rc = -1;

		if (!_useGzip) {
			_log.debug(" gZIP is disabled ");
			fGzip = false;
		}

		if (obj instanceof StringBuffer)
			rc = postStream(urlSuffix, (StringBuffer) obj, fGzip);

		if (obj instanceof IHttpCommReader)
			rc = postStream(urlSuffix, (IHttpCommReader) obj, fGzip);

		return rc;
	}

}
