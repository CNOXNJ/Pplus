@echo on
::
:: XML-Spy hook to HTML Generation
:: Config Spy's XSL setup to point to this file: htmlgen.bat %1 %2 %3 <servername> <debug>
:: 
SET JAVA_HOME=%SOFTWARE_HOME%\j2se-jdk-1.6.0
call "%JAVA_HOME%\bin\java.exe" -cp "%SOFTWARE_HOME%\xgen-client\lib\xgen-client.jar" com.csc.fsg.life.tools.xmlspyhook2.HtmlGenerator "." %1 %2 %3 %4 pplusxgen %5
