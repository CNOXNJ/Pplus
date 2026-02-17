package com.csc.fsg.life.xg.managers;

import java.io.*;
import java.net.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.serverutils.FileUtil;

public class XercesClassLoader extends URLClassLoader {

	private final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	public XercesClassLoader(URL urls[], ClassLoader parent) {

		super(urls, parent);
	}

	protected synchronized Class<?> loadClass(String name, boolean resolve)
			throws ClassNotFoundException {

		// First, check if the class has already been loaded
		Class<?> c = findLoadedClass(name);
		if (c == null) {
			// If it is an apache class call
			// the special method to load it.
			if (name.startsWith("org.apache")) {
				// System.out.print("Requested class: " + name);
				String path = name.replace('.', File.separatorChar).concat(".class");
				URL classURL = findResource(path);
				if (classURL != null) {
					try {
						byte[] b = getClassBytes(classURL);
						// System.out.println(" bytes: " + b.length);

						Class<?> clz = defineClass(name, b, 0, b.length);
						return clz;
					} catch (IOException ioe) {
						log.error("", ioe);
					}
				}
				// System.out.println("");
			}

			// If class not found yet then ask the parent loader
			// to load it.
			return super.loadClass(name, resolve);
		}

		if (resolve)
			resolveClass(c);

		return c;
	}

	/**
	 * Get the bytes from the specified URL.
	 */
	private byte[] getClassBytes(URL classURL) throws IOException {

		InputStream in = null;
		try {
			in = classURL.openStream();

			// Read until end of stream is reached
			byte[] b = new byte[1024];
			int total = 0;
			int len = 0;
			while ((len = in.read(b, total, b.length - total)) != -1) {
				total += len;
				if (total >= b.length) {
					byte[] tmp = new byte[total * 2];
					System.arraycopy(b, 0, tmp, 0, total);
					b = tmp;
				}
			}

			// Trim array to correct size, if necessary
			if (total != b.length) {
				byte[] tmp = new byte[total];
				System.arraycopy(b, 0, tmp, 0, total);
				b = tmp;
			}
			return b;
		} finally {
			FileUtil.safeClose(in);
		}
	}
}
