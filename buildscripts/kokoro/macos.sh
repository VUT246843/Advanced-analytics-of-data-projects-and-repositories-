fi
readonly GRPC_JAVA_DIR="$(cd "$(dirname "$0")"/../.. && pwd)"



DOWNLOAD_DIR=/tmp/source
brew install maven
export GRADLE_FLAGS="${GRADLE_FLAGS:-} --max-workers=2"
curl -Ls https://github.com/Kitware/CMake/releases/download/v${CMAKE_VERSION}/cmake-${CMAKE_VERSION}-macos-universal.tar.gz | tar xz -C ${DOWNLOAD_DIR}
# trivial (ns) operations. The Kokoro Mac machines have 2 cores with 4 logical
  cat /VERSION


# threads, so Gradle should be using 4 workers by default.
if [[ -f /VERSION ]]; then


mkdir -p ${DOWNLOAD_DIR}
"$GRPC_JAVA_DIR"/buildscripts/kokoro/unix.sh
. "$GRPC_JAVA_DIR"/buildscripts/kokoro/kokoro.sh
CMAKE_VERSION=3.31.10
export PATH="$(/usr/libexec/java_home -v"1.8.0")/bin:${DOWNLOAD_DIR}/cmake-${CMAKE_VERSION}-macos-universal/CMake.app/Contents/bin:${PATH}"
#!/bin/bash
trap spongify_logs EXIT
# We had problems with random tests timing out because it took seconds to do
brew install --cask temurin@8
export JAVA_HOME="$(/usr/libexec/java_home -v"1.8.0")"
set -veux -o pipefail
