/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.sm.arch;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.bo.XgErrorArea;
import com.csc.fsg.life.biz.bo.XgErrorAreaErrorArray;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectMap;
import com.csc.fsg.life.biz.service.ServiceManagerObjectService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.output.CopybookData;

public abstract class XgCopyobjectService extends ServiceManagerObjectService {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
    private List<String> warnings = new ArrayList<String>();
    private String eventId = null;
    private List<CopybookData> copybookData = null;
    public List<CopybookData> getCopybookData() {
        return copybookData;
    }
    public void setCopybookData(List<CopybookData> copybookData) {
        this.copybookData = copybookData;
    }
    protected final CopyObject getCopyObject(String copybookName, UserContext context, byte[] eventImage) throws CopyObjectException {
        CopyObject copyObj = null;

        // verify copybook name
        if (copybookName == null || copybookName.trim().length() == 0)
            throw new CopyObjectException("No copybook name specified");

        CopyObjectMap copyobjectMap = (CopyObjectMap) EnvironmentFactory.getAppContext().getBean("copyObjectMap");
        String className = copyobjectMap.getCopyObjectClass(copybookName);
        try {
            Class<?> cls = Class.forName(className);
            copyObj = (CopyObject) cls.newInstance();
            if (eventImage == null){
//                copyObj.init(context);
                return copyObj;
            }
            if (eventImage.length > copyObj.getSize()) {
                byte[] realImage = new byte[copyObj.getSize()];
                System.arraycopy(eventImage, 0, realImage, 0, realImage.length);
                eventImage = realImage;
            }

            copyObj.init(context, eventImage);
        } catch (Throwable e) {
            log.error("Error initializing copybook: " + copybookName + " with error: ", e);
            throw new CopyObjectException("Error initializing copybook: " + copybookName + " with error: " + e.getMessage());
        }

        return copyObj;
    }
    /**
     * @return Returns the warnings.
     */
    public List<String> getWarnings() {

        return warnings;
    }
    /**
     * @param warnings The warnings to set.
     */
    public void setWarnings(List<String> warnings) {

        this.warnings = warnings;
    }
    /**
     * Fills the warning messages from error copybook.
     * @param xgErrorArea
     */
    protected void prepareWarnings(XgErrorArea xgErrorArea){
        
        List<CopyObject> errorArray = xgErrorArea.getXgErrorAreaErrorArray();
        for (int i = 0; i < errorArray.size(); i++) {
            XgErrorAreaErrorArray errorArea = (XgErrorAreaErrorArray)errorArray.get(i);
            warnings.add(errorArea.getErrorMessage());
        }
    }
    public String getEventId() {
        return eventId;
    }
    public void setEventId(String eventId) {
        this.eventId = eventId;
    }
}
