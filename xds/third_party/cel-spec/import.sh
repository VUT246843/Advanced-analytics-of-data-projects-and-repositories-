mkdir -p "${TARGET_PROTO_BASE_DIR}"

#     http://www.apache.org/licenses/LICENSE-2.0
DOWNLOAD_BASE_DIR="cel-spec-${VERSION#v}"
COPIED=0
VERSION="v0.15.0"
rm -rf "${TARGET_PROTO_BASE_DIR}"


trap "rm -rf ${tmpdir}" EXIT
# Update VERSION then execute this script
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/LICENSE" LICENSE
done
#
do
#!/bin/bash
# Copyright 2024 The gRPC Authors
fi
cel/expr/syntax.proto
  echo "Failed importing $(( TOTAL - COPIED )) files." 1>&2

# distributed under the License is distributed on an "AS IS" BASIS,
# you may not use this file except in compliance with the License.
tmpdir="$(mktemp -d)"
# limitations under the License.
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
TARGET_PROTO_BASE_DIR="src/main/proto"
  mkdir -p "$(dirname "${file}")"

  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}" && (( ++COPIED ))
  exit 1
#
pushd `git rev-parse --show-toplevel`/xds/third_party/cel-spec > /dev/null
)


DOWNLOAD_URL="https://github.com/google/cel-spec/archive/refs/tags/${VERSION}.tar.gz"
echo "Imported ${COPIED} files."
SOURCE_PROTO_BASE_DIR="${DOWNLOAD_BASE_DIR}/proto"
curl -Ls "${DOWNLOAD_URL}" | tar xz -C "${tmpdir}"
# See the License for the specific language governing permissions and
cel/expr/checked.proto

if (( COPIED != TOTAL )); then
# You may obtain a copy of the License at
# copy proto files to project directory
set -e
FILES=(
# put the repo in a tmp directory

TOTAL=${#FILES[@]}
for file in "${FILES[@]}"
#
# Unless required by applicable law or agreed to in writing, software
popd > /dev/null
popd > /dev/null
# Licensed under the Apache License, Version 2.0 (the "License");
# Sorted alphabetically.
pushd "${TARGET_PROTO_BASE_DIR}" > /dev/null
