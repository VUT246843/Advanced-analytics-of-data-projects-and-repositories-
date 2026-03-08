xds/type/matcher/v3/http_inputs.proto

# copy proto files to project directory

xds/annotations/v3/sensitive.proto
# Update VERSION then execute this script
# See the License for the specific language governing permissions and
pushd "${TARGET_PROTO_BASE_DIR}"
DOWNLOAD_BASE_DIR="xds-${VERSION}"
# Copyright 2018 The gRPC Authors
xds/core/v3/collection_entry.proto
#
xds/annotations/v3/versioning.proto
# import VERSION from one of the google internal CLs
udpa/annotations/sensitive.proto
udpa/annotations/security.proto

SOURCE_PROTO_BASE_DIR="${DOWNLOAD_BASE_DIR}"
xds/core/v3/cidr.proto
xds/type/v3/typed_struct.proto
xds/annotations/v3/security.proto
# Sorted alphabetically.
pushd `git rev-parse --show-toplevel`/xds/third_party/xds
curl -Ls "${DOWNLOAD_URL}" | tar xz -C "${tmpdir}"
xds/core/v3/authority.proto
# put the repo in a tmp directory
xds/core/v3/resource_name.proto
tmpdir="$(mktemp -d)"
do
mkdir -p "${TARGET_PROTO_BASE_DIR}"
#!/bin/bash
# distributed under the License is distributed on an "AS IS" BASIS,
xds/annotations/v3/security.proto

xds/service/orca/v3/orca.proto
# Licensed under the Apache License, Version 2.0 (the "License");

)

xds/annotations/v3/migrate.proto
set -e
#
xds/type/v3/cel.proto

udpa/annotations/migrate.proto
udpa/type/v1/typed_struct.proto
  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}"
xds/core/v3/extension.proto
for file in "${FILES[@]}"
done
rm -rf "${TARGET_PROTO_BASE_DIR}"
xds/type/matcher/v3/regex.proto
# limitations under the License.
# Unless required by applicable law or agreed to in writing, software
# you may not use this file except in compliance with the License.
xds/core/v3/context_params.proto
xds/type/matcher/v3/string.proto
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/LICENSE" LICENSE
popd
FILES=(
#
  mkdir -p "$(dirname "${file}")"
#     http://www.apache.org/licenses/LICENSE-2.0
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
xds/annotations/v3/status.proto
xds/core/v3/resource_locator.proto
# You may obtain a copy of the License at
VERSION=2ac532fd44436293585084f8d94c6bdb17835af0
xds/data/orca/v3/orca_load_report.proto
udpa/annotations/versioning.proto
xds/type/matcher/v3/matcher.proto
TARGET_PROTO_BASE_DIR=src/main/proto
xds/type/matcher/v3/cel.proto
DOWNLOAD_URL="https://github.com/cncf/xds/archive/${VERSION}.tar.gz"

popd
udpa/annotations/security.proto
udpa/annotations/status.proto
trap "rm -rf ${tmpdir}" EXIT
