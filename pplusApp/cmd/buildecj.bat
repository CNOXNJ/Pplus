@echo off
SET JAVA_HOME=%SOFTWARE_HOME%\j2se-jdk-1.6.0
SET ANT_HOME=%SOFTWARE_HOME%\ant
SET ANT_OPTS=-Xms512m -Xmx768m
call %ANT_HOME%\bin\ant -q -e -Dbuild.compiler=org.eclipse.jdt.core.JDTCompilerAdapter -lib %SOFTWARE_HOME%\eclipse-ecj\lib\eclipse-ecj.jar -f "%~dp0..\build.xml"
pause
