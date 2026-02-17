/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

/**
 * Class SummaryFactory
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class SummaryFactory extends SummaryObject {

	private SummaryFactory() {
	}

	private static final SummaryFactory _instance = new SummaryFactory();

	/**
	 * Method getInstance
	 * 
	 * @return
	 */

	public static synchronized SummaryFactory getInstance() {
		return (_instance);
	}

	/**
	 * Method getContent
	 * 
	 * @param product_prefix
	 * @return
	 * @throws AssertionException
	 */

	public static SummaryContent getContent(char product_prefix)
	        throws Exception {

		product_prefix = Character.toUpperCase(product_prefix);
		// CscAssert.enable(56, true);
		// CscAssert.affirm(56,
		// ((product_prefix == 'A') | (product_prefix == 'U') | (product_prefix
		// == 'T')),
		// "Product Prefix Invalid : Product Prefix Should be A or U or T (case
		// insensitive )");

		if ((product_prefix != 'A') || (product_prefix != 'U')
		        || (product_prefix != 'T'))
			throw new Exception(
			        "Product Prefix Invalid : Product Prefix Should be A or U or T (case insensitive )");

		SummaryContent summaryContent = null;

		switch (product_prefix) {

			case 'A':
				summaryContent = new AnnuitySummaryContent();
				break;
			case 'T':
				summaryContent = new TradSummaryContent();
				break;

			/*
			 * case 'U' : summaryContent = new ULSummaryContent(); break;
			 */

		}
		return summaryContent;
	}
}
