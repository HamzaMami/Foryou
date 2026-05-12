# start-backend.ps1
# Usage: run this from project root in PowerShell
# Checks for Maven and starts the Spring Boot backend.

# Ensure script runs from project root
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Definition
Set-Location $scriptDir

if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    Write-Host "Maven ('mvn') not found on PATH." -ForegroundColor Yellow
    Write-Host "Options to proceed:" -ForegroundColor Cyan
    Write-Host "  1) Open the project in IntelliJ IDEA and run the main class 'com.gestionstocks.gestionstocks.app.Application' (recommended)."
    Write-Host "  2) Install Maven. If you have Chocolatey: 'choco install maven -y' (run in an elevated PowerShell)."
    Write-Host "  3) Manually install Apache Maven and add it to PATH: https://maven.apache.org/download.cgi"
    Exit 1
}

Write-Host "Starting backend using Maven..." -ForegroundColor Green
Set-Location .\gestionstocks-backend

# Prefer running via spring-boot:run for dev experience
mvn -DskipTests spring-boot:run
