#!/bin/bash
# Lance BDD + app en fenêtre X11 (Linux : affichage sur le display courant).
# Prérequis Windows : VcXsrv (XLaunch) avec "Disable access control".
set -e
cd "$(dirname "$0")"
docker compose up -d db

echo "Attente du demarrage de la BDD (30 a 60 s au premier lancement)..."
max_wait=90
waited=0
while [ $waited -lt $max_wait ]; do
  state=$(docker inspect --format "{{.State.Health.Status}}" communes-bretonnes-db 2>/dev/null || echo "none")
  if [ "$state" = "healthy" ]; then break; fi
  exited=$(docker inspect --format "{{.State.ExitCode}}" communes-bretonnes-db 2>/dev/null || echo "")
  if [ -n "$exited" ] && [ "$exited" != "0" ]; then
    echo "La BDD s'est arretee. Logs :"
    docker compose logs db
    exit 1
  fi
  sleep 5
  waited=$((waited + 5))
done
if [ $waited -ge $max_wait ]; then
  echo "Timeout. Verifier : docker compose logs db"
  exit 1
fi

echo "BDD prete. Lancement de l'app (fenetre X11)..."
echo "Connexion app : admin / admin"
echo ""

# Linux : affichage sur le display X11 de l'hôte (socket partagé)
# Windows (Git Bash / WSL) ou pas de socket : host.docker.internal pour VcXsrv
if [ -d /tmp/.X11-unix ] 2>/dev/null && [ -n "${DISPLAY}" ]; then
  exec docker compose run --rm -e "DISPLAY=${DISPLAY}" -v /tmp/.X11-unix:/tmp/.X11-unix app
else
  exec docker compose run --rm -e DISPLAY=host.docker.internal:0.0 app
fi
