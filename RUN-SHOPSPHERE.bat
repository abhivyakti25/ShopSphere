@echo off
setlocal
cd /d "%~dp0"
echo ========================================
echo          ShopSphere - Run App
echo ========================================
where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java is not installed or not added to PATH.
  echo Install JDK 17, then reopen this file.
  pause
  exit /b 1
)
echo.
echo Enter your MySQL root password.
echo If your MySQL root account has no password, just press Enter.
set /p DB_PASSWORD=MySQL password: 
echo.
call "%~dp0mvnw.cmd" spring-boot:run
if errorlevel 1 (
  echo.
  echo App did not start. Check the error shown above.
  pause
  exit /b 1
)
pause
