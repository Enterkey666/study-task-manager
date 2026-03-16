#!/bin/sh
set -eu

SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
PROJECT_ROOT=$(CDPATH= cd -- "$SCRIPT_DIR/.." && pwd)
cd "$PROJECT_ROOT"

echo "[1/2] Java checks"
./mvnw verify

echo "[2/2] Python checks"
python -m ruff check scripts
python -m black --check scripts

echo "All checks passed."
