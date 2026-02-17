package com.csc.fsg.life.om;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

import javax.xml.parsers.ParserConfigurationException;

import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.dbutils.ConnMgrException;
import com.csc.fsg.life.om.dao.dataaccessor.XMINDXDAO;
import com.csc.fsg.life.om.dao.model.IXmIndex;
import com.csc.fsg.life.om.dao.model.XMINDXModel;
import com.csc.fsg.life.om.dao.model.XMIndxMainModel;
import com.csc.fsg.life.om.extractor.IDataExtractor;
import com.csc.fsg.life.om.output.IOutputHandler;
import com.csc.fsg.life.xg.api.IXGEngine;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.api.XGEngineInput;
import com.csc.fsg.life.xg.api.XGEngineOutput;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.engine.GatewayCentral;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.numeric.utils.FormatHandler;

public class EventHandler {

	private OMConfigBean omConfigBean;
	private final XMINDXModel xmIndx;
	private EnvironmentBean environmentBean;

	public EventHandler(XMINDXModel xmIndx) {

		super();
		this.xmIndx = xmIndx;
		ApplicationConfig config = EnvironmentFactory.getApplicationConfig();
		omConfigBean = OMConfigBean.getBean();
		environmentBean = config.getEnvironmentBean(omConfigBean.getEnvironment());
	}

	/**
	 * Processes the event and creates an XML Document.Gets copybooks from
	 * database based on search criteria and apply the maps on the copybook
	 * images.
	 */
	public void run() {

		try {
			// Get the list of transactions from XMIndx
			TreeMap<Timestamp, IXmIndex> events = retrieveEventsFromDB();
			if (events.isEmpty())
				return;

			Set<Entry<Timestamp, IXmIndex>> entries = events.entrySet();
			for (Entry<Timestamp, IXmIndex> entry : entries) {

				// Timestamp timestamp = entry.getKey();
				// Get the list of copybooks from database
				IXmIndex xmIndexModel = entry.getValue();
				OMRequestObject omRequest = new OMRequestObject(xmIndexModel);

				// Get the maps configurations.
				List<MapConfigBean> mapConfigs = omRequest.getMapConfigs();

				if (mapConfigs.isEmpty()) {
					// No maps configured or no rules are successfull
					return;
				}
				try {
					// Update the xml_process_sw ind on XMIndex to I (In
					// progress).
					//updateDBInd(timestamp, OMUtils.STATUS_IN_PROGRESS);
					updateDBInd(xmIndexModel, OMUtils.STATUS_IN_PROGRESS);

					// Iterate over the map configs.
					for (MapConfigBean mapConfigBean : mapConfigs) {

						// Use Data extractor from map config to get the data
						IDataExtractor dataExtractor = mapConfigBean.getDataExtractor();
						// get subelements for each transaction using data Extr
						List copybookModels = dataExtractor.getRecords(xmIndexModel);
						List copybooks = processCopybooks(copybookModels);

						if (copybooks.isEmpty()) {
							// No copybooks, skip processing maps.
							continue;
						}
						updateIndicators(copybookModels, OMUtils.STATUS_IN_PROGRESS);
						IOutputHandler outputHandler = mapConfigBean.getOutputHandler();
						List maps = mapConfigBean.getMaps();

						for (int j = 0; j < maps.size(); j++) {

							String mapName = maps.get(j).toString();
							Object object = map(copybooks, mapName, omRequest);
							// Write result Documents to a File
							outputHandler.process(object, xmIndexModel);
							//writeToFile(timestamp, object, omRequest.getEventId());
						}
						updateIndicators(copybookModels, OMUtils.STATUS_DONE);
					}
					// Update the field xml_process_sw in XMIndex to D (Done).
					updateDBInd(xmIndexModel, OMUtils.STATUS_DONE);
				} catch (Exception e) {
					OMUtils.handleException(e);
					// Update the xml_process_sw ind on XMIndex to E(Errored).
					updateDBInd(xmIndexModel, OMUtils.STATUS_ERRORED);
				}
			}
		} catch (Exception e) {
			OMUtils.handleException(e);
		}
	}

	private void updateIndicators(List cbModels, String status) throws SQLException {

		XMINDXDAO dao = new XMINDXDAO();
		int updateCount = dao.updateProcessInd(cbModels, environmentBean, status);
		System.out.println("No of Rows updated on XMINDX are " + updateCount);
	}

	/**
	 * Updates the XML_PROCESS_SW column on XMINDX table.
	 *
	 * @param key
	 * @throws SQLException
	 * @throws ConnMgrException
	 */
	private void updateDBInd(Timestamp key, String status) throws SQLException {

		XMINDXDAO dao = new XMINDXDAO();
		int updateCount = dao.updateProcessInd(key, environmentBean.getDbSchema(), status);
		System.out.println("No of Rows updated on XMINDX are " + updateCount);
	}

	/**
	 * Updates the XML_PROCESS_SW column on XMINDX table.
	 *
	 * @param key
	 * @throws SQLException
	 * @throws ConnMgrException
	 */
	private void updateDBInd(IXmIndex xmIndex, String status) throws SQLException {

		XMINDXDAO dao = new XMINDXDAO();
		int updateCount = dao.updateProcessInd(xmIndex, environmentBean, status);
		System.out.println("No of Rows updated on XMINDX are " + updateCount);
	}

	/**
	 * Maps a document using the Gateway.
	 *
	 * @param doc Input document or CopybookData to map.
	 * @param map Map name to use.
	 * @param omRequest
	 * @param data Timing data structure.
	 * @return The return type will depend upon the map target type. If the
	 *         target is a document then a org.w3c.dom.Document will be
	 *         returned. If the target is copybook then a List of CopybookOutput
	 *         objects will be returned.
	 */
	protected Object map(Object input, String map, OMRequestObject omRequest)
			throws XGException {

		XGEngineInput requestInput = new XGEngineInput();
		requestInput.setMap(map);
		requestInput.setInput(input);

		requestInput.setNamespaceInfo(new NamespaceInfo());

		boolean ascii = omConfigBean.getHostCode().equalsIgnoreCase("ASCII") ? true : false;
		requestInput.setInputAscii(ascii);
		FormatHandler.setAscii(ascii);

		// Set for debugging.
		requestInput.setDebugLevel(omConfigBean.getDebugLevel());

		// Call the Gateway to get the request object.

		IXGEngine engine = new GatewayCentral(false, getClass().getClassLoader());
		XGEngineOutput xgeOutput = engine.map(requestInput);
		Object result = xgeOutput.getResult();
		return result;
	}

	/**
	 * @return Returns list of copybooks.
	 * @throws SQLException
	 * @throws ConnMgrException
	 * @throws ParserConfigurationException
	 */
	private TreeMap<Timestamp, IXmIndex> retrieveEventsFromDB() throws SQLException, Exception {

		XMINDXDAO xmindxDao = new XMINDXDAO();
		DAOModelCollection mdls = xmindxDao.getList(xmIndx);

		TreeMap<Timestamp, IXmIndex> events = new TreeMap<Timestamp, IXmIndex>();
		if (mdls.isEmpty())
			return events;

		for (int i = 0; i < mdls.size(); i++) {

			XMINDXModel xmIndxModel = (XMINDXModel) mdls.get(i);
			events.put(xmIndxModel.getTimeStamp(), xmIndxModel);
		}
		return events;
	}

	/**
	 * @return Returns list of copybooks.
	 * @throws SQLException
	 * @throws ConnMgrException
	 * @throws ParserConfigurationException
	 */
	private List<CopybookData> processCopybooks(List cbModels)
			throws Exception {

		List<CopybookData> copybooks = new ArrayList<CopybookData>();
		if (cbModels.isEmpty())
			return copybooks;

		byte[] fullCopybook = new byte[0];

		for (int i = 0; i < cbModels.size(); i++) {

			XMIndxMainModel nextResult = (XMIndxMainModel) cbModels.get(i);

			Integer subSeqNo2 = nextResult.getSubSeqNo();
			int subSeqNo = 0;
			if (subSeqNo2 != null)
				subSeqNo = subSeqNo2.intValue();

			byte[] cbImage = nextResult.getDataArea();

			// Merge copybooks if subsequece > '0' and != 9999
			if ((subSeqNo > 0) && (subSeqNo != 9999)) {
				fullCopybook = joinByteArrays(fullCopybook, cbImage);
			} else {
				if (fullCopybook.length == 0)
					fullCopybook = cbImage;
				else
					fullCopybook = joinByteArrays(fullCopybook, cbImage);

				CopybookData cbData = createCopybookData(fullCopybook, nextResult);
				fullCopybook = new byte[0];

				copybooks.add(cbData);
			}
		}
		//return events;
		return copybooks;
	}

       public static byte[] joinByteArrays(byte[] first,byte[] second){
            if( first == null && second != null )
                return second;

            byte[] temp = new byte[first.length+second.length];
            int i = 0;
            for (; i < first.length; i++) {
                temp[i] = first[i];
            }
            for (int j = 0; j < second.length; i++,j++) {
                temp[i] = second[j];
            }
            return temp;
        }
	/**
	 * @param fullCopybook
	 * @param nextResult
	 * @return
	 */
	private CopybookData createCopybookData(byte[] fullCopybook,
			XMIndxMainModel nextResult) {

		CopybookData cbData = new CopybookData();
		cbData.setName(nextResult.getCopybookName());
		cbData.setSequenceNumber(nextResult.getSequenceNo().intValue());
		cbData.setByteArray(fullCopybook);
		Hashtable<String, String> ht = new Hashtable<String, String>();
		ht.put("DATA_ID", nextResult.getDataId());
		cbData.setExtraFields(ht);
		return cbData;
	}
}
