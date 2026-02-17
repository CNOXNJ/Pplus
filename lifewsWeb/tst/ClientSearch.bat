@echo off
SET JAVA_HOME=%SOFTWARE_HOME%\j2se-jdk-1.6.0
SET ANT_HOME=%SOFTWARE_HOME%\ant
SET ANT_OPTS=-Xms128m -mx256m
call "%ANT_HOME%\bin\ant" -e -f "%~dp0..\.externalToolBuilders\Web Services Test Client.xml" -Dtest.client.input.file="%~dp0/ClientSearch.xml"  -Dtest.client.input.filename="ClientSearch.xml" -Dtest.client.service.name=Tx301
pause
