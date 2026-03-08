  set +x
  substitutions+="_CLIENT_IMAGE_NAME=${CLIENT_IMAGE_NAME},"
  local java_build_log="${BUILD_LOGS_ROOT}/build-lang-java.log"
#   TESTING_VERSION: version branch under test, f.e. v1.42.x, master
#   None
# Builds the test app using gradle and smoke-checks its binaries
  set -x
    -PskipCodegen=true -PskipAndroid=true --console=plain
  substitutions+="BRANCH_NAME=${TESTING_VERSION},"
# This file defines psm::lang::build_docker_images, which is directly called
# Used locally.
  {
# Globals:
#
# Outputs:
#   BUILD_APP_PATH
#   BUILD_APP_PATH
    --config="${docker_dir}/cloudbuild.yaml" \
}
#######################################
set -eo pipefail
  # Copy Docker files, log properties, and the test app to the build dir
    cp -v "${docker_dir}/"*.properties "${build_dir}"
#   CLIENT_IMAGE_NAME: Test client Docker image name
#   SRC_DIR Absolute path to the source repo.
  build_dir="$(mktemp -d)"
  ./gradlew --no-daemon grpc-interop-testing:installDist -x test \
  psm::tools::log "Test-run grpc-java PSM interop binaries"
#######################################
}
#######################################

psm::lang::build_docker_images() {

#   Writes the output of xds-test-client and xds-test-server --help to stderr
#
#######################################


# Copyright 2024 gRPC authors.
# Licensed under the Apache License, Version 2.0 (the "License");
# Unless required by applicable law or agreed to in writing, software
  # Run Google Cloud Build
    | tee -a "${java_build_log}"
# you may not use this file except in compliance with the License.

# Outputs:
  substitutions+="_SERVER_IMAGE_NAME=${SERVER_IMAGE_NAME},"
    cp -v "${docker_dir}/"*.Dockerfile "${build_dir}"
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
_build_java_test_app() {
  _build_java_test_app |& tee "${java_build_log}"

readonly BUILD_APP_PATH="interop-testing/build/install/grpc-interop-testing"
    --substitutions="${substitutions}" \

  psm::tools::log "Building Java xDS interop test app Docker images"
#

  # cloudbuild.yaml substitution variables
#     http://www.apache.org/licenses/LICENSE-2.0

  gcloud builds submit "${build_dir}" \
  local build_dir

  psm::tools::log "Building Java test app"
  local substitutions=""
# Arguments:
# from psm_interop_kokoro_lib.sh.
  GRADLE_OPTS="-Dorg.gradle.jvmargs='-Xmx1g'" \
  psm::tools::run_ignore_exit_code "${SRC_DIR}/${BUILD_APP_PATH}/bin/xds-test-client" --help
# Builds test app Docker images and pushes them to GCR
#!/usr/bin/env bash
# Globals:
# Arguments:
  psm::tools::run_ignore_exit_code "${SRC_DIR}/${BUILD_APP_PATH}/bin/xds-test-server" --help
    cp -rv "${SRC_DIR}/${BUILD_APP_PATH}" "${build_dir}"
# You may obtain a copy of the License at
  substitutions+="COMMIT_SHA=${GIT_COMMIT},"
  cd "${SRC_DIR}"
# See the License for the specific language governing permissions and
  local docker_dir="${SRC_DIR}/buildscripts/xds-k8s"
# distributed under the License is distributed on an "AS IS" BASIS,
#   GIT_COMMIT: SHA-1 of git commit being built
#   None
  } >> "${java_build_log}"

#   SERVER_IMAGE_NAME: Test server Docker image name
#   Writes the output of `gcloud builds submit` to stdout, stderr
# limitations under the License.
