package com.csc.fsg.life.xg.schema.parser;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.treenodes.schema.AttributeTypeNode;
import com.csc.fsg.life.xg.treenodes.schema.BaseTypeNode;
import com.csc.fsg.life.xg.treenodes.schema.ChoiceCompositorNode;
import com.csc.fsg.life.xg.treenodes.schema.ElementTypeNode;
import com.csc.fsg.life.xg.treenodes.schema.GroupCompositorNode;
import com.csc.fsg.life.xg.treenodes.schema.RootTypeNode;
import org.apache.xerces.xs.XSAttributeDeclaration;
import org.apache.xerces.xs.XSAttributeUse;
import org.apache.xerces.xs.XSComplexTypeDefinition;
import org.apache.xerces.xs.XSElementDeclaration;
import org.apache.xerces.xs.XSModelGroup;
import org.apache.xerces.xs.XSObjectList;
import org.apache.xerces.xs.XSParticle;
import org.apache.xerces.xs.XSTerm;
import org.apache.xerces.xs.XSTypeDefinition;

public class BaseTypeNodeBuilder {
	
	private static final Log log = LogFactory.getLog(BaseTypeNodeBuilder.class);

	public RootTypeNode buildRoot(XSElementDeclaration xsRootDecl) {
		RootTypeNode root = new RootTypeNode(xsRootDecl.getName());
		buildElement(root, xsRootDecl, null, 0);
		return root;
	}

	public void buildElement(ElementTypeNode node,
			final XSElementDeclaration xsElemDecl, ElementTypeNode storedVal,
			int indentLevel) {
		log(indentLevel, indent(indentLevel) + node.getName());

		if (storedVal == null) {
			ElementStore.storeElement(xsElemDecl, node);
			node.setDataType(XercesDataTypeHelper.extractDataType(node, xsElemDecl));
			node.intializeChoiceConstraint();
			buildChildren(node, xsElemDecl, indentLevel);
		} else {
			node.setDataType(XercesDataTypeHelper.extractDataType(node, xsElemDecl));
			node.intializeChoiceConstraint();
			node.setChildNodes(storedVal.getChildNodes());
			node.setAttrNodes(storedVal.getAttrNodes());
		}
	}

	private void buildChildren(ElementTypeNode node,
			XSElementDeclaration xsElemDecl, int indentLevel) {
		// log(indentLevel, indent(indentLevel) + "Building children");
		XSTypeDefinition xsTypeDef = xsElemDecl.getTypeDefinition();
		if (xsTypeDef instanceof XSComplexTypeDefinition) {
			collapseComplexType((XSComplexTypeDefinition) xsTypeDef, node, indentLevel);
			buildAttributes((XSComplexTypeDefinition) xsTypeDef, node);
		} else {
			// log(indentLevel, "Found xsTypeDef.getClass()" +
			// xsTypeDef.getClass());
		}
	}

	private void buildAttributes(XSComplexTypeDefinition xsCmplxTypeDef,
			BaseTypeNode node) {
		XSObjectList attrList = xsCmplxTypeDef.getAttributeUses();
		if (attrList != null && attrList.getLength() > 0) {
			for (int i = 0; i < attrList.getLength(); i++) {
				XSAttributeUse xsAttrUse = (XSAttributeUse) attrList.item(i);
				node.getAttrNodes().add(buildAttributeTypeNode(xsAttrUse, node));
			}
		}
	}

	private AttributeTypeNode buildAttributeTypeNode(XSAttributeUse xsAttrUse,
			BaseTypeNode parent) {
		AttributeTypeNode node = new AttributeTypeNode(parent);

		node.setFixedValue(xsAttrUse.getConstraintValue());

		XSAttributeDeclaration xsAttrDecl = xsAttrUse.getAttrDeclaration();
		node.setIsRequired(xsAttrUse.getRequired());
		node.setName(xsAttrDecl.getName());
		node.setDataType(XercesDataTypeHelper.extractAttrDataType(node, xsAttrDecl));

		return node;
	}

	private void collapseComplexType(XSComplexTypeDefinition xsCmplxTypeDef,
			BaseTypeNode parent, int indentLevel) {
		XSParticle xsParticle = xsCmplxTypeDef.getParticle();
		if (xsParticle != null) {
			XSTerm xsTerm = xsParticle.getTerm();
			collapseXSTerm(xsParticle, xsTerm, parent, indentLevel);
		}
	}

	private void collapseXSTerm(XSParticle p, XSTerm xsTerm,
			BaseTypeNode parent, int indentLevel) {
		if (xsTerm instanceof XSModelGroup) {
			collapseModelGroup((XSModelGroup) xsTerm, parent, p, indentLevel);
		} else if (xsTerm instanceof XSElementDeclaration) {
			ElementTypeNode eNode = ElementStore.getElement(xsTerm);

			if (eNode == null) {
				eNode = new ElementTypeNode(parent, xsTerm.getName());
				buildElement(eNode, (XSElementDeclaration) xsTerm, null, (indentLevel + 1));
				ElementStore.storeElement(xsTerm, eNode);
			} else {
				ElementTypeNode newNode = new ElementTypeNode(parent,
						xsTerm.getName());
				buildElement(newNode, (XSElementDeclaration) xsTerm, eNode, (indentLevel + 1));
				eNode = newNode;
			}

			eNode.setMinOccurs(p.getMinOccurs());

			if (parent != null && (parent instanceof ChoiceCompositorNode)) {
				ChoiceCompositorNode choiceParent = (ChoiceCompositorNode) parent;
				if (choiceParent.getMaxOccurs() == Constants.MAX_OCCURS_UNBOUNDED
						|| p.getMaxOccursUnbounded())
					eNode.setMaxOccurs(Constants.MAX_OCCURS_UNBOUNDED);
			} else if (p.getMaxOccursUnbounded()) {
				eNode.setMaxOccurs(Constants.MAX_OCCURS_UNBOUNDED);
			} else {
				eNode.setMaxOccurs(p.getMaxOccurs());
			}
			parent.getChildNodes().add(eNode);
		} else {
			// log(indentLevel, " Not handled: " + xsTerm.getClass());
		}

	}

	private void collapseModelGroup(XSModelGroup xsMdlGrp, BaseTypeNode parent,
			XSParticle p, int indentLevel) {
		log(indentLevel, indent(indentLevel)
				+ " xsMdlGrp: "
				+ xsMdlGrp.getName()
				+ " "
				+ ((XSModelGroup.COMPOSITOR_CHOICE == xsMdlGrp.getCompositor()) ? "Choice"
						: "Group"));

		if ((XSModelGroup.COMPOSITOR_CHOICE == xsMdlGrp.getCompositor())
				|| (XSModelGroup.COMPOSITOR_SEQUENCE == xsMdlGrp.getCompositor())) {
			// set the minOccurs and maxOccurs
			ChoiceCompositorNode cComp = new ChoiceCompositorNode();
			parent.getChildNodes().add(cComp);
			cComp.setParent(parent);
			cComp.setMinOccurs(p.getMinOccurs());
			if (parent != null && (parent instanceof ChoiceCompositorNode)) {
				ChoiceCompositorNode choiceParent = (ChoiceCompositorNode) parent;
				if (choiceParent.getMaxOccurs() == Constants.MAX_OCCURS_UNBOUNDED
						|| p.getMaxOccursUnbounded())
					cComp.setMaxOccurs(Constants.MAX_OCCURS_UNBOUNDED);
			} else if (p.getMaxOccursUnbounded()) {
				cComp.setMaxOccurs(Constants.MAX_OCCURS_UNBOUNDED);
			} else
				cComp.setMaxOccurs(p.getMaxOccurs());
			parent = cComp;
		} else {
			GroupCompositorNode gComp = new GroupCompositorNode();
			parent.getChildNodes().add(gComp);
			gComp.setParent(parent);
			parent = gComp;
		}

		XSObjectList particles = xsMdlGrp.getParticles();
		collapseParticles(particles, parent, indentLevel);
	}

	private void collapseParticles(XSObjectList particles, BaseTypeNode parent,
			int indentLevel) {
		for (int i = 0; i < particles.getLength(); i++) {
			XSParticle p = (XSParticle) particles.item(i);
			collapseParticle(p, parent, (indentLevel + 1));
		}
	}

	private void collapseParticle(XSParticle p, BaseTypeNode parent,
			int indentLevel) {
		collapseXSTerm(p, p.getTerm(), parent, indentLevel);
	}

	private void log(int level, String msg) {
		if (level < 0)
			log.info(msg);
	}

	private String indent(int level) {
		// Uncomment when debugging.
		String s = "";
		for (int i = 0; i < level; i++)
			s += "  ";
		return s;
	}
}
