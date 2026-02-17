package com.csc.fsg.life.xg.engine.handlers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.xg.copybook.translator.tree.template.MultiCopybookDataModel;
import com.csc.fsg.life.xg.engine.EngineData;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.treemodels.schema.DOMTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;

public class TransportHandler implements IHandler {

	private GatewayInput actualInput;

	public TransportHandler(GatewayInput actualInput) {
		this.actualInput = actualInput;
	}

	public Object handle(Object inValue) throws Exception {
		List<EngineData> engineData = actualInput.getEngineData();

		for (Iterator<EngineData> iter = engineData.iterator(); iter.hasNext();) {
			EngineData element = iter.next();
			if (element.getTargetModel() instanceof MultiCopybookDataModel) {
				MultiCopybookDataModel target = (MultiCopybookDataModel) element.getTargetModel();
				List allOutputs = (List) target.getOutput(actualInput.isDebugOutput());
				return allOutputs;
			} else if (element.getTargetModel() instanceof DOMTreeModel) {
				DOMTreeModel targetModel = (DOMTreeModel) element.getTargetModel();

				// Prune un-used elements and attributes
				XMLNode root = (XMLNode) targetModel.getRoot();
				root.prune();

				return targetModel.getOutput();
			}
		}
		return null;
	}
}
