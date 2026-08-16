#!/usr/bin/env bash
# Chama o gradle local (ou gerado wrapper gradlew). Se não existir, instrua para gerar o wrapper:
if [ -f "./gradlew" ] && [ "$0" != "./gradlew" ]; then
  exec ./gradlew "$@"
else
  # Se o wrapper não existir (ex.: você copiou apenas este script), chame gradle diretamente
  gradle "$@"
fi
