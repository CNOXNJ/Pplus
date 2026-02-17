/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.*;

public interface ICommunicationProxy {
    public XgCommArea sendEvent(TimeData data, List copybookData, Map parameters) throws ServiceManagerException;

}
