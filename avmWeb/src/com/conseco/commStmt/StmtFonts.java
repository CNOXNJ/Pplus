package com.conseco.commStmt;

import com.lowagie.text.Font;
import java.awt.Color;

public class StmtFonts {
	// Font constants
	public static Font SECTION_HEADER_LARGE = new Font(Font.HELVETICA, 12, Font.BOLD, new Color(0, 0, 0));
	public static Font SECTION_HEADER_SMALL = new Font(Font.HELVETICA, 8, Font.BOLD, new Color(0, 0, 0));
	public static Font SECTION_HEADER = new Font(Font.HELVETICA, 9, Font.NORMAL, new Color(0, 0, 0));
	public static Font SECTION_FOOTER = new Font(Font.HELVETICA, 8, Font.NORMAL, new Color(0, 0, 0));
	public static Font SECTION_FOOTER_LARGE = new Font(Font.HELVETICA, 10, Font.NORMAL, new Color(0, 0, 0));
	public static Font SECTION_FOOTER_LARGE_BOLD = new Font(Font.HELVETICA, 10, Font.BOLD, new Color(0, 0, 0));
	public static Font SECTION_DEFAULT = new Font(Font.HELVETICA, 6, Font.NORMAL, new Color(0, 0, 0));
	public static Font SECTION_DEFAULT_HEADER = new Font(Font.HELVETICA, 6, Font.BOLD, new Color(0, 0, 0));
	public static Font SECTION_SUMMARY_HEADER = new Font(Font.HELVETICA, 6, Font.BOLD, new Color(0, 0, 0));
	public static Font SECTION_SUMMARY_LEGEND_HEADER = new Font(Font.HELVETICA, 6, Font.BOLDITALIC, new Color(0, 0, 0));
	public static Font SECTION_SUMMARY_HOLD_MESSAGE = new Font(Font.HELVETICA, 10, Font.BOLDITALIC, new Color(0, 0, 0));
	public static Font SECTION_SUMMARY_BLANK_PAGE = new Font(Font.HELVETICA, 10, Font.ITALIC, new Color(0, 0, 0));
	public static Font BARCODE39 = new Font(Font.getFamilyIndex("Bar Code 39 e"), 15, Font.NORMAL, new Color(0, 0, 0));

	// Alignment constants
	public static final String ALIGN_CENTER = "CENTER";
	public static final String ALIGN_LEFT = "LEFT";
	public static final String ALIGN_RIGHT = "RIGHT";
}