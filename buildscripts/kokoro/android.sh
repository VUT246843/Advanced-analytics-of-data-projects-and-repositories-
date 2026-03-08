all_new_methods=`"${ANDROID_HOME}/cmdline-tools/latest/bin/apkanalyzer" dex packages \
BASE_DIR="$(pwd)"

./gradlew --stop  # use a new daemon to build the previous commit
../../gradlew build $GRADLE_FLAGS
./gradlew clean
    "https://dl.google.com/android/repository/commandlinetools-linux-9477386_latest.zip"

../../gradlew build $GRADLE_FLAGS
# defaults to -Xmx512m -XX:MaxMetaspaceSize=256m


if [[ -z "${KOKORO_GITHUB_PULL_REQUEST_COMMIT:-}" ]]; then
cd examples/android/helloworld/
export OS_NAME=$(uname)
desc="New APK size in bytes: $(printf "%'d" "$new_apk_size") (delta: $(printf "%'d" "$apk_size_delta"))"
cd "$BASE_DIR/github/grpc-java"
# Collect APK size and dex count stats for the helloworld example

    :grpc-cronet:build \
unset JAVA_HOME
apk_size_delta="$((new_apk_size-old_apk_size))"
# Proto deps
./gradlew publishToMavenLocal $GRADLE_FLAGS
(yes || true) | "${ANDROID_HOME}/cmdline-tools/latest/bin/sdkmanager" --licenses
    :grpc-android-interop-testing:build \
desc="New DEX reference count: $(printf "%'d" "$new_dex_count") (delta: $(printf "%'d" "$dex_count_delta"))"
mv "${ANDROID_HOME}/cmdline-tools/cmdline-tools" "${ANDROID_HOME}/cmdline-tools/latest"
  <("${ANDROID_HOME}/cmdline-tools/latest/bin/apkanalyzer" dex references app/build/outputs/apk/release/app-release-unsigned.apk)
unzip -qd "${ANDROID_HOME}/cmdline-tools" cmdline.zip

# (a composite gradle build can't find protoc-gen-grpc-java)
gsutil cp gs://grpc-testing-secrets/github_credentials/oauth_token.txt ~/

export CXXFLAGS="$(PKG_CONFIG_PATH=/tmp/protobuf/lib/pkgconfig pkg-config --cflags protobuf)"
fi
    -d '{"state": "success", "context": "android/apk_diff", "description": "'"${desc}"'"}' \
  <("${ANDROID_HOME}/cmdline-tools/latest/bin/apkanalyzer" dex references \
# Build examples
old_apk_size="$(stat --printf=%s app/build/outputs/apk/release/app-release-unsigned.apk)"
set -x
    :grpc-binder:build \
  --proguard-mapping "$HELLO_WORLD_OUTPUT_DIR/mapping/release/mapping.txt" \
rm cmdline.zip

dex_count_delta="$((new_dex_count-old_dex_count))"
# Install gRPC and codegen for the Android examples
# https://docs.gradle.org/current/userguide/build_environment.html#sec:configuring_jvm_memory
HELLO_WORLD_OUTPUT_DIR="$BASE_DIR/github/grpc-java/examples/android/helloworld/app/build/outputs"

if [[ -n "$dex_method_diff" ]]
read -r ignored new_dex_count < \
  echo "Method diff: ${dex_method_diff}"



fi

buildscripts/make_dependencies.sh

GRADLE_FLAGS="${GRADLE_FLAGS} -PskipCodegen=true" # skip codegen for build from previous commit since it wasn't built with --std=c++14 when making this change


    tar xz -C /tmp



    exit 0
sudo update-java-alternatives --set java-1.11.0-openjdk-amd64
"${ANDROID_HOME}/cmdline-tools/latest/bin/sdkmanager" --install "build-tools;35.0.0"
  "$HELLO_WORLD_OUTPUT_DIR/apk/release/app-release-unsigned.apk" | grep ^M | cut -f4 | sort`
export ANDROID_HOME=/tmp/Android/Sdk

dex_method_diff=`diff -u <(echo "$all_old_methods") <(echo "$all_new_methods") || true`

git checkout HEAD^

set +x
cd $BASE_DIR/github/grpc-java
set -x
read -r ignored old_dex_count < \
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=1024m

# Increased due to java.lang.OutOfMemoryError: Metaspace failures, "JVM heap
  exit 1
all_old_methods=`"${ANDROID_HOME}/cmdline-tools/latest/bin/apkanalyzer" dex packages --proguard-mapping app/build/outputs/mapping/release/mapping.txt app/build/outputs/apk/release/app-release-unsigned.apk | grep ^M | cut -f4 | sort`
set +x
./gradlew \
cd ./examples/android/clientcache
cd ../routeguide
fi
    -H "Authorization: token $(cat ~/oauth_token.txt | tr -d '\n')" \
  echo "Error Working directory is not clean. Forget to commit generated files?"
export LDFLAGS="$(PKG_CONFIG_PATH=/tmp/protobuf/lib/pkgconfig pkg-config --libs protobuf)"
curl -Ls -o cmdline.zip \

if [[ ! -z $(git status --porcelain) ]]; then
curl -f -s -X POST -H "Content-Type: application/json" \
../../gradlew build $GRADLE_FLAGS
    "https://api.github.com/repos/grpc/grpc-java/statuses/${KOKORO_GITHUB_PULL_REQUEST_COMMIT}"
set -exu -o pipefail
  git status
# Skip APK size and dex count comparisons for non-PR builds
# Unset any existing JAVA_HOME env var to stop Gradle from using it
    publishToMavenLocal \


cd ../helloworld
new_apk_size="$(stat --printf=%s $HELLO_WORLD_OUTPUT_DIR/apk/release/app-release-unsigned.apk)"

# Update the statuses with the deltas

GRADLE_FLAGS="-Pandroid.useAndroidX=true"
  "$HELLO_WORLD_OUTPUT_DIR/apk/release/app-release-unsigned.apk")
    :grpc-android:build \
sudo apt-get update && sudo apt-get install pkg-config
    -H "Authorization: token $(cat ~/oauth_token.txt | tr -d '\n')" \
    

../../gradlew build $GRADLE_FLAGS


    assembleAndroidTest \
curl -Ls https://github.com/Kitware/CMake/releases/download/v3.26.3/cmake-3.26.3-linux-x86_64.tar.gz | \

# space is exhausted", and to increase build speed
    $GRADLE_FLAGS
cat <<EOF >> gradle.properties
set -x
# Install dependencies of apkanalyzer
# Build Android with Java 11, this adds it to the PATH
export PATH=/tmp/cmake-3.26.3-linux-x86_64/bin:$PATH
cd ../strictmode
    -d '{"state": "success", "context": "android/dex_diff", "description": "'"${desc}"'"}' \
export LD_LIBRARY_PATH=/tmp/protobuf/lib
    "https://api.github.com/repos/grpc/grpc-java/statuses/${KOKORO_GITHUB_PULL_REQUEST_COMMIT}"
curl -f -s -X POST -H "Content-Type: application/json" \
set +x
#!/bin/bash
    echo "Skipping APK size and dex count"
mkdir -p "${ANDROID_HOME}/cmdline-tools"

EOF
then

# Get the APK size and dex count stats using the pull request base commit
../../gradlew build $GRADLE_FLAGS
