@echo off
cd /d "%~dp0"
set MAVEN_PROJECTBASEDIR=%CD%
java -Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR% -cp ".mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*

