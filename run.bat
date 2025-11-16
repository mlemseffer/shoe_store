@echo off
echo ===============================================
echo    Demarrage de Shoe Store Application
echo ===============================================
echo.

cd "%~dp0"

echo Verification de Maven...
call mvn -version
if errorlevel 1 (
    echo.
    echo ERREUR: Maven n'est pas trouve!
    echo Veuillez fermer ce terminal et en ouvrir un nouveau.
    pause
    exit /b 1
)

echo.
echo Compilation et lancement de l'application...
echo Patientez environ 30 secondes...
echo.
echo L'application sera accessible sur: http://localhost:8080
echo.

call mvn spring-boot:run

pause
