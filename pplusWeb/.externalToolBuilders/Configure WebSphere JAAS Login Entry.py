print "Configuring JAAS Login Entry for PPLUS..."
AdminTask.unconfigureJAASLoginEntry('[-loginEntryAlias PPLUS -loginType application ]') 
AdminTask.configureJAASLoginEntry('[-loginEntryAlias PPLUS -loginType application ]') 
AdminTask.configureLoginModule('[-loginType application -loginEntryAlias PPLUS -loginModule com.csc.fsg.life.security.authentication.module.BaseLdapLoginModule -useLoginModuleProxy false -authStrategy REQUIRED -customProperties ["APPLICATION=PPLUS","USER_BASE_DN=ou=FSG,o=CSC,c=US","GROUP_BASE_DN=ou=FSG,o=CSC,c=US","PROVIDER_URL=off","USER_CN=cn","SEARCH_ATTRIBUTE_FOR_GROUP=member","SECURITY_AUTHENTICATION=simple"] ]')  
AdminConfig.save()
print "Done"
