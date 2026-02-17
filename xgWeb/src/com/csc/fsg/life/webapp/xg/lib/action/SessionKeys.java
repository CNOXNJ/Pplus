package com.csc.fsg.life.webapp.xg.lib.action;

/**
 * All application session keys should be defined here
 */
public class SessionKeys
{
  private static final String prefix = "XGSessionKey_";

  public static final String
      //
      // These stay for the entire session
      //
      XG = prefix + "Global",
      
      //
      // Transient - these come and go depending on the pages visited
      //
      XG_BO = prefix + "XGBo",
      
      last = "";
}
