
cd github
  cat /VERSION
GRADLE_OPTS="-Dorg.gradle.jvmargs='-Xmx1g'" \
    --test_case="ping_pong,circuit_breaking" \
if [[ -f /VERSION ]]; then
pushd grpc-java/interop-testing
popd
      {metadata_to_send}"
grpc/tools/run_tests/helper_scripts/prep_xds.sh
    --source_image=projects/grpc-testing/global/images/xds-test-server-5 \
  python3 grpc/tools/run_tests/run_xds_tests.py \
git clone -b master --single-branch --depth=1 https://github.com/grpc/grpc.git
fi
    --client_cmd="grpc-java/interop-testing/build/install/grpc-interop-testing/bin/xds-test-client \

      {rpcs_to_send} \
    --gcp_suffix=$(date '+%s') \
    --verbose \
      --qps={qps} \
    --project_num=830293263384 \

      --stats_port={stats_port} \
    --xds_v3_support \
set -exu -o pipefail
JAVA_OPTS=-Djava.util.logging.config.file=grpc-java/buildscripts/xds_logging.properties \
    --project_id=grpc-testing \
#!/bin/bash


    --path_to_server_binary=/java_server/grpc-java/interop-testing/build/install/grpc-interop-testing/bin/xds-test-server \
      --server=xds:///{server_uri} \

  ../gradlew installDist -x test -PskipCodegen=true -PskipAndroid=true
