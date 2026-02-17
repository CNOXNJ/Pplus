package com.csc.fsg.life.pw.web.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author mchintal
 */
public class RowDescWriter {

	private PrintWriter pWriter;

	public RowDescWriter(String fileName) throws IOException {
		openWriter(fileName);
	}

	private void openWriter(String fileName) throws IOException {

		File outputDir = new File(RowDescUtils.OUTPUT_DIR);
		if (!outputDir.exists())
			outputDir.mkdirs();

		File file = new File(outputDir, fileName);
		FileWriter fout = new FileWriter(file);
		pWriter = new PrintWriter(fout);
	}

	public void write(String contents) {
		pWriter.println(contents);

	}

	public void closeWriter() {
		pWriter.flush();
		pWriter.close();
		pWriter = null;
	}
}