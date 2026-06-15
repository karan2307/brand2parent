$ErrorActionPreference = "Stop"

$Root = Split-Path -Parent $PSScriptRoot
$NodeVersion = "22.22.0"
$VenvDir = Join-Path $Root "venv"
$NodeDir = Join-Path $VenvDir "node"
$ZipName = "node-v$NodeVersion-win-x64.zip"
$ZipPath = Join-Path $VenvDir $ZipName
$Url = "https://nodejs.org/dist/v$NodeVersion/$ZipName"

Write-Host "Brand2Parent - local Node.js setup"
Write-Host "Target: $NodeDir"

if (Test-Path (Join-Path $NodeDir "npm.cmd")) {
    Write-Host "Node.js already installed in venv."
} else {
    New-Item -ItemType Directory -Force -Path $VenvDir | Out-Null
    Write-Host "Downloading Node.js v$NodeVersion ..."
    Invoke-WebRequest -Uri $Url -OutFile $ZipPath -UseBasicParsing
    Write-Host "Extracting..."
    Expand-Archive -Path $ZipPath -DestinationPath $VenvDir -Force
    $extracted = Join-Path $VenvDir "node-v$NodeVersion-win-x64"
    if (Test-Path $NodeDir) { Remove-Item $NodeDir -Recurse -Force }
    Rename-Item -Path $extracted -NewName "node"
    Remove-Item $ZipPath -Force
    Write-Host "Node.js installed."
}

$nodeExe = Join-Path $NodeDir "node.exe"
$npmCmd = Join-Path $NodeDir "npm.cmd"
& $nodeExe --version
& $npmCmd --version

Write-Host ""
Write-Host "Installing frontend dependencies..."
$frontendDir = Join-Path $Root "frontend"
Push-Location $frontendDir
& $npmCmd install
Pop-Location

Write-Host ""
Write-Host "Done. Run frontend with:"
Write-Host "  .\scripts\dev-frontend.ps1"
