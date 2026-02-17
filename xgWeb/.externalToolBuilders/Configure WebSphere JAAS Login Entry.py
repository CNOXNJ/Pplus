print "Configuring JAAS Login Entry for XG..."
AdminTask.unconfigureJAASLoginEntry('[-loginEntryAlias XG -loginType application ]') 
AdminTask.configureJAASLoginEntry('[-loginEntryAlias XG -loginType application ]') 
AdminTask.configureLoginModule('[-loginType application -loginEntryAlias XG -loginModule com.csc.fsg.life.security.authentication.module.BaseLdapLoginModule -useLoginModuleProxy false -authStrategy REQUIRED -customProperties ["APPLICATION=XG","USER_BASE_DN=ou=FSG,o=CSC,c=US","GROUP_BASE_DN=ou=FSG,o=CSC,c=US","PROVIDER_URL=off","USER_CN=cn","SEARCH_ATTRIBUTE_FOR_GROUP=member","SECURITY_AUTHENTICATION=simple"] ]')  
AdminConfig.save()
print "Done"
