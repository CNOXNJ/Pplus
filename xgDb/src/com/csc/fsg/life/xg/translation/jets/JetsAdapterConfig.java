/*
 * Created on Mar 1, 2006
 */
package com.csc.fsg.life.xg.translation.jets;

import com.csc.fsg.life.xg.db.*;

/**
 * @author mgandham
 */
public class JetsAdapterConfig {

    private String systemName = null;
    private EnvironmentBean dbSource = null;
    public String getSystemName() {
        return systemName;
    }
    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }
    public EnvironmentBean getDbSource() {
        return dbSource;
    }
    public void setDbSource(EnvironmentBean dbSource) {
        this.dbSource = dbSource;
    }
}
