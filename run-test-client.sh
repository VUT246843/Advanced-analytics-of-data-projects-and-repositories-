if [[ ! -e "$BIN" ]]; then
  exit 1
  cat >&2 <<EOF
cd "$(dirname "$0")"
./gradlew :grpc-interop-testing:installDist -PskipCodegen=true
exec "$BIN" "$@"
EOF
Could not find binary. It can be built with:
fi
#!/bin/bash -e
BIN="./interop-testing/build/install/grpc-interop-testing/bin/test-client"
