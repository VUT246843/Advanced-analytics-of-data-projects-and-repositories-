
# you may not use this file except in compliance with the License.
DOWNLOAD_BASE_DIR="googleapis-${VERSION}"
# Licensed under the Apache License, Version 2.0 (the "License");
#
# You may obtain a copy of the License at
# Unless required by applicable law or agreed to in writing, software
VERSION=114a745b2841a044e98cdbb19358ed29fcf4a5f1
# Update VERSION then execute this script
# copy proto files to project directory
  mkdir -p "$(dirname "${file}")"
TARGET_PROTO_BASE_DIR=src/main/proto
curl -Ls "${DOWNLOAD_URL}" | tar xz -C "${tmpdir}"

DOWNLOAD_URL="https://github.com/googleapis/googleapis/archive/${VERSION}.tar.gz"
# Copyright 2020 The gRPC Authors
google/api/expr/v1alpha1/checked.proto
FILES=(
do

popd
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# Sorted alphabetically.
SOURCE_PROTO_BASE_DIR="${DOWNLOAD_BASE_DIR}"

rm -rf "${TARGET_PROTO_BASE_DIR}"
for file in "${FILES[@]}"
#!/bin/bash
# See the License for the specific language governing permissions and
set -e

cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/LICENSE" LICENSE
google/api/expr/v1alpha1/syntax.proto


pushd `git rev-parse --show-toplevel`/xds/third_party/googleapis
  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}"
tmpdir="$(mktemp -d)"
trap "rm -rf ${tmpdir}" EXIT
# put the repo in a tmp directory
)

done
#
mkdir -p "${TARGET_PROTO_BASE_DIR}"
pushd "${TARGET_PROTO_BASE_DIR}"
# limitations under the License.
popd
#     http://www.apache.org/licenses/LICENSE-2.0
#
