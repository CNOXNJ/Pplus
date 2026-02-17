/*
 * Created on Jan 13, 2006 To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.csc.fsg.life.pw.web.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;


/* Modifications: T0091, CCCV-E771 */

public class FileUpload {
	private String savePath, filepath, filename, contentType;

	private HashMap<String, String> fields = new HashMap<String, String>();

	public String getFilename() {
		return filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setSavePath(String sp) {
		savePath = sp;

		// Ensure it ends in a directory separator.
		if (savePath != null) {
			savePath = savePath.replace('/', File.separatorChar);
			savePath = savePath.replace('\\', File.separatorChar);
			savePath = savePath.trim();
			if (!savePath.endsWith(File.separator))
				savePath = savePath + File.separator;
		}
	}

	public String getContentType() {
		return contentType;
	}

	public String getParameter(String fieldName) {
		if (fields == null || fieldName == null)
			return null;
		return fields.get(fieldName);
	}

	public Iterator getFields() {
		return fields.entrySet().iterator();
	}

	private void setFilename(String s) {
		if (s == null)
			return;

		int pos = s.indexOf("filename=\"");
		if (pos != -1) {
			filepath = s.substring(pos + 10, s.length() - 1);
			// Windows browsers include the full path on the client
			// But Linux/Unix and Mac browsers only send the filename
			// test if this is from a Windows browser
			pos = filepath.lastIndexOf("\\");
			if (pos != -1)
				filename = filepath.substring(pos + 1);
			else
				filename = filepath;
		}
	}

	private void setContentType(String s) {
		if (s == null)
			return;

		int pos = s.indexOf(": ");
		if (pos != -1)
			contentType = s.substring(pos + 2, s.length());
	}

	public void doUpload(HttpServletRequest request) throws IOException {
		ServletInputStream in = request.getInputStream();

		byte[] line = new byte[2056];
		int i = in.readLine(line, 0, 2056);
		if (i < 3)
			return;

		// -2 discards the newline character
		int boundaryLength = i - 2;
		String boundary = new String(line, 0, boundaryLength);
		fields = new HashMap<String, String>();

		while (i != -1) {
			String newLine = new String(line, 0, i);
			// System.out.println(newLine);
			if (newLine.startsWith("Content-Disposition: form-data; name=\"")) {
				if (newLine.indexOf("filename=\"") != -1) {
					setFilename(new String(line, 0, i - 2));
					if (filename == null)
						return;
					// CCCV-E771 - incorporate session ID into filename
					filename = filename + "_" + request.getSession().getId();

					String outFilename = (savePath == null ? "" : savePath)
					        + filename;
					// System.out.println(" ... Saving to: " + outFilename);

					// Set the field name in the fields map.
					int pos = newLine.indexOf("name=\"");
					String fieldName = newLine.substring(pos
					        + "name=\"".length());
					pos = fieldName.indexOf("\"");
					fieldName = fieldName.substring(0, pos);
					// System.out.println("field: " + fieldName + " -> " +
					// filename);
					fields.put(fieldName, outFilename);

					// this is the file content
					i = in.readLine(line, 0, 2056);
					// System.out.println(line);
					setContentType(new String(line, 0, i - 2));
					i = in.readLine(line, 0, 2056);
					// System.out.println(line);

					// blank line
					i = in.readLine(line, 0, 2056);
					newLine = new String(line, 0, i);
					// System.out.println(newLine);

					FileOutputStream out = new FileOutputStream(outFilename);
					byte nextLine[] = new byte[2056];
					while (i != -1 && !newLine.startsWith(boundary)) {
						// the problem is the last line of the file content
						// contains the new line character.
						// So, we need to check if the current line is
						// the last line.
						int nexti = in.readLine(nextLine, 0, 2056);
						if ((nexti == boundaryLength + 2 || nexti == boundaryLength + 4) // + 4
						        // is
						        // eof
						        && (new String(nextLine, 0, nexti)
						                .startsWith(boundary)))
							out.write(line, 0, i - 2);
						else
							out.write(line, 0, i);

						// Swap byte array of the new line to the line variable.
						// Use a temp variable to avoid array copy.
						byte temp[] = line;
						line = nextLine;
						nextLine = temp;
						i = nexti;

						// Create a string from line. Needed for string
						// comparison with boundry.
						newLine = new String(line, 0, i);
					}

					out.close();
				} else {
					// this is a field
					// get the field name
					int pos = newLine.indexOf("name=\"");
					String fieldName = newLine.substring(pos + 6, newLine
					        .length() - 3);
					// System.out.println("fieldName:" + fieldName);

					// blank line
					i = in.readLine(line, 0, 2056);
					// System.out.println(line);
					i = in.readLine(line, 0, 2056);
					newLine = new String(line, 0, i);
					// System.out.println(newLine);
					StringBuffer fieldValue = new StringBuffer(2056);
					while (i != -1 && !newLine.startsWith(boundary)) {
						// The last line of the field
						// contains the new line character.
						// So, we need to check if the current line is
						// the last line.
						i = in.readLine(line, 0, 2056);
						// System.out.println(line);
						if ((i == boundaryLength + 2 || i == boundaryLength + 4) // + 4
						        // is
						        // eof
						        && (new String(line, 0, i).startsWith(boundary)))
							fieldValue.append(newLine.substring(0, newLine
							        .length() - 2));
						else
							fieldValue.append(newLine);
						newLine = new String(line, 0, i);
					}

					// System.out.println("fieldValue:" +
					// fieldValue.toString());
					fields.put(fieldName, fieldValue.toString());
				}
			}

			i = in.readLine(line, 0, 2056);

		} // end while
	}

	/**
	 * @return
	 */
	public String getSavePath() {
		return savePath;
	}

}
