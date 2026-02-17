package com.csc.fsg.life.xg.engine.handlers;

import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.api.NamespaceInfo;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treemodels.schema.*;
import com.csc.fsg.life.xg.treenodes.schema.XMLNode;

/**
 * The Class XMLModelHandler.
 */
public class XMLModelHandler extends ModelHandler {

	private static final Log log = LogFactory.getLog(XMLModelHandler.class);
	/**
	 * The Constructor.
	 * 
	 * @param gatewayInput the gateway input
	 */
	public XMLModelHandler(GatewayInput gatewayInput) {

		super();
		this.input = gatewayInput;
	}

	/**
	 * Builds the source model.
	 * 
	 * @param mapSources the map sources
	 * @return the source model in the form of List
	 * @throws Exception the exception
	 */
	public Object buildSourceModel(List<MapSourceRecord> mapSources) throws Exception {

		validateInput(input);

		List<XMLTreeModel> retValue = new ArrayList<XMLTreeModel>();
		Document doc = (Document) input.getInput();
		
		Element rootElement = doc.getDocumentElement();
		String rootTagName = rootElement.getTagName();
		if( rootElement.getPrefix() != null )
			rootTagName = rootElement.getLocalName();
		String virtualRoot = null;
		Iterator<MapSourceRecord> it = mapSources.iterator();
		while (it.hasNext()) {
			MapSourceRecord element = it.next();
			if ("S".equals(element.getMsrcType())
			        && "X".equals(element.getDsrcType())) {
				virtualRoot = element.getVirtualRoot();
				if (virtualRoot == null || virtualRoot.trim().length() == 0) {
					virtualRoot = rootTagName;
				}
			}
		}

		// Create a list of sub-trees based on the virtual root.
		// For example, if the virtual root is /TXLife/TXLifeRequest/OLife
		// Then we create a document for each OLife element in the input
		// document
		// and process each one separately.
		List<Document> allDocs = new ArrayList<Document>();
		if ((virtualRoot == null || virtualRoot.trim().equals(rootTagName))) {
			allDocs.add(doc);
		} else {
			Document header = getHeaderDoc(doc, virtualRoot);

			List<Node> allMatches = (new DOMUtil(doc)).findElements(virtualRoot);
			for (int i = 0; i < allMatches.size(); i++) {
				Node element = allMatches.get(i);
				Document tempClone = (Document) header.cloneNode(true);
				Node parent = getVirtualRootParent(tempClone, virtualRoot);

				Node e = tempClone.importNode(element, true);
				parent.appendChild(e);

				allDocs.add(tempClone);
			}
		}

		for (int i = 0; i < allDocs.size(); i++) {
			Document nextDoc = allDocs.get(i);

			XMLNode xmlRootNode = new XMLNode(nextDoc.getDocumentElement());
			XMLTreeModel schemaModel = new XMLTreeModel(xmlRootNode);
			// XMLTreeModel schemaModel
			// =(XMLTreeModel)SchemaModelManager.getInstance().getTreeModelFromXML(nextDoc);
			retValue.add(schemaModel);
		}

		return retValue;
	}

	/**
	 * Gets the header doc.
	 * 
	 * @param inputDoc the input doc
	 * @param virtualRoot the virtual root
	 * @return the header doc
	 * @throws Exception the exception
	 */
	private Document getHeaderDoc(Document inputDoc, String virtualRoot)
	        throws Exception {

		Document tempClone = (Document) inputDoc.cloneNode(true);
		List<Node> matches = (new DOMUtil(tempClone)).findElements(virtualRoot);
		Element parent = null;
		for (int j = 0; j < matches.size(); j++) {
			Node thisElem = matches.get(j);
			parent = (Element) thisElem.getParentNode();
			parent.removeChild(thisElem);
		}
		return tempClone;
	}

	/**
	 * Gets the virtual root parent.
	 * 
	 * @param inputDoc the input doc
	 * @param virtualRoot the virtual root
	 * @return the virtual root parent
	 * @throws Exception the exception
	 */
	private Node getVirtualRootParent(Document inputDoc, String virtualRoot)
	        throws Exception {

		List<Node> matches = (new DOMUtil(inputDoc)).findElements(virtualRoot.substring(0, virtualRoot.lastIndexOf(Constants.TREE_PATH_DELIMTER)));
		if (matches.size() > 0) {
			return matches.get(0);
		}
		return null;
	}

	/**
	 * Builds the target model.
	 * 
	 * @param mapSources the map sources
	 * @return the tree model
	 * @throws XGException the XG exception
	 */
	public ITreeModel buildTargetModel(List<MapSourceRecord> mapSources) throws XGException {

		// assumption:
		// multiple input XML files are not handled
		ITreeModel domModel = null;
		try {
			Iterator<MapSourceRecord> it = mapSources.iterator();

			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();

			while (it.hasNext()) {
				MapSourceRecord record = it.next();

				if ("D".equals(record.getMsrcType())) {
					Document document = null;
					document = builder.newDocument(); // Create from whole
					// cloth

					// Build a root element
					NamespaceInfo nsInfo = input.getXGEngineInput().getNamespaceInfo();
					Element rootElement = document.createElementNS(nsInfo.getNamespaceURI(), record.getSchemaRoot());

					if (nsInfo.getNamespaceURI() != null
					        && !"".equals(nsInfo.getNamespaceURI().trim())) {
						Attr nsAttr;
						if (nsInfo.getNamespacePrefix() != null) {
							nsAttr = document.createAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:"
							        + nsInfo.getNamespacePrefix());
						} else {
							nsAttr = document.createAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns");
						}
						rootElement.setAttributeNodeNS(nsAttr);
						nsAttr.setValue(nsInfo.getNamespaceURI());
					}

					document.appendChild(rootElement);
					XMLNode domRootNode = new XMLNode(document.getDocumentElement());
					domRootNode.setNameSpace(nsInfo.getNamespacePrefix());
					domModel = new DOMTreeModel(domRootNode);
					// DOMTreeModel.printDocument(document);
					break; // this is because, no multiple XMLs
				}
			}
		} catch (ParserConfigurationException pce) {
			// Parser with specified options can't be built
			log.error("", pce);
			throw new XGException("Can't build empty document: "
			        + pce.getMessage());
		}

		return domModel;
	}

	/**
	 * Builds the target model.
	 * 
	 * @param mapsources the mapsources
	 * @param oldCopybooks the old copybooks
	 * @return the tree model
	 */
	public ITreeModel buildTargetModel(List<MapSourceRecord> mapSources,
			List<CopybookData> oldCopybooks) {

		return null;
	}
}
