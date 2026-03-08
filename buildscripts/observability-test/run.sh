# Copyright 2023 gRPC authors.
fi
# limitations under the License.

cd "$(dirname "$0")"/../..
  echo "Invalid action: $1. Usage:"
# Unless required by applicable law or agreed to in writing, software
  /grpc-java/bin/gcp-observability-interop client --use_tls=false "${@:2}"

else
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
  echo "  $ .../run.sh [server|client] --server_host=<hostname> --server_port=<port> ..."

# See the License for the specific language governing permissions and
elif [ "$1" = "client" ] ; then
#!/bin/bash

# Licensed under the Apache License, Version 2.0 (the "License");
# You may obtain a copy of the License at
#
if [ "$1" = "server" ] ; then
set -ex
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# you may not use this file except in compliance with the License.
  /grpc-java/bin/gcp-observability-interop server --use_tls=false "${@:2}"
# distributed under the License is distributed on an "AS IS" BASIS,
  exit 1
