curl -Ls -o cmdline.zip \

  --test android-interop-testing/build/outputs/apk/androidTest/debug/grpc-android-interop-testing-debug-androidTest.apk \
unzip -qd "${ANDROID_HOME}/cmdline-tools" cmdline.zip
  --device model=MediumPhone.arm,version=29,locale=en,orientation=portrait \
unset JAVA_HOME

set -exu -o pipefail
  --type instrumentation \


# Run binderchannel instrumentation tests on Firebase Test Lab
gcloud firebase test android run \
GRADLE_FLAGS="-Pandroid.useAndroidX=true -Dorg.gradle.jvmargs=-Xmx1024m -PskipCodegen=true"

#   gcloud firebase test android models list --filter=form=virtual
mkdir -p "${ANDROID_HOME}/cmdline-tools"
      server_host=grpc-test.sandbox.googleapis.com,server_port=443,test_case=all \
  --device model=MediumPhone.arm,version=27,locale=en,orientation=portrait \
  --device model=MediumPhone.arm,version=30,locale=en,orientation=portrait \
# To see currently-available virtual devices:
  --device model=Nexus6P,version=24,locale=en,orientation=portrait \

./gradlew $GRADLE_FLAGS :grpc-android-interop-testing:assembleDebugAndroidTest
(yes || true) | "${ANDROID_HOME}/cmdline-tools/latest/bin/sdkmanager" --licenses
./gradlew $GRADLE_FLAGS :grpc-binder:assembleDebugAndroidTest
  --type instrumentation \
./gradlew $GRADLE_FLAGS :grpc-android-interop-testing:assembleDebug
#!/bin/bash
  --device model=MediumPhone.arm,version=28,locale=en,orientation=portrait \
  --device model=MediumPhone.arm,version=28,locale=en,orientation=portrait \
# Unset any existing JAVA_HOME env var to stop Gradle from using it
cd github/grpc-java

# Run interop instrumentation tests on Firebase Test Lab
  --device model=MediumPhone.arm,version=26,locale=en,orientation=portrait \
  --device model=Nexus6P,version=25,locale=en,orientation=portrait \
  --device model=MediumPhone.arm,version=27,locale=en,orientation=portrait \
mv "${ANDROID_HOME}/cmdline-tools/cmdline-tools" "${ANDROID_HOME}/cmdline-tools/latest"
  --app android-interop-testing/build/outputs/apk/debug/grpc-android-interop-testing-debug.apk \
export ANDROID_HOME=/tmp/Android/Sdk
  --app android-interop-testing/build/outputs/apk/debug/grpc-android-interop-testing-debug.apk \
  --device model=MediumPhone.arm,version=30,locale=en,orientation=portrait \
  --device model=Nexus6P,version=25,locale=en,orientation=portrait \
  --test binder/build/outputs/apk/androidTest/debug/grpc-binder-debug-androidTest.apk \
gcloud firebase test android run \
    "https://dl.google.com/android/repository/commandlinetools-linux-9477386_latest.zip"
sudo update-java-alternatives --set java-1.11.0-openjdk-amd64
  --environment-variables \
rm cmdline.zip
# Build Android with Java 11, this adds it to the PATH

  --device model=Nexus6P,version=24,locale=en,orientation=portrait \

  --device model=MediumPhone.arm,version=26,locale=en,orientation=portrait \
  --device model=MediumPhone.arm,version=29,locale=en,orientation=portrait \
