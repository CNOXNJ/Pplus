/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.remapper;

import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.remapper.RemapResults;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class RemapperMain {

	private final DNDFrame dndFrame;

	public RemapperMain(DNDFrame dndFrame) {
		this.dndFrame = dndFrame;
	}

	// For remapping, the source/target data sources to use.
	private String remapTypeParam;
	private String remapSourceSystemParam;
	public String getRemapTypeParam() {
		return remapTypeParam;
	}

	public void setRemapTypeParam(String remapTypeParam) {
		this.remapTypeParam = remapTypeParam;
	}

	public String getRemapSourceSystemParam() {
		return remapSourceSystemParam;
	}

	public void setRemapSourceSystemParam(String remapSourceSystemParam) {
		this.remapSourceSystemParam = remapSourceSystemParam;
	}

	public String getRemapSourceNameParam() {
		return remapSourceNameParam;
	}

	public void setRemapSourceNameParam(String remapSourceNameParam) {
		this.remapSourceNameParam = remapSourceNameParam;
	}

	public String getRemapSourceRootParam() {
		return remapSourceRootParam;
	}

	public void setRemapSourceRootParam(String remapSourceRootParam) {
		this.remapSourceRootParam = remapSourceRootParam;
	}

	public String getRemapTargetSystemParam() {
		return remapTargetSystemParam;
	}

	public void setRemapTargetSystemParam(String remapTargetSystemParam) {
		this.remapTargetSystemParam = remapTargetSystemParam;
	}

	public String getRemapTargetNameParam() {
		return remapTargetNameParam;
	}

	public void setRemapTargetNameParam(String remapTargetNameParam) {
		this.remapTargetNameParam = remapTargetNameParam;
	}

	public String getRemapTargetRootParam() {
		return remapTargetRootParam;
	}

	public void setRemapTargetRootParam(String remapTargetRootParam) {
		this.remapTargetRootParam = remapTargetRootParam;
	}

	private String remapSourceNameParam;
	private String remapSourceRootParam;
	private String remapTargetSystemParam;
	private String remapTargetNameParam;
	private String remapTargetRootParam;

	/**
	 * Opens the specified remap.
	 */
	public void createRemap(ProgressBarFrame progressBarFrame) {

		Object sourceObj = null;
		Object targetObj = null;
		if (remapTypeParam.equalsIgnoreCase(RemapDataSource.COPYBOOK_TO_XML) || remapTypeParam.equalsIgnoreCase(RemapDataSource.COPYBOOK_TO_COPYBOOK)) {

			CopyBook sourceCopyBook = new CopyBook();
			sourceCopyBook.setName(remapSourceNameParam);
			sourceCopyBook.setSystem(remapSourceSystemParam);
			sourceObj = sourceCopyBook;
		} else if (remapTypeParam.equalsIgnoreCase(RemapDataSource.XML_TO_XML) || remapTypeParam.equalsIgnoreCase(RemapDataSource.XML_TO_COPYBOOK)) {

			Schema sourceSchema = new Schema();
			sourceSchema.setName(remapSourceNameParam);
			sourceSchema.setRoot(remapSourceRootParam);
			sourceSchema.setSystem(remapSourceSystemParam);
			sourceObj = sourceSchema;
		}
		if (remapTypeParam.equalsIgnoreCase(RemapDataSource.COPYBOOK_TO_COPYBOOK) || remapTypeParam.equalsIgnoreCase(RemapDataSource.XML_TO_COPYBOOK)) {
			CopyBook targetCopyBook = new CopyBook();
			targetCopyBook.setName(remapTargetNameParam);
			targetCopyBook.setSystem(remapTargetSystemParam);
			targetObj = targetCopyBook;
		} else if (remapTypeParam.equalsIgnoreCase(RemapDataSource.XML_TO_XML) || remapTypeParam.equalsIgnoreCase(RemapDataSource.COPYBOOK_TO_XML)) {
			Schema targetSchema = new Schema();
			targetSchema.setName(remapTargetNameParam);
			targetSchema.setRoot(remapTargetRootParam);
			targetSchema.setSystem(remapTargetSystemParam);
			targetObj = targetSchema;
		}
		RemapHelper helper = new RemapHelper(dndFrame,progressBarFrame);
		RemapResults remapResults = helper.openNew(sourceObj, targetObj);
		dndFrame.setRemapResults(remapResults);
	}
}
