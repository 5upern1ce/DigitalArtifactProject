@echo off
setlocal
set "TEST_CLASSES=%TEMP%\DigitalArtifactProject-test-classes"

if not exist "%TEST_CLASSES%" mkdir "%TEST_CLASSES%"
javac -d "%TEST_CLASSES%" ToPlay\Game.java ToPlay\Menu.java ToPlay\ToPlay.java JSONReader\JSONReader.java JSONWriter\JSONWriter.java JSONWriter\WriteToJSON.java tests\TestRunner.java
if errorlevel 1 exit /b 1

java -cp "%TEST_CLASSES%" TestRunner
exit /b %errorlevel%
