package com.csc.fsg.life.pw.common.log;

import java.util.logging.*;

/**
 * Class PWJdkLog: commons-logging Log wrapper for JDK 1.4 logging.
 */
public class PWJdkLog implements IPWLog {
	private static Logger _rootLogger = null;

	private Logger _log;

	private PWLogFormatter _formatter = new PWLogFormatter();

	/**
	 * Constructor for named logger
	 * 
	 * @param name -
	 *            the logger name
	 */
	public PWJdkLog(String name) {
		if (_rootLogger == null)
			initRootLogger();

		_log = Logger.getLogger(name);

		// make sure all handlers use our formatter
		Logger tmpLog = _log;
		while (tmpLog != null) {
			Handler[] handlers = tmpLog.getHandlers();
			for (int i = 0; i < handlers.length; i++) {
// SHK 06/05/2014 136543 START
// Comment this out since it is affecting the log formatting in Tomcat per EWMAdmin
				//handlers[i].setFormatter(_formatter);
// SHK 06/05/2014 136543 END
			}
			tmpLog = tmpLog.getParent();
		}
	}

	private void initRootLogger() {
		// use a csc root logger which does not call parent
		// handlers to avoid WebSphere 6.0 stack overflow.
		_rootLogger = Logger.getLogger("com.csc.fsg");
		_rootLogger.setUseParentHandlers(false);
		try {
			_rootLogger.addHandler(new FileHandler());
		} catch (Exception e) {
			e.printStackTrace();
		}
		_rootLogger.addHandler(new ConsoleHandler());
	}

	/**
	 * getName
	 * 
	 * @return - the logger name
	 */
	public String getName() {
		return _log.getName();
	}

	/**
	 * setLevel - Set the logging level
	 * 
	 * @param level -
	 *            the desired level. Valid values are "OFF", "FATAL", "ERROR",
	 *            "WARN", "INFO", "DEBUG", "TRACE".
	 */
	public void setLevel(String level) {
		// translate commons-logging string to JDK logging string
		String jdkLevel = null;

		if (level.equalsIgnoreCase("OFF"))
			jdkLevel = "OFF";
		else if (level.equalsIgnoreCase("TRACE"))
			jdkLevel = "FINEST";
		else if (level.equalsIgnoreCase("DEBUG"))
			jdkLevel = "FINER";
		else if (level.equalsIgnoreCase("INFO"))
			jdkLevel = "INFO";
		else if (level.equalsIgnoreCase("WARN"))
			jdkLevel = "WARNING";
		else if (level.equalsIgnoreCase("ERROR"))
			jdkLevel = "SEVERE";
		else if (level.equalsIgnoreCase("FATAL"))
			jdkLevel = "SEVERE";

		if (jdkLevel != null) {
			_log.setLevel(Level.parse(jdkLevel));
		}
	}

	/**
	 * getLevel - return current logging level
	 * 
	 * @return the current client logging level as a String. Possible values are
	 *         "OFF", "FATAL", "ERROR", "WARN", "INFO", "DEBUG", "TRACE".
	 */
	public String getLevel() {
		/*
		 * This logger may not have a set level. Go up hierarchy until a level
		 * is found.
		 */
		Level level = null;
		Logger levelLog = _log;
		while (levelLog != null) {
			level = levelLog.getLevel();
			if (level != null)
				break;
			levelLog = levelLog.getParent();
		}

		if (level != null) {
			// translate from JDK logging level to commons-logging level
			String jdkLevel = level.toString();
			if (jdkLevel.equalsIgnoreCase("OFF"))
				return "OFF";
			if (jdkLevel.equalsIgnoreCase("FINEST"))
				return "TRACE";
			if (jdkLevel.equalsIgnoreCase("FINER"))
				return "DEBUG";
			if (jdkLevel.equalsIgnoreCase("INFO"))
				return "INFO";
			if (jdkLevel.equalsIgnoreCase("WARNING"))
				return "WARN";
			if (jdkLevel.equalsIgnoreCase("SEVERE"))
				return "ERROR";
		}

		return "OFF";
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isDebugEnabled()
	 */
	public boolean isDebugEnabled() {
		return _log.isLoggable(Level.FINER);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isErrorEnabled()
	 */
	public boolean isErrorEnabled() {
		return _log.isLoggable(Level.SEVERE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isFatalEnabled()
	 */
	public boolean isFatalEnabled() {
		return _log.isLoggable(Level.SEVERE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isInfoEnabled()
	 */
	public boolean isInfoEnabled() {
		return _log.isLoggable(Level.INFO);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isTraceEnabled()
	 */
	public boolean isTraceEnabled() {
		return _log.isLoggable(Level.FINEST);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#isWarnEnabled()
	 */
	public boolean isWarnEnabled() {
		return _log.isLoggable(Level.WARNING);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#trace(java.lang.Object)
	 */
	public void trace(Object arg0) {
		_log.finest(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#trace(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void trace(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.FINEST, arg0.toString(), arg1);
		else
			_log.log(Level.FINEST, "", arg1);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#debug(java.lang.Object)
	 */
	public void debug(Object arg0) {
		_log.finer(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#debug(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void debug(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.FINER, arg0.toString(), arg1);
		else
			_log.log(Level.FINER, "", arg1);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#info(java.lang.Object)
	 */
	public void info(Object arg0) {
		_log.info(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#info(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void info(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.INFO, arg0.toString(), arg1);
		else
			_log.log(Level.INFO, "", arg1);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#warn(java.lang.Object)
	 */
	public void warn(Object arg0) {
		_log.warning(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#warn(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void warn(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.WARNING, arg0.toString(), arg1);
		else
			_log.log(Level.WARNING, "", arg1);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#error(java.lang.Object)
	 */
	public void error(Object arg0) {
		_log.severe(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#error(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void error(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.SEVERE, arg0.toString(), arg1);
		else
			_log.log(Level.SEVERE, "", arg1);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#fatal(java.lang.Object)
	 */
	public void fatal(Object arg0) {
		_log.severe(arg0.toString());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.apache.commons.logging.Log#fatal(java.lang.Object,
	 *      java.lang.Throwable)
	 */
	public void fatal(Object arg0, Throwable arg1) {
		if (arg0 != null)
			_log.log(Level.SEVERE, arg0.toString(), arg1);
		else
			_log.log(Level.SEVERE, "", arg1);
	}

}
