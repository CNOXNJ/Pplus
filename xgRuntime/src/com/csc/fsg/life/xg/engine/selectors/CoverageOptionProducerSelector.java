package com.csc.fsg.life.xg.engine.selectors;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.exceptions.XGException;

public class CoverageOptionProducerSelector extends
		BaseCoverageProducerSelector implements IXGSelector {

	public TreeNode getCoverageOrCoverageOption(TreeNode sourceNode)
			throws XGException {
		return getSelectorParent(sourceNode, "Coverages.AccordCoverages");
	}
}
