package com.conseco.commStmt;

import java.io.File;
import java.net.URL;

import com.lowagie.text.Document;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfTemplate;
import com.lowagie.text.pdf.PdfWriter;

public class StmtBarcode {
	private static String FONT_LOCATION = "com" + File.separator + "conseco" + File.separator + "commStmt" + File.separator + "images" + File.separator;

	public void writeBarcode(PdfWriter writer, Document document, Agent agent, int totalPdfPages, int pageCount) throws Exception {
		// no barcodes on odd pages
		if ((pageCount % 2) == 1) {
			return;
		}

		// Set the position (x,y) and rotation (0 or 90 degrees) of the barcode image
		// default to "Trifold", 10 pages or less
		float x = 45F;
		float y = 20F;
		float rotation = 0F;

		Image barcode = this.create(writer, agent, pageCount, (pageCount == totalPdfPages));
		barcode.setRotationDegrees(rotation);
		barcode.setAbsolutePosition(x, y);
		document.add(barcode);
	}

	private Image create(PdfWriter writer, Agent agent, int pageNumber, boolean lastPage) throws Exception {
		PdfTemplate template = writer.getDirectContent().createTemplate(400, 38);
		BaseFont bfBarcode39 = BaseFont.createFont(this.getFontLocation("FRE3OF9X.TTF"), BaseFont.CP1252, BaseFont.EMBEDDED);
		String barCodeVal = this.getBarCodeValue(agent.getAgentID(), pageNumber, lastPage);
		template.beginText();
		template.setFontAndSize(bfBarcode39, 30);
		template.setTextMatrix(0, 2);
		template.showText(barCodeVal);
		template.endText();
		template.setWidth(350);
		template.setHeight(30);
		return Image.getInstance(template);
	}

	private String getBarCodeValue(String agentNumber, int pageNumber, boolean lastPage) {
		StringBuffer barCodeVal = new StringBuffer();
		StringBuffer sb = new StringBuffer();
		sb.append(agentNumber);
		sb.append("~~~~~~~~~~");
		String agtNum = sb.substring(0, 9);

		if (pageNumber <= 2) {
			// First page - back of first page, to facilitate barcode reader on folding/stuffing machine
			barCodeVal.append("*G");
		} else if (lastPage) {
			// Last page
			barCodeVal.append("*");
			barCodeVal.append(StmtBarcode.getBinPageNumber(((pageNumber + 1) / 2) % 15));
		} else {
			// All other pages
			barCodeVal.append("*0");
		}

		barCodeVal.append("00R");
		barCodeVal.append(agtNum);
		barCodeVal.append("COMST");
		barCodeVal.append(StmtBarcode.getCheckDigit(barCodeVal.toString()));
		barCodeVal.append("*");

		// Replace tilde (~) values with empty spaces
		boolean found = false;
		do {
			found = false;
			int ix = barCodeVal.indexOf("~");
			if (ix > 0) {
				found = true;
				barCodeVal.replace(ix, ix + 1, " ");
			}
		} while (found);

		return barCodeVal.toString();
	}

	private static String getBinPageNumber(int pageNumber) {
		String acBinPageNums[] = {"F", "8", "4", "C", "2", "A", "6", "E", "1",
				"9", "5", "D", "3", "B", "7"};
		return acBinPageNums[pageNumber % 15];
	}

	private static String getCheckDigit(String checkString) {
		String checkDigits[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8",
				"9", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K",
				"L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W",
				"X", "Y", "Z", "-", ".", "~", "$", "/", "+", "%"};

		int stringSum = 0;
		for (int iCheck = 0; iCheck < checkString.length(); iCheck++) {
			for (int iDigit = 0; iDigit < 43; iDigit++) {
				if (checkDigits[iDigit].equals(checkString.substring(iCheck,
						iCheck + 1))) {
					stringSum += iDigit;
					iDigit = 100;
				}
			}
		}

		int mod43 = stringSum % 43;
		return checkDigits[mod43];
	}

	public String getFontLocation(String fontFile) {
		ClassLoader classLoader = getClass().getClassLoader();
		URL url = classLoader.getResource(StmtBarcode.FONT_LOCATION + fontFile);
		return url.getFile();
	}
}
