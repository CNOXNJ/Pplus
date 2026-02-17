package com.csc.fsg.life.xg.ftp;

/**
 * The Class FTPByteArray.
 */
public class FTPByteArray {

	private byte[] byteArray = null;
	private String fileName = null;
	private String copyBookName = null;

	/**
	 * Constructor for FTPByteArray.
	 */
	public FTPByteArray() {
		super();
	}

	/**
	 * Sets the byte array.
	 * 
	 * @param byteArray the new byte array
	 */
	public void setByteArray(byte[] byteArray) {
		this.byteArray = byteArray;
	}

	/**
	 * Gets the byte array.
	 * 
	 * @return the byte array
	 */
	public byte[] getByteArray() {
		return this.byteArray;
	}

	/**
	 * Sets the file name.
	 * 
	 * @param fileName the new file name
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * Gets the file name.
	 * 
	 * @return the file name
	 */
	public String getFileName() {
		return this.fileName;
	}

	/**
	 * Sets the copy book name.
	 * 
	 * @param copyBookName the new copy book name
	 */
	public void setCopyBookName(String copyBookName) {
		this.copyBookName = copyBookName;
	}

	/**
	 * Gets the copy book name.
	 * 
	 * @return the copy book name
	 */
	public String getCopyBookName() {
		return this.copyBookName;
	}
}
