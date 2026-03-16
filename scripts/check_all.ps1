$ErrorActionPreference = "Stop"

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$projectRoot = Split-Path -Parent $scriptDir
Set-Location $projectRoot

Write-Host "[1/2] Java checks"
.\mvnw.cmd verify

Write-Host "[2/2] Python checks"
python -m ruff check scripts
python -m black --check scripts

Write-Host "All checks passed."
