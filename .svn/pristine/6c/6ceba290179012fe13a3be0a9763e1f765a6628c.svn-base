package com.csc.fsg.life.xg.numeric.utils;

import java.io.FileInputStream;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.serverutils.FileUtil;

public class HexViewer {

	public static void main(String[] args) {
		
		final Log log = LogFactory.getLog(HexViewer.class);
		FileInputStream fis = null;

		try {
			fis = new FileInputStream(args[0]);

			StringBuffer sb = new StringBuffer();

			int in = fis.read();
			int i = 1;

			while (in != -1) {
				sb.append(i + "::");

				i++;

				byte b = (new Integer(in)).byteValue();

				char c = (char) b;

				sb.append(c + " (");
				sb.append(NumberHelper.getHex(b) + ")");

				sb.append('\n');

				in = fis.read();
			}
			log.info(sb);
		} catch (Exception e) {
			log.error("",e);
		} finally {
			try {
				FileUtil.safeClose(fis);
			} catch (Exception e) {
				log.error(e);
			}
		}
	}
}
