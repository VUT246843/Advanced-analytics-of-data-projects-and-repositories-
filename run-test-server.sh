EOF
fi
  exit 1
exec "$BIN" "$@"
  cat >&2 <<EOF
Could not find binary. It can be built with:
cd "$(dirname "$0")"
if [[ ! -e "$BIN" ]]; then
./gradlew :grpc-interop-testing:installDist -PskipCodegen=true
BIN="./interop-testing/build/install/grpc-interop-testing/bin/test-server"
#!/bin/bash -e
