@echo off
cd /d %~dp0

REM Create all required directories
for %%d in (
    "src\main\java\com\demo\commission\config"
    "src\main\java\com\demo\commission\controller"
    "src\main\java\com\demo\commission\domain"
    "src\main\java\com\demo\commission\dto"
    "src\main\java\com\demo\commission\mock"
    "src\main\java\com\demo\commission\service"
    "src\main\resources\META-INF"
    "src\main\resources\rules"
) do (
    if not exist "%%d" mkdir "%%d"
    echo Creating %%d
)

echo.
echo All directories created successfully!
pause
