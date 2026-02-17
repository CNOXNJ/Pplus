@echo off
SET JAVA_HOME=C:\abhishek\PPLUS-CODE\software\j2se-jdk-1.7.0
SET ANT_HOME=C:\abhishek\PPLUS-CODE\software\ant
call %ANT_HOME%\bin\ant -q -e -f "%~dp0..\build.xml" expapp
pause
