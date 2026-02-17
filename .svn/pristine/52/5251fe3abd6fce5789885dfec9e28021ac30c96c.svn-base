package com.csc.fsg.life.xg.translation.ppfa;

import java.util.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.exceptions.*;

/**
 * @author manand
 *
 * It represents a single translation for a given function name.
 */
public class AVTranslationModel implements ITranslationModel {

	private List<ITranslationDataRow> initialData;
	private String functionName;
	private List<ITranslationColumn> colModels;
	private static final int COLCOUNT = 3;
	/**
	 * Constructor for AVTranslationModel.
	 */
	public AVTranslationModel() {
		super();
		init();
	}

	private void init() {
		initialData = new ArrayList<ITranslationDataRow>();
		colModels = new ArrayList<ITranslationColumn>();
		colModels.add(0,new AcordValueColumn());
		colModels.add(1,new SystemValueColumn());
		colModels.add(2,new DescriptionColumn());	
	}
	
	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getColumnCount()
	 */
	public int getColumnCount() {
		return COLCOUNT;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getColumnData(int)
	 */
	public ITranslationColumn getColumnData(int col) {
		return colModels.get(col);
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getInitialData()
	 */
	public List<ITranslationDataRow> getInitialData() {
		return initialData;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#addChangedRow(int, ITranslationDataRow, String)
	 */
	public void addChangedRow(
		int state,
		ITranslationDataRow translationDataRow,
		String user) {
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#update()
	 */
	public void update() throws XGException {
		throw new XGException("Update of external allowable values not supported.");
	}

	public String getFunctionName() {
		return functionName;
	}

	public void setFunctionName(String functionName) {
		this.functionName = functionName;
	}

	public void setInitialData(List<ITranslationDataRow> initialData) {
		this.initialData = initialData;
	}
}
