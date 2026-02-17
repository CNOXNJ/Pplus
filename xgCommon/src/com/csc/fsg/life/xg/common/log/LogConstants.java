package com.csc.fsg.life.xg.common.log;

/**
 * Use the constants included in this for creating the commons logging objects
 * for logging. <br>
 * For Example: Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
 */
public final class LogConstants {

	/** The Constant SERVER_LOG. Use this for server side logging */
	public static final String SERVER_LOG = "com.csc.fsg.life.xg.server";

	/** The Constant RUNTIME_LOG. For runtime logging */
	public static final String RUNTIME_LOG = "com.csc.fsg.life.xg.runtime";

	/** The Constant APPLET_LOG. Only for applet */
	public static final String APPLET_LOG = "com.csc.fsg.life.xg.applet";

	/**
	 * The Constant COMMON_LOG. For common packages between designer and
	 * services
	 */
	public static final String COMMON_LOG = "com.csc.fsg.life.xg.common";

	/** The Constant IMPORT_ERROR. For errors in import process */
	public static final String IMPORT_ERROR = "com.csc.fsg.life.xg.import.error";

	/** The Constant IMPORT_OUT. For normal logging in import process */
	public static final String IMPORT_OUT = "com.csc.fsg.life.xg.import.out";

	/** The Constant EXPORT_ERROR. For errors in export process */
	public static final String EXPORT_ERROR = "com.csc.fsg.life.xg.export.error";

	/** The Constant EXPORT_OUT. For normal logging in export process */
	public static final String EXPORT_OUT = "com.csc.fsg.life.xg.export.out";
}
