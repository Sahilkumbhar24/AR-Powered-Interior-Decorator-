@echo off
echo Building and installing AR Furniture App...
echo.

set JAVA_OPTS=-Xmx2048m
set GRADLE_OPTS=-Dorg.gradle.daemon=false

java %JAVA_OPTS% -classpath gradle\wrapper\gradle-wrapper.jar org.gradle.wrapper.GradleWrapperMain clean assembleDebug installDebug

echo.
echo Build complete!
pause