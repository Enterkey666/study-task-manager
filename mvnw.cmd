@echo off
setlocal

set "WRAPPER_DIR=%~dp0.mvn\wrapper"
set "MAVEN_VERSION=3.9.9"
set "MAVEN_BASE_DIR=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_ZIP=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_EXE=%MAVEN_BASE_DIR%\bin\mvn.cmd"
set "DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"

if exist "%MAVEN_EXE%" goto run

if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"

if not exist "%MAVEN_ZIP%" (
    echo Downloading Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command ^
        "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile '%MAVEN_ZIP%'"
    if errorlevel 1 (
        echo Failed to download Maven from %DOWNLOAD_URL%
        exit /b 1
    )
)

if not exist "%MAVEN_BASE_DIR%" (
    echo Extracting Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command ^
        "Expand-Archive -Path '%MAVEN_ZIP%' -DestinationPath '%WRAPPER_DIR%' -Force"
    if errorlevel 1 (
        echo Failed to extract %MAVEN_ZIP%
        exit /b 1
    )
)

:run
call "%MAVEN_EXE%" %*
