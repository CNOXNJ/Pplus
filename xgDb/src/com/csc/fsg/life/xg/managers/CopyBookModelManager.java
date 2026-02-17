package com.csc.fsg.life.xg.managers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.csc.fsg.life.xg.IModelManager;
import com.csc.fsg.life.xg.controller.CopyBookController;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;

public final class CopyBookModelManager implements IModelManager {

	private static Map<String, CopyBookModelManager> cbmms = new HashMap<String, CopyBookModelManager>();
	private String envKey;

	private CopyBookModelManager(String envKey) {
		this.envKey = envKey;
	}

	public static synchronized CopyBookModelManager getInstance(String envKey) {

		CopyBookModelManager cbmm = cbmms.get(envKey);
		if (cbmm == null) {
			cbmm = new CopyBookModelManager(envKey);
			cbmms.put(envKey, cbmm);
		}
		return cbmm;
	}

	public Object getModel(Object copybook) throws Exception {

		CopyBookTreeModel cpyModel = (CopyBookTreeModel) ModelRepository.getSerializedTreeModel(copybook, false, envKey);
		if (cpyModel != null)
			return cpyModel;

		cpyModel = (CopyBookTreeModel) CopyBookController.getInstance(envKey).getCopyBookTreeModel((CopyBook) copybook);
		ModelRepository.storeSerializedTreeModel(cpyModel, envKey);

		return cpyModel;
	}

	public List<CopyBook> getNames(String system) throws Exception {
		return CopyBookController.getInstance(envKey).getDistinctCopyBookNames(system);
	}
}
