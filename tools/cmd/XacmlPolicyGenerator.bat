@ECHO OFF

TITLE XACML POLICY GENERATOR(CSC)
SET JAVA_HOME=%SOFTWARE_HOME%\j2se-jdk-1.6.0
SET ANT_HOME=%SOFTWARE_HOME%\ant
call "%ANT_HOME%\bin\ant" -e -f "%~dp0XacmlPolicyGenerator.xml"

pause