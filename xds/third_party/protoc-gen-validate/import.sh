# Copyright 2018 The gRPC Authors
#
done
popd
DOWNLOAD_BASE_DIR="protoc-gen-validate-${VERSION}"
# Update VERSION then execute this script
for file in "${FILES[@]}"
  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}"
#
pushd "${TARGET_PROTO_BASE_DIR}"
FILES=(
trap "rm -rf ${tmpdir}" EXIT
set -e
mkdir -p "${TARGET_PROTO_BASE_DIR}"
TARGET_PROTO_BASE_DIR=src/main/proto

#
# put the repo in a tmp directory
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/NOTICE" NOTICE
do
# You may obtain a copy of the License at
# import VERSION from one of the google internal CLs
# you may not use this file except in compliance with the License.
DOWNLOAD_URL="https://github.com/envoyproxy/protoc-gen-validate/archive/${VERSION}.tar.gz"
curl -Ls "${DOWNLOAD_URL}" | tar xz -C "${tmpdir}"
pushd `git rev-parse --show-toplevel`/xds/third_party/protoc-gen-validate
)
# Licensed under the Apache License, Version 2.0 (the "License");
#     http://www.apache.org/licenses/LICENSE-2.0
#!/bin/bash
tmpdir="$(mktemp -d)"

# limitations under the License.
# distributed under the License is distributed on an "AS IS" BASIS,

SOURCE_PROTO_BASE_DIR="${DOWNLOAD_BASE_DIR}"
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/LICENSE" LICENSE
# Unless required by applicable law or agreed to in writing, software
VERSION=dfcdc5ea103dda467963fb7079e4df28debcfd28
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  mkdir -p "$(dirname "${file}")"
validate/validate.proto



# Sorted alphabetically.
# See the License for the specific language governing permissions and
rm -rf "${TARGET_PROTO_BASE_DIR}"
# copy proto files to project directory

popd
