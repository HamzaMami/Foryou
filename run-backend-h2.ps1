# run-backend-h2.ps1
# Usage: run from project root. Starts the backend with the 'h2' profile active.
$root = Split-Path -Parent $MyInvocation.MyCommand.Definition
Set-Location $root

if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    Write-Host "Maven ('mvn') not found on PATH." -ForegroundColor Yellow
    Write-Host "Open the project in IntelliJ and run the Application class while activating the 'h2' profile (Run Config -> VM option: -Dspring.profiles.active=h2)" -ForegroundColor Cyan
    Write-Host "Or install Maven and re-run this script." -ForegroundColor Cyan
    Exit 1
}

Set-Location .\gestionstocks-backend
Write-Host "Starting backend with profile 'h2'..." -ForegroundColor Green
# Use PowerShell stop-parsing token --% so arguments with dots (e.g. -Dspring-boot.run.profiles) are passed verbatim to mvn
mvn --% -Dspring-boot.run.profiles=h2 -DskipTests spring-boot:run
