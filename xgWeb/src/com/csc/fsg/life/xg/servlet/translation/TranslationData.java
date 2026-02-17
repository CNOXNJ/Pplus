package com.csc.fsg.life.xg.servlet.translation;

import java.util.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.serverutils.*;

public class TranslationData {

	private String envKey;

	public TranslationData(String envKey) {

		this.envKey = envKey;
	}

	public ArrayList<BaseTableObject> loadData(String functionName, String systemName) throws Exception {

		ArrayList<BaseTableObject> outList = new ArrayList<BaseTableObject>(3);
		if (!systemName.equals(TranslationModel.NATIVE_SYSTEM)) {
			buildNewExternalData(outList, functionName, systemName);
		} else {
			load(functionName, outList);
		}
		return outList;
	}

	public void load(String functionName, ArrayList<BaseTableObject> outList) throws Exception {

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		Primitive translation = utilInstance.getTranslation(functionName);
		if (translation.getHandlerClassPath() != null && !(translation.getHandlerClassPath().equals(""))) {
			Object obj = CreateFunctionObject.getObject(translation.getHandlerClassPath(), envKey);
			translation.setHandlerClass(obj);
		}
		TranslationModel translationExpression = utilInstance.getTranslationExpression(translation);
		ITranslationSystem its = null;
		if (translationExpression.isLinked())
			FunctionsUtil.findExternalSystem(translationExpression.getExternalSystemName());

		if (its != null) {
			List<TLJets> extTranslData = new ArrayList<TLJets>();
			ITranslationModel itm = its.getTranslation(translationExpression.getExternalFunctionName());
			List<ITranslationDataRow> rows = itm.getInitialData();
			for (int j = 0; j < rows.size(); j++) {
				ITranslationDataRow itdr = rows.get(j);
				extTranslData.add(fillRow(itdr, itm.getColumnCount(), translationExpression.getFunctionName()));
			}
			translationExpression.setData(extTranslData);
		}
		translation.setTranslationModel(translationExpression);
		outList.add(translation);
	}

	private void buildNewExternalData(ArrayList<BaseTableObject> outList, String functionName, String systemName)
			throws Exception {

		ITranslationSystem its = FunctionsUtil.findExternalSystem(systemName);
		ITranslationModel itm = its.getTranslation(functionName);
		TranslationModel tm = new TranslationModel();
		tm.setSystemName(its.getSystemName());
		tm.setExternalSystemName(its.getSystemName());
		tm.setFunctionName(functionName);
		tm.setExternalFunctionName(functionName);
		tm.setLinked(true);
		tm.setModifiable(its.isModifiable());
		ArrayList<TLColumn> columns = new ArrayList<TLColumn>();
		int cols = itm.getColumnCount();
		TLColumn tlc;
		for (int i = 0; i < cols; i++) {
			tlc = new TLColumn();
			ITranslationColumn itc = itm.getColumnData(i);
			tlc.setColumnName(itc.getName());
			tlc.setDisplayName(itc.getDisplayName());
			tlc.setColSize(Integer.valueOf(itc.getColumnSize()));
			tlc.setColType(Integer.valueOf(itc.getColumnType()));
			columns.add(tlc);
		}
		tm.setColModels(columns);
		ArrayList<TLJets> initialData = new ArrayList<TLJets>();
		List<ITranslationDataRow> externalRows = itm.getInitialData();
		int rows = externalRows.size();
		for (int i = 0; i < rows; i++) {
			ITranslationDataRow itdr = externalRows.get(i);
			initialData.add(fillRow(itdr, cols, functionName));
		}
		tm.setData(initialData);
		outList.add(tm);
		outList.add(null);
	}

	private TLJets fillRow(ITranslationDataRow itdr, int cols, String functionName) {

		TLJets tlj = new TLJets();
		tlj.setId(itdr.getRowId());
		tlj.setFunctn(functionName);
		tlj.setParmField01(itdr.getValueAt(0));
		tlj.setParmField02(itdr.getValueAt(1));
		if (cols >= 3)
			tlj.setParmField03(itdr.getValueAt(2));
		if (cols >= 4)
			tlj.setParmField04(itdr.getValueAt(3));
		if (cols >= 5)
			tlj.setParmField05(itdr.getValueAt(4));
		if (cols >= 6)
			tlj.setParmField06(itdr.getValueAt(5));
		if (cols >= 7)
			tlj.setParmField07(itdr.getValueAt(6));
		if (cols >= 8)
			tlj.setParmField08(itdr.getValueAt(7));
		if (cols >= 9)
			tlj.setParmField09(itdr.getValueAt(8));
		if (cols >= 10)
			tlj.setParmField10(itdr.getValueAt(9));
		return tlj;
	}
}
