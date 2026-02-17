@echo off
title Build Production Tomcat
set JAVA_HOME
c:
xcopy \pplus9-harvestT\Config\PROD \pplus9-harvestT\Source /S
pause
cd \pplus9-harvestT\Source\pplusApp\cmd
call clean.bat
call build.bat
call expapp.bat
h:
cd \earP+Prod
c:
cd \pplus9-harvestT\Source
copy avmWeb\build\avmWeb.war h:
copy lifewsWeb\build\lifewsWeb.war h:
copy pplusWeb\build\pplusWeb.war h:
copy pwWeb\build\pwWeb.war h:
pause