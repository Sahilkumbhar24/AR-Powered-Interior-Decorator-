@echo off
echo Running Gradle build and install...
java -cp gradle\wrapper\gradle-wrapper.jar -Dorg.gradle.appname=gradlew -Dorg.gradle.wrapper.properties=gradle\wrapper\gradle-wrapper.properties org.gradle.wrapper.GradleWrapperMain clean assembleDebug installDebug
pause