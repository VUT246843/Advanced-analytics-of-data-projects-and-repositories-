    --detach-sign -a {} \;

fi
LOCAL_OTHER_ARTIFACTS="$KOKORO_GFILE_DIR"/github/grpc-java/artifacts/
# platform independent artifacts, from linux job:
fi
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-linux-x86_32.exe' | wc -l)" != '0' ]]
# The output from all the jobs are coalesced into a single dir
    -not -name "maven-metadata.xml*" -not -name "*.sha*" -not -name "*.md5" -exec \
find "$KOKORO_GFILE_DIR"
    bash -c 'cat ~/java_signing/passphrase | gpg --batch --passphrase-fd 0 --detach-sign -a {}' \;
if [[ -f /VERSION ]]; then




docker tag "$EXAMPLE_HOSTNAME_ID" "grpc/java-example-hostname:${VERSION}"
set -veux -o pipefail
  find "$LOCAL_MVN_ARTIFACTS" -type f \
# copy all x86 artifacts to aarch until native artifacts are built
  docker tag "$EXAMPLE_HOSTNAME_ID" grpc/java-example-hostname:latest
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-windows-x86_32.exe' | wc -l)" != '0' ]]
mkdir -p ~/.config/
gsutil cat gs://grpc-testing-secrets/dockerhub_credentials/grpcpackages.password \

# binder artifact from linux job:
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-osx-x86_64.exe' | wc -l)" != '0' ]]
# for linux s390x platform
# for linux ppc64le platform
# from linux job:

    gpg --batch --passphrase-file ~/java_signing/passphrase --pinentry-mode loopback \
  | docker login --username grpcpackages --password-stdin

fi
# This is the version found on kokoro.
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-linux-x86_64.exe' | wc -l)" != '0' ]]
# This is the version found on corp workstations. Maybe kokoro will be updated to gpg2 some day.

echo "Verifying that all artifacts are here..."
gsutil cp -r gs://grpc-testing-secrets/java_signing/ ~/
find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-osx-x86_64.exe*' -exec bash -c 'cp "${0}" "${0/x86/aarch}"' {} \;
gpg --version

# from macos job:
  cat /VERSION
# cronet artifact from linux job:
#!/bin/bash





    -not -name "maven-metadata.xml*" -not -name "*.sha*" -not -name "*.md5" -exec \
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-linux-ppcle_64.exe' | wc -l)" != '0' ]]
  # This command was tested on 2.2.2
  find "$LOCAL_MVN_ARTIFACTS" -type f \

"$GRPC_JAVA_DIR"/buildscripts/sonatype-upload.sh "$STAGING_REPO" "$LOCAL_MVN_ARTIFACTS"
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'grpc-cronet-*.aar' | wc -l)" != '0' ]]
gsutil cp gs://grpc-testing-secrets/sonatype_credentials/sonatype-upload ~/.config/sonatype-upload
LOCAL_MVN_ARTIFACTS="$KOKORO_GFILE_DIR"/github/grpc-java/mvn-artifacts/

[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'grpc-binder-*.aar' | wc -l)" != '0' ]]
readonly GRPC_JAVA_DIR="$(cd "$(dirname "$0")"/../.. && pwd)"
# Just the numbers; does not include leading 'v'
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'grpc-android-*.aar' | wc -l)" != '0' ]]
gpg --batch  --import ~/java_signing/grpc-java-team-sonatype.asc
  # This command was tested on 1.4.16
LATEST_VERSION="$((echo "v$VERSION"; git ls-remote -t --refs https://github.com/grpc/grpc-java.git | cut -f 2 | sed s#refs/tags/##) | sort -V | tail -n 1)"
if gpg --version | grep 'gpg (GnuPG) 1.'; then


[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-windows-x86_64.exe' | wc -l)" != '0' ]]
# for linux aarch64 platform
docker load --input "$LOCAL_OTHER_ARTIFACTS/example-hostname.tar"

EXAMPLE_HOSTNAME_ID="$(cat "$LOCAL_OTHER_ARTIFACTS/example-hostname.id")"
# android artifact from linux job:
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-linux-s390_64.exe' | wc -l)" != '0' ]]
STAGING_REPO=a93898609ef848



docker push "grpc/java-example-hostname:${VERSION}"
# from windows job:
# verify that files from all 3 grouped jobs are present.

[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'grpc-core-*.jar' | wc -l)" != '0' ]]

if gpg --version | grep 'gpg (GnuPG) 2.'; then
# gpg commands changed between v1 and v2 are different.
VERSION="$(cat $LOCAL_OTHER_ARTIFACTS/version)"
mkdir -p ~/java_signing/
fi
if [[ "v$VERSION" = "$LATEST_VERSION" ]]; then
[[ "$(find "$LOCAL_MVN_ARTIFACTS" -type f -iname 'protoc-gen-grpc-java-*-linux-aarch_64.exe' | wc -l)" != '0' ]]
  docker push grpc/java-example-hostname:latest
