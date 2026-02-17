/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.rtfwriter;

import com.csc.fsg.life.pw.common.util.Constants;


/**
 * Class RTFFactory
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class RTFFactory {

	private RTFFactory() {
	}

	private static RTFFactory _instance;

	/**
	 * Method getInstance
	 * 
	 * @return
	 */

	public static synchronized RTFFactory getInstance() {

		if (_instance == null) {
			_instance = new RTFFactory();
		}

		return (_instance);
	}

	/**
	 * Method getWriter
	 * 
	 * @param product_prefix
	 * @return
	 * @throws com.csc.fsg.life.pw.web.advplansummary.SummaryException
	 */

	public static RTFWriter getWriter(String product)
	        throws Exception {

		String productPrefix = product.substring(0, 1).toUpperCase();
		String productSuffix = product.substring(1, 2);

		RTFWriter writer = null;
		char prefix = productPrefix.charAt(0);

		switch (prefix) {
			case (Constants.ANNUITY_PRODUCT_PREFIX):
				if (productSuffix.equals("5"))
					writer = new PayoutWriter();
				else
					writer = new AnnuityWriter();
				break;
			case Constants.TRAD_PRODUCT_PREFIX:
				writer = new TradWriter();
				break;
			case Constants.UNIV_PRODUCT_PREFIX:
				writer = new ULWriter();
				break;
		}
		return writer;
	}
}
