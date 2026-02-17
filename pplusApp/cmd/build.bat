@echo off
cd ..\..
for /R %%f in (*.wdo-connections) do del %%f
cd pplusApp\cmd
echo %JAVA_HOME%
SET JAVA_HOME=C:\abhishek\PPLUS-CODE\software\j2se-jdk-1.7.0
echo %JAVA_HOME%
SET ANT_HOME=C:\abhishek\PPLUS-CODE\software\ant
SET ANT_OPTS=-Xms512m -Xmx768m
call %ANT_HOME%\bin\ant -q -e -f "%~dp0..\build.xml"
pause
