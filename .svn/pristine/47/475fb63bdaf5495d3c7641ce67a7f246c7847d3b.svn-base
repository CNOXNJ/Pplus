/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.communication;

import java.io.*;
import java.net.*;
import java.util.zip.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.clientutils.WaitCursor;

/**
 * Sends and recieves objects from the server.
 */
public class HttpObjectComm {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	/** The Constant CUSTOM_ERROR_HEADER. */
	public static final String CUSTOM_ERROR_HEADER = "Custom-Error";

	/**
	 * Instantiates a new http object comm.
	 */
	private HttpObjectComm() {

	}

	/**
	 * Establishes a connection to the specified Server URL and returns the
	 * connection Object.
	 * 
	 * @param url the url
	 * @return the connection
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static URLConnection getConnection(String url) throws IOException {

		URL u = new URL(url);
		URLConnection con = u.openConnection();
		con.setDoInput(true);
		con.setDoOutput(true);
		con.setUseCaches(false);
		con.setRequestProperty("Content-type", "application/octet-stream");
		con.setAllowUserInteraction(false);
		return con;
	}

	/**
	 * Sends object to the specified server URL.
	 * 
	 * @param url the url
	 * @param obj the obj
	 * @param gzip the gzip
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static void sendObject(String url, Object obj, boolean gzip)
			throws IOException {

		URLConnection con = getConnection(url);
		OutputStream outStream = null;
		BufferedOutputStream bos = new BufferedOutputStream(
				con.getOutputStream(), 72000);
		if (gzip)
			outStream = new GZIPOutputStream(bos);
		else
			outStream = bos;

		ObjectOutputStream out = new ObjectOutputStream(outStream);
		if (obj != null) {
			out.writeObject(obj);
		}
		out.close();
	}

	/**
	 * Sends object to the specified server URL. Shows wait cursor while
	 * communicating with the server.
	 * 
	 * @param url the url
	 * @param obj the obj
	 * @param gzip the gzip
	 * @param waitCursor the wait cursor
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static void sendObject(String url, Object obj, boolean gzip,
			WaitCursor waitCursor) throws IOException {

		try {
			if (waitCursor != null) {
				waitCursor.on();
			}
			sendObject(url, obj, gzip);
		} finally {
			if (waitCursor != null) {
				waitCursor.off();
			}
		}
	}

	/**
	 * Converts byte array to object.
	 * 
	 * @param b the b
	 * @return the object
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	public static Object convertByteArrayToObject(byte[] b) throws IOException, ClassNotFoundException {
		ObjectInputStream in = null;
		Object retObject = null;
		try {
			in = new ObjectInputStream(new ByteArrayInputStream(b));
			retObject = in.readObject();
		} finally {
			if (in != null)
				in.close();
		}
		return retObject;
	}

	/**
	 * Receives object from the specified server URL.
	 * 
	 * @param url the url
	 * @param gzip the gzip
	 * @return the object
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	public static Object receiveObject(String url, boolean gzip)
			throws IOException, ClassNotFoundException {

		URLConnection con = getConnection(url);

		ObjectInputStream in = null;
		InputStream inStream = null;
		byte[] b;
		try {
			BufferedInputStream bis = new BufferedInputStream(
					con.getInputStream(), 72000);
			if (gzip)
				inStream = new GZIPInputStream(bis);
			else
				inStream = bis;
			in = new ObjectInputStream(inStream);
			b = (byte[]) in.readObject();
		} finally {
			if (in != null) {
				in.close();
			}
		}
		return convertByteArrayToObject(b);
	}

	/**
	 * Receives object from the specified server URL.Shows wait cursor while
	 * communicating with the server.
	 * 
	 * @param url the url
	 * @param gzip the gzip
	 * @param waitCursor the wait cursor
	 * @return the object
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	public static Object receiveObject(String url, boolean gzip,
			WaitCursor waitCursor) throws IOException, ClassNotFoundException {

		try {
			if (waitCursor != null) {
				waitCursor.on();
			}
			return receiveObject(url, gzip);
		} finally {
			if (waitCursor != null) {
				waitCursor.off();
			}
		}
	}

	/**
	 * Sends an object to the specified server URL and returns the object sent
	 * by the server. In other words sending and recieving in one method.
	 * 
	 * @param url the url
	 * @param obj the obj
	 * @param gzip the gzip
	 * @return the object
	 * @throws XgHttpCommException the xg http comm exception
	 */
	public static Object postObject(String url, Object obj, boolean gzip)
			throws XgHttpCommException {

		URLConnection con = null;
		try {
			// URLConnection con = getConnection(url);
			con = getConnection(url);

			OutputStream outStream = null;
			BufferedOutputStream bos = new BufferedOutputStream(
					con.getOutputStream(), 72000);

			if (gzip)
				outStream = new GZIPOutputStream(bos);
			else
				outStream = bos;

			ObjectOutputStream out = new ObjectOutputStream(outStream);

			if (obj != null)
				out.writeObject(obj);

			out.flush();
			out.close();

			InputStream inStream = null;
			BufferedInputStream bis = new BufferedInputStream(
					con.getInputStream(), 72000);
			if (gzip)
				inStream = new GZIPInputStream(bis);
			else
				inStream = bis;

			ObjectInputStream in = new ObjectInputStream(inStream);

			byte[] b = (byte[]) in.readObject();
			in.close();
			return convertByteArrayToObject(b);

		} catch (Throwable th) {
			log.error("", th);
			String errMessage = th.getMessage();
			if (con != null) {
				errMessage = con.getHeaderField(CUSTOM_ERROR_HEADER);
				if (errMessage == null) {
					errMessage = th.getMessage();
				}
			}
			throw new XgHttpCommException(errMessage);
		}

		// return null;
	}

	/**
	 * Sends an object to the specified server URL and returns the object sent
	 * by the server. In other words sending and recieving in one method.Shows
	 * wait cursor while communicating with the server.
	 * 
	 * @param url the url
	 * @param obj the obj
	 * @param gzip the gzip
	 * @param waitCursor the wait cursor
	 * @return the object
	 * @throws XgHttpCommException the xg http comm exception
	 */
	public static Object postObject(String url, Object obj, boolean gzip,
			WaitCursor waitCursor) throws XgHttpCommException {

		try {
			if (waitCursor != null) {
				waitCursor.on();
			}
			return postObject(url, obj, gzip);
		} finally {
			if (waitCursor != null) {
				waitCursor.off();
			}
		}
	}
}
