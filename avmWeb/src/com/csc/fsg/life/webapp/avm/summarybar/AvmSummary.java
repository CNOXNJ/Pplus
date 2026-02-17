package com.csc.fsg.life.webapp.avm.summarybar;

public class AvmSummary
{
    private String applicationKey = null;
    private String environmentKey = null;
    private String applicationId = null;
    private String environmentId = null;

    public String getApplicationId()
    {
        return applicationId;
    }

    public void setApplicationId(String applicationId)
    {
        this.applicationId = applicationId;
    }

    public String getApplicationKey()
    {
        return applicationKey;
    }

    public void setApplicationKey(String applicationKey)
    {
        this.applicationKey = applicationKey;
    }

    public String getEnvironmentId()
    {
        return environmentId;
    }

    public void setEnvironmentId(String environmentId)
    {
        this.environmentId = environmentId;
    }

    public String getEnvironmentKey()
    {
        return environmentKey;
    }

    public void setEnvironmentKey(String environmentKey)
    {
        this.environmentKey = environmentKey;
    }
}
