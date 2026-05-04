@echo off
set MAVEN_VERSION=3.9.6
set MAVEN_DIR=.maven
set MAVEN_HOME=%MAVEN_DIR%\apache-maven-%MAVEN_VERSION%
set MVN_CMD=%MAVEN_HOME%\bin\mvn.cmd

if not exist "%MAVEN_HOME%" (
    echo Downloading Maven %MAVEN_VERSION%...
    if not exist "%MAVEN_DIR%" mkdir "%MAVEN_DIR%"
    curl -o "%MAVEN_DIR%\maven.zip" https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip
    echo Extracting Maven...
    tar -xf "%MAVEN_DIR%\maven.zip" -C "%MAVEN_DIR%"
    del "%MAVEN_DIR%\maven.zip"
)

echo.
echo Fixing file encodings...
call node remove-bom.js

echo.
echo Starting Spring Boot backend...
call "%MVN_CMD%" spring-boot:run
pause
