# Script PowerShell pour lancer Shoe Store

Write-Host "===============================================" -ForegroundColor Cyan
Write-Host "   Démarrage de Shoe Store Application" -ForegroundColor Cyan
Write-Host "===============================================" -ForegroundColor Cyan
Write-Host ""

Set-Location $PSScriptRoot

# Recharger le PATH
$env:Path = [System.Environment]::GetEnvironmentVariable("Path","User") + ";" + [System.Environment]::GetEnvironmentVariable("Path","Machine")

Write-Host "Vérification de Maven..." -ForegroundColor Yellow
try {
    $mavenVersion = mvn -version 2>&1
    Write-Host "✓ Maven trouvé!" -ForegroundColor Green
    Write-Host ""
} catch {
    Write-Host "✗ Erreur: Maven n'est pas trouvé dans le PATH" -ForegroundColor Red
    Write-Host "Veuillez fermer ce terminal et en ouvrir un nouveau." -ForegroundColor Yellow
    pause
    exit 1
}

Write-Host "Compilation et lancement de l'application..." -ForegroundColor Yellow
Write-Host "Patientez environ 30 secondes..." -ForegroundColor Cyan
Write-Host ""
Write-Host "L'application sera accessible sur: http://localhost:8080" -ForegroundColor Green
Write-Host ""
Write-Host "Appuyez sur Ctrl+C pour arrêter l'application" -ForegroundColor Yellow
Write-Host ""

mvn spring-boot:run
