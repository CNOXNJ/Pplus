package com.csc.fsg.life.webapp.xg.common;

import java.security.MessageDigest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * This class is used to encrypt the string data. Useful to encrypt passwords.
 * 
 * @author GMIDDHA
 */
public class EncryptData {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public static String encryptString(String inValue) {
		byte[] buf = inValue.getBytes();
		StringBuffer encryptedString = new StringBuffer();

		try {
			MessageDigest algorithm = MessageDigest.getInstance("MD5");
			algorithm.reset();
			algorithm.update(buf);
			byte[] digest = algorithm.digest();
			for (int i = 0; i < digest.length; i++) {
				byte b = digest[i];
				if (b >= 0 && b <= 0xF)
					encryptedString.append("0"
							+ Integer.toHexString(0xF & digest[i]));
				else
					encryptedString.append(Integer.toHexString(0xFF & digest[i]));
			}
		} catch (Exception e) {
			log.error("", e);
		}
		if (log.isDebugEnabled()) {
			log.debug(" Encrypted String is " + encryptedString);
		}
		return encryptedString.toString();

	}

	public static void main(String[] args) {

		log.info(EncryptData.encryptString("super"));
		log.info(EncryptData.encryptString("A"));
		log.info(EncryptData.encryptString("U"));
	}
}
