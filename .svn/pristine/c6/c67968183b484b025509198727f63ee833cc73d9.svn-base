/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.communication;

import java.io.*;
import java.net.*;
import java.util.StringTokenizer;
import java.util.zip.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.clientutils.*;

/**
 * Class HttpComm
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public final class HttpStreamComm {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	public static final String CUSTOM_ERROR_HEADER = "Custom-Error";
	private static final int BUFFER_SIZE = 32768;

	private String _serverURL;
	private String _sessionId;
	private String _msg;
	private WaitCursor _waitCursor;
	private StringBuffer _streamData = new StringBuffer(8192);
	private StringBuffer _formData = new StringBuffer(4096);

	private StringBuffer _formDataMultiPart = new StringBuffer(8192);
	private final static String BOUNDARY = "--HttpComm-part0-aSgQ2M";
	static final String DEFAULT_CHARACTER_SET = "iso-8859-1";

	/**
	 * Constructor HttpComm
	 * @param waitCursor
	 * @param serverURL
	 * @param log
	 */

	public HttpStreamComm(WaitCursor waitCursor, String serverURL) {

		super();
		_waitCursor = waitCursor;
		_serverURL = serverURL;
	}

	/**
	 * Constructor HttpComm
	 * @param waitCursor
	 * @param serverURL
	 * @param log
	 * @param sessionId
	 */

	public HttpStreamComm(
		WaitCursor waitCursor,
		String serverURL,
		String sessionId) {

		super();
		_waitCursor = waitCursor;
		_serverURL = serverURL;
		_sessionId = sessionId;
	}

	/**
	 * Method addFormParameter 
	 * @param key
	 * @param value
	 */

	public void addFormParameter(String key, String value) {

		if (_formData.length() != 0) {
			_formData.append('&');
		}
		try {
			_formData.append(URLEncoderHelper.encode(key, "UTF-8"));
			_formData.append('=');
			_formData.append(URLEncoderHelper.encode(value, "UTF-8"));
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Method addFormParameterMultiPart 
	 * @param key
	 * @param value
	 */

	public void addFormParameterMultiPart(String key, String value) {

		if (_formDataMultiPart.length() != 0) {
			_formDataMultiPart.append('&');
		}

		try {
			_formDataMultiPart.append(URLEncoderHelper.encode(key, "UTF-8"));
			_formDataMultiPart.append('=');
			_formDataMultiPart.append(URLEncoderHelper.encode(value, "UTF-8"));
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Method addStreamData 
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

	private HttpURLConnection getHttpURLConnection(
		String urlSuffix,
		String contentType,
		boolean fGzip)
		throws MalformedURLException, IOException, ProtocolException {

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
			huc.setRequestProperty("Cookie", "JSESSIONID=" + _sessionId);
		}

		return huc;
	}

	/**
	 * Method getMessage 
	 * @return
	 */

	public String getMessage() {
		return _msg;
	}

	/**
	 * Insert the method's description here.
	 * Creation date: (09/18/2001 11:10:05 AM)
	 * @return java.lang.String
	 */

	public String getSessionId() {
		return _sessionId;
	}

	/**
	 * Method postForm 
	 * @param urlSuffix
	 * @param reader
	 * @param fGzip
	 * @return
	 *
	 * @throws Exception
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int postForm(
		String urlSuffix,
		IHttpCommReader reader,
		boolean fGzip)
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

			huc =
				getHttpURLConnection(
					urlSuffix,
					"application/x-www-form-urlencoded",
					fGzip);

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
			}

			/*
			 *           System.out.println(
			 *               "postForm msecs: "
			 *                   + (System.currentTimeMillis() - startTime)
			 *                   + ", lines: "
			 *                   + lines);
			 */

			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	/**
	 * Method getSession 
	 * @param urlSuffix
	 * @return
	 *
	 * @throws Exception
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int getSession(String urlSuffix)
		throws MalformedURLException, IOException, Exception {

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

			huc =
				getHttpURLConnection(
					urlSuffix,
					"application/x-www-form-urlencoded",
					false);

			os = huc.getOutputStream();
			os.write(_formData.toString().getBytes());
			os.flush();

			huc.connect();

			jSessionId = huc.getHeaderField("Set-Cookie");
			StringTokenizer stringTokenizer1 =
				new StringTokenizer(jSessionId, "=");

			stringTokenizer1.nextToken();
			StringTokenizer stringTokenizer2 =
				new StringTokenizer(stringTokenizer1.nextToken(), ";");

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

			/*
			 *          System.out.println(
			 *               "postForm msecs: "
			 *                   + (System.currentTimeMillis() - startTime)
			 *                   + ", lines: "
			 *                   + lines);
			 */

			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	/**
	 * Method postForm 
	 * @param urlSuffix
	 * @param results
	 * @param fGzip
	 * @return
	 *
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int postForm(String urlSuffix, StringBuffer results, boolean fGzip)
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

			huc =
				getHttpURLConnection(
					urlSuffix,
					"application/x-www-form-urlencoded",
					fGzip);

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
			}

			/*
			 *          System.out.println(
			 *               "postForm msecs: "
			 *                   + (System.currentTimeMillis() - startTime)
			 *                   + ", lines: "
			 *                   + lines
			 *                   + ", bytes: "
			 *                   + results.length());
			 */

			if (huc != null) {
				huc.disconnect();
			}

			clearFormData();
		}

		return rc;
	}

	/**
	 * Method postStream 
	 * @param urlSuffix
	 * @param reader
	 * @param fGzip
	 * @return
	 *
	 * @throws Exception
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int postStream(
		String urlSuffix,
		IHttpCommReader reader,
		boolean fGzip)
		throws MalformedURLException, IOException, Exception {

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
			}

			/*
			 *          System.out.println(
			 *               "postStream msecs: "
			 *                   + (System.currentTimeMillis() - startTime)
			 *                   + ", lines: "
			 *                   + lines); 
			 */

			if (huc != null) {
				huc.disconnect();
			}

			clearStreamData();
		}

		return rc;
	}

	/**
	 * Method postStream 
	 * @param urlSuffix
	 * @param results
	 * @param fGzip
	 * @return
	 *
	 * @throws IOException
	 * @throws MalformedURLException
	 */

	public int postStream(
		String urlSuffix,
		StringBuffer results,
		boolean fGzip)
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
			}

			/*
			 *          System.out.println(
			 *               "postStream msecs: "
			 *                   + (System.currentTimeMillis() - startTime)
			 *                   + ", lines: "
			 *                   + lines
			 *                   + ", bytes: "
			 *                   + results.length());
			 */

			if (huc != null) {
				huc.disconnect();
			}

			clearStreamData();
		}

		return rc;
	}

	private int readResults(
		HttpURLConnection huc,
		boolean fGzip,
		IHttpCommReader reader)
		throws Exception {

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

	private int readResults(
		HttpURLConnection huc,
		boolean fGzip,
		StringBuffer results)
		throws IOException {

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

	/**
	 * Insert the method's description here.
	 * Creation date: (09/18/2001 11:08:50 AM)
	 * @param sessionId java.lang.String
	 */

	public void setSessionId(String sessionId) {
		_sessionId = sessionId;
	}
}
