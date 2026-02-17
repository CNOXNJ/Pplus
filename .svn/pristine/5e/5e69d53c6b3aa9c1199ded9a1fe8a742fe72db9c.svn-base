/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.remapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.copybook.parser.CopybookInterpreter;
import com.csc.fsg.life.xg.common.log.LogConstants;

public class CopybookFileHelper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private List<File> sourcePathList;
	private BufferedReader bReader;
	private final List<String> copyCopybooks;
	private FileReader fReader;

	protected CopybookFileHelper(File copybookFile, List<File> sourcePathList, List<String> copyCopybooks)
			throws FileNotFoundException {
		this.sourcePathList = sourcePathList;
		this.copyCopybooks = copyCopybooks;
        fReader = new FileReader(copybookFile);
		bReader = new BufferedReader(fReader);
	}

	public void collectCopybooksFromCOPYStmts() throws IOException {
		try {
			String nextLine = bReader.readLine();
			while (nextLine != null) {
				String includedCopybookName = getCopyStatementCopybook(nextLine);
				if (includedCopybookName != null) {
					File copyStatementCopybook = CopybookInterpreter.getCopybookFile(sourcePathList, includedCopybookName
							+ Constants.COPYBOOK_EXTN);
					copyCopybooks.add(includedCopybookName);

					CopybookFileHelper copyStatementCopybookFile = new CopybookFileHelper(copyStatementCopybook, sourcePathList,
							copyCopybooks);
					copyStatementCopybookFile.collectCopybooksFromCOPYStmts();
				}
				nextLine = bReader.readLine();
			}
		} catch (Throwable e) {
			log.error("", e);
		}
		finally {
			fReader.close();
			bReader.close();
		}
	}

	private String getCopyStatementCopybook(String nextCopybookLine) {
		if (nextCopybookLine.length() <= 6)
			return null;
		boolean commentLine = (nextCopybookLine.charAt(6) == '*' || nextCopybookLine.charAt(0) == '*');
		boolean ejectStmt = (nextCopybookLine.indexOf(" EJECT ") > -1) || (nextCopybookLine.indexOf(" EJECT.") > -1);
		boolean skipStmt = (nextCopybookLine.indexOf(" SKIP ") > -1) || (nextCopybookLine.indexOf(" SKIP.") > -1);

		if ((!commentLine) && (!ejectStmt) && (!skipStmt)) {
			int lineLength = nextCopybookLine.length();
			if (lineLength > 72) {
				lineLength = 72;
			}
			String validLine = nextCopybookLine.toUpperCase().substring(6, lineLength).trim();
			if (validLine.length() != 0) {
				int indexOf = validLine.indexOf("COPY ");
				boolean copyStmt = indexOf > -1;
				if (copyStmt) {
					String includedCopybook = validLine.substring(indexOf + 5).trim();
					if (includedCopybook.indexOf(" ") > 0)
						includedCopybook = includedCopybook.substring(0, includedCopybook.indexOf(" "));
					return includedCopybook;
				}
			}
		}
		return null;
	}
}
