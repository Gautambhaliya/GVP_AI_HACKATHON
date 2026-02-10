@echo off
setlocal enabledelayedexpansion

REM Create build directory if it doesn't exist
if not exist "build\classes" mkdir "build\classes"

REM Set classpath with all required JAR files (Tomcat + project libs)
set CLASSPATH=.;src;C:\tomcat9\lib\servlet-api.jar;C:\tomcat9\lib\jsp-api.jar

echo Compiling Java source files...
echo.

REM Compile all Java files in the correct order
javac -encoding UTF-8 -d build\classes -cp "C:\tomcat9\lib\servlet-api.jar;C:\tomcat9\lib\jsp-api.jar;WebContent\WEB-INF\lib\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar;." ^
    src\main\java\com\attendance\util\*.java ^
    src\main\java\com\attendance\model\*.java ^
    src\main\java\com\attendance\dao\*.java ^
    src\main\java\com\attendance\servlet\*.java

if errorlevel 1 (
    echo Compilation FAILED with errors!
    exit /b 1
) else (
    echo.
    echo Compilation SUCCESSFUL!
    dir /s /b build\classes\com\attendance\*.class | find /c "."
    
    REM Deploy compiled classes to WEB-INF/classes
    echo.
    echo Deploying to WEB-INF/classes...
    if not exist "WEB-INF\classes" mkdir "WEB-INF\classes"
    xcopy /E /Y "build\classes\*" "WEB-INF\classes\"
    echo Deployment COMPLETE!
)

endlocal
