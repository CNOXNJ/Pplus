package com.csc.fsg.life.webapp.lib.action;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;

/**
 * Helper class used to upload a file.
 **/
public class FileUpload {

	private String savePath, filepath, filename, contentType;
	private Map<String, String> fields = new HashMap<String, String>();

	/**
	 * Returns the Filename property.
	 * 
	 * @return the Filename property.
	 **/
	public String getFilename() {
		return filename;
	}

	/**
	 * Returns the file path (where the file was uploaded from).
	 **/
	public String getFilepath() {
		return filepath;
	}

	/**
	 * Sets the SavePath property.
	 * 
	 * @param sp the new value for the SavePath property.
	 **/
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

	/**
	 * Returns the ContentType property.
	 * 
	 * @return the ContentType property.
	 **/
	public String getContentType() {
		return contentType;
	}

	/**
	 * Field name/value data may come with the field. Returns the value for the
	 * specified field name.
	 **/
	public String getFieldValue(String fieldName) {
		if (fields == null || fieldName == null)
			return null;
		return (String) fields.get(fieldName);
	}

	/**
	 * Field name/value data may come with the field. Returns the list of fields
	 * as Map.Entry objects that were found.
	 **/
	public Iterator<Entry<String, String>> getFields() {
		return fields.entrySet().iterator();
	}

	/**
	 * Sets the Filename property.
	 * 
	 * @param s the new value for the Filename property.
	 * @see #getFilename
	 **/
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

	/**
	 * Sets the ContentType property.
	 * 
	 * @param s the new value for the ContentType property.
	 * @see #getContentType
	 **/
	private void setContentType(String s) {
		if (s == null)
			return;

		int pos = s.indexOf(": ");
		if (pos != -1)
			contentType = s.substring(pos + 2, s.length());
	}

	/**
	 * Do the work of the upload from the request.
	 **/
	public void doUpload(HttpServletRequest request) throws IOException {
		
		ServletInputStream in = request.getInputStream();

		byte[] line = new byte[128];
		int i = in.readLine(line, 0, 128);
		if (i < 3)
			return;

		// -2 discards the newline character
		int boundaryLength = i - 2;
		String boundary = new String(line, 0, boundaryLength);
		fields = new HashMap<String, String>();

		while (i != -1) {
			String newLine = new String(line, 0, i);
			if (newLine.startsWith("Content-Disposition: form-data; name=\"")) {
				if (newLine.indexOf("filename=\"") != -1) {
					setFilename(new String(line, 0, i - 2));
					if (filename == null)
						return;

					String outFilename = (savePath == null ? "" : savePath)
							+ filename;

					// Set the field name in the fields map.
					int pos = newLine.indexOf("name=\"");
					String fieldName = newLine.substring(pos
							+ "name=\"".length());
					pos = fieldName.indexOf("\"");
					fieldName = fieldName.substring(0, pos);
					fields.put(fieldName, outFilename);

					// this is the file content
					i = in.readLine(line, 0, 128);
					setContentType(new String(line, 0, i - 2));
					i = in.readLine(line, 0, 128);

					// blank line
					i = in.readLine(line, 0, 128);
					newLine = new String(line, 0, i);

					FileOutputStream out = new FileOutputStream(outFilename);
					byte nextLine[] = new byte[128];
					while (i != -1 && !newLine.startsWith(boundary)) {
						// the problem is the last line of the file content
						// contains the new line character.
						// So, we need to check if the current line is
						// the last line.
						int nexti = in.readLine(nextLine, 0, 128);
						if ((nexti == boundaryLength + 2 || nexti == boundaryLength + 4) // +
								// 4
								// is
								// eof
								&& (new String(nextLine, 0, nexti).startsWith(boundary)))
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
					String fieldName = newLine.substring(pos + 6, newLine.length() - 3);

					// blank line
					i = in.readLine(line, 0, 128);
					i = in.readLine(line, 0, 128);
					newLine = new String(line, 0, i);
					StringBuffer fieldValue = new StringBuffer(128);
					while (i != -1 && !newLine.startsWith(boundary)) {
						// The last line of the field
						// contains the new line character.
						// So, we need to check if the current line is
						// the last line.
						i = in.readLine(line, 0, 128);
						if ((i == boundaryLength + 2 || i == boundaryLength + 4) // +
								// 4
								// is
								// eof
								&& (new String(line, 0, i).startsWith(boundary)))
							fieldValue.append(newLine.substring(0, newLine.length() - 2));
						else
							fieldValue.append(newLine);
						newLine = new String(line, 0, i);
					}

					fields.put(fieldName, fieldValue.toString());
				}
			}
			i = in.readLine(line, 0, 128);
		}
	}
}
