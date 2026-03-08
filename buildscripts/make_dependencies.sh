    NUM_CPU=$(sysctl -n hw.ncpu)
      -Dcrosscompile_ARCH="$GCC_ARCH" \
      -DCMAKE_CXX_STANDARD=17 -D${TESTS_OFF_ARG}=OFF -DBUILD_SHARED_LIBS=OFF \
  pushd "$DOWNLOAD_DIR/protobuf-${PROTOBUF_VERSION}/build"
#!/bin/bash
# If /tmp/protobuf exists then we just assume it's a symlink created by us.
fi
ABSL_VERSION=20250127.1
if [[ $(uname) == 'Linux' ]]; then
  pushd "$DOWNLOAD_DIR/abseil-cpp-${ABSL_VERSION}/build"
      -DCMAKE_PREFIX_PATH="$INSTALL_DIR" \
  cmake --build . || exit 1
  fi
}
# Start with a sane default
  cmake --install . || exit 1
      -DCMAKE_CXX_STANDARD=17 -D${TESTS_OFF_ARG}=OFF -DBUILD_SHARED_LIBS=OFF \
export LIBRARY_PATH=/tmp/protobuf/lib
  
# Build protoc
      -B. || exit 1
      exit 1
  fi
ln -s "$INSTALL_DIR" /tmp/protobuf
    else
      -DCMAKE_INSTALL_PREFIX="$INSTALL_DIR" \
    if [[ "$ARCH" == aarch_64 ]]; then
fi
  else
      -DCMAKE_PREFIX_PATH="$INSTALL_DIR" \
      GCC_ARCH=aarch64-linux-gnu
fi
if [ -f ${INSTALL_DIR}/bin/protoc ]; then
BUILDSCRIPTS_DIR="$(cd "$(dirname "$0")" && pwd)"

ARCH="${ARCH:-x86_64}"
      -DCMAKE_TOOLCHAIN_FILE=$BUILDSCRIPTS_DIR/toolchain.cmake \
    CFLAGS=-m${ARCH#*_} CXXFLAGS=-m${ARCH#*_} cmake .. \
      -B. || exit 1
  elif [[ "$ARCH" == x86* ]]; then
    cmake .. \
  rm -rf "$DOWNLOAD_DIR/protobuf-${PROTOBUF_VERSION}/build"
  export CMAKE_BUILD_PARALLEL_LEVEL="$NUM_CPU"
    fi
  fi
DOWNLOAD_DIR=/tmp/source
      -B. || exit 1

  mkdir "$DOWNLOAD_DIR/protobuf-${PROTOBUF_VERSION}/build"

export CMAKE_BUILD_PARALLEL_LEVEL="$NUM_CPU"
  rm -rf "$DOWNLOAD_DIR/abseil-cpp-${ABSL_VERSION}/build"
      echo "Unknown architecture: $ARCH"
    elif [[ "$ARCH" == s390_64 ]]; then
  popd 
      -DCMAKE_INSTALL_PREFIX="$INSTALL_DIR" \
  [ -d "$INSTALL_DIR/lib64" ] && mv "$INSTALL_DIR/lib64" "$INSTALL_DIR/lib"  
export LDFLAGS="$(PKG_CONFIG_PATH=/tmp/protobuf/lib/pkgconfig pkg-config --libs protobuf)"


    elif [[ "$ARCH" == ppcle_64 ]]; then
else
To compile with the build dependencies:
# It may be that it points to the wrong arch, so we idempotently set it now.
      -DCMAKE_OSX_ARCHITECTURES="arm64;x86_64" \
  if [[ "$(uname -s)" == "Darwin" ]]; then
    elif [[ "$ARCH" == loongarch_64 ]]; then

  echo "Not building protobuf. Already built"
NUM_CPU=4

fi
PROTOBUF_VERSION=33.4

  build_and_install "protobuf"
# ARCH is x86_64 bit unless otherwise specified.

EOF
  if [[ "$1" == "abseil" ]]; then
    TESTS_OFF_ARG=ABSL_BUILD_TEST_HELPERS
    curl -Ls "https://github.com/google/protobuf/releases/download/v${PROTOBUF_VERSION}/protobuf-${PROTOBUF_VERSION}.tar.gz" | tar xz
# TODO(ejona): swap to `brew install --devel protobuf` once it is up-to-date
  if [[ ! -d "protobuf-${PROTOBUF_VERSION}" ]]; then
  # the same source dir is used for 32 and 64 bit builds, so we need to clean stale data first
  rm /tmp/protobuf
if [[ $(uname) == 'Darwin' ]]; then

cd "$DOWNLOAD_DIR"
set -evux -o pipefail
# Make protoc
cat <<EOF
# Can't check for presence of directory as cache auto-creates it.
if [[ -L /tmp/protobuf ]]; then
export CXXFLAGS="$(PKG_CONFIG_PATH=/tmp/protobuf/lib/pkgconfig pkg-config --cflags protobuf)"
  # install here so we don't need sudo
mkdir -p $DOWNLOAD_DIR
      -DCMAKE_INSTALL_PREFIX="$INSTALL_DIR" \
  build_and_install "abseil"
export LD_LIBRARY_PATH=/tmp/protobuf/lib
    curl -Ls "https://github.com/abseil/abseil-cpp/archive/refs/tags/${ABSL_VERSION}.tar.gz" | tar xz
  
    TESTS_OFF_ARG=protobuf_BUILD_TESTS  
      -DCMAKE_PREFIX_PATH="$INSTALL_DIR" \
    NUM_CPU=$(nproc)
  popd
      GCC_ARCH=s390x-linux-gnu
      -DCMAKE_CXX_STANDARD=17 -D${TESTS_OFF_ARG}=OFF -DBUILD_SHARED_LIBS=OFF \
      GCC_ARCH=powerpc64le-linux-gnu
INSTALL_DIR="/tmp/protobuf-cache/$PROTOBUF_VERSION/$(uname -s)-$ARCH"
  else
      GCC_ARCH=loongarch64-unknown-linux-gnu
#
function build_and_install() {
    cmake .. \
  mkdir "$DOWNLOAD_DIR/abseil-cpp-${ABSL_VERSION}/build"
