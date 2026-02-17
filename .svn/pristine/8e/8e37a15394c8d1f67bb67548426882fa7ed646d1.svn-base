package com.csc.fsg.life.xg.copybook.translator.tree.template;

import java.util.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.controller.*;
import com.csc.fsg.life.xg.copybook.output.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;
import com.csc.fsg.life.xg.treenodes.*;

public class MultiCopybookDataModel extends XGTreeModel implements ITreeModel {

	private static final long serialVersionUID = -1899873114353428883L;
	private Hashtable<String, CopyBookDataModel> allModels = new Hashtable<String, CopyBookDataModel>();
	public static final String MULTI_COPYBOOK_MODEL = "MULTIPLE_COPYBOOKS";
	private ArrayList<CopybookData> allOutputs = null;

	public MultiCopybookDataModel(XGTreeNode arg0) {
		super(arg0);
	}

	public void storeModel(CopyBookDataModel model) {
		String key = getModelKey(model);
		allModels.put(key, model);
	}

	public void updateSequenceNumbers(int startSequence, boolean increment) {

		Set<String> allKeys = allModels.keySet();
		for (String key : allKeys) {
			CopyBookDataModel temp = allModels.get(key);
			if (temp.getSequenceNumber() > startSequence) {
				if (increment)
					temp.setSequenceNumber(temp.getSequenceNumber() + 1);
				else
					temp.setSequenceNumber(temp.getSequenceNumber() - 1);
			}
		}
	}

	public String getModelKey(CopyBookDataModel model) {
		XGTreeNode root = (XGTreeNode) model.getRoot();
		String key = root.getElementName() + "(" + model.getOccurenceIndex()
				+ ")";
		return key;
	}

	public void removeModel(CopyBookDataModel model) {
		String key = getModelKey(model);
		allModels.remove(key);

		updateSequenceNumbers(model.getSequenceNumber(), false);
		updateAllModels(model);

		XGTreeNode multiRoot = (XGTreeNode) getRoot();
		XGTreeNode modelRoot = (XGTreeNode) model.getRoot();
		multiRoot.remove(modelRoot);
	}

	private void updateAllModels(CopyBookDataModel model) {
		Map<String, CopyBookDataModel> tempAllModels = new Hashtable<String, CopyBookDataModel>();
		tempAllModels.putAll(allModels);
		allModels.clear();

		int removedOccr = Integer.parseInt(model.getOccurenceIndex());
		XGTreeNode removedRoot = (XGTreeNode) model.getRoot();
		String key = removedRoot.getElementName();

		Set<String> allKeys = tempAllModels.keySet();
		for (String tempKey : allKeys) {
			CopyBookDataModel tempModel = tempAllModels.get(tempKey);
			if (tempKey.startsWith(key)) {
				int tempOccr = Integer.parseInt(tempModel.getOccurenceIndex());
				if (tempOccr > removedOccr) {
					String newTempOccrIndex = padLeadingZeros(2, tempOccr - 1);
					tempModel.setOccurenceIndex(newTempOccrIndex);
				}
				allModels.put(getModelKey(tempModel), tempModel);
			} else {
				allModels.put(getModelKey(tempModel), tempModel);
			}
		}
	}

	// this method is never called
	public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
		return 0;
	}

	public String getType() {
		return MULTI_COPYBOOK_MODEL;
	}

	public int getCurrentSize() {
		return allModels.size();
	}

	private CopyBookDataModel getModelForThePath(String path) {
		String rootLabel = path.substring(0, path.indexOf(Constants.TREE_PATH_DELIMTER));
		// temporary.. for old maps the index may not be of 2 digits wide
		rootLabel = getUpdatedLabel(rootLabel);
		CopyBookDataModel model = allModels.get(rootLabel);
		return model;
	}

	private String getUpdatedLabel(String rootLabel) {
		String index = rootLabel.substring(rootLabel.indexOf("(") + 1, rootLabel.indexOf(")"));
		if (index.length() != 2)
			index = padLeadingZeros(2, index);
		rootLabel = rootLabel.substring(0, rootLabel.indexOf("(")) + "("
				+ index + ")";
		return rootLabel;
	}

	public static String padLeadingZeros(int targetSize, String inValue) {
		int inLength = inValue.length();
		if (inLength >= targetSize)
			return inValue;

		StringBuffer buffer = new StringBuffer();

		for (int i = 0; i < (targetSize - inLength); i++) {
			buffer.append('0');
		}
		buffer.append(inValue);
		return buffer.toString();
	}

	public static String padLeadingZeros(int targetSize, int inValue) {
		return padLeadingZeros(targetSize, Integer.toString(inValue));
	}

	public Object getOutput(){
		try {
			return getOutput(false);
		} catch (XGException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public class DataModelSorter implements Comparator<CopyBookDataModel> {

		public int compare(CopyBookDataModel m1, CopyBookDataModel m2) {
			if (m1.getSequenceNumber() == m2.getSequenceNumber())
				return 0;
			else if (m1.getSequenceNumber() > m2.getSequenceNumber())
				return 1;
			else
				return -1;
		}
	}

	public Object getOutput(boolean addAscii) throws XGException {
		if (allOutputs != null)
			return allOutputs;

		allOutputs = new ArrayList<CopybookData>(allModels.size());
		Set<String> keys = allModels.keySet();

		// initialize allOutputs
		for (int i = 0; i < allModels.size(); i++) {
			allOutputs.add(null);
		}

		// Build a list and sort.
		List<CopyBookDataModel> fixedList = new ArrayList<CopyBookDataModel>();
		for (String key : keys) {
			CopyBookDataModel element = allModels.get(key);
			fixedList.add(element);
		}
		Collections.sort(fixedList, new DataModelSorter());

		// Loop over output.
		int seq = 0;
		for (CopyBookDataModel element : fixedList) {
			CopyBook cpyBook = (CopyBook) element.getUserObject();

			CopybookData cpyOut = new CopybookData();
			cpyOut.setName(cpyBook.getName());
			cpyOut.setUserDefinedName(cpyBook.getUserDefinedName());
			cpyOut.setOccurenceIndex(element.getOccurenceIndex());

			// System.out.println("Fixing sequence number from: " +
			// element.getSequenceNumber() + " to " + seq);
			cpyOut.setSequenceNumber(seq);
			cpyOut.setLength(element.getCopybookLength());
			// temporary
			cpyOut.setOutputType("EBCDIC");
			cpyOut.setData(new String(element.getByteBuffer()));

			if (element.getMapId() != null)
				cpyOut.setMapId(element.getMapId().intValue());

			cpyOut.setCopyBook(cpyBook);
			cpyOut.setByteArray(element.getByteBuffer());

			// Only dump an ascii version if requested.
			if (addAscii) {
				int bufLen = element.getByteBuffer().length;
				byte[] tempBuffer = new byte[bufLen];
				System.arraycopy(element.getByteBuffer(), 0, tempBuffer, 0, bufLen);
				String envKey = EnvironmentInitializer.getMapperEnv().getEnvKey();
				CopyBookDataModel tempModel = (CopyBookDataModel) CopyBookController.getInstance(envKey).getTreeWithData(cpyBook, tempBuffer);
				tempModel.dump();
				StringBuffer asciiTree = tempModel.getAsciiTree();
				cpyOut.setAsciiTree(asciiTree);
			}

			allOutputs.set(cpyOut.getSequenceNumber(), cpyOut);
			seq++;
		}

		return allOutputs;
	}

	public int getOccuranceCount(String srcPath) {
		CopyBookDataModel model = getModelForThePath(srcPath);
		return model.getOccuranceCount(srcPath);
	}

	public Object getUserObject() {
		List<Object> userObjects = new ArrayList<Object>();
		Set<String> keys = allModels.keySet();
		for (String key : keys) {
			CopyBookDataModel element = allModels.get(key);
			userObjects.add(element.getUserObject());
		}

		return userObjects;
	}

	public void setUserObject(Object obj) {
		List<Object> userObjects = (List<Object>) obj;
		Set<String> keys = allModels.keySet();
		int i = 0;
		for (String key : keys) {
			CopyBookDataModel element = allModels.get(key);
			element.setUserObject(userObjects.get(i));
			i++;
		}
	}

	public boolean hasModel(String tempModelKey) {
		return allModels.containsKey(tempModelKey);
	}

	public Map<String, CopyBookDataModel> getAllModels() {
		return allModels;
	}

	public CopyBookDataModel getLastSimilarModel(String tempModelKey) {
		String key = tempModelKey.substring(0, tempModelKey.indexOf("("));
		Set<String> allKeys = allModels.keySet();
		int occr = 0;
		for (String tempKey : allKeys) {
			CopyBookDataModel tempModel = allModels.get(tempKey);
			if (tempKey.startsWith(key)) {
				int tempOccr = Integer.parseInt(tempModel.getOccurenceIndex());
				if (tempOccr > occr)
					occr = tempOccr;
			}
		}
		return allModels.get(key + "(" + padLeadingZeros(2, occr) + ")");
	}
}
