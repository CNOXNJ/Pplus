/*
 * Created on Feb 22, 2006
 */
package com.csc.fsg.life.xg.ftp;

import java.util.*;

import com.csc.fsg.life.xg.db.*;

/**
 * @author mgandham
 */
public class FTPConfig {
    public String getHost() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("host");
    }

    public String getUsername() throws FTPException {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("username");
    }

    public String getPwd() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("password");
    }

    public String getPort() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("port");
    }

    public String getTransferMode() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("mode");
    }

    public String getTransferType() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("type");
    }

    public String getMainframeDirType() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return (String) ftpProps.getProperty("mfDirType");
    }
}
