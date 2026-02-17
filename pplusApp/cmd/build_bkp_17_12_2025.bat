@echo off
cd ..\..
for /R %%f in (*.wdo-connections) do del %%f
cd pplusApp\cmd
rem SET JAVA_HOME=%SOFTWARE_HOME%\j2se-jdk-1.6.0
SET ANT_HOME=%SOFTWARE_HOME%\ant
SET ANT_OPTS=-Xms512m -Xmx768m
call %ANT_HOME%\bin\ant -q -e -f "%~dp0..\build.xml"
pause
