package com.csc.fsg.life.xg.serverutils;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Iterator;
import java.util.List;

/**
 * Filenamefilter-implementation for accepting filenames that match a regualar
 * expression.
 */
public class RegExFilenameFilter implements FilenameFilter {

	private boolean ignoreCase = true;
	private boolean acceptDirs = true;
	private RegExpression reg;
	private List<String> fileList = null;
	private boolean listSearch = false;

	public RegExFilenameFilter(List<String> filesToSearch) {

		this(filesToSearch, true);
	}

	public RegExFilenameFilter(List<String> filesToSearch, boolean ignoreCase) {

		fileList = filesToSearch;
		listSearch = true;
		this.ignoreCase = ignoreCase;
	}

	/**
	 * Creates a Filenamefilter, that accepts all filenames, that matches the
	 * specified regular Expression.
	 */
	public RegExFilenameFilter(String pattern) {

		this(pattern, true);
	}

	/**
	 * Creates a Filenamefilter, that accepts all filenames, that matches the
	 * specified regualar Expression.
	 */
	public RegExFilenameFilter(String pattern, boolean ignoreCase) {

		this(pattern, ignoreCase, true);
	}

	/**
	 * Creates a Filenamefilter, that accepts all filenames, that matches the
	 * specified regualar Expression.
	 */
	public RegExFilenameFilter(String pattern, boolean ignoreCase,
			boolean acceptDirectories) {

		this.ignoreCase = ignoreCase;
		if (ignoreCase)
			pattern = pattern.toUpperCase();
		reg = new RegExpression(pattern);
		acceptDirs = acceptDirectories;
	}

	/**
	 * Accepts or not accepts files. All filesnames and directories, that match
	 * the given expression, are accepted.
	 */
	public boolean accept(File dir, String name) {

		if (listSearch) {
			Iterator<String> iter = fileList.iterator();
			while (iter.hasNext()) {

				String searchPattern = iter.next();
				if (ignoreCase)
					searchPattern = searchPattern.toUpperCase();

				reg = new RegExpression(searchPattern);
				boolean foundMatch = findMatch(dir, name);
				if (foundMatch)
					return true;
			}
			return false;
		}
		return findMatch(dir, name);
	}

	/**
	 * @param dir directory to be searched
	 * @param name
	 * @return true if the match is found otherwise false
	 */
	private boolean findMatch(File dir, String name) {

		String matchV = name;
		if (ignoreCase)
			matchV = name.toUpperCase();
		if (reg.match(matchV))
			return true;

		boolean foundMatch = new File(dir, name).isDirectory() && acceptDirs;
		return foundMatch;
	}
}
