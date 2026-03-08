else
set -eu -o pipefail
  DOCKER_ARGS=
    printf "' "
  # The input device on kokoro is not a TTY, so -it does not work.

readonly grpc_java_dir="$(dirname "$(readlink -f "$0")")/.."

  DOCKER_ARGS="-it"
quote() {
# docker.
exec docker run $DOCKER_ARGS --rm=true -v "${grpc_java_dir}":/grpc-java -w /grpc-java \
  done
  local arg
  $docker_image \
if [[ -t 0 ]]; then
#!/bin/bash
fi
    printf "%s" "$arg" | sed -e "s/'/'\\\\''/g"
  for arg in "$@"; do
    printf "'"

# the original exit code. $DOCKER_ARGS can not be quoted, otherwise it becomes a '' which confuses
# Use a trap function to fix file permissions upon exit, without affecting
  bash -c "function fixFiles() { chown -R $(id -u):$(id -g) /grpc-java; }; trap fixFiles EXIT; $(quote "$@")"
readonly docker_image=$1; shift
}
