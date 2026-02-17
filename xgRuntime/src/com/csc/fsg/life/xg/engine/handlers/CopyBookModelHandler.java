/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.engine.handlers;

import java.io.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.controller.CopyBookController;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.copybook.translator.tree.template.*;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

/**
 * The Class CopyBookModelHandler.
 */
public class CopyBookModelHandler extends ModelHandler {

	private static final Log log = LogFactory.getLog(CopyBookModelHandler.class);
	
	/**
	 * The Constructor.
	 *
	 * @param gatewayInput the gateway input
	 */
	public CopyBookModelHandler(GatewayInput gatewayInput) {

		super();
		this.input = gatewayInput;
	}

	/**
	 * Builds the source model.
	 *
	 * @param mapSources the map sources
	 * @return the souce copybook model
	 * @throws Exception the exception
	 */
	public Object buildSourceModel(List<MapSourceRecord> mapSources) throws Exception {

		validateInput(input);

		List allInputRecords = (List) input.getInput();
		if (allInputRecords.isEmpty()) {
			throw new Exception("Zero response copybooks from ServiceManager");
		}

		Iterator<MapSourceRecord> it = mapSources.iterator();
		Map<String, CopyBookDataModel> models = new Hashtable<String, CopyBookDataModel>();

		int position = 0;
		while (it.hasNext()) {
			MapSourceRecord record = it.next();
			if ("S".equals(record.getMsrcType())) {

				CopyBook copyBook = createCopybook(record);
				copyBook.setAscii(input.isInputAscii());

				int occurrence = 0;
				for (Object object : allInputRecords) {
					CopybookData cd = (CopybookData)object;
					if (record.getDataSource().equals(cd.getName())) {
						byte[] recordData = cd.getByteArray();
						copyBook.setOccurenceIndex(occurrence);
						CopyBookDataModel model = CopyBookController.getInstance(input.getEnvKey()).getTreeWithData(copyBook, recordData);
						model.setOccurenceIndex(String.valueOf(occurrence++));
						model.setUserObject(copyBook);

						XGTreeNode root = (XGTreeNode) model.getRoot();
						root.setExtraFields(cd.getExtraFields());

						models.put(String.valueOf(position++), model);
					}
				}
			}
		}

		if (models.isEmpty()) {
			throw new Exception("Invalid response copybooks from ServiceManager");
		}

		XGTreeNode dummyRoot = new XGTreeNode("Source");

		MultiCopybookDataModel completeModel = new MultiCopybookDataModel(dummyRoot);
		
		for (int i = 0; i < models.size(); i++) {
			CopyBookDataModel tempModel = models.get(String.valueOf(i));
			XGTreeNode root = (XGTreeNode) tempModel.getRoot();
			dummyRoot.add(root);
			completeModel.storeModel(tempModel);
			writeCopybookToFile("ActualResponse.txt", tempModel, i != 0);
		}
		return completeModel;
	}

	/**
	 * Builds the target model.
	 *
	 * @param mapSources the map sources
	 * @return the tree model
	 * @throws Exception the exception
	 */
	public ITreeModel buildTargetModel(List<MapSourceRecord> mapSources) throws Exception {

		MultiCopybookDataModel targetTreeModel = null;

		Iterator<MapSourceRecord> it = mapSources.iterator();
		Map<String, CopyBookDataModel> models = new Hashtable<String, CopyBookDataModel>();
		Map<String, Integer> occursManager = new Hashtable<String, Integer>();
		try {

			List<Integer> excludedPositions = new ArrayList<Integer>();
			while (it.hasNext()) {
				MapSourceRecord record = it.next();
				if (!"D".equals(record.getMsrcType())) {
					continue;
				}

				String sequence = record.getSequence();
				CopyBook copyBook = createCopybook(record);
				copyBook.setAscii(input.isOutputAscii());

				Integer occrIndex = occursManager.get(record.getDsrcLabel());
				if (occrIndex == null) {
					occrIndex = Integer.valueOf(0);
				} else {
					//occrIndex = new Integer(occrIndex.intValue() + 1);
					occrIndex = Integer.valueOf(occrIndex.intValue() + 1);
				}

				occursManager.put(record.getDsrcLabel(), occrIndex);
				int position = Integer.parseInt(sequence);
				String occrIndexStr = MultiCopybookDataModel.padLeadingZeros(2, occrIndex.intValue());
				copyBook.setOccurenceIndex(occrIndex.intValue());

				CopyBookDataModel model = CopyBookController.getInstance(input.getEnvKey()).getTreeWithData(copyBook, null);

				position = updateCopybookPosition(excludedPositions, position);

				model.setSequenceNumber(position);
				model.setOccurenceIndex(occrIndexStr);
				models.put(String.valueOf(position), model);
			}
			Map<String, CopyBookDataModel> rearrangedModels = arrangeModels(models);
			targetTreeModel = buildFinalModel(rearrangedModels);
		} catch (Exception e) {
			throw e;
		}
		return targetTreeModel;
	}
	
	/**
	 * Builds the target model.
	 *
	 * @param mapSources the map sources
	 * @param oldCopybooks the old copybooks
	 * @return the tree model
	 * @throws Exception the exception
	 */
	public ITreeModel buildTargetModel(List<MapSourceRecord> mapSources, List<CopybookData> oldCopybooks)
	        throws Exception {

		try {
			MultiCopybookDataModel completeModel = null;
			Iterator<MapSourceRecord> it = mapSources.iterator();
			Map<String, CopyBookDataModel> models = new HashMap<String, CopyBookDataModel>();
			CopyBookDataModel tempModel = null;
			int position = 0;
			while (it.hasNext()) {
				MapSourceRecord record = it.next();
				if ("D".equals(record.getMsrcType())) {
					CopyBook copyBook = createCopybook(record);
					copyBook.setAscii(input.isInputAscii());
					int occurrence = 0;
					for (CopybookData cd : oldCopybooks) {
						if (record.getDataSource().equals(cd.getName())) {
							byte[] recordData = cd.getByteArray();
							CopyBookDataModel model = CopyBookController.getInstance(input.getEnvKey()).getTreeWithData(copyBook, recordData);
							model.setOccurenceIndex(String.valueOf(occurrence++));
							model.setUserObject(copyBook);
							models.put(String.valueOf(position++), model);
							writeCopybookToFile("PrequeryResponse.txt", model);
						}
					}
				}
			}
			if (models.isEmpty()) {
				throw new Exception("Invalid response copybooks from ServiceManager");
			}
			if (oldCopybooks.isEmpty()) {
				throw new Exception("Zero response copybooks from ServiceManager");
			}
			XGTreeNode dummyRoot = new XGTreeNode("Target");
			completeModel = new MultiCopybookDataModel(dummyRoot);
			for (int i = 0; i < models.size(); i++) {
				tempModel = models.get(String.valueOf(i));
				XGTreeNode root = (XGTreeNode) tempModel.getRoot();
				dummyRoot.add(root);
				completeModel.storeModel(tempModel);
			}
			return completeModel;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * Sorts models based on sequence number.
	 *
	 * @param models the models
	 * @return the hashtable
	 */
	private Map<String, CopyBookDataModel> arrangeModels(Map<String, CopyBookDataModel> models) {

		Map<String, CopyBookDataModel> newModels = new Hashtable<String, CopyBookDataModel>();
		int temp = 0;

		for (int i = 0; i < models.size(); i++) {
			CopyBookDataModel model = null;
			while (model == null) {
				model = models.get(String.valueOf(temp));
				temp = temp + 1;
			}
			model.setSequenceNumber(i);
			newModels.put(String.valueOf(i), model);
		}
		return newModels;
	}

	/**
	 * Update copybook position.
	 *
	 * @param excludedPositions the excluded positions
	 * @param position the position
	 * @return the position of the copybook in the list
	 */
	private int updateCopybookPosition(List<Integer> excludedPositions, int position) {

		int decrementVal = 0;
		for (Integer value : excludedPositions) {
			if (position > value.intValue()) {
				decrementVal = decrementVal + 1;
			}
		}
		position = position - decrementVal;
		return position;
	}

	/**
	 * Creates the copybook.
	 *
	 * @param record the record
	 * @return the copy book
	 */
	private CopyBook createCopybook(MapSourceRecord record) {

		CopyBook copyBook = new CopyBook();
		copyBook.setSystem(record.getSrcSystem());
		copyBook.setIdentifier(record.getDsrcId());
		copyBook.setUserDefinedName(record.getDsrcLabel());
		copyBook.setName(record.getDataSource());

        copyBook.setConverter(this.input.getXGEngineInput().getConverter());
		return copyBook;
	}

	/*
	 * private List getTargetMappings(JoinMapMapSrcDsrcModel record) throws
	 * Exception { DAOModelCollection mapElements =
	 * DatabaseCache.getJoinMapElMapElSrcModels( record.getMapId().intValue() );
	 * List targetMappings = new ArrayList(); for (Iterator iter =
	 * mapElements.iterator(); iter.hasNext();) { JoinMapElMapElSrcModel model =
	 * (JoinMapElMapElSrcModel) iter.next(); if
	 * (!model.getMapelpType().equalsIgnoreCase(MapElementSourcePath.GROUP)) {
	 * targetMappings.add(model.getTgtElement()); } } return targetMappings; }
	 */

	/**
	 * Write copybook to file.
	 *
	 * @param model the model
	 * @param filename the filename
	 */
	public void writeCopybookToFile(String filename, CopyBookDataModel model) {

		writeCopybookToFile(filename, model, false);
	}

	/**
	 * Write copybook to file.
	 *
	 * @param filename the filename
	 * @param model the model
	 * @param append the append
	 */
	public void writeCopybookToFile(String filename, CopyBookDataModel model,
	        boolean append) {

		String debugFile = System.getProperty("user.dir") + File.separator
		        + filename;
		int debugLevel = input.getXGEngineInput().getDebugLevel();
		if ((debugLevel != 3) && (debugLevel != 4)) {
			return;
		}
		byte[] concatenatedBuffer = null;
		if (debugLevel == 4) {
			model.dump();
			StringBuffer asciiDump = model.getAsciiTree();
			concatenatedBuffer = asciiDump.toString().getBytes();
		} else {
			concatenatedBuffer = model.getByteBuffer();
		}

		FileOutputStream writer = null;
		try {
			writer = new FileOutputStream(debugFile, append);
			writer.write(concatenatedBuffer, 0, concatenatedBuffer.length);
		} catch (Exception e) {
			log.error("Failed to write document to: " + debugFile, e);
		} finally {
			try {
				FileUtil.safeClose(writer);
			} catch (Exception e) {
				log.error("Failed to close the writer.", e);
			}
		}
	}

	/**
	 * Builds the final model.
	 *
	 * @param models the models
	 * @return the multi copybook data model
	 */
	private MultiCopybookDataModel buildFinalModel(Map<String, CopyBookDataModel> models) {

		MultiCopybookDataModel targetTreeModel;
		CopyBookDataModel tempModel;
		XGTreeNode dummyRoot = new XGTreeNode("Destination");
		targetTreeModel = new MultiCopybookDataModel(dummyRoot);

		int j = 0;
		for (int i = 0; i < models.size(); i++) {
			String key = String.valueOf(j);
			int decrement = 0;
			while (!models.containsKey(key)) {
				j += 1;
				decrement += 1;
				key = String.valueOf(j);
			}
			tempModel = models.get(key);
			tempModel.setSequenceNumber(tempModel.getSequenceNumber()
			        - decrement);
			XGTreeNode root = (XGTreeNode) tempModel.getRoot();
			dummyRoot.add(root);
			targetTreeModel.storeModel(tempModel);
			j++;
		}
		return targetTreeModel;
	}
}
