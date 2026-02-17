/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */
package com.csc.fsg.life.common.util;

import java.io.*;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


/**
   A pool for StringBuffer objects.
 */
public final class StringBufferPool {

    // logger 
    private static Log log = LogFactory.getLog(StringBufferPool.class);

	// Class variables

	private final static boolean DEBUG = false;
	private final static int INITIAL_CAPACITY = 48;
	private final static int DEFAULT_SIZE = 256;

	private static StringBufferPool _instance = null;
	private static volatile int _refCount = 0;

	// Instance variables

	private ArrayList<Object> _v = new ArrayList<Object>(INITIAL_CAPACITY);

	/**
	 * Get the singleton pool instance.
	 * @return  The singleton pool instance.
	 */
	public synchronized static StringBufferPool getInstance() {

		if (_instance == null) {
			_instance = new StringBufferPool();
		}

		return _instance;
	}

	/**
	 * Check out an entry from the pool.
	 * @return Get an available StringBuffer object to use.
	 */
	public synchronized StringBuffer getEntry() {

		/*
		 *      StringBuffer obj;
		 *
		 *       _refCount++;
		 *
		 *       try
		 *           {
		 *           obj = (StringBuffer) _v.remove(_v.size() - 1);
		 *       }
		 *       catch (IndexOutOfBoundsException e)
		 *           {
		 *           obj = createEntry();
		 *
		 *       }
		 *       return obj;
		 */

		return new StringBuffer(256);
	}

	/**
	 * Release a string buffer object back to the pool.
	 * @param sb The string buffer to release.
	 * @return true on success, false on failure.
	 */
	public synchronized boolean releaseEntry(StringBuffer sb) {

		/*
		 *      sb.setLength(0);
		 *
		 *       boolean fOk = _v.add(sb);
		 *
		 *       _refCount--;
		 *
		 *       if (DEBUG)
		 *           {
		 *           try
		 *               {
		 *               check(sb);
		 *           }
		 *           catch (ResourceLeakException e)
		 *               {
		 *  	 	     log.error("Resource Leak Error: " + e.getMessage());
		 *           }
		 *       }
		 *
		 *       return fOk;
		 */

		sb = null;
		return true;
	}

	/**
	 * Returns the current number of StringBuffer objects in the pool.
	 * @return The current number of StringBuffer objects in the pool.
	 */
	public int refCount() {
		return _refCount;
	}

	/**
	 * Ensure all pool references are returned on garbage collection or
	 * throws an exception.
	 *
	 * @throws Throwable
	 */
	public void finalize()
		throws Throwable {

		try {
			if (_refCount != 0) {
				throw new ResourceLeakException(_refCount
												+ " resources leaked from StringBufferPool");
			}
		} finally {
			super.finalize();
		}
	}

	private synchronized void check(Object obj)
		throws ResourceLeakException {

		if (_refCount < 0) {
			throw new ResourceLeakException("StringBufferPool negative refCount for object "
											+ obj.hashCode());
		}
	}

	private StringBufferPool() {

		for (int i = 0; i < INITIAL_CAPACITY; i++) {
			addEntry(createEntry());
		}
	}

	private boolean addEntry(Object obj) {
		return _v.add(obj);
	}

	private StringBuffer createEntry() {
		return new StringBuffer(DEFAULT_SIZE);
	}
}
