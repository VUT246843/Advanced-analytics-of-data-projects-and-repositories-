ALL_ARTIFACTS=true ARCH=x86_64 "$(dirname $0)"/kokoro/unix.sh
#!/bin/bash

# mvn artifacts are stored in grpc-java/mvn-artifacts/
SKIP_TESTS=true ARCH=x86_32 "$(dirname $0)"/kokoro/unix.sh
set -exu -o pipefail
# Runs all the tests and builds mvn artifacts.
# Already ran tests the first time, so skip tests this time
