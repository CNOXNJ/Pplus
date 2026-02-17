package com.csc.fsg.life.xg.copybook.install;

import java.util.*;

import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.ftp.*;

public class CopybookFTPer {
    public static final String FTP_SECURITY_TARGET = "INS1";

    private FTPClient ftpClient = null;
    private boolean DEBUG_RESPONSE = false;
    private String host = null;
    private String userName = null;
    private String pwd = null;
    private String tranType = null;
    private String tranMode = null;
    private int port = 0;
    private String failureReason = null;

    public CopybookFTPer() throws Exception {
        host = getHost();
        userName = getUsername();
        pwd = getPwd();
        port = Integer.parseInt(getPort());
        tranType = getTransferType();
        tranMode = getTransferMode();

        if ((host == null || host.length() == 0)
                || (userName == null || userName.length() == 0)
                || (pwd == null || pwd.length() == 0)
                || (tranMode == null || tranMode.length() == 0)
                || (tranType == null || tranType.length() == 0))
            throw new Exception(
                    "Nulls encountered in one or more Security/Transfer parameters OR Unable to read CopyBookInterpreter Config File for FTP parameters");

    }

    public boolean getCopybook(String PcLoc, String MframeLoc) {
        try {

            ftpClient.get(PcLoc, MframeLoc);

        } catch (Exception e) {

            failureReason = e.getMessage();

            return false;
        }

        return true;

    }

    public void quit() throws Exception {

        ftpClient.quit();
    }

    public String getFailureReason() throws Exception {

        return failureReason;

    }

    public void clearFailureReason() throws Exception {

        failureReason = null;

    }

    public boolean initialSetupOK() throws Exception {

        ftpClient = new FTPClient(host, port);

        ftpClient.debugResponses(DEBUG_RESPONSE);

        ftpClient.login(userName, pwd);

        if (tranType.equalsIgnoreCase("BINARY")) {

            ftpClient.setType(FTPClient.BINARY);
        } else {

            if (tranType.equalsIgnoreCase("ASCII")) {
                ftpClient.setType(FTPClient.ASCII);
            } else {

                throw new FTPException("Unknown Transfer Type, "
                        + "Only BINARY or ASCII permissible at this time");

            }
        }

        if (tranMode.equalsIgnoreCase("PASV")) {
            ftpClient.setConnectMode(FTPClient.PASV);

        } else

        {
            if (tranMode.equalsIgnoreCase("ACTIVE")) {
                ftpClient.setConnectMode(FTPClient.ACTIVE);
            } else {

                throw new FTPException("Unknown Transfer mode, "
                        + "Only PASV or ACTIVE permissible at this time");

            }
        }

        return true;

    }

    public String getHost() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("host");
    }

    public String getUsername() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("username");
    }

    public String getPwd() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("password");
    }

    public String getPort() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("port");
    }

    public String getTransferMode() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("mode");
    }

    public String getTransferType() {
        
        ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
        Properties ftpProps = envMgr.getFTPProperties();
        return ftpProps.getProperty("type");
    }
}
