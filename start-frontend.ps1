# start-frontend.ps1
# Usage: run this from project root in PowerShell
Set-Location (Split-Path -Parent $MyInvocation.MyCommand.Definition)
Set-Location .\gestionstocks-frontend

if (-not (Get-Command npm -ErrorAction SilentlyContinue)) {
    Write-Host "npm not found on PATH. Please install Node.js which includes npm: https://nodejs.org/" -ForegroundColor Red
    Exit 1
}

if (Test-Path package-lock.json) {
    Write-Host "Installing dependencies with 'npm ci'..." -ForegroundColor Green
    npm ci
} else {
    Write-Host "Installing dependencies with 'npm install'..." -ForegroundColor Green
    npm install
}

# Create a local proxy to backend to avoid CORS (if you want it)
$proxyFile = "proxy.conf.json"
if (-not (Test-Path $proxyFile)) {
    $proxy = '{"/api": {"target": "http://localhost:8081", "secure": false, "changeOrigin": true}}'
    $proxy | Out-File -FilePath $proxyFile -Encoding utf8
    Write-Host "Created proxy.conf.json pointing /api -> http://localhost:8081" -ForegroundColor Cyan
}

Write-Host "Starting frontend (ng serve) ..." -ForegroundColor Green
npm run start -- --proxy-config proxy.conf.json
