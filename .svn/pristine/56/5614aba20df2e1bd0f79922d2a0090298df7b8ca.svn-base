package com.csc.fsg.life.xg.copybook.output;

import java.util.Hashtable;

import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;

/**
 * @author mgandham
 */

public class CopybookData {

	private String name = null;
	private String userDefinedName = null;
	private String data = null;
	private int mapId = -1;
	private String outputType = "EBCDIC";
	private String occurenceIndex = null;
	private int sequenceNumber = -1;

	private byte[] byteArray = null;
	private CopyBook copyBook = null;

	private int length = -1;
	private StringBuffer asciiTree;
	private Hashtable<String, String> extraFields = new Hashtable<String, String>();

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("name=" + name + "  ");
		sb.append("userDefinedName=" + userDefinedName + "  ");
		sb.append("MapId=" + mapId + "  ");
		sb.append("EventImage=" + this.getData() + "  ");
		return new String(sb);
	}

	public String getOutputType() {
		return outputType;
	}

	public void setOutputType(String outputType) {
		this.outputType = outputType;
	}

	public int getMapId() {
		return mapId;
	}

	public void setMapId(int mapId) {
		this.mapId = mapId;
	}

	public String getData() {
		return data;
	}

	public int getLength() {
		return length;
	}

	public String getName() {
		return name;
	}

	public String getOccurenceIndex() {
		return occurenceIndex;
	}

	public int getSequenceNumber() {
		return sequenceNumber;
	}

	public String getUserDefinedName() {
		return userDefinedName;
	}

	public void setData(String data) {
		this.data = data;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setOccurenceIndex(String occurenceIndex) {
		this.occurenceIndex = occurenceIndex;
	}

	public void setUserDefinedName(String userDefinedName) {
		this.userDefinedName = userDefinedName;
	}

	public void setSequenceNumber(int sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

	public byte[] getByteArray() {
		return byteArray;
	}

	public CopyBook getCopyBook() {
		return copyBook;
	}

	public void setByteArray(byte[] byteArray) {
		this.byteArray = byteArray;
	}

	public void setCopyBook(CopyBook copyBook) {
		this.copyBook = copyBook;
	}

	public void setAsciiTree(StringBuffer asciiTree) {
		this.asciiTree = asciiTree;
	}

	public StringBuffer getAsciiTree() {
		return asciiTree;
	}

	public Hashtable<String, String> getExtraFields() {
		return extraFields;
	}

	public void setExtraFields(Hashtable<String, String> extraFields) {
		this.extraFields = extraFields;
	}
}
