package com.csc.fsg.life.xg.servlet.mapper;

import java.io.BufferedReader;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.manage.DataSourceManager;
import com.csc.fsg.life.xg.manage.ExportManager;
import com.csc.fsg.life.xg.manage.ImportManager;
import com.csc.fsg.life.xg.manage.MapManager;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

/**
 * The Class ManagerServlet.
 */
public class ManagerServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -4742774879827648122L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#processFormRequest(javax.servlet.http.HttpServletRequest,
	 *      javax.servlet.http.HttpServletResponse)
	 */
	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) {

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#processTSVRequest(java.io.BufferedReader,
	 *      javax.servlet.http.HttpServletRequest,
	 *      javax.servlet.http.HttpServletResponse)
	 */
	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.servlet.XGBaseHttpServlet#doPost(javax.servlet.http.HttpServletRequest,
	 *      javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			UserData userData = sessionData.getUserData();
			String envKey = userData.getEnvironment();
			String userName = userData.getUsername();

			List inList = (List) getObjectFromClient(req, true);
			String toDo = (String) inList.get(0);

			List outlist = null;
			if (toDo.equals("MAPS")) {

				MapManager mapManager = new MapManager(userData);
				outlist = mapManager.getMapsInfo();
				outlist.add(userData);

			} else if (toDo.equals("MAPUPDATE")) {

				String mapName = (String) inList.get(1);
				if(userData.hasUpdateAuth()){
					MapLocker mapLocker = MapLocker.getInstance();
					String lockName = mapLocker.getLock(envKey + mapName);

					if (lockName != null) {
						throw new XGException("Map is opened and can not be updated");
					}
					MapManager mapManager = new MapManager(userData);
					outlist = mapManager.updateMapInfo(inList.subList(1, inList.size()));
					
					List outlist1 = mapManager.getMapsInfo();
					outlist.addAll(outlist1);
				} else {
					throw new XGException(userName + " is not authorized to update the map");
				}

			} else if (toDo.equals("UNLOCKMAPS")) {

				MapManager mapManager = new MapManager(userData);
				List mapNames = (List) inList.get(1);
				outlist = mapManager.unlockMaps(mapNames);

				List outlist1 = mapManager.getMapsInfo();
				outlist.addAll(outlist1);
			} else if (toDo.equals("EXPORTABLEFILES")) {

				ExportManager exportManager = new ExportManager(envKey);
				outlist = exportManager.getExportMapsInfo();

			} else if (toDo.equals("EXPORT")) {

				ExportManager exportManager = new ExportManager(envKey);
				List<String> mapNames = (List<String>) inList.get(1);
				String exportName = (String) inList.get(2);
				outlist = exportManager.export(mapNames, exportName);

			} else if (toDo.equals("IMPORTABLEFILES")) {

				ImportManager importManager = new ImportManager(envKey);
				outlist = importManager.getImportMapsInfo();

			} else if (toDo.equals("IMPORT")) {

				ImportManager importManager = new ImportManager(envKey);
				List<String> zipNames = (List<String>) inList.get(1);
				String importName = (String) inList.get(2);
				outlist = importManager.importMaps(zipNames, importName, userName);

			} else if (toDo.equals("DATASOURCES")) {
				DataSourceManager sourceManager = new DataSourceManager(envKey);
				outlist = sourceManager.getDataSourcesInfo();

			} 
			sendObjectToClient(res, outlist, true);
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}

