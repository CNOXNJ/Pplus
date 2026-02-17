package com.csc.fsg.life.pw.common.util;

/* Modifications: CCCV-E501 */
// CCCV-E501 - update product name and version

/**
 */
public final class ProductInfo {
	private static final String PRODUCT_NAME_WMA = "wmA Product Wizard";

	private static final String PRODUCT_VERSION_WMA = "09.1.0";

	private static final String PRODUCT_NAME_DEF = "Product Wizard";

	private static final String PRODUCT_VERSION_DEF = "3.0";

	private ProductInfo() {

	}

	public static String getProductName(String system) {
		if (Constants.SYSTEM_WMA.equalsIgnoreCase(system))
			return PRODUCT_NAME_WMA;
		return PRODUCT_NAME_DEF;
	}

	public static String getProductVersion(String system) {
		if (Constants.SYSTEM_WMA.equalsIgnoreCase(system))
			return PRODUCT_VERSION_WMA;
		return PRODUCT_VERSION_DEF;
	}
}
