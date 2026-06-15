$Root = Split-Path -Parent $PSScriptRoot
$Npm = Join-Path $Root "venv\node\npm.cmd"

if (-not (Test-Path $Npm)) {
    Write-Error "Local Node not found. Run: .\scripts\setup-node.ps1"
    exit 1
}

Push-Location (Join-Path $Root "frontend")
& $Npm run dev
Pop-Location
