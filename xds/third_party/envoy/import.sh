for file in "${FILES[@]}"
envoy/extensions/load_balancing_policies/pick_first/v3/pick_first.proto
tmpdir="$(mktemp -d)"
envoy/config/core/v3/event_service_config.proto
# distributed under the License is distributed on an "AS IS" BASIS,
#

envoy/type/matcher/v3/http_inputs.proto
# You may obtain a copy of the License at
set -e
envoy/config/core/v3/cel.proto

envoy/extensions/filters/http/router/v3/router.proto
VERSION=a0b3df32ba54c92a08d3636a9a36013cb920e471
envoy/extensions/load_balancing_policies/client_side_weighted_round_robin/v3/client_side_weighted_round_robin.proto
# Unless required by applicable law or agreed to in writing, software
envoy/type/matcher/v3/struct.proto
envoy/config/listener/v3/listener_components.proto
envoy/type/matcher/v3/filter_state.proto
envoy/extensions/load_balancing_policies/common/v3/common.proto

envoy/config/endpoint/v3/endpoint.proto
do
envoy/config/core/v3/grpc_service.proto
  echo "Failed importing $(( TOTAL - COPIED )) files." 1>&2
envoy/extensions/transport_sockets/tls/v3/secret.proto
DOWNLOAD_BASE_DIR="envoy-${VERSION}"
# limitations under the License.
envoy/config/cluster/v3/outlier_detection.proto
envoy/config/core/v3/udp_socket_config.proto
envoy/type/http/v3/path_transformation.proto
pushd "$(git rev-parse --show-toplevel)/xds/third_party/envoy" > /dev/null
envoy/extensions/filters/http/composite/v3/composite.proto
TARGET_PROTO_BASE_DIR=src/main/proto
envoy/config/trace/v3/dynamic_ot.proto

envoy/config/route/v3/route.proto
envoy/config/cluster/v3/filter.proto
envoy/config/trace/v3/service.proto
envoy/extensions/clusters/aggregate/v3/cluster.proto
# Copyright 2018 The gRPC Authors
envoy/extensions/load_balancing_policies/least_request/v3/least_request.proto
envoy/type/v3/semantic_version.proto
envoy/type/matcher/v3/number.proto
envoy/config/trace/v3/http_tracer.proto
envoy/config/core/v3/backoff.proto

envoy/type/tracing/v3/custom_tag.proto
envoy/config/core/v3/http_service.proto
envoy/service/rate_limit_quota/v3/rlqs.proto
envoy/config/route/v3/route_components.proto
envoy/extensions/transport_sockets/tls/v3/tls.proto
#     http://www.apache.org/licenses/LICENSE-2.0
#
envoy/admin/v3/config_dump.proto
envoy/config/core/v3/address.proto
envoy/extensions/grpc_service/channel_credentials/xds/v3/xds_credentials.proto
envoy/extensions/transport_sockets/tls/v3/common.proto
envoy/config/core/v3/proxy_protocol.proto
envoy/type/matcher/v3/regex.proto
envoy/extensions/grpc_service/channel_credentials/google_default/v3/google_default_credentials.proto
envoy/config/core/v3/socket_cmsg_headers.proto
envoy/service/discovery/v3/discovery.proto
envoy/config/cluster/v3/cluster.proto
envoy/config/trace/v3/datadog.proto
envoy/config/core/v3/socket_option.proto
envoy/config/listener/v3/api_listener.proto
# shellcheck disable=SC2064
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/NOTICE" NOTICE
envoy/type/v3/ratelimit_strategy.proto
envoy/config/trace/v3/zipkin.proto
# See the License for the specific language governing permissions and
echo "Using tmp dir: ${tmpdir}"
envoy/type/matcher/v3/string.proto
envoy/config/listener/v3/quic_config.proto
# Licensed under the Apache License, Version 2.0 (the "License");
envoy/extensions/transport_sockets/http_11_proxy/v3/upstream_http_11_connect.proto
envoy/config/trace/v3/lightstep.proto
envoy/type/matcher/v3/metadata.proto

envoy/config/core/v3/extension.proto
envoy/extensions/filters/http/rbac/v3/rbac.proto
popd > /dev/null
envoy/config/bootstrap/v3/bootstrap.proto
  mkdir -p "$(dirname "${file}")"
envoy/type/v3/percent.proto
FILES=(
envoy/extensions/load_balancing_policies/wrr_locality/v3/wrr_locality.proto
rm -rf "${TARGET_PROTO_BASE_DIR}"
envoy/extensions/filters/http/rate_limit_quota/v3/rate_limit_quota.proto
envoy/extensions/filters/http/gcp_authn/v3/gcp_authn.proto
envoy/type/matcher/v3/value.proto
# Sorted alphabetically.
envoy/extensions/grpc_service/call_credentials/access_token/v3/access_token_credentials.proto
envoy/admin/v3/config_dump_shared.proto
# Intentionally expand at the execution time rather than when signalled.
pushd "${TARGET_PROTO_BASE_DIR}" > /dev/null
envoy/type/matcher/v3/path.proto
envoy/config/cluster/v3/circuit_breaker.proto
mkdir -p "${TARGET_PROTO_BASE_DIR}"

envoy/extensions/filters/network/http_connection_manager/v3/http_connection_manager.proto

envoy/service/status/v3/csds.proto
envoy/config/endpoint/v3/load_report.proto
envoy/type/v3/token_bucket.proto
envoy/config/overload/v3/overload.proto
envoy/service/load_stats/v3/lrs.proto

envoy/config/trace/v3/opentelemetry.proto
#!/bin/bash
envoy/annotations/deprecation.proto
envoy/config/common/mutation_rules/v3/mutation_rules.proto
envoy/type/v3/http.proto

done
#
envoy/extensions/grpc_service/channel_credentials/insecure/v3/insecure_credentials.proto
trap "rm -rf ${tmpdir}" EXIT
envoy/config/core/v3/base.proto
# you may not use this file except in compliance with the License.
curl -Ls "${DOWNLOAD_URL}" | tar xz -C "${tmpdir}"
envoy/type/matcher/v3/node.proto
# copy proto files to project directory
envoy/extensions/grpc_service/channel_credentials/tls/v3/tls_credentials.proto
envoy/config/core/v3/http_uri.proto
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
envoy/config/listener/v3/udp_listener_config.proto
COPIED=0
envoy/config/core/v3/substitution_format_string.proto
fi
if (( COPIED != TOTAL )); then
envoy/type/v3/range.proto
envoy/config/route/v3/scoped_route.proto
envoy/service/auth/v3/external_auth.proto
envoy/extensions/load_balancing_policies/ring_hash/v3/ring_hash.proto
envoy/extensions/filters/http/fault/v3/fault.proto
envoy/type/metadata/v3/metadata.proto
envoy/config/core/v3/config_source.proto
envoy/config/listener/v3/listener.proto
)
envoy/service/auth/v3/attribute_context.proto
envoy/type/matcher/v3/address.proto
envoy/type/v3/ratelimit_unit.proto
envoy/config/core/v3/protocol.proto
envoy/config/common/matcher/v3/matcher.proto
envoy/extensions/grpc_service/channel_credentials/local/v3/local_credentials.proto
  exit 1
SOURCE_PROTO_BASE_DIR="${DOWNLOAD_BASE_DIR}/api"
envoy/extensions/filters/http/ext_authz/v3/ext_authz.proto
# import VERSION from the google internal go/envoy-import-status
  cp -p "${tmpdir}/${SOURCE_PROTO_BASE_DIR}/${file}" "${file}" && (( ++COPIED ))
envoy/config/endpoint/v3/endpoint_components.proto
envoy/config/metrics/v3/stats.proto
envoy/config/accesslog/v3/accesslog.proto
cp -p "${tmpdir}/${DOWNLOAD_BASE_DIR}/LICENSE" LICENSE
envoy/data/accesslog/v3/accesslog.proto
envoy/extensions/filters/common/fault/v3/fault.proto
# Update VERSION then execute this script
DOWNLOAD_URL="https://github.com/envoyproxy/envoy/archive/${VERSION}.tar.gz"
envoy/extensions/load_balancing_policies/round_robin/v3/round_robin.proto
# put the repo in a tmp directory
envoy/type/v3/http_status.proto
envoy/extensions/transport_sockets/tls/v3/cert.proto
envoy/extensions/common/matching/v3/extension_matcher.proto
popd > /dev/null
envoy/config/core/v3/resolver.proto
echo "Imported ${COPIED} files."

envoy/config/rbac/v3/rbac.proto
envoy/service/discovery/v3/ads.proto
TOTAL=${#FILES[@]}
envoy/config/core/v3/health_check.proto
