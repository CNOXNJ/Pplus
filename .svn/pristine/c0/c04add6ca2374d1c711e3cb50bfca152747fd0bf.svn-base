@echo off


REM  ============================================================
REM      Modify the following parameters to change
REM      the service you are testing or the input/output
REM      data you want to test with.  In you do not specify
REM      an OUTPUT_DIR then the resulting Acord document will
REM      be displayed on the screen.  You must specify the user name
REM      and password.  This is your mainframe username and password.
REM      When using the mapper service, specify the map name.
REM  ============================================================

set SERVICE=Tx228
REM set SERVICE=Map
REM set Map=103AgtAdvancesPPlusBase
rem set MAP=Tx203AnnuityRequest

set INPUT_DIR="C:\TestClient\Input\pplus\228ProducerList.xml"
set OUTPUT_DIR="C:\TestClient\Output\pplus"

set USER=db2admin
set PWD=DB2@min5
set DEBUG=1
set MROIND=
set MROREG=
set FILECODES=
set SYSTEM=
rem set timeout in sec
set timeout=10000

rem set SERVER=http://cscappehc019:9088/lifews/services
rem set SERVER=http://cscwmaehc002:8082/lifews_ppluscsa/services
rem set SERVER=http://cscwmaehc002:8082/lifews_pplusnba/services
 set SERVER=http://cscbseehc001:9083/lifews/services

REM Do not modify any thing after this line
REM #################################################

if not exist %OUTPUT_DIR% mkdir %OUTPUT_DIR%

set HOST=%SERVER%/%SERVICE%

set OPTIONAL_ARGS=
if "%OUTPUT_DIR%" == "" goto noOutput
set OPTIONAL_ARGS=-output %OUTPUT_DIR%
:noOutput
if "%MAP%" == "" goto noMap
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -map %MAP%
:noMap
if "%MROIND" == "" goto noMroind
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -mroind %MROIND%
:noMroind
if "%MROREG%" == "" goto noMroreg
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -mroreg %MROREG%
:noMroreg
if "%FILECODES%" == "" goto noFilecodes
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -filecodes %FILECODES%
:noFilecodes
if "%DB%" == "" goto noDb
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -db %DB%
:noDb

if "%timeout%" == "" goto notimeout
set OPTIONAL_ARGS=%OPTIONAL_ARGS% -timeout %timeout%
:notimeout

echo Optional Arguements: %OPTIONAL_ARGS%
set CLASSPATH=WebserviceTester.jar;saaj.jar;axis.jar;jaxrpc.jar;commons-discovery.jar;commons-logging.jar;xercesimpl.jar;xml-apis.jar;
java -Xms128m -mx256m com.csc.fsg.life.webservices.test.WebserviceTester %USER% %PWD% %INPUT_DIR% -ep %HOST% -debug %DEBUG% %OPTIONAL_ARGS%

pause
