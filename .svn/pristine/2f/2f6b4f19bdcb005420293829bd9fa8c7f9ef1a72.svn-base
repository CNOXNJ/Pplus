/*
 * Created on Feb 21, 2006
 */
package com.csc.fsg.life.xg.db;

import java.util.*;

import com.csc.fsg.life.common.config.*;

/**
 * @author mgandham
 */
public class ApplicationConfig {

    private int copybookOccursLimit = -1;
    private Map<String,EnvironmentBean> dataSources = null;
    private Map<String, String> mainframeLibraryList;
    private String defaultPassword = null;
    private String copybookListFile;
    private String copybookTempDir;
    private Properties externalTranslationAdapters = null;
    private ApplicationEnvironmentBean appEnvBean = null;
    private Object avmConfigBean = null;
    private boolean debug = false;

    public int getCopybookOccursLimit() {
        return copybookOccursLimit;
    }
    public void setCopybookOccursLimit(int copybookOccursLimit) {
        this.copybookOccursLimit = copybookOccursLimit;
    }
    public Map<String, EnvironmentBean> getDataSources() {
        return dataSources;
    }
    public void setDataSources(Map<String, EnvironmentBean> dataSources) {
        this.dataSources = dataSources;
    }
    public Properties getExternalTranslationAdapters() {
        return externalTranslationAdapters;
    }
    public void setExternalTranslationAdapters(
            Properties externalTranslationAdapters) {
        this.externalTranslationAdapters = externalTranslationAdapters;
    }
    public String getDefaultPassword() {
        return defaultPassword;
    }
    public void setDefaultPassword(String defaultPassword) {
        this.defaultPassword = defaultPassword;
    }
    public Properties getFTPProperties() {
        return null;
    }
    public Map<String, String> getMainframeLibraryList() {
        return mainframeLibraryList;
    }
    public String getCopybookListFile() {
        return copybookListFile;
    }
    public String getCopybookTempDir() {
        return copybookTempDir;
    }
    public void setMainframeLibraryList(Map<String, String> map) {
        this.mainframeLibraryList = map;
    }
    public void setCopybookListFile(String copybookList) {
        copybookListFile = copybookList;
    }
    public void setCopybookTempDir( String copybookTempDir) {
        this.copybookTempDir = copybookTempDir;
    }
    public EnvironmentBean getEnvironmentBean(String envStr){
        return dataSources.get(envStr);
    }
    public ApplicationEnvironmentBean getAppEnvBean() {
        return appEnvBean;
    }
    public void setAppEnvBean(ApplicationEnvironmentBean appEnvBean) {
        this.appEnvBean = appEnvBean;
    }
    public Object getAvmConfigBean() {
        return avmConfigBean;
    }
    public void setAvmConfigBean(Object avmConfigBean) {
        this.avmConfigBean = avmConfigBean;
    }
	public boolean isDebug() {

		return debug;
	}
	public void setDebug(boolean debug) {

		this.debug = debug;
	}
}
