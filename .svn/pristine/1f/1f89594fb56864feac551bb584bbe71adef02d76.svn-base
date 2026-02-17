package com.csc.fsg.life.xg.serverutils;

import java.io.*;

public class XGFileFilter implements FileFilter {

	private String extension = null;
	public XGFileFilter() {
		super();
	}

	public XGFileFilter(String extension) {
		super();
		this.extension = extension;
	}

	public boolean accept(File pathname) {
		if( extension == null )
			return false;
		String fileName = pathname.getName().toLowerCase().trim();
		if( fileName.endsWith(extension) )
			return true;
		return false;
	}

	public String getDescription() {
		return null;
	}

	public static void main(String[] args) {
	}
}
