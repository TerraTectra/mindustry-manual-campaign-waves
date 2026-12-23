#!/usr/bin/env bash
# Build the original mod using the official v160.9 server release.
set -euo pipefail
cd "$(dirname "$0")"
engine="${1:?Pass the path to the official v160.9 server-release.jar}"
engine="$(realpath "$engine")"
expected=426719062d280a3c5cef02a203ea37d708b829873ea8055877932e10a651839d
echo "$expected  $engine" | sha256sum -c
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
cp -r source bundles mod.hjson LICENSE README.md "$work/"
javac --release 17 -cp "$engine" -d "$work" source/tectra/manualwaves/ManualWaves.java
mkdir -p dist
jar --create --file dist/tectra-manual-waves-0.1.0.jar --date=2026-12-23T00:00:00Z -C "$work" .
sha256sum dist/tectra-manual-waves-0.1.0.jar
