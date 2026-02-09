# Lance BDD + app en fenêtre (VcXsrv / XLaunch sur Windows).
# Prérequis Windows : installer VcXsrv, lancer XLaunch avec "Disable access control".
Set-Location $PSScriptRoot

Write-Host "Fenetre (VcXsrv) - Si ce n'est pas fait, lancez XLaunch avec 'Disable access control'." -ForegroundColor Cyan
docker compose up -d db
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host "Attente du demarrage de la BDD (30 a 60 s au premier lancement)..." -ForegroundColor Cyan
$maxWait = 90
$waited = 0
while ($waited -lt $maxWait) {
  $state = docker inspect --format "{{.State.Health.Status}}" communes-bretonnes-db 2>$null
  if ($LASTEXITCODE -ne 0) { $state = "none" }
  if ($state -eq "healthy") { break }
  $exited = docker inspect --format "{{.State.ExitCode}}" communes-bretonnes-db 2>$null
  if ($exited -ne "0" -and $exited -ne "") {
    Write-Host "La BDD s'est arretee. Logs :" -ForegroundColor Red
    docker compose logs db
    exit 1
  }
  Start-Sleep -Seconds 5
  $waited += 5
}
if ($waited -ge $maxWait) {
  Write-Host "Timeout. Verifier : docker compose logs db" -ForegroundColor Red
  exit 1
}

Write-Host "BDD prete. Lancement de l'app (fenetre)..." -ForegroundColor Green
Write-Host "Connexion app : admin / admin" -ForegroundColor Gray
Write-Host ""
docker compose run --rm -e DISPLAY=host.docker.internal:0.0 app
exit $LASTEXITCODE
