/*
 * Created on Nov 7, 2007
 */
package com.csc.fsg.life.xg.sm.arch;

import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.xg.db.*;

public abstract class CICSObjectService extends XgObjectService {

    public ServiceManager getServiceManager() {
        // Get the app env bean for the specified environment.
        CommonApplicationConfigBean appContext = (CommonApplicationConfigBean) EnvironmentFactory.getAppContext().getBean("AppConfigContext");
        ApplicationEnvironmentBean appEnvBean = appContext.getEnvironment("CICS");
        ApplicationEnvironmentBean.setEnvironment(appEnvBean);
        return appEnvBean.getServiceManager();
    }

}
