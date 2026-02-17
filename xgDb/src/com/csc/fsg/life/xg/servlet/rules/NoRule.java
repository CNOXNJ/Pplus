package com.csc.fsg.life.xg.servlet.rules;

import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.*;

/**
 * This is a default Rule to be used whenever a user does not apply a rule to a
 * Map or MapElement
 * 
 * @author CT07492
 */
public class NoRule {

	public static XGObject evaluate(ITreeModel model, int srcIndex) {
		boolean dflt = true;
		return new XGBoolean(dflt);
	}
}
