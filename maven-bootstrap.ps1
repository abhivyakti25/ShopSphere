$ErrorActionPreference = 'Stop'
$version = '3.9.11'
$root = Join-Path $env:USERPROFILE '.m2\wrapper\dists'
$mavenHome = Join-Path $root "apache-maven-$version"
$mavenCmd = Join-Path $mavenHome 'bin\mvn.cmd'

if (-not (Test-Path $mavenCmd)) {
    New-Item -ItemType Directory -Path $root -Force | Out-Null
    $zipPath = Join-Path $root "apache-maven-$version-bin.zip"
    $url = "https://archive.apache.org/dist/maven/maven-3/$version/binaries/apache-maven-$version-bin.zip"
    Write-Host "Downloading Apache Maven $version (first run only)..." -ForegroundColor Cyan
    Invoke-WebRequest -Uri $url -OutFile $zipPath
    Expand-Archive -Path $zipPath -DestinationPath $root -Force
    Remove-Item $zipPath -Force
}

if (-not (Test-Path $mavenCmd)) {
    throw "Maven could not be prepared. Check your internet connection and try again."
}

& $mavenCmd @args
exit $LASTEXITCODE
