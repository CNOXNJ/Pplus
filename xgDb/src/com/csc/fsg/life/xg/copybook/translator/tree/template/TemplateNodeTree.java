package com.csc.fsg.life.xg.copybook.translator.tree.template;

import java.io.*;

import com.csc.fsg.life.convert.*;
import com.csc.fsg.life.xg.copybook.output.include.tree.*;
import com.csc.fsg.life.xg.copybook.translator.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;

public class TemplateNodeTree implements Serializable {

	private static final long serialVersionUID = -1289912892362507257L;
	private TemplateNode templateNode;
    private CopyBook copybook;
    private transient Converter converter;

    public Converter getConverter() {
        return converter;
    }
    public TemplateNodeTree(IncludeTree inTree,CopyBook copybook) {
        this.copybook = copybook;
        this.converter = this.copybook.getConverter();
        String copybookName = inTree.getCopybookName();
        IncludeNode rootIncludeNode = inTree.getRootIncludeNode();
        templateNode = new TemplateNode(rootIncludeNode, copybookName,converter);
    }
    public void setValues(byte[] varChar) throws TranslatorException {
        templateNode.setConvertedData(varChar);
    }
    public TemplateNode getNode() {
        return templateNode;
    }
    public byte[] getAsByteBuffer(byte[] bb) {
        templateNode.getAsByteBuffer(bb);
        return bb;
    }
    public void getLength(int[] length) {
        templateNode.getLength(length);
    }
    public CopyBook getCopyBook() {
        return copybook;
    }
    public void reset() {
        templateNode.reset();
    }
    public void initialize(byte[] treeBytes) {
        templateNode.initialize(treeBytes);
    }
}
