@rem
@rem Copyright 2015 the original author or authors.
@rem
@rem Licensed under the Apache License, Version 2.0 (the "License");
@rem you may not use this file except in compliance with the Gradle wrapper jar.
@rem

@if "%DEBUG%" == "" @echo off
@setlocal

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%

@rem Resolve any relative paths
pushd "%APP_HOME%" >NIL
set APP_HOME=%CD%
popd >NIL

if "%JAVA_HOME%" == "" goto find_java_from_path

if not exist "%JAVA_HOME%\bin\java.exe" goto error_no_java_home
set JAVACMD="%JAVA_HOME%\bin\java.exe"
goto execute

:find_java_from_path
set JAVACMD=java.exe
%JAVACMD% -version >NIL 2>&1
if %ERRORLEVEL% equ 0 goto execute

:error_no_java_home
echo.
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.
echo.
goto fail

:execute
@rem Setup the JVM arguments
set DEFAULT_JVM_OPTS="-Xmx64m" "-Xms64m"

set WRAPPER_JAR="%APP_HOME%\gradle\wrapper\gradle-wrapper.jar"

"%JAVACMD%" %DEFAULT_JVM_OPTS% -jar "%WRAPPER_JAR%" %%*

:fail
@rem End
set EXIT_ERRORLEVEL=%ERRORLEVEL%
if %EXIT_ERRORLEVEL% equ 0 set EXIT_ERRORLEVEL=1
exit /b %EXIT_ERRORLEVEL%
