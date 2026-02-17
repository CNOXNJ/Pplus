package com.csc.fsg.life.common.util;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Network related utility class.
 * 
 * @author mchintal
 */
public class NetworkUtils {

	private static final Log log = LogFactory.getLog(NetworkUtils.class);
	private static String ipAddressNoDots = "";
	private static String ipAddress = "";

	static {
		initIpAddress();
	}

	/**
	 * Initializes the IP address.
	 */
	private static void initIpAddress() {
		InetAddress addr;
		try {
			addr = InetAddress.getLocalHost();
			ipAddress = addr.getHostAddress();
			// To escape special char '.' use \\
			ipAddressNoDots = ipAddress.replaceAll("\\.", "");

			if (log.isDebugEnabled()) {
				log.debug("Ip Address:" + ipAddress);
				log.debug("Ip Address no dots:" + ipAddressNoDots);
			}
		} catch (UnknownHostException e) {
			log.error("Could not get the IP address of the local host: ", e);
		}
	}

	/**
	 * @return Returns the ipAddress.
	 */
	public static String getIpAddress() {

		return ipAddress;
	}

	/**
	 * @return Returns the ipAddress with out any Dots ('.').
	 */
	public static String getIpAddressNoDots() {

		return ipAddressNoDots;
	}
}
