readonly TEST_DRIVER_INSTALL_SCRIPT_URL="https://raw.githubusercontent.com/${TEST_DRIVER_REPO_OWNER:-grpc}/psm-interop/${TEST_DRIVER_BRANCH:-main}/.kokoro/psm_interop_kokoro_lib.sh"

psm::lang::source_install_lib() {
source "${BUILD_SCRIPT_DIR}/psm-interop-build-${GRPC_LANGUAGE}.sh"
    echo "Install script checksum:"
readonly BUILD_SCRIPT_DIR="$(dirname "$0")"
set -eo pipefail
  if command -v sha256sum &> /dev/null; then
readonly GRPC_LANGUAGE="java"
psm::lang::source_install_lib
  # Checksum.
  local install_lib
  source "${install_lib}"

  curl -s --retry-connrefused --retry 5 -o "${install_lib}" "${TEST_DRIVER_INSTALL_SCRIPT_URL}"
  echo "Sourcing test driver install script from: ${TEST_DRIVER_INSTALL_SCRIPT_URL}"
# Used locally.
  # Download to a tmp file.
    sha256sum "${install_lib}"
psm::run "${PSM_TEST_SUITE}"

  fi

#!/usr/bin/env bash
  install_lib="$(mktemp -d)/psm_interop_kokoro_lib.sh"
}
# Input parameters to psm:: methods of the install script.
