/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws.wipcomm;

import java.util.Arrays;


public class XGREPOSModel {

    private String systemId;
    private String eventId;
    private String messageKey;
    private String operation;
    private Integer sequenceNo;
    private Integer subSeqNo;
    private Integer mapId;
    private String copybookName;
    private String statusCode;
    // private String eventImage;
    private byte[]  eventImage;
    private XGREPOSModel dbCopy;

    public String getSystemId(){
        return this.systemId;
    }
    public void setSystemId(String aString){
        this.systemId = aString;
    }

    public String getEventId(){
        return this.eventId;
    }
    public void setEventId(String aString){
        this.eventId = aString;
    }

    public String getMessageKey(){
        return this.messageKey;
    }
    public void setMessageKey(String aString){
        this.messageKey = aString;
    }

    public String getOperation(){
        return this.operation;
    }
    public void setOperation(String aString){
        this.operation = aString;
    }

    public Integer getSequenceNo(){
        return this.sequenceNo;
    }
    public void setSequenceNo(Integer aInteger){
        this.sequenceNo = aInteger;
    }

    public Integer getSubSeqNo(){
        return this.subSeqNo;
    }
    public void setSubSeqNo(Integer aInteger){
        this.subSeqNo = aInteger;
    }

    public Integer getMapId(){
        return this.mapId;
    }
    public void setMapId(Integer aInteger){
        this.mapId = aInteger;
    }

    public String getCopybookName(){
        return this.copybookName;
    }
    public void setCopybookName(String aString){
        this.copybookName = aString;
    }

    public String getStatusCode(){
        return this.statusCode;
    }
    public void setStatusCode(String aString){
        this.statusCode = aString;
    }

    // public String getEventImage(){
    public byte[] getEventImage(){
        return this.eventImage;
    }
    // public void setEventImage(String aString){
    public void setEventImage(byte[] aString){
        this.eventImage = aString;
    }

    public XGREPOSModel getDbCopy(){
        return this.dbCopy;
    }
    public void setDbCopy(XGREPOSModel aXGREPOSModel){
        this.dbCopy = aXGREPOSModel;
    }
    public  XGREPOSModel(){
        super();
        dbCopy = null;
    }


    public String getModelName(){
        return "com.csc.fsg.life.xg.dao.model.XGREPOSModel";
    }

    public String getTableName(){
        return "XGREPOS";
    }



    public boolean equals(Object aObject){
        XGREPOSModel aXGREPOSModel = (XGREPOSModel) aObject;
        if ( this.getSystemId() != null ) {
            if ( !this.getSystemId().equals( aXGREPOSModel.getSystemId() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getSystemId() != null )  return false;
        }
        if ( this.getEventId() != null ) {
            if ( !this.getEventId().equals( aXGREPOSModel.getEventId() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getEventId() != null )  return false;
        }
        if ( this.getMessageKey() != null ) {
            if ( !this.getMessageKey().equals( aXGREPOSModel.getMessageKey() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getMessageKey() != null )  return false;
        }
        if ( this.getOperation() != null ) {
            if ( !this.getOperation().equals( aXGREPOSModel.getOperation() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getOperation() != null )  return false;
        }
        if ( this.getSequenceNo() != null ) {
            if ( !this.getSequenceNo().equals( aXGREPOSModel.getSequenceNo() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getSequenceNo() != null )  return false;
        }
        if ( this.getSubSeqNo() != null ) {
            if ( !this.getSubSeqNo().equals( aXGREPOSModel.getSubSeqNo() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getSubSeqNo() != null )  return false;
        }
        if ( this.getMapId() != null ) {
            if ( !this.getMapId().equals( aXGREPOSModel.getMapId() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getMapId() != null )  return false;
        }
        if ( this.getCopybookName() != null ) {
            if ( !this.getCopybookName().equals( aXGREPOSModel.getCopybookName() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getCopybookName() != null )  return false;
        }
        if ( this.getStatusCode() != null ) {
            if ( !this.getStatusCode().equals( aXGREPOSModel.getStatusCode() ) )  return false;
        }
         else {
            if ( aXGREPOSModel.getStatusCode() != null )  return false;
        }
        if ( this.getEventImage() != null ) {
        	//if ( !this.getEventImage().equals( aXGREPOSModel.getEventImage() ) )  return false;
            if ( !Arrays.equals(this.getEventImage(), aXGREPOSModel.getEventImage()))  return false;
        }
         else {
            if ( aXGREPOSModel.getEventImage() != null )  return false;
        }
        return true;
    }

    public boolean hasKeysChanged(){
        if ( dbCopy == null ) return true;
        return false;
    }

    public boolean hasKeysChanged(Object aObject){
        //XGREPOSModel aXGREPOSModel = (XGREPOSModel) aObject;
        return false;
    }

    public boolean isRequiredFieldsNotNull(){
           if ( this.getSystemId() == null )  return false;
           if ( this.getEventId() == null )  return false;
           if ( this.getMessageKey() == null )  return false;
           if ( this.getOperation() == null )  return false;
           if ( this.getCopybookName() == null )  return false;
           if ( this.getStatusCode() == null )  return false;
           if ( this.getEventImage() == null )  return false;
        return true;
    }

    public boolean isPrimaryKeysNotNull(){
        return true;
    }

    public String toString(){
        StringBuffer sb = new StringBuffer();
        sb.append ("SystemId="+this.getSystemId()+"  ");
        sb.append ("EventId="+this.getEventId()+"  ");
        sb.append ("MessageKey="+this.getMessageKey()+"  ");
        sb.append ("Operation="+this.getOperation()+"  ");
        sb.append ("SequenceNo="+this.getSequenceNo()+"  ");
        sb.append ("SubSeqNo="+this.getSubSeqNo()+"  ");
        sb.append ("MapId="+this.getMapId()+"  ");
        sb.append ("CopybookName="+this.getCopybookName()+"  ");
        sb.append ("StatusCode="+this.getStatusCode()+"  ");
        sb.append ("EventImage="+this.getEventImage()+"  ");
        return new String(sb);
    }
}
