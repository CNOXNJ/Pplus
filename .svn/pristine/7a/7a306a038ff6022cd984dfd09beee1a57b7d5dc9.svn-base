package com.csc.fsg.life.xg.translation.ppfa;

import java.io.*;
import java.util.List;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.api.ITranslationColumn;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * This is a driver class to test the External System Translation Adapter
 * Interface for Product Profiler.
 * 
 * @author manand
 */
public class AVTranslationAdapterDriver {

	public AVTranslationAdapterDriver() {
		super();
	}

	public static void main(String[] args) {
		final Log log = LogFactory.getLog(AVTranslationAdapterDriver.class);
		try {

			// Test Condition 1
			AVTranslationSystem avTranslation = new AVTranslationSystem();
			log.info(Constants.NEXTLINE);
			log.info("Test Condn 1: 'Instantiate External System class' successfull..."
					+ avTranslation.getSystemName());
			log.info(Constants.NEXTLINE);

			// Test Condition 2
			List<String> translationNames = avTranslation.getTranslationNames();
			log.info("Translation Names :: ");
			for (int i = 0; i < translationNames.size(); i++) {
				log.info((i + 1) + ") " + translationNames.get(i));
			}
			log.info(Constants.NEXTLINE);
			log.info("Test Condn 2: 'Fetch all translation names' successfull...");
			log.info(Constants.NEXTLINE);
			// Test Condition 3
			fetchTranslation(avTranslation, translationNames);
			log.info("Test Condn 3: 'Fetch each individual translation' successfull...");
			log.info(Constants.NEXTLINE);
			log.info("Done!");
		} catch (IOException e) {
			log.error("", e);
		} catch (XGException e) {
			log.error("", e);
		}
	}

	private static void fetchTranslation(AVTranslationSystem avTranslation,
			List<String> translationNames) throws XGException, IOException {

		File file = new File("C:" + File.pathSeparator + "AV_Translations.dat");
		FileWriter fWriter = null;
		try {
			fWriter = new FileWriter(file);
			for (int i = 0; i < translationNames.size(); i++) {
				String translName = translationNames.get(i);
				fWriter.write(Constants.NEXTLINE);
				fWriter.write((i + 1) + ") Translation Name: " + translName.trim());
				fWriter.write(Constants.NEXTLINE);
				// fetch each translation
				AVTranslationModel aAVTranslModel = (AVTranslationModel) avTranslation.getTranslation(translName);
				int size = aAVTranslModel.getInitialData().size();
				AVTranslationDataRow translRow = new AVTranslationDataRow();
				for (int j = 0; j < size; j++) {
					fWriter.write((j + 1) + ")  ");
					fWriter.write(Constants.NEXTLINE);
					translRow = (AVTranslationDataRow) aAVTranslModel.getInitialData().get(j);
					int count = translRow.getColumnCount();
					for (int k = 0; k < count; k++) {
						ITranslationColumn colModel = aAVTranslModel.getColumnData(k);
						fWriter.write(colModel.getName().trim() + ":  ");
						fWriter.write(translRow.getValueAt(k).trim());
						fWriter.write(Constants.NEXTLINE);
					}
					fWriter.write(Constants.NEXTLINE);
				}
			}
			fWriter.flush();
		} finally {
			FileUtil.safeClose(fWriter);
		}
	}
}
