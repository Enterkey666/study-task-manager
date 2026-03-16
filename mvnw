#!/bin/sh

set -eu

BASE_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
WRAPPER_DIR="$BASE_DIR/.mvn/wrapper"
MAVEN_VERSION="3.9.9"
MAVEN_DIR="$WRAPPER_DIR/apache-maven-$MAVEN_VERSION"
MAVEN_ARCHIVE="$WRAPPER_DIR/apache-maven-$MAVEN_VERSION-bin.zip"
MAVEN_BIN="$MAVEN_DIR/bin/mvn"
DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$MAVEN_VERSION/apache-maven-$MAVEN_VERSION-bin.zip"

if [ ! -x "$MAVEN_BIN" ]; then
  mkdir -p "$WRAPPER_DIR"

  if [ ! -f "$MAVEN_ARCHIVE" ]; then
    echo "Downloading Maven $MAVEN_VERSION..."
    if command -v curl >/dev/null 2>&1; then
      curl -fsSL "$DOWNLOAD_URL" -o "$MAVEN_ARCHIVE"
    elif command -v wget >/dev/null 2>&1; then
      wget -q "$DOWNLOAD_URL" -O "$MAVEN_ARCHIVE"
    else
      echo "curl or wget is required to download Maven."
      exit 1
    fi
  fi

  if [ ! -x "$MAVEN_BIN" ]; then
    echo "Extracting Maven $MAVEN_VERSION..."
    unzip -oq "$MAVEN_ARCHIVE" -d "$WRAPPER_DIR"
  fi
fi

exec "$MAVEN_BIN" "$@"
