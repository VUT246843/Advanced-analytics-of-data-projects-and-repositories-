
readonly GRPC_JAVA_DIR=$(cd $(dirname $0)/../.. && pwd)
fi

#!/bin/bash
# A place holder at the moment

set -veux -o pipefail
  cat /VERSION
if [[ -f /VERSION ]]; then
