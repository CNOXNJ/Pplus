/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.dbtable;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;
import org.xml.sax.*;

public class Remapping implements Serializable, Comparable<Remapping> {

	private static final long serialVersionUID = 3976789579680922023L;

	// Source path of the conflict node.
	// This is the path in the original version of the data source.
	private String sourcePath;

	// Is this source path used in a map?
	private boolean usedInAMap = false;

	// Type of conflict on this remapping.
	// See XGTreeNode for valid constants.
	private short conflict;

	// Target path - only available if this conflict has been
	// remapped. This is the path mapped to in the new version
	// of the data source.
	private String targetPath;

	// If true, then this remapping has been marked as removed.
	private boolean removeRemapping = false;

	public String getSourcePath() {
		return sourcePath;
	}

	public void setSourcePath(String s) {
		sourcePath = s;
	}

	public String getTargetPath() {
		return targetPath;
	}

	public void setTargetPath(String s) {
		targetPath = s;
	}

	public boolean isUsedInAMap() {
		return usedInAMap;
	}

	public void setUsedInAMap(boolean val) {
		usedInAMap = val;
	}

	public short getConflict() {
		return conflict;
	}

	public void setConflict(short val) {
		conflict = val;
	}

	public boolean isRemoveRemapping() {
		return removeRemapping;
	}

	public void setRemoveRemapping(boolean val) {
		removeRemapping = val;
	}

	/**
	 * Comparse two remappings.
	 */
	public int compareTo(Remapping o) {
		if (o != null) {
			Remapping r = o;
			return sourcePath.compareTo(r.getSourcePath());
		}
		return -1;
	}

	/**
	 **/
	private String toXml() {
		StringBuffer buf = new StringBuffer();
		buf.append("<remapping ");
		buf.append("source=\"" + getSourcePath() + "\" ");
		buf.append("used=\"" + isUsedInAMap() + "\" ");
		buf.append("conflict=\"" + getConflict() + "\" ");
		buf.append("remove=\"" + isRemoveRemapping() + "\" ");
		if (getTargetPath() != null)
			buf.append("target=\"" + getTargetPath() + "\" ");
		buf.append("/>\n");
		return buf.toString();
	}

	/**
	 * Helper method to create the XML document for a list of remappings.
	 * @param lastChangeUser 
	 */
	public static String toXml(List<Remapping> remapList, String lastChangeUser) {
		Collections.sort(remapList);
		
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd_HHmmss");
		String ts = format.format(new java.util.Date());
		
		StringBuffer buf = new StringBuffer();
		buf.append("<remap ").append("lastChangeUser=\"").append(lastChangeUser);
		buf.append("\" timeStamp=\"").append(ts).append("\">\n");
		for (Iterator<Remapping> itt = remapList.iterator(); itt.hasNext();) {
			Remapping r = itt.next();
			String nextRemapping = r.toXml();
			buf.append(nextRemapping);
		}
		buf.append("</remap>\n");
		return buf.toString();
	}

	/**
	 * Creates an remapping list from an XML string.
	 */
	public static List<Remapping> parse(String exp) throws SAXException,
			IOException, ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();

		StringReader reader = new StringReader(exp);
		InputSource is = new InputSource(reader);
		Document doc = builder.parse(is);
		return parse(doc);
	}

	private static List<Remapping> parse(Document doc) {
		// The document root is the <remap> element.
		Element root = doc.getDocumentElement();

		// The children are the remapping elmeents.
		List<Remapping> remappings = new ArrayList<Remapping>();

		NodeList children = root.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (nextChild instanceof Element) {
				Element e = (Element) nextChild;

				Remapping r = new Remapping();

				// Set the source path.
				r.setSourcePath(e.getAttribute("source"));

				// Set the target path if present.
				String target = e.getAttribute("target");
				if ((target != null) && (target.trim().length() > 0))
					r.setTargetPath(target);

				// Set the used flag
				String usedStr = e.getAttribute("used");
				if (usedStr == null)
					usedStr = "";
				if (usedStr.equalsIgnoreCase("true"))
					r.setUsedInAMap(true);
				else
					r.setUsedInAMap(false);

				String removeStr = e.getAttribute("remove");
				if (removeStr == null)
					removeStr = "";
				if (removeStr.equalsIgnoreCase("true"))
					r.setRemoveRemapping(true);
				else
					r.setRemoveRemapping(false);

				// Set the conflict type.
				r.setConflict(Short.parseShort(e.getAttribute("conflict")));

				remappings.add(r);
			}
		}

		return remappings;
	}
}
