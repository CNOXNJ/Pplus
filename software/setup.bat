@echo off
cd /D "%~dp0"
if NOT "%SOFTWARE_HOME%"=="%cd%" (
  echo Setting SOFTWARE_HOME to "%cd%"
  setx SOFTWARE_HOME "%cd%" -m
)
if "%_NO_PAUSE%"=="" pause