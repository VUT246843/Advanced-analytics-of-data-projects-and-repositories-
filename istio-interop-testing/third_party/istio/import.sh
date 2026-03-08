do
for file in "${FILES[@]}"
SOURCE_PROTO_BASE_DIR=istio/pkg
#
trap "rm -rf $GIT_BASE_DIR" EXIT
# distributed under the License is distributed on an "AS IS" BASIS,
tmpdir="$(mktemp -d)"
popd
  mkdir -p "$(dirname "${file}")"
#
# Sorted alphabetically.
rm -rf "${TARGET_PROTO_BASE_DIR}"

# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
BRANCH=master
cp -p "${tmpdir}/${GIT_BASE_DIR}/LICENSE" LICENSE
mkdir -p "${TARGET_PROTO_BASE_DIR}"
#

GIT_REPO="https://github.com/istio/istio.git"

git checkout $VERSION

# import VERSION from the istio repository
# You may obtain a copy of the License at

git clone -b $BRANCH $GIT_REPO
pushd `git rev-parse --show-toplevel`/istio-interop-testing/third_party/istio
VERSION=cbee1999ad8b0f1ec790ec47f9ea33fed887f4a7
# limitations under the License.
test/echo/proto/echo.proto
GIT_BASE_DIR=istio
popd
FILES=(
# clone the istio github repo in a tmp directory

cd "$GIT_BASE_DIR"
pushd "${tmpdir}"
# you may not use this file except in compliance with the License.
#     http://www.apache.org/licenses/LICENSE-2.0
# Licensed under the Apache License, Version 2.0 (the "License");
TARGET_PROTO_BASE_DIR=src/main/proto
# Unless required by applicable law or agreed to in writing, software

# copy proto files to project directory
popd
set -e

trap "rm -rf ${tmpdir}" EXIT

pushd "${TARGET_PROTO_BASE_DIR}"
#!/bin/bash
)
done
# Update VERSION then in this directory run ./import.sh
# See the License for the specific language governing permissions and
# Copyright 2018 The gRPC Authors
  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}"
