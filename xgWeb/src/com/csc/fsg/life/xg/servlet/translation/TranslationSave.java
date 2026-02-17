package com.csc.fsg.life.xg.servlet.translation;

import java.sql.SQLException;
import java.util.*;

import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.serverutils.FunctionsUtil;
import com.csc.fsg.life.xg.translation.DefaultTransDataRow;

/**
 * @author mchintal
 */
public class TranslationSave {

	private String envKey;

	public TranslationSave(String envKey) {

		this.envKey = envKey;
	}

	public ArrayList save(TranslationModel tModel, String user) throws Exception {

		ArrayList outList = new ArrayList(3);
		try {
			Primitive primFunction = saveFunction(tModel);
			FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);

			// If its pure native system or copied from external system, write
			// it to TLJETS
			// If its linked to external system and modifiable, update the
			// external model
			// If its linked to external system and not modifiable, take no
			// action
			boolean externalData = false;
			if (tModel.getSystemName().equals(TranslationModel.NATIVE_SYSTEM)) {
				if (tModel.getExternalSystemName() == null || tModel.getExternalSystemName().trim().length() == 0) {
					externalData = false;
				} else if (!tModel.isLinked()) {
					if (tModel.isFirstCopy())
						renumberRows(tModel);
					externalData = false;
				} else if (tModel.isModifiable()) {
					externalData = true;
					saveExternal(tModel, user);
				}
			}
			if (!tModel.getSystemName().equals(TranslationModel.NATIVE_SYSTEM)) {
				if (!tModel.isLinked()) {
					renumberRows(tModel);
					externalData = false;
				} else if (tModel.isModifiable()) {
					externalData = true;
					saveExternal(tModel, user);
				}
			}
			primFunction.setTranslationModel(tModel);
			utilInstance.saveTranslationExpression(primFunction);
			outList.add("SUCCESSFULLY SAVED");
			// get the data for new translation
			new TranslationData(envKey).load(tModel.getFunctionName(), outList);
		} catch (Exception e) {
			throw e;
		}
		return outList;
	}

	private void saveExternal(TranslationModel tModel, String user) throws Exception {

		// Find the external system implementation

		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
		String impl = envMgr.getExternalTranslationAdapters().getProperty(tModel.getSystemName());

		ClassLoader cl = TranslationHelper.class.getClassLoader();
		ITranslationSystem its = (ITranslationSystem) cl.loadClass(impl).newInstance();
		ITranslationModel itm = its.getTranslation(tModel.getExternalFunctionName());
		Iterator<TLJets> it = tModel.getChangedRows();
		int cols = itm.getColumnCount();
		while (it.hasNext()) {
			TLJets row = it.next();
			if (row.getModelState().getState() == DAOModel.READ_FROM_DB)
				continue;

			String[] values = new String[cols];
			values[0] = row.getParmField01();
			values[1] = row.getParmField02();
			if (cols >= 3)
				values[2] = row.getParmField03();
			if (cols >= 4)
				values[3] = row.getParmField04();
			if (cols >= 5)
				values[4] = row.getParmField05();
			if (cols >= 6)
				values[5] = row.getParmField06();
			if (cols >= 7)
				values[6] = row.getParmField07();
			if (cols >= 8)
				values[7] = row.getParmField08();
			if (cols >= 9)
				values[8] = row.getParmField09();
			if (cols >= 10)
				values[9] = row.getParmField10();
			String id = (row.getId() != null) ? row.getId().toString() : "";
			DefaultTransDataRow dtdr = new DefaultTransDataRow(id, itm.getColumnCount(), values);

			if (row.getModelState().getState() == DAOModel.CREATED_IN_MEMORY)
				row.getModelState().setState(DAOModel.ADD_TO_DB);
			itm.addChangedRow(row.getModelState().getState(), dtdr, user);
		}
		itm.update();
	}

	private Primitive saveFunction(TranslationModel tModel) throws SQLException, Exception {

		Primitive primObj = new Primitive();
		primObj.setLabel(tModel.getFunctionName());
		primObj.setType("L");
		primObj.setIsComplex(false);
		primObj.setDescription(tModel.getDesc());
		primObj.setExpressionClass("No Expression For Base Translation");

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		utilInstance.updateTranslation(primObj, false);
		return primObj;
	}

	private void renumberRows(TranslationModel tModel) {

		// Rows are being copied from the external system to this one.
		// The external system may have non-numeric row designations.
		// This system only supports numeric row designations.
		int i = 1;
		for (Iterator<TLJets> itt = tModel.getChangedRows(); itt.hasNext();) {
			TLJets row = itt.next();
			row.setId(Integer.valueOf(i++));
		}
	}
}
