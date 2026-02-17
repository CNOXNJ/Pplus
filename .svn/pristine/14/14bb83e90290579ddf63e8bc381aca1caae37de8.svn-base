package com.csc.fsg.life.xg.servlet.mapper;

import java.util.HashMap;
import java.util.Map;

public class MapLocker {

	private static MapLocker mapLocker = new MapLocker();

	private Map<String, String> lockCache = new HashMap<String, String>();
	private boolean globalMapLock = false;
	private String globalLockUser = "";

	private MapLocker() {
	}

	public static MapLocker getInstance() {
		return mapLocker;
	}

	/**
	 * User gets the lock on given map.
	 *
	 * @param mapName
	 * @param userName
	 * @return true or false
	 */
	public synchronized boolean setLock(String mapName, String userName) {
		if (lockCache.containsKey(mapName)) {
			return false;
		}
		lockCache.put(mapName, userName);
		return true;
	}

	/**
	 * Gives the user name who has lock on given map otherwise null.
	 *
	 * @param mapName
	 * @return username
	 */
	public synchronized String getLock(String mapName) {
		if (globalMapLock) {
			return "Global lock by " + globalLockUser;
		}

		if (lockCache.containsKey(mapName)) {
			return lockCache.get(mapName);
		}

		return null;
	}

	/**
	 * Releases the lock on the given map.
	 *
	 * @param mapName
	 * @return true or false
	 */
	public synchronized boolean releaseLock(String mapName) {
		if (lockCache.containsKey(mapName)) {
			lockCache.remove(mapName);
			return true;
		}
		return false;
	}

	/**
	 * User gets the lock on all maps for remapping.
	 *
	 * @param userName
	 * @return true or false
	 */
	public synchronized boolean setGlobalLock(String userName) {
		if (lockCache.isEmpty() && !globalMapLock) {
			globalMapLock = true;
			globalLockUser = userName;
			return true;
		}
		return false;
	}

	/**
	 * Releases the global lock acquired for remapping.
	 *
	 * @return true or false
	 */
	public synchronized boolean releaseGlobalLock() {
		if (globalMapLock) {
			globalMapLock = false;
			globalLockUser = "";
			return true;
		}
		return false;
	}
}
