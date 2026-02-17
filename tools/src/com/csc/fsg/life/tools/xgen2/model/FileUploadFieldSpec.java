package com.csc.fsg.life.tools.xgen2.model;

/* Modifications: ENH907 */

public class FileUploadFieldSpec
	extends FieldSpec
{
	private String uploadFileTypes = null;

	/**
	 */
	public FileUploadFieldSpec(String name, String label)
	{
		super(name, label, FieldSpec.DATATYPE_FILE, FieldSpec.CONTROLTYPE_FILE_UPLOAD);
	}

	/**
	 * Make a clone of the text field spec. Note it may not deep copy all
	 * attributes - check the base classes copyInto() methods for more details.
	 */
	@Override
	public Object clone()
	{
		FileUploadFieldSpec newFs = new FileUploadFieldSpec(this.getName(), this.getLabel());

		copyInto(newFs);
		return newFs;
	}

	/**
	 * Copy all data into the target.
	 */
	public void copyInto(FileUploadFieldSpec target)
	{
		super.copyInto(target);
		target.uploadFileTypes = uploadFileTypes;
	}

	public boolean hasUploadFileTypes()
	{
		return uploadFileTypes != null && uploadFileTypes.trim().length() > 0;
	}

	public String getUploadFileTypes()
	{
		return uploadFileTypes;
	}

	public void setUploadFileTypes(String v)
	{
		uploadFileTypes = v;
	}
}
