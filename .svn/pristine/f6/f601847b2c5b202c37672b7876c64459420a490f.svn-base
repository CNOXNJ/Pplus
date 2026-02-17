/*
 * Created on Aug 28, 2006
 */
package com.csc.fsg.life.xg.schema.parser;

import java.io.*;
import java.util.*;
import java.util.zip.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * JarResources: JarResources maps all resources included in a Zip or Jar file.
 * Additionaly, it provides a method to extract one as a blob.
 */
public final class JarResources {

	private static final Log log = LogFactory.getLog(JarResources.class);
	// jar resource mapping tables
	private Map<String, Integer> htSizes = new Hashtable<String, Integer>();
	private Map<String, byte[]> htJarContents = new Hashtable<String, byte[]>();
	private List<String> jarFiles;

	/**
	 * creates a JarResources. It extracts all resources from a Jar into an
	 * internal hashtable, keyed by resource names.
	 * 
	 * @param jarNames a jar or zip file
	 */
	public JarResources(List<String> jarNames) {
		this.jarFiles = jarNames;
		initJars();
	}

	/**
	 * Extracts a jar resource as a blob.
	 * 
	 * @param name a resource name.
	 */
	public byte[] getResource(String name) {
		return htJarContents.get(name);
	}

	private void initJars() {
		for (String jarFileName : jarFiles) {
			load(jarFileName);
		}
	}

	/** initializes internal hash tables with Jar file resources. */
	private void load(String jarFileName) {
		FileInputStream fis = null;
		BufferedInputStream bis = null;
		ZipInputStream zis = null;
		try {
			// extracts just sizes only.
			ZipFile zf = new ZipFile(jarFileName);
			Enumeration<? extends ZipEntry> e = zf.entries();
			while (e.hasMoreElements()) {
				ZipEntry ze = e.nextElement();
				htSizes.put(ze.getName(), new Integer((int) ze.getSize()));
			}
			zf.close();

			// extract resources and put them into the hashtable.
			fis = new FileInputStream(jarFileName);
			bis = new BufferedInputStream(fis);
			zis = new ZipInputStream(bis);
			ZipEntry ze = null;
			while ((ze = zis.getNextEntry()) != null) {
				if (ze.isDirectory()) {
					continue;
				}

				int size = (int) ze.getSize();
				// -1 means unknown size.
				if (size == -1) {
					size = htSizes.get(ze.getName()).intValue();
				}

				byte[] b = new byte[size];
				int rb = 0;
				int chunk = 0;
				while ((size - rb) > 0) {
					chunk = zis.read(b, rb, size - rb);
					if (chunk == -1) {
						break;
					}
					rb += chunk;
				}

				// add to internal resource hashtable
				htJarContents.put(ze.getName(), b);

			}
		} catch (NullPointerException e) {
			log.error("done.", e);
		} catch (FileNotFoundException e) {
			log.error("", e);
		} catch (IOException e) {
			log.error("", e);
		} finally {
			try {
				FileUtil.safeClose(zis);
				FileUtil.safeClose(bis);
				FileUtil.safeClose(fis);
			} catch (IOException e) {
				log.error("", e);
			}
		}
	}

	/**
	 * Dumps a zip entry into a string.
	 * 
	 * @param ze a ZipEntry
	 */
	private String dumpZipEntry(ZipEntry ze) {
		StringBuffer sb = new StringBuffer();
		if (ze.isDirectory()) {
			sb.append("d ");
		} else {
			sb.append("f ");
		}

		if (ze.getMethod() == ZipEntry.STORED) {
			sb.append("stored   ");
		} else {
			sb.append("defalted ");
		}

		sb.append(ze.getName());
		sb.append("\t");
		sb.append("" + ze.getSize());
		if (ze.getMethod() == ZipEntry.DEFLATED) {
			sb.append("/" + ze.getCompressedSize());
		}
		return (sb.toString());
	}
}
