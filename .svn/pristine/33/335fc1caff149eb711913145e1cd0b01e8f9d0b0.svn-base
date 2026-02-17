package com.csc.fsg.life.xg.remapper;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.xg.dbtable.Remapping;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class RemapResults implements Serializable{

	private Map<String, String> extnsToRemove;
	private Map<String, String> extnsToKeep;
	private Map<XGTreeNode, List<XGTreeNode>> potentialMatches;
	private List<XGTreeNode> unresolvableConflicts;
	private Map<String, Remapping> remappings;

	// Data Source object (Schema or Copybook) for source and target
	private ITreeModelUserObject source = null;
	private ITreeModelUserObject target = null;
	
	private String remapKey;
	private String userId;
	
	
	public RemapResults() {
		super();
		potentialMatches = new HashMap<XGTreeNode, List<XGTreeNode>>();
		unresolvableConflicts = new ArrayList<XGTreeNode>();
	}
	
	/**
	 * @return the extnsToRemove
	 */
	public Map<String, String> getExtnsToRemove() {
		return extnsToRemove;
	}
	/**
	 * @param extnsToRemove the extnsToRemove to set
	 */
	public void setExtnsToRemove(Map<String, String> extnsToRemove) {
		this.extnsToRemove = extnsToRemove;
	}
	/**
	 * @return the extnsToKeep
	 */
	public Map<String, String> getExtnsToKeep() {
		return extnsToKeep;
	}
	/**
	 * @param extnsToKeep the extnsToKeep to set
	 */
	public void setExtnsToKeep(Map<String, String> extnsToKeep) {
		this.extnsToKeep = extnsToKeep;
	}

//	public String toString() {
//		super.toString();
//		Set<String> keySet = extnsToKeep.keySet();
//		StringBuffer printData = new StringBuffer();
//		printData.append("###Extns to Keep### Size:" + keySet.size()).append(Constants.NEXTLINE).append(Constants.NEXTLINE);
//		for (String key : keySet) {
////			printData.append(key + " : ");
//			printData.append(extnsToKeep.get(key)).append(Constants.NEXTLINE);
//		}
//		printData.append(Constants.NEXTLINE).append(Constants.NEXTLINE);
//		printData.append("###End of Extns-to-Keep list###").append(Constants.NEXTLINE).append(Constants.NEXTLINE);
//		keySet = extnsToRemove.keySet();
//		printData.append("###Extns to Remove### Size:" + keySet.size()).append(Constants.NEXTLINE).append(Constants.NEXTLINE);
//		for (String key : keySet) {
////			printData.append(key + " : ");
//			printData.append(extnsToRemove.get(key)).append(Constants.NEXTLINE);
//		}
//		printData.append(Constants.NEXTLINE).append(Constants.NEXTLINE);
//		printData.append("###End of Extns-to-Remove list###");
//		return printData.toString();
//	}
	private void generateReport() {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document report = builder.newDocument();
			Element rootElem = report.getDocumentElement();

			// HEADER
			Element header = report.createElement("header");
			rootElem.appendChild(header);
			Element reportName = addXMLElement(header, "reportname");
			reportName.setAttribute("value", "Remap Conflict Report");
//			Element executedBy = addXMLElement(header, "executedby");
//			executedBy.setAttribute("value", frame.getParentFrame().getUser());
			Element compareDate = addXMLElement(header, "comparedate");
			compareDate.setAttribute("value", new Date().toString());
//			Element compareType = addXMLElement(header, "comparetype");
//			compareType.setAttribute("value", remapType);
//			Element sourceDSrc = addXMLElement(header, "source");
//			sourceDSrc.setAttribute("value", remapSrc);
//			Element targetDSrc = addXMLElement(header, "target");
//			targetDSrc.setAttribute("value", remapTrg);

			// SECTION 1
			Element conflicts = report.createElement("conflicts");
			rootElem.appendChild(conflicts);

			Element conflictsWithResolution = report.createElement("conflictsWithResolution");
			rootElem.appendChild(conflictsWithResolution);

			
		} catch (Exception e) {
			e.printStackTrace();
		}

		
	}
	private void prepareReport() {

	}
	private Element addXMLElement(Element parent, String elemName) {
		Document report = parent.getOwnerDocument();
		Element newElem = report.createElement(elemName);
		parent.appendChild(newElem);
		return newElem;
	}
	/**
	 * @return the target
	 */
	public ITreeModelUserObject getTarget() {
		return target;
	}
	/**
	 * @param target the target to set
	 */
	public void setTarget(ITreeModelUserObject target) {
		this.target = target;
	}
	/**
	 * @return the source
	 */
	public ITreeModelUserObject getSource() {
		return source;
	}
	/**
	 * @param source the source to set
	 */
	public void setSource(ITreeModelUserObject source) {
		this.source = source;
	}
	/**
	 * @return the remapKey
	 */
	public String getRemapKey() {
		return remapKey;
	}
	/**
	 * @param remapKey the remapKey to set
	 */
	public void setRemapKey(String remapKey) {
		this.remapKey = remapKey;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getRemapType(){
		if( (source instanceof CopyBook ) && (target instanceof CopyBook ))
			return "Copybook to Copybook";
		if( (source instanceof Schema ) && (target instanceof Schema ))
			return "XML Schema to XML Schema";
		return "";
	}
	/**
	 * @return the potentialMatches
	 */
	public Map<XGTreeNode, List<XGTreeNode>> getPotentialMatches() {
		return potentialMatches;
	}
	/**
	 * @param possibleMatches 
	 * @param srcNode 
	 */
	public void addPotentialMatches(XGTreeNode srcNode, List<XGTreeNode> possibleMatches) {
		this.potentialMatches.put(srcNode, possibleMatches);
	}
	/**
	 * @return the unresolvableConflicts
	 */
	public List<XGTreeNode> getUnresolvableConflicts() {
		return unresolvableConflicts;
	}
	/**
	 * @param unresolvableConflicts the unresolvableConflicts to set
	 */
	public void addUnresolvableConflict(XGTreeNode unresolvableConflict) {
		if( !this.unresolvableConflicts.contains(unresolvableConflict) )
			this.unresolvableConflicts.add( unresolvableConflict );
	}
	
	public void setVisible(){
		
	}

	public String getReport() {
		return toString();
	}

	/**
	 * @return the remappings
	 */
	public Map<String, Remapping> getRemappings() {
		return remappings;
	}

	/**
	 * @param remappings the remappings to set
	 */
	public void setRemappings(Map<String, Remapping> remappings) {
		this.remappings = remappings;
	}
}
